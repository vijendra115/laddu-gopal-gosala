package com.laddugopal.gosala.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
 entities=[UserEntity::class,CowEntity::class,BookingEntity::class,SubscriptionEntity::class,DeliveryEntity::class,InventoryEntity::class,ProductionEntity::class,PaymentEntity::class,SupportTicketEntity::class,QualityCheckEntity::class],
 version=1,
 exportSchema=false
)
abstract class GosalaDatabase: RoomDatabase() {
 abstract fun cowDao():CowDao
 abstract fun bookingDao():BookingDao
 abstract fun subscriptionDao():SubscriptionDao
 abstract fun deliveryDao():DeliveryDao
 abstract fun inventoryDao():InventoryDao
 abstract fun productionDao():ProductionDao
 abstract fun paymentDao():PaymentDao
 abstract fun supportDao():SupportDao
}
