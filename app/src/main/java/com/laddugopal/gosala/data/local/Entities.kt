package com.laddugopal.gosala.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(@PrimaryKey val id:String, val name:String, val phone:String, val role:String)

@Entity(tableName = "cows")
data class CowEntity(@PrimaryKey val id:String, val name:String, val breed:String, val milkLitersPerDay:Int, val pricePerLiter:Int, val description:String, val available:Boolean=true)

@Entity(tableName = "bookings")
data class BookingEntity(@PrimaryKey val id:String, val customerId:String, val cowId:String, val date:String, val liters:Int, val status:String, val deliveryAddress:String)

@Entity(tableName = "subscriptions")
data class SubscriptionEntity(@PrimaryKey val id:String, val customerId:String, val cowId:String, val plan:String, val litersPerDay:Int, val active:Boolean, val monthlyEstimate:Int)

@Entity(tableName = "deliveries")
data class DeliveryEntity(@PrimaryKey val id:String, val bookingId:String, val deliveryPersonId:String, val status:String, val address:String, val qrCode:String)

@Entity(tableName = "inventory")
data class InventoryEntity(@PrimaryKey val id:String, val item:String, val quantity:Int, val unit:String, val reorderLevel:Int)

@Entity(tableName = "production")
data class ProductionEntity(@PrimaryKey val id:String, val cowId:String, val date:String, val liters:Int)

@Entity(tableName = "payments")
data class PaymentEntity(@PrimaryKey val id:String, val bookingId:String, val amount:Int, val status:String, val demoOnly:Boolean=true)

@Entity(tableName = "support_tickets")
data class SupportTicketEntity(@PrimaryKey val id:String, val customerId:String, val subject:String, val message:String, val status:String)

@Entity(tableName = "quality_checks")
data class QualityCheckEntity(@PrimaryKey val id:String, val batchId:String, val temperature:String, val fatPercent:String, val result:String)
