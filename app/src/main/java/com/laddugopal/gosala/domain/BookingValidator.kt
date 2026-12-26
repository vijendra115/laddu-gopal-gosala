package com.laddugopal.gosala.domain

object BookingValidator {
 sealed interface Result { data object Valid:Result; data class Invalid(val reason:String):Result }
 fun validate(liters:Int, availableLiters:Int, address:String):Result = when {
   liters <= 0 -> Result.Invalid("Quantity must be greater than zero")
   liters > availableLiters -> Result.Invalid("Only $availableLiters litres are available")
   address.isBlank() -> Result.Invalid("Delivery address is required")
   else -> Result.Valid
 }
 fun availableLiters(dailyCapacity:Int, alreadyBooked:Int) = (dailyCapacity-alreadyBooked).coerceAtLeast(0)
}
