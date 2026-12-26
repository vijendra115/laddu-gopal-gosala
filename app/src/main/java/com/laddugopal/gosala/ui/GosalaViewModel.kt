package com.laddugopal.gosala.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.laddugopal.gosala.data.local.*
import com.laddugopal.gosala.data.preferences.SessionStore
import com.laddugopal.gosala.domain.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class GosalaViewModel @Inject constructor(
 private val repo:GosalaRepository,
 private val session:SessionStore
):ViewModel() {
 val role=session.role.stateIn(viewModelScope,SharingStarted.WhileSubscribed(5000),"")
 val cows=repo.cows().stateIn(viewModelScope,SharingStarted.WhileSubscribed(5000),emptyList())
 val bookings=repo.bookings().stateIn(viewModelScope,SharingStarted.WhileSubscribed(5000),emptyList())
 val subscriptions=repo.subscriptions().stateIn(viewModelScope,SharingStarted.WhileSubscribed(5000),emptyList())
 val deliveries=repo.deliveries().stateIn(viewModelScope,SharingStarted.WhileSubscribed(5000),emptyList())
 val inventory=repo.inventory().stateIn(viewModelScope,SharingStarted.WhileSubscribed(5000),emptyList())
 val production=repo.production().stateIn(viewModelScope,SharingStarted.WhileSubscribed(5000),emptyList())
 val payments=repo.payments().stateIn(viewModelScope,SharingStarted.WhileSubscribed(5000),emptyList())
 val support=repo.supportTickets().stateIn(viewModelScope,SharingStarted.WhileSubscribed(5000),emptyList())
 private val _message=MutableStateFlow("")
 val message=_message.asStateFlow()

 init { viewModelScope.launch { repo.seedIfEmpty() } }
 fun login(role:String,phone:String)=viewModelScope.launch { session.login(role,phone) }
 fun logout()=viewModelScope.launch { session.logout(); _message.value="" }
 fun verifyOtp(phone:String,otp:String):String? {
  val role=OtpPolicy.roleFor(phone,otp) ?: return null
  login(role.name.lowercase(),phone)
  return role.name.lowercase()
 }
 fun book(cowId:String,date:String,liters:Int,address:String){
  viewModelScope.launch {
   val result=repo.createBooking(BookingEntity(UUID.randomUUID().toString(),"customer-1",cowId,date,liters,"PENDING",address))
   _message.value=when(result){is BookingValidator.Result.Valid->"Booking created"; is BookingValidator.Result.Invalid->result.reason}
  }
 }
 fun subscribe(cowId:String,liters:Int){
  viewModelScope.launch {
   val cow=repo.cow(cowId)
   repo.saveSubscription(SubscriptionEntity("s-"+UUID.randomUUID(),"customer-1",cowId,"DAILY",liters,true,liters*30*(cow?.pricePerLiter ?: 0)))
   _message.value="Subscription saved (demo)"
  }
 }
 fun setSubscriptionActive(id:String,active:Boolean)=viewModelScope.launch {
  repo.updateSubscription(id,active)
  _message.value=if(active) "Subscription resumed" else "Subscription paused"
 }
 fun deliveryStatus(id:String,status:String)=viewModelScope.launch { repo.updateDelivery(id,status); _message.value="Delivery marked $status" }
 fun support(subject:String,message:String)=viewModelScope.launch {
  repo.createSupport(SupportTicketEntity(UUID.randomUUID().toString(),"customer-1",subject,message,"OPEN"))
  _message.value="Support ticket submitted"
 }
}
