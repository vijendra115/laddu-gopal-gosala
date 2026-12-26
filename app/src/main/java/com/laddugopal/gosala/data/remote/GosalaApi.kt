package com.laddugopal.gosala.data.remote

import com.squareup.moshi.JsonClass
import retrofit2.http.*

// API-ready placeholder. Base URL and credentials must be configured outside source.
@JsonClass(generateAdapter=true) data class CowDto(val id:String,val name:String,val breed:String,val availableLiters:Int,val pricePerLiter:Int)

interface GosalaApi {
 @GET("cows") suspend fun cows():List<CowDto>
 @POST("bookings") suspend fun createBooking(@Body body:Map<String,@JvmSuppressWildcards Any>):Any
 @POST("deliveries/{id}/confirm") suspend fun confirmDelivery(@Path("id") id:String,@Body body:Map<String,@JvmSuppressWildcards Any>):Any
}
