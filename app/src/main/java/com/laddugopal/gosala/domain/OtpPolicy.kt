package com.laddugopal.gosala.domain

object OtpPolicy {
 enum class Role { CUSTOMER, ADMIN, DELIVERY }
 fun roleFor(mobile:String, otp:String):Role? = when (otp) {
   "1234" -> if (mobile.isNotBlank()) Role.CUSTOMER else null
   "54321" -> Role.ADMIN
   "67890" -> Role.DELIVERY
   else -> null
 }
}
