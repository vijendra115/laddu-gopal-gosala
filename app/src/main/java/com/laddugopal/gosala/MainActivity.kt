package com.laddugopal.gosala

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Eco
import androidx.compose.material.icons.rounded.LocalDrink
import androidx.compose.material.icons.rounded.Verified
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.*
import com.laddugopal.gosala.ui.GosalaViewModel
import com.laddugopal.gosala.ui.AdminScreen
import com.laddugopal.gosala.ui.CowDetailScreen
import com.laddugopal.gosala.ui.CustomerScreen
import com.laddugopal.gosala.ui.DeliveryScreen
import com.laddugopal.gosala.ui.FeatureScreen
import com.laddugopal.gosala.ui.SubscriptionScreen
import com.laddugopal.gosala.ui.LiveGosalaScreen
import com.laddugopal.gosala.ui.CowDiscoveryScreen
import com.laddugopal.gosala.ui.GosalaPalette
import com.laddugopal.gosala.ui.GosalaTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity:ComponentActivity(){
 override fun onCreate(savedInstanceState:Bundle?){
  super.onCreate(savedInstanceState)
  setContent { GosalaTheme { Surface(Modifier.fillMaxSize()) { GosalaAppNav() } } }
 }
}

@Composable
fun GosalaAppNav(vm:GosalaViewModel=hiltViewModel()){
 val nav=rememberNavController()
 val role by vm.role.collectAsState()
 LaunchedEffect(role){
  if(role.isNotEmpty()) nav.navigate(role){popUpTo(0){inclusive=true}}
 }
 NavHost(nav,"welcome"){
  composable("welcome"){ WelcomeScreen(nav) }
  composable("onboarding"){ OnboardingScreen(nav) }
  composable("login"){ LoginScreen(nav,vm) }
  composable("otp"){ OtpScreen(nav,vm) }
  composable("register"){ RegisterScreen(nav,vm) }
  composable("customer"){ RoleGuard(role,"customer"){ CustomerScreen(nav,vm) } }
  composable("admin"){ RoleGuard(role,"admin"){ AdminScreen(vm,nav) } }
  composable("delivery"){ RoleGuard(role,"delivery"){ DeliveryScreen(vm,nav) } }
  composable("subscriptions"){ RoleGuard(role,"customer"){ SubscriptionScreen(nav,vm) } }
  composable("live-gosala"){ RoleGuard(role,"customer"){ LiveGosalaScreen(nav) } }
  composable("cow-discovery"){ RoleGuard(role,"customer"){ CowDiscoveryScreen(nav,vm) } }
  composable("cow/{id}"){ back-> RoleGuard(role,"customer"){
   val id=back.arguments?.getString("id") ?: ""
   CowDetailScreen(id,vm,nav)
  } }
  composable("feature/{name}"){ back-> FeatureScreen(back.arguments?.getString("name") ?: "Feature",vm) }
 }
}

@Composable fun RoleGuard(actual:String,required:String,content:@Composable () -> Unit){
 if(actual==required) content() else Text("Access denied",Modifier.padding(24.dp))
}

@Composable fun WelcomeScreen(nav:NavHostController){
 Box(
  Modifier.fillMaxSize().background(
   Brush.verticalGradient(
    0f to GosalaPalette.Forest,
    0.72f to GosalaPalette.ForestDark,
    1f to GosalaPalette.Ink
   )
  )
 ){
  Column(
   Modifier.fillMaxSize().padding(28.dp),
   horizontalAlignment=Alignment.CenterHorizontally
  ){
   Spacer(Modifier.weight(.55f))
   Surface(
    Modifier.size(136.dp),
    shape=CircleShape,
    color=Color.White.copy(alpha=.12f)
   ){Box(contentAlignment=Alignment.Center){
    Icon(Icons.Rounded.LocalDrink,null,Modifier.size(72.dp),tint=GosalaPalette.Saffron)
   }}
   Spacer(Modifier.height(28.dp))
   Text("श्री लड्डू गोपाल गोशाला",style=MaterialTheme.typography.titleLarge,color=Color.White)
   Spacer(Modifier.height(10.dp))
   Text("FRESH FROM OUR DESI COWS",style=MaterialTheme.typography.labelMedium,color=GosalaPalette.Saffron)
   Spacer(Modifier.weight(.8f))
   Text("Pure milk.\nKnown cow.\nTrusted delivery.",style=MaterialTheme.typography.headlineLarge,color=Color.White)
   Spacer(Modifier.height(12.dp))
   Text("A transparent daily milk subscription from Bilaspur.",style=MaterialTheme.typography.bodyLarge,color=Color.White.copy(alpha=.75f))
   Spacer(Modifier.weight(.35f))
   Button(
    onClick={nav.navigate("onboarding")},
    Modifier.fillMaxWidth().height(58.dp),
    shape=RoundedCornerShape(18.dp),
    colors=ButtonDefaults.buttonColors(containerColor=GosalaPalette.Saffron,contentColor=GosalaPalette.ForestDark)
   ){Text("Begin your subscription",fontWeight=FontWeight.Bold)}
  }
 }
}

@Composable fun OnboardingScreen(nav:NavHostController){
 Column(Modifier.fillMaxSize().background(GosalaPalette.Cream).padding(24.dp)){
  Spacer(Modifier.height(42.dp))
  Text("How it works",style=MaterialTheme.typography.headlineLarge,color=GosalaPalette.Ink)
  Text("Fresh milk, with full visibility.",Modifier.padding(top=8.dp),style=MaterialTheme.typography.bodyLarge,color=GosalaPalette.Muted)
  Spacer(Modifier.height(28.dp))
  listOf(
   Triple("01","Choose your cow","Meet Gir and Sahiwal cows and select your preferred source."),
   Triple("02","Set your routine","Choose litres, morning or evening delivery, and a flexible plan."),
   Triple("03","Watch & track","Follow production, packing, delivery, and your monthly bill.")
  ).forEach{(number,title,description)->
   Card(
    Modifier.fillMaxWidth().padding(bottom=12.dp),
    colors=CardDefaults.cardColors(containerColor=GosalaPalette.WarmWhite),
    shape=RoundedCornerShape(22.dp)
   ){Row(Modifier.padding(18.dp),verticalAlignment=Alignment.Top){
    Surface(Modifier.size(40.dp),shape=CircleShape,color=GosalaPalette.Sage){Box(Modifier.fillMaxSize(),Alignment.Center){Text(number,fontWeight=FontWeight.Bold,color=GosalaPalette.Forest)}}
    Spacer(Modifier.width(14.dp))
    Column{Text(title,style=MaterialTheme.typography.titleMedium);Text(description,Modifier.padding(top=5.dp),style=MaterialTheme.typography.bodyMedium,color=GosalaPalette.Muted)}
   }}
  }
  Spacer(Modifier.weight(1f))
  Button(onClick={nav.navigate("login")},Modifier.fillMaxWidth().height(56.dp),shape=RoundedCornerShape(16.dp)){Text("Continue",fontWeight=FontWeight.Bold)}
 }
}

@Composable fun LoginScreen(nav:NavHostController,vm:GosalaViewModel){
 var phone by remember{mutableStateOf("")}
 Column(Modifier.fillMaxSize().background(GosalaPalette.Cream).padding(24.dp),Arrangement.Center){
  Surface(Modifier.size(78.dp),shape=CircleShape,color=GosalaPalette.Sage){Box(Modifier.fillMaxSize(),Alignment.Center){Icon(Icons.Rounded.Eco,null,Modifier.size(42.dp),tint=GosalaPalette.Forest)}}
  Spacer(Modifier.height(22.dp))
  Text("Welcome back",style=MaterialTheme.typography.headlineLarge)
  Text("Enter your mobile number to continue.",Modifier.padding(top=8.dp,bottom=28.dp),color=GosalaPalette.Muted)
  OutlinedTextField(phone,{phone=it},label={Text("Mobile number")},singleLine=true,modifier=Modifier.fillMaxWidth(),shape=RoundedCornerShape(16.dp),leadingIcon={Text("+91",fontWeight=FontWeight.Bold)})
  Spacer(modifier=Modifier.height(16.dp)); Button(onClick={nav.currentBackStackEntry?.savedStateHandle?.set("phone",phone);nav.navigate("otp")},Modifier.fillMaxWidth().height(56.dp),shape=RoundedCornerShape(16.dp)){Text("Send secure OTP",fontWeight=FontWeight.Bold)}
  TextButton(onClick={nav.navigate("register")},Modifier.align(Alignment.CenterHorizontally)){Text("New customer? Create account")}
 }
}

@Composable fun OtpScreen(nav:NavHostController,vm:GosalaViewModel){
 var otp by remember{mutableStateOf("")}
 val phone=nav.previousBackStackEntry?.savedStateHandle?.get<String>("phone") ?: ""
 var error by remember{mutableStateOf("")}
 Column(Modifier.fillMaxSize().padding(24.dp),Arrangement.Center){
  Text("Enter demo OTP",style=MaterialTheme.typography.headlineSmall)
  Text("Customer 1234 • Admin 54321 • Delivery 67890",Modifier.padding(vertical=8.dp))
  OutlinedTextField(otp,{otp=it},label={Text("OTP")},modifier=Modifier.fillMaxWidth())
  if(error.isNotEmpty()) Text(error, color=MaterialTheme.colorScheme.error)
  Spacer(modifier=Modifier.height(16.dp)); Button(onClick={
   val role=vm.verifyOtp(phone,otp)
   if(role==null) error="Invalid demo OTP"
  },Modifier.fillMaxWidth()){Text("Verify")}
 }
}

@Composable fun RegisterScreen(nav:NavHostController,vm:GosalaViewModel){
 var name by remember{mutableStateOf("")}; var phone by remember{mutableStateOf("")}
 Column(Modifier.fillMaxSize().padding(24.dp),Arrangement.Center){
  Text("Register",style=MaterialTheme.typography.headlineSmall)
  OutlinedTextField(name,{name=it},label={Text("Name")},modifier=Modifier.fillMaxWidth())
  OutlinedTextField(phone,{phone=it},label={Text("Mobile")},modifier=Modifier.fillMaxWidth())
  Spacer(Modifier.height(16.dp)); Button(onClick={nav.navigate("login")},Modifier.fillMaxWidth()){Text("Continue")}
 }
}
