package com.laddugopal.gosala.data.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao interface CowDao {
 @Query("SELECT * FROM cows") fun observeCows(): Flow<List<CowEntity>>
 @Query("SELECT * FROM cows WHERE id=:id") suspend fun getCow(id:String): CowEntity?
 @Insert(onConflict=OnConflictStrategy.REPLACE) suspend fun upsertAll(items:List<CowEntity>)
}
@Dao interface BookingDao {
 @Query("SELECT * FROM bookings") fun observeBookings(): Flow<List<BookingEntity>>
 @Query("SELECT COALESCE(SUM(liters),0) FROM bookings WHERE cowId=:cowId AND date=:date AND status!='CANCELLED'") suspend fun bookedLiters(cowId:String,date:String):Int
 @Insert(onConflict=OnConflictStrategy.REPLACE) suspend fun insert(item:BookingEntity)
 @Query("UPDATE bookings SET status=:status WHERE id=:id") suspend fun updateStatus(id:String,status:String)
}
@Dao interface SubscriptionDao {
 @Query("SELECT * FROM subscriptions") fun observeSubscriptions(): Flow<List<SubscriptionEntity>>
 @Insert(onConflict=OnConflictStrategy.REPLACE) suspend fun upsertAll(items:List<SubscriptionEntity>)
 @Query("UPDATE subscriptions SET active=:active WHERE id=:id") suspend fun updateActive(id:String,active:Boolean)
}
@Dao interface DeliveryDao {
 @Query("SELECT * FROM deliveries") fun observeDeliveries(): Flow<List<DeliveryEntity>>
 @Query("UPDATE deliveries SET status=:status WHERE id=:id") suspend fun updateStatus(id:String,status:String)
 @Insert(onConflict=OnConflictStrategy.REPLACE) suspend fun upsertAll(items:List<DeliveryEntity>)
}
@Dao interface InventoryDao {
 @Query("SELECT * FROM inventory") fun observeInventory():Flow<List<InventoryEntity>>
 @Insert(onConflict=OnConflictStrategy.REPLACE) suspend fun upsertAll(items:List<InventoryEntity>)
}
@Dao interface ProductionDao {
 @Query("SELECT * FROM production") fun observeProduction():Flow<List<ProductionEntity>>
 @Insert(onConflict=OnConflictStrategy.REPLACE) suspend fun upsertAll(items:List<ProductionEntity>)
}
@Dao interface PaymentDao {
 @Query("SELECT * FROM payments") fun observePayments():Flow<List<PaymentEntity>>
 @Insert(onConflict=OnConflictStrategy.REPLACE) suspend fun insert(item:PaymentEntity)
}
@Dao interface SupportDao {
 @Query("SELECT * FROM support_tickets") fun observeTickets():Flow<List<SupportTicketEntity>>
 @Insert(onConflict=OnConflictStrategy.REPLACE) suspend fun insert(item:SupportTicketEntity)
}
