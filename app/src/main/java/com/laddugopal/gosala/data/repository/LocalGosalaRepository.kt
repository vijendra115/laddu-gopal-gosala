package com.laddugopal.gosala.data.repository

import com.laddugopal.gosala.data.local.*
import com.laddugopal.gosala.domain.*
import kotlinx.coroutines.flow.Flow
import java.util.UUID
import javax.inject.Inject

class LocalGosalaRepository @Inject constructor(private val db:GosalaDatabase):GosalaRepository {
 override fun cows():Flow<List<CowEntity>> = db.cowDao().observeCows()
 override suspend fun cow(id:String)=db.cowDao().getCow(id)
 override fun bookings():Flow<List<BookingEntity>> = db.bookingDao().observeBookings()
 override suspend fun available(cowId:String,date:String):Int {
  val cow=db.cowDao().getCow(cowId) ?: return 0
  val booked=db.bookingDao().bookedLiters(cowId,date)
  return BookingValidator.availableLiters(cow.milkLitersPerDay,booked)
 }
 override suspend fun createBooking(item:BookingEntity):BookingValidator.Result {
  val available=available(item.cowId,item.date)
  val validation=BookingValidator.validate(item.liters,available,item.deliveryAddress)
  if(validation is BookingValidator.Result.Valid) db.bookingDao().insert(item)
  return validation
 }
 override fun subscriptions():Flow<List<SubscriptionEntity>> = db.subscriptionDao().observeSubscriptions()
 override suspend fun saveSubscription(item:SubscriptionEntity)=db.subscriptionDao().upsertAll(listOf(item))
 override suspend fun updateSubscription(id:String,active:Boolean)=db.subscriptionDao().updateActive(id,active)
 override fun deliveries():Flow<List<DeliveryEntity>> = db.deliveryDao().observeDeliveries()
 override suspend fun updateDelivery(id:String,status:String)=db.deliveryDao().updateStatus(id,status)
 override fun inventory():Flow<List<InventoryEntity>> = db.inventoryDao().observeInventory()
 override fun production():Flow<List<ProductionEntity>> = db.productionDao().observeProduction()
 override fun payments():Flow<List<PaymentEntity>> = db.paymentDao().observePayments()
 override fun supportTickets():Flow<List<SupportTicketEntity>> = db.supportDao().observeTickets()
 override suspend fun createSupport(item:SupportTicketEntity)=db.supportDao().insert(item)

 override suspend fun seedIfEmpty() {
  if(db.cowDao().getCow("cow-1")==null) {
   val cows = mutableListOf(
    CowEntity("cow-1","Ganga","Gir",12,90,"Bilaspur herd • morning and evening milk",true),
    CowEntity("cow-2","Kamdhenu","Sahiwal",10,85,"Bilaspur herd • naturally rich milk",true),
    CowEntity("cow-3","Nandini","Tharparkar",8,95,"Bilaspur herd • small-batch milk",true)
   )
   val names = listOf(
    "Gauri","Lakshmi","Radha","Tulsi","Anandi","Meera","Saraswati","Kaveri","Yamuna",
    "Durga","Bhavya","Mukti","Lalita","Savita","Asha","Chandrika","Kaushalya","Padma",
    "Sita","Mohana","Vaidehi","Krishnaa","Rukmini","Janki","Gangotri","Shakti","Vrinda",
    "Kanchan","Hiranya","Bhoomi","Dhanalakshmi","Parvati","Amba","Shyama","Rani","Madhavi"
   )
   names.forEachIndexed { index, name ->
    val breed = if(index % 3 == 0) "Gir" else if(index % 3 == 1) "Sahiwal" else "Tharparkar"
    val capacity = 7 + (index % 6)
    val price = 85 + (index % 4) * 5
    cows.add(CowEntity("cow-${index + 4}",name,breed,capacity,price,"Active herd cow • available for transparent subscription",true))
   }
   db.cowDao().upsertAll(cows)
  }
  db.bookingDao().insert(BookingEntity("b-demo","customer-1","cow-1","2026-12-26",2,"PENDING","Demo address, Bilaspur"))
  db.subscriptionDao().upsertAll(listOf(SubscriptionEntity("s-demo","customer-1","cow-1","DAILY",2,true,5400)))
  db.deliveryDao().upsertAll(listOf(DeliveryEntity("d-demo","b-demo","delivery-1","ASSIGNED","Demo address, Bilaspur","GOSALA:b-demo")))
  db.inventoryDao().upsertAll(listOf(
   InventoryEntity("i-1","Milk cans",20,"units",5),
   InventoryEntity("i-2","Glass bottles",150,"bottles",40),
   InventoryEntity("i-3","Cold-chain packs",25,"packs",8)
  ))
  db.productionDao().upsertAll(listOf(ProductionEntity("p-1","cow-1","2026-12-26",12),ProductionEntity("p-2","cow-2","2026-12-26",10)))
 }
}
