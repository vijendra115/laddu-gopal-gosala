package com.laddugopal.gosala

import com.laddugopal.gosala.domain.BookingValidator
import com.laddugopal.gosala.domain.OtpPolicy
import org.junit.Assert.*
import org.junit.Test

class DomainTest {
 @Test fun otpMapsDemoRoles(){
  assertEquals(OtpPolicy.Role.CUSTOMER,OtpPolicy.roleFor("9876543210","1234"))
  assertEquals(OtpPolicy.Role.ADMIN,OtpPolicy.roleFor("9876543210","54321"))
  assertEquals(OtpPolicy.Role.DELIVERY,OtpPolicy.roleFor("9876543210","67890"))
  assertNull(OtpPolicy.roleFor("9876543210","0000"))
 }
 @Test fun bookingRejectsOverbooking(){
  val result=BookingValidator.validate(13,12,"Bilaspur")
  assertTrue(result is BookingValidator.Result.Invalid)
 }
 @Test fun bookingRequiresAddress(){
  assertTrue(BookingValidator.validate(2,12,"") is BookingValidator.Result.Invalid)
 }
 @Test fun availabilityNeverNegative(){
  assertEquals(0,BookingValidator.availableLiters(10,14))
  assertEquals(7,BookingValidator.availableLiters(10,3))
 }
}
