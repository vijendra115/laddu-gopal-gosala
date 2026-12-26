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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.*
import com.laddugopal.gosala.ui.GosalaViewModel
import com.laddugopal.gosala.ui.AdminScreen
import com.laddugopal.gosala.ui.CowDetailScreen
import com.laddugopal.gosala.ui.CustomerScreen
import com.laddugopal.gosala.ui.DeliveryScreen
import com.laddugopal.gosala.ui.FeatureScreen
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity:ComponentActivity(){
 override fun onCreate(savedInstanceState:Bundle?){
  super.onCreate(savedInstanceState)
  setContent { MaterialTheme { Surface(Modifier.fillMaxSize()) { GosalaAppNav() } } }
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
 Box(Modifier.fillMaxSize(),Alignment.Center){ Column(horizontalAlignment=Alignment.CenterHorizontally){
  Text("श्री लड्डू गोपाल गोशाला",style=MaterialTheme.typography.headlineMedium,fontWeight=FontWeight.Bold)
  Text("Fresh A2 milk • Bilaspur",Modifier.padding(top=8.dp))
  Spacer(Modifier.height(24.dp)); Button(onClick={nav.navigate("onboarding")}){Text("Get Started")}
 }}
}

@Composable fun OnboardingScreen(nav:NavHostController){
 Column(Modifier.fillMaxSize().padding(24.dp).verticalScroll(rememberScrollState()),Arrangement.Center){
  Text("Three simple steps",style=MaterialTheme.typography.headlineSmall)
  Text("1. Choose a cow\n2. Select daily litres\n3. Track local delivery",Modifier.padding(vertical=16.dp))
  Button(onClick={nav.navigate("login")},Modifier.fillMaxWidth()){Text("Continue")}
 }
}

@Composable fun LoginScreen(nav:NavHostController,vm:GosalaViewModel){
 var phone by remember{mutableStateOf("")}
 Column(Modifier.fillMaxSize().padding(24.dp),Arrangement.Center){
  Text("Login",style=MaterialTheme.typography.headlineSmall)
  OutlinedTextField(phone,{phone=it},label={Text("Mobile number")},modifier=Modifier.fillMaxWidth())
  Spacer(modifier=Modifier.height(16.dp)); Button(onClick={nav.currentBackStackEntry?.savedStateHandle?.set("phone",phone);nav.navigate("otp")},Modifier.fillMaxWidth()){Text("Send OTP")}
  TextButton(onClick={nav.navigate("register")}){Text("Create account")}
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
