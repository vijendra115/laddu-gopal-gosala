package com.laddugopal.gosala.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import android.content.Intent
import android.net.Uri
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.laddugopal.gosala.data.local.CowEntity
import java.time.LocalDate

@Composable
fun CustomerScreen(nav:NavHostController,vm:GosalaViewModel){
 val cows by vm.cows.collectAsState(); val subs by vm.subscriptions.collectAsState()
 val msg by vm.message.collectAsState()
 val context=LocalContext.current
 Scaffold(
  bottomBar={CustomerBottomNavigation(nav)}
 ){padding ->
 Column(Modifier.fillMaxSize().padding(padding).background(GosalaPalette.Cream).verticalScroll(rememberScrollState())){
  Surface(
   Modifier.fillMaxWidth(),
   color=GosalaPalette.WarmWhite,
   shape=RoundedCornerShape(bottomStart=28.dp,bottomEnd=28.dp)
  ){Column(Modifier.padding(start=20.dp,end=20.dp,top=18.dp,bottom=20.dp)){
   Row(Modifier.fillMaxWidth(),Arrangement.SpaceBetween,Alignment.CenterVertically){
    Column{Text("शुभ प्रभात",style=MaterialTheme.typography.labelLarge,color=GosalaPalette.Saffron);Text("Laddu Gopal",style=MaterialTheme.typography.titleLarge)}
    Row(horizontalArrangement=Arrangement.spacedBy(8.dp)){
     IconButton(onClick={nav.navigate("feature/Notifications")}){Icon(Icons.Rounded.Notifications,null)}
     Surface(Modifier.size(44.dp),shape=CircleShape,color=GosalaPalette.Sage){Box(Modifier.fillMaxSize(),Alignment.Center){Icon(Icons.Rounded.Person,null,tint=GosalaPalette.Forest)}}
    }
   }
  }}
  Column(Modifier.padding(horizontal=20.dp)){
   Spacer(Modifier.height(18.dp))
   Card(
    Modifier.fillMaxWidth(),
    shape=RoundedCornerShape(24.dp),
    colors=CardDefaults.cardColors(containerColor=GosalaPalette.Sage)
   ){Column(Modifier.padding(18.dp)){
    Text("Welcome to Laddu Gopal Gosala",style=MaterialTheme.typography.titleLarge)
    Text("Fresh, Pure and Naturally Cared-for A2 Milk",Modifier.padding(top=5.dp),color=GosalaPalette.Muted)
    Spacer(Modifier.height(14.dp))
    Row(horizontalArrangement=Arrangement.spacedBy(8.dp)){
     Button(
      onClick={nav.navigate("subscriptions")},
      Modifier.weight(1f).height(52.dp),
      shape=RoundedCornerShape(14.dp)
     ){Text("Subscribe Now",fontWeight=FontWeight.Bold)}
     OutlinedButton(
      onClick={
       val intent=Intent(Intent.ACTION_DIAL,Uri.parse("tel:+919000000000"))
       context.startActivity(intent)
      },
      Modifier.height(52.dp),
      shape=RoundedCornerShape(14.dp)
     ){Text("Call")}
    }
   }}
   Spacer(Modifier.height(14.dp))
   Card(
    Modifier.fillMaxWidth().height(168.dp),
    shape=RoundedCornerShape(24.dp),
    colors=CardDefaults.cardColors(containerColor=GosalaPalette.Forest)
   ){Box(Modifier.fillMaxSize().background(Brush.horizontalGradient(listOf(GosalaPalette.Forest,GosalaPalette.ForestDark)))){
    Column(Modifier.padding(22.dp),verticalArrangement=Arrangement.SpaceBetween){
     Surface(shape=RoundedCornerShape(50),color=GosalaPalette.Saffron){Text("TODAY’S COLLECTION",Modifier.padding(horizontal=10.dp,vertical=5.dp),style=MaterialTheme.typography.labelSmall,color=GosalaPalette.ForestDark)}
     Row(Modifier.fillMaxWidth(),Arrangement.SpaceBetween,Alignment.Bottom){
      Column{Text("Fresh Desi A2",style=MaterialTheme.typography.titleLarge,color=Color.White);Text("Collected with care",Modifier.padding(top=4.dp),color=Color.White.copy(alpha=.72f))}
      Icon(Icons.Rounded.Grass, null, Modifier.size(54.dp), tint=GosalaPalette.Saffron)
     }
    }
   }}
   if(msg.isNotEmpty()) Text(msg,Modifier.padding(top=10.dp),color=GosalaPalette.Forest,fontWeight=FontWeight.Medium)
   Row(Modifier.fillMaxWidth().padding(top=22.dp,bottom=10.dp),Arrangement.SpaceBetween,Alignment.CenterVertically){
    Text("Choose your cow",style=MaterialTheme.typography.titleLarge)
    TextButton(onClick={nav.navigate("cow-discovery")}){Text("See all")}
   }
   LazyRow(horizontalArrangement=Arrangement.spacedBy(12.dp)){
    items(cows){cow->CowCard(cow){nav.navigate("cow/${cow.id}")}}
   }
   Spacer(Modifier.height(20.dp))
   Text("Your everyday",style=MaterialTheme.typography.titleLarge)
   Spacer(Modifier.height(12.dp))
  }
  Row(Modifier.padding(horizontal=20.dp),horizontalArrangement=Arrangement.spacedBy(10.dp)){
   QuickTile(modifier=Modifier.weight(1f),title="My subscription",value="${subs.count { it.active }} active",icon=Icons.Rounded.CalendarMonth,onClick={nav.navigate("subscriptions")})
   QuickTile(modifier=Modifier.weight(1f),title="Monthly bill",value="View",icon=Icons.Rounded.ReceiptLong,onClick={nav.navigate("feature/QR & bill")})
  }
  Spacer(Modifier.height(12.dp))
  Row(Modifier.padding(horizontal=20.dp),horizontalArrangement=Arrangement.spacedBy(10.dp)){
   QuickTile(modifier=Modifier.weight(1f),title="Live Gosala",value="Watch",icon=Icons.Rounded.Videocam,onClick={nav.navigate("live-gosala")})
   QuickTile(modifier=Modifier.weight(1f),title="Support",value="We are here",icon=Icons.Rounded.SupportAgent,onClick={nav.navigate("feature/Support")})
  }
  Spacer(Modifier.height(24.dp))
  TextButton(onClick={vm.logout()},Modifier.padding(horizontal=14.dp)){Text("Logout",color=GosalaPalette.Muted)}
 }
}
}
@Composable
fun CustomerBottomNavigation(nav:NavHostController){
  NavigationBar(containerColor=GosalaPalette.WarmWhite,tonalElevation=8.dp){
   NavigationBarItem(selected=true,onClick={nav.navigate("customer")},icon={Icon(Icons.Rounded.Home,null)},label={Text("Home")})
   NavigationBarItem(selected=false,onClick={nav.navigate("cow-discovery")},icon={Icon(Icons.Rounded.Pets,null)},label={Text("Our Cows")})
   NavigationBarItem(selected=false,onClick={nav.navigate("live-gosala")},icon={Icon(Icons.Rounded.Videocam,null)},label={Text("Live")})
   NavigationBarItem(selected=false,onClick={nav.navigate("subscriptions")},icon={Icon(Icons.Rounded.CalendarMonth,null)},label={Text("My Milk")})
   NavigationBarItem(selected=false,onClick={nav.navigate("feature/Profile")},icon={Icon(Icons.Rounded.Person,null)},label={Text("Profile")})
  }
}
@Composable
fun CowDiscoveryScreen(nav:NavHostController,vm:GosalaViewModel){
 val cows by vm.cows.collectAsState()
 var breed by remember{mutableStateOf("All")}
 val filtered=if(breed=="All") cows else cows.filter{it.breed==breed}
 Column(Modifier.fillMaxSize().background(GosalaPalette.Cream).verticalScroll(rememberScrollState())){
  Row(
   Modifier.fillMaxWidth().padding(horizontal=16.dp,vertical=12.dp),
   horizontalArrangement=Arrangement.SpaceBetween,
   verticalAlignment=Alignment.CenterVertically
  ){
   IconButton(onClick={nav.popBackStack()}){Icon(Icons.Rounded.ArrowBack,null)}
   Text("Know Your Cow",style=MaterialTheme.typography.titleLarge)
   IconButton(onClick={nav.navigate("customer")}){Icon(Icons.Rounded.Home,null)}
  }
  Card(
   Modifier.fillMaxWidth().padding(horizontal=20.dp,vertical=8.dp),
   shape=RoundedCornerShape(22.dp),
   colors=CardDefaults.cardColors(containerColor=GosalaPalette.Forest)
  ){Column(Modifier.padding(18.dp)){
   Text("Know Your Cow – Know Your Milk",style=MaterialTheme.typography.titleLarge,color=Color.White)
   Text("Meet the Gau Mata providing your family's fresh milk.",Modifier.padding(top=6.dp),color=Color.White.copy(alpha=.78f))
  }}
  Text("Filter by breed",Modifier.padding(start=20.dp,end=20.dp,top=18.dp,bottom=8.dp),style=MaterialTheme.typography.titleMedium)
  LazyRow(Modifier.padding(horizontal=20.dp),horizontalArrangement=Arrangement.spacedBy(8.dp)){
   items(listOf("All","Gir","Sahiwal","Tharparkar")){item->
    FilterChip(
     selected=breed==item,
     onClick={breed=item},
     label={Text(item)},
     colors=FilterChipDefaults.filterChipColors(selectedContainerColor=GosalaPalette.SageStrong,selectedLabelColor=GosalaPalette.Forest)
    )
   }
  }
  Text("${filtered.size} cows available",Modifier.padding(horizontal=20.dp,vertical=14.dp),color=GosalaPalette.Muted)
  if(filtered.isEmpty()){
   Card(Modifier.fillMaxWidth().padding(horizontal=20.dp),colors=CardDefaults.cardColors(containerColor=GosalaPalette.WarmWhite)){
    Column(Modifier.padding(24.dp),horizontalAlignment=Alignment.CenterHorizontally){
     Icon(Icons.Rounded.Pets,null,Modifier.size(48.dp),tint=GosalaPalette.Forest)
     Spacer(Modifier.height(8.dp))
     Text("No cows in this breed")
    }
   }
  }else{
   Column(Modifier.padding(horizontal=20.dp),verticalArrangement=Arrangement.spacedBy(12.dp)){
    filtered.forEach{cow->
     Card(
      onClick={nav.navigate("cow/${cow.id}")},
       modifier=Modifier.fillMaxWidth(),
      shape=RoundedCornerShape(20.dp),
      colors=CardDefaults.cardColors(containerColor=GosalaPalette.WarmWhite)
     ){Row(Modifier.padding(14.dp),verticalAlignment=Alignment.CenterVertically){
      Surface(Modifier.size(86.dp),shape=RoundedCornerShape(16.dp),color=GosalaPalette.Sage){
       Box(Modifier.fillMaxSize(),Alignment.Center){Icon(Icons.Rounded.Pets,null,Modifier.size(48.dp),tint=GosalaPalette.Forest)}
      }
      Spacer(Modifier.width(14.dp))
      Column(Modifier.weight(1f)){
       Text(cow.name,style=MaterialTheme.typography.titleLarge)
       Text("${cow.breed} • ${cow.milkLitersPerDay} L/day",color=GosalaPalette.Muted)
       Text("₹${cow.pricePerLiter}/litre",Modifier.padding(top=5.dp),fontWeight=FontWeight.Bold,color=GosalaPalette.Forest)
      }
      Surface(shape=CircleShape,color=GosalaPalette.Forest){Icon(Icons.Rounded.ArrowForward,null,Modifier.padding(10.dp),tint=Color.White)}
     }}
    }
   }
  }
  Spacer(Modifier.height(24.dp))
 }
}
@Composable
fun CowCard(cow:CowEntity,onOpen:()->Unit){
 Card(Modifier.width(238.dp).height(210.dp),shape=RoundedCornerShape(24.dp),colors=CardDefaults.cardColors(containerColor=GosalaPalette.WarmWhite)){
  Column{
   Box(Modifier.fillMaxWidth().height(112.dp).background(Brush.verticalGradient(listOf(GosalaPalette.Sage,GosalaPalette.SageStrong))),Alignment.Center){
    Icon(Icons.Rounded.Pets, null, Modifier.size(78.dp), tint=GosalaPalette.Forest)
    Surface(Modifier.align(Alignment.TopEnd).padding(10.dp),shape=RoundedCornerShape(50),color=GosalaPalette.WarmWhite){Text("  ${cow.breed}  ",Modifier.padding(vertical=5.dp),style=MaterialTheme.typography.labelSmall,color=GosalaPalette.Forest)}
   }
   Row(Modifier.fillMaxWidth().padding(14.dp),Arrangement.SpaceBetween,Alignment.CenterVertically){
    Column{Text(cow.name,style=MaterialTheme.typography.titleLarge);Text("${cow.milkLitersPerDay} L available",style=MaterialTheme.typography.bodySmall,color=GosalaPalette.Muted)}
    Surface(shape=CircleShape,color=GosalaPalette.Forest){IconButton(onClick=onOpen){Icon(Icons.Rounded.ArrowForward,null,tint=Color.White)}}
   }
 }}
}

@Composable
fun QuickTile(modifier:Modifier=Modifier,title:String,value:String,icon:androidx.compose.ui.graphics.vector.ImageVector,onClick:()->Unit){
 Card(onClick=onClick,modifier=modifier.height(118.dp),shape=RoundedCornerShape(20.dp),colors=CardDefaults.cardColors(containerColor=GosalaPalette.WarmWhite)){
  Column(Modifier.fillMaxSize().padding(14.dp),verticalArrangement=Arrangement.SpaceBetween){
   Surface(Modifier.size(38.dp),shape=CircleShape,color=GosalaPalette.Sage){Box(Modifier.fillMaxSize(),Alignment.Center){Icon(icon,null,Modifier.size(20.dp),tint=GosalaPalette.Forest)}}
   Column{Text(title,style=MaterialTheme.typography.titleSmall);Text(value,style=MaterialTheme.typography.bodySmall,color=GosalaPalette.Muted)}
  }
 }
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
   Text("Choose quantity",Modifier.padding(top=16.dp,bottom=8.dp),style=MaterialTheme.typography.titleMedium)
   Row(horizontalArrangement=Arrangement.spacedBy(8.dp)){
    listOf("0.5","1","2").forEach{option->
     FilterChip(selected=liters==option,onClick={liters=option},label={Text(if(option=="0.5") "500 ml" else "$option litre")})
    }
   }
  OutlinedTextField(liters,{liters=it},label={Text("Litres")},modifier=Modifier.fillMaxWidth())
  OutlinedTextField(address,{address=it},label={Text("Delivery address")},modifier=Modifier.fillMaxWidth())
  if(msg.isNotEmpty()) Text(msg,Modifier.padding(vertical=8.dp))
  Card(Modifier.fillMaxWidth().padding(top=12.dp),colors=CardDefaults.cardColors(containerColor=GosalaPalette.Sage)){
   Column(Modifier.padding(16.dp)){
    Text("Subscription summary",fontWeight=FontWeight.Bold)
    Text("${liters.toDoubleOrNull() ?: 0.0} litre • Daily delivery")
    Text("Estimated ₹${((liters.toDoubleOrNull() ?: 0.0)*(cow.pricePerLiter)*30).toInt()}/month",color=GosalaPalette.Forest,fontWeight=FontWeight.Bold)
   }
  }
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
fun LiveGosalaScreen(nav:NavHostController){
 var selectedCategory by remember{mutableStateOf("Milking")}
 val cameras=listOf(
  Triple("Milking","Cow milking area","Demonstration stream"),
  Triple("Collection","Milk collection area","Camera offline"),
  Triple("Packing","Milk packing area","Scheduled at 06:30")
 )
 Column(Modifier.fillMaxSize().background(GosalaPalette.Cream).verticalScroll(rememberScrollState())){
  Row(
   Modifier.fillMaxWidth().padding(horizontal=16.dp,vertical=12.dp),
   horizontalArrangement=Arrangement.SpaceBetween,
   verticalAlignment=Alignment.CenterVertically
  ){
   IconButton(onClick={nav.popBackStack()}){Icon(Icons.Rounded.ArrowBack,null)}
   Text("Live Gosala",style=MaterialTheme.typography.titleLarge)
   IconButton(onClick={nav.navigate("customer")}){Icon(Icons.Rounded.Home,null)}
  }
  Card(
   Modifier.fillMaxWidth().padding(horizontal=20.dp).height(210.dp),
   shape=RoundedCornerShape(24.dp),
   colors=CardDefaults.cardColors(containerColor=GosalaPalette.ForestDark)
  ){
   Box(Modifier.fillMaxSize(),Alignment.Center){
    Column(horizontalAlignment=Alignment.CenterHorizontally){
     Surface(Modifier.size(72.dp),shape=CircleShape,color=Color.White.copy(alpha=.12f)){
      Box(Modifier.fillMaxSize(),Alignment.Center){Icon(Icons.Rounded.VideocamOff,null,Modifier.size(38.dp),tint=GosalaPalette.Saffron)}
     }
     Spacer(Modifier.height(12.dp))
     Text("Live camera offline",style=MaterialTheme.typography.titleMedium,color=Color.White)
     Text("Demo mode • no fake live claim",Modifier.padding(top=4.dp),color=Color.White.copy(alpha=.72f))
    }
   }
  }
  Text("Camera area",Modifier.padding(start=20.dp,end=20.dp,top=22.dp,bottom=10.dp),style=MaterialTheme.typography.titleLarge)
  LazyRow(Modifier.padding(horizontal=20.dp),horizontalArrangement=Arrangement.spacedBy(8.dp)){
   items(cameras){camera->
    val (title,_,_) = camera
    FilterChip(
     selected=selectedCategory==title,
     onClick={selectedCategory=title},
     label={Text(title)},
     colors=FilterChipDefaults.filterChipColors(
      selectedContainerColor=GosalaPalette.SageStrong,
      selectedLabelColor=GosalaPalette.Forest
     )
    )
   }
  }
  Spacer(Modifier.height(16.dp))
  cameras.filter{it.first==selectedCategory}.forEach{camera->
   Card(
    Modifier.fillMaxWidth().padding(horizontal=20.dp),
    shape=RoundedCornerShape(20.dp),
    colors=CardDefaults.cardColors(containerColor=GosalaPalette.WarmWhite)
   ){
    Column(Modifier.padding(18.dp)){
     Row(Modifier.fillMaxWidth(),Arrangement.SpaceBetween,Alignment.CenterVertically){
      Column{Text(camera.second,style=MaterialTheme.typography.titleMedium);Text(camera.third,color=GosalaPalette.Muted)}
      Surface(shape=RoundedCornerShape(50),color=GosalaPalette.Sage){
       Text("  DEMO  ",Modifier.padding(vertical=6.dp),style=MaterialTheme.typography.labelSmall,color=GosalaPalette.Forest)
      }
     }
     Spacer(Modifier.height(14.dp))
     OutlinedButton(onClick={},Modifier.fillMaxWidth(),enabled=false){Text("Real stream can be configured by admin")}
    }
   }
  }
  Spacer(Modifier.height(20.dp))
  Card(
   Modifier.fillMaxWidth().padding(horizontal=20.dp),
   colors=CardDefaults.cardColors(containerColor=GosalaPalette.Sage)
  ){
   Row(Modifier.padding(16.dp),verticalAlignment=Alignment.Top){
    Icon(Icons.Rounded.Info,null,tint=GosalaPalette.Forest)
    Spacer(Modifier.width(10.dp))
    Text("No cow or batch is claimed live unless the session is verified and linked by an administrator.",color=GosalaPalette.Forest)
   }
  }
  Spacer(Modifier.height(24.dp))
 }
}

@Composable
fun SubscriptionScreen(nav:NavHostController,vm:GosalaViewModel){
 val subscriptions by vm.subscriptions.collectAsState()
 val cows by vm.cows.collectAsState()
 val monthlyTotal=subscriptions.filter{it.active}.sumOf{it.monthlyEstimate}
 val context=LocalContext.current
 Column(
  Modifier.fillMaxSize().background(GosalaPalette.Cream).verticalScroll(rememberScrollState())
 ){
  Row(
   Modifier.fillMaxWidth().padding(horizontal=16.dp,vertical=12.dp),
   horizontalArrangement=Arrangement.SpaceBetween,
   verticalAlignment=Alignment.CenterVertically
  ){
   IconButton(onClick={nav.popBackStack()}){Icon(Icons.Rounded.ArrowBack,null)}
   Text("My subscriptions",style=MaterialTheme.typography.titleLarge)
   IconButton(onClick={nav.navigate("customer")}){Icon(Icons.Rounded.Home,null)}
  }
  Card(
   Modifier.fillMaxWidth().padding(horizontal=20.dp,vertical=8.dp),
   shape=RoundedCornerShape(18.dp),
   colors=CardDefaults.cardColors(containerColor=GosalaPalette.Sage)
  ){Row(Modifier.padding(14.dp),Arrangement.SpaceBetween,Alignment.CenterVertically){
   Column(Modifier.weight(1f)){Text("Prefer to subscribe by phone?",fontWeight=FontWeight.Bold);Text("Registration no. +91 90000 00000",color=GosalaPalette.Muted)}
   Row(horizontalArrangement=Arrangement.spacedBy(6.dp)){
    IconButton(onClick={context.startActivity(Intent(Intent.ACTION_DIAL,Uri.parse("tel:+919000000000")))}){Icon(Icons.Rounded.Call,null,tint=GosalaPalette.Forest)}
    IconButton(onClick={context.startActivity(Intent(Intent.ACTION_VIEW,Uri.parse("https://wa.me/919000000000?text=Namaste%20I%20want%20to%20subscribe%20to%20A2%20milk")))}){Icon(Icons.Rounded.Chat,null,tint=GosalaPalette.Forest)}
   }
  }}
  Card(
   Modifier.fillMaxWidth().padding(horizontal=20.dp,vertical=8.dp).height(150.dp),
   shape=RoundedCornerShape(24.dp),
   colors=CardDefaults.cardColors(containerColor=GosalaPalette.Forest)
  ){
   Column(Modifier.fillMaxSize().padding(20.dp),verticalArrangement=Arrangement.SpaceBetween){
    Text("MONTHLY ESTIMATE",style=MaterialTheme.typography.labelMedium,color=GosalaPalette.Saffron)
    Text("₹$monthlyTotal",style=MaterialTheme.typography.headlineLarge,color=Color.White)
    Text("${subscriptions.count{it.active}} active subscription(s)",color=Color.White.copy(alpha=.78f))
   }
  }
  Row(
   Modifier.fillMaxWidth().padding(horizontal=20.dp,vertical=18.dp),
   horizontalArrangement=Arrangement.SpaceBetween,
   verticalAlignment=Alignment.CenterVertically
  ){
   Text("Subscriptions",style=MaterialTheme.typography.titleLarge)
   FilledTonalButton(onClick={nav.navigate("customer")}){Text("Add milk")}
  }
  if(subscriptions.isEmpty()){
   Card(Modifier.fillMaxWidth().padding(horizontal=20.dp),colors=CardDefaults.cardColors(containerColor=GosalaPalette.WarmWhite)){
    Column(Modifier.padding(22.dp),horizontalAlignment=Alignment.CenterHorizontally){
     Icon(Icons.Rounded.CalendarMonth,null,Modifier.size(52.dp),tint=GosalaPalette.Forest)
     Spacer(Modifier.height(10.dp))
     Text("No subscription yet",style=MaterialTheme.typography.titleMedium)
     Text("Choose a cow and start daily milk.",Modifier.padding(top=5.dp),color=GosalaPalette.Muted)
    }
   }
  }else{
   subscriptions.forEach{subscription->
    val cow=cows.firstOrNull{it.id==subscription.cowId}
    Card(
     Modifier.fillMaxWidth().padding(horizontal=20.dp,vertical=5.dp),
     shape=RoundedCornerShape(20.dp),
     colors=CardDefaults.cardColors(containerColor=GosalaPalette.WarmWhite)
    ){
     Column(Modifier.padding(16.dp)){
      Row(Modifier.fillMaxWidth(),Arrangement.SpaceBetween,Alignment.Top){
       Column{
        Text(cow?.name ?: "Selected cow",style=MaterialTheme.typography.titleLarge)
        Text("${cow?.breed ?: "Desi"} • ${subscription.plan}",color=GosalaPalette.Muted)
       }
       Surface(shape=RoundedCornerShape(50),color=if(subscription.active) GosalaPalette.Sage else Color(0xFFF1E9E4)){
        Text(if(subscription.active) "  ACTIVE  " else "  PAUSED  ",Modifier.padding(vertical=6.dp),style=MaterialTheme.typography.labelSmall,color=GosalaPalette.Forest)
       }
      }
      Spacer(Modifier.height(12.dp))
      Row(Modifier.fillMaxWidth(),Arrangement.SpaceBetween){
       Text("${subscription.litersPerDay} litre / day",fontWeight=FontWeight.Bold)
       Text("₹${subscription.monthlyEstimate}/month",fontWeight=FontWeight.Bold,color=GosalaPalette.Forest)
      }
      Spacer(Modifier.height(12.dp))
      Row(Modifier.fillMaxWidth(),Arrangement.spacedBy(8.dp)){
       OutlinedButton(
        onClick={nav.navigate("cow/${subscription.cowId}")},
        Modifier.weight(1f)
       ){Text("Change")}
       FilledTonalButton(
        onClick={vm.setSubscriptionActive(subscription.id,!subscription.active)},
        Modifier.weight(1f)
       ){Text(if(subscription.active) "Pause" else "Resume")}
      }
     }
    }
   }
  }
  Spacer(Modifier.height(24.dp))
 }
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
