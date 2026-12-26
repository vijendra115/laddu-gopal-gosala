package com.laddugopal.gosala.domain

import com.laddugopal.gosala.data.local.*
import kotlinx.coroutines.flow.Flow

interface GosalaRepository {
 fun cows():Flow<List<CowEntity>>
 suspend fun cow(id:String):CowEntity?
 fun bookings():Flow<List<BookingEntity>>
 suspend fun available(cowId:String,date:String):Int
 suspend fun createBooking(item:BookingEntity):BookingValidator.Result
 fun subscriptions():Flow<List<SubscriptionEntity>>
 suspend fun saveSubscription(item:SubscriptionEntity)
 suspend fun updateSubscription(id:String,active:Boolean)
 fun deliveries():Flow<List<DeliveryEntity>>
 suspend fun updateDelivery(id:String,status:String)
 fun inventory():Flow<List<InventoryEntity>>
 fun production():Flow<List<ProductionEntity>>
 fun payments():Flow<List<PaymentEntity>>
 fun supportTickets():Flow<List<SupportTicketEntity>>
 suspend fun createSupport(item:SupportTicketEntity)
 suspend fun seedIfEmpty()
}
