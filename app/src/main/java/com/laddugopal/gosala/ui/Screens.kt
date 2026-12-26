package com.laddugopal.gosala.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.laddugopal.gosala.data.local.CowEntity
import java.time.LocalDate

@Composable
fun CustomerScreen(nav:NavHostController,vm:GosalaViewModel){
 val cows by vm.cows.collectAsState(); val subs by vm.subscriptions.collectAsState()
 val msg by vm.message.collectAsState()
 Column(Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState())){
  Text("Customer Dashboard",style=MaterialTheme.typography.headlineSmall)
  if(msg.isNotEmpty()) Text(msg,Modifier.padding(vertical=8.dp),color=MaterialTheme.colorScheme.primary)
  Text("Choose a cow",Modifier.padding(top=16.dp,bottom=8.dp),style=MaterialTheme.typography.titleMedium)
  cows.forEach{ CowCard(it){nav.navigate("cow/${it.id}")} }
  Text("Subscriptions",Modifier.padding(top=16.dp),style=MaterialTheme.typography.titleMedium)
  if(subs.isEmpty()) Text("No subscriptions") else subs.forEach{Text("${it.plan}: ${it.litersPerDay} L/day • ₹${it.monthlyEstimate}/month")}
  CustomerActions(nav)
  TextButton(onClick={vm.logout()}){Text("Logout")}
 }
}
@Composable
fun CowCard(cow:CowEntity,onOpen:()->Unit){
 ElevatedCard(Modifier.fillMaxWidth().padding(vertical=6.dp)){Column(Modifier.padding(16.dp)){
  Text(cow.name,style=MaterialTheme.typography.titleMedium); Text("${cow.breed} • ${cow.milkLitersPerDay} L/day")
  Text("${"₹"}${cow.pricePerLiter}/L",color=MaterialTheme.colorScheme.primary)
  Text(cow.description,Modifier.padding(vertical=4.dp))
  Button(onClick=onOpen){Text("View & select")}
 }}
}
@Composable
fun CowDetailScreen(id:String,vm:GosalaViewModel,nav:NavHostController){
 val cows by vm.cows.collectAsState(); val cow=cows.firstOrNull{it.id==id}
 var liters by remember{mutableStateOf("2")}; var address by remember{mutableStateOf("Demo address, Bilaspur")}
 val msg by vm.message.collectAsState()
 Column(Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState())){
  Text("Cow details",style=MaterialTheme.typography.headlineSmall)
  if(cow==null){Text("Cow not found");return}
  Text(cow.name,style=MaterialTheme.typography.titleLarge)
  Text("${cow.breed} • ${cow.milkLitersPerDay} L/day capacity")
  OutlinedTextField(liters,{liters=it},label={Text("Litres")},modifier=Modifier.fillMaxWidth())
  OutlinedTextField(address,{address=it},label={Text("Delivery address")},modifier=Modifier.fillMaxWidth())
  if(msg.isNotEmpty()) Text(msg,Modifier.padding(vertical=8.dp))
  Row(Modifier.padding(top=12.dp),horizontalArrangement=Arrangement.spacedBy(8.dp)){
   Button(onClick={vm.book(cow.id,LocalDate.now().toString(),liters.toIntOrNull() ?: 0,address)}){Text("Book delivery")}
   Button(onClick={vm.subscribe(cow.id,liters.toIntOrNull() ?: 0)}){Text("Subscribe")}
  }
  TextButton(onClick={nav.popBackStack()}){Text("Back")}
 }
}
@Composable
fun CustomerActions(nav:NavHostController){
 val items=listOf("Selected cow","Bookings","Subscriptions","QR & bill","Delivery","Live stream demo","Batch info","Quality","Support","Profile")
 Text("Customer services",Modifier.padding(top=16.dp,bottom=8.dp),style=MaterialTheme.typography.titleMedium)
 items.forEach{ActionButton(it){nav.navigate("feature/$it")}}
}
@Composable
fun ActionButton(text:String,onClick:()->Unit){
 OutlinedButton(onClick=onClick,Modifier.fillMaxWidth().padding(vertical=3.dp)){Text(text)}
}

@Composable
fun AdminScreen(vm:GosalaViewModel,nav:NavHostController){
 val cows by vm.cows.collectAsState(); val inventory by vm.inventory.collectAsState()
 val production by vm.production.collectAsState(); val bookings by vm.bookings.collectAsState()
 val payments by vm.payments.collectAsState(); val delivery by vm.deliveries.collectAsState()
 Column(Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState())){
  Text("Admin Dashboard",style=MaterialTheme.typography.headlineSmall)
  Text("Demo summary • no real transactions")
  Text("Cows: ${cows.size} • Bookings: ${bookings.size} • Deliveries: ${delivery.size}")
  val items=listOf("Cows","Customers","Production","Inventory","Bookings","Packing","Quality","Deliveries","Payments","Reports","Support","Settings","QR scanner")
  items.forEach{ActionButton(it){nav.navigate("feature/admin-$it")}}
  Text("Inventory",Modifier.padding(top=12.dp),style=MaterialTheme.typography.titleMedium)
  inventory.forEach{Text("${it.item}: ${it.quantity} ${it.unit} (reorder ${it.reorderLevel})")}
  Text("Production",Modifier.padding(top=12.dp),style=MaterialTheme.typography.titleMedium)
  production.forEach{Text("${it.date}: ${it.liters} L")}
  Text("Payments",Modifier.padding(top=12.dp),style=MaterialTheme.typography.titleMedium)
  if(payments.isEmpty()) Text("No successful payments in demo") else payments.forEach{Text("${it.id}: ${it.status}")}
  TextButton(onClick={vm.logout()}){Text("Logout")}
 }
}

@Composable
fun DeliveryScreen(vm:GosalaViewModel,nav:NavHostController){
 val deliveries by vm.deliveries.collectAsState(); val msg by vm.message.collectAsState()
 Column(Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState())){
  Text("Delivery Dashboard",style=MaterialTheme.typography.headlineSmall)
  if(msg.isNotEmpty()) Text(msg)
  deliveries.forEach{ElevatedCard(Modifier.fillMaxWidth().padding(vertical=6.dp)){Column(Modifier.padding(12.dp)){
   Text("Booking ${it.bookingId}"); Text(it.address); Text("Status: ${it.status}")
   Row(horizontalArrangement=Arrangement.spacedBy(8.dp)){Button(onClick={vm.deliveryStatus(it.id,"DELIVERED")}){Text("Confirm")};OutlinedButton(onClick={vm.deliveryStatus(it.id,"FAILED")}){Text("Fail")}}
  }}}
  ActionButton("QR scan"){nav.navigate("feature/delivery-QR")}
  ActionButton("Assigned deliveries"){nav.navigate("feature/delivery-Assigned deliveries")}
  TextButton(onClick={vm.logout()}){Text("Logout")}
 }
}

@Composable
fun FeatureScreen(name:String,vm:GosalaViewModel){
 var subject by remember { mutableStateOf(name) }; var message by remember { mutableStateOf("") }
 Column(Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState())){
  Text(name,style=MaterialTheme.typography.headlineSmall)
  when(name){
   "QR & bill","admin-QR scanner","delivery-QR" -> {Text("Demo QR code: GOSALA-DEMO"); Text("Scan/accept flow is local; no camera integration in demo")}
   "Live stream demo" -> Text("Live stream placeholder — connect a real stream URL from configuration")
   "Quality" -> Text("No fabricated certification. Local batch check fields: temperature, fat %, and check result.")
   "Support" -> {OutlinedTextField(subject,{subject=it},label={Text("Subject")},modifier=Modifier.fillMaxWidth()); OutlinedTextField(message,{message=it},label={Text("Message")},modifier=Modifier.fillMaxWidth().height(120.dp));Button(onClick={vm.support(subject,message)}){Text("Submit")}}
   "Payments","admin-Payments" -> Text("No successful payments. Demo payment records are not financial transactions.")
   "Batch info" -> Text("Batch B-2026-12-26 • Milk produced and packed locally; verify before release.")
   else -> Text("$name is available in this functional local demo. Data is clearly seeded and stored in Room.")
  }
 }
}
