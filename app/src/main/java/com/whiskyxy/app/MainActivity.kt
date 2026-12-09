package com.whiskyxy.app
import android.content.Intent
import android.content.pm.ResolveInfo
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
private val purple=Color(0xFFD500FF)
private val lime=Color(0xFFB6FF35)
private val panel=Color(0xFF180D25)
class MainActivity:ComponentActivity(){override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState);setContent{WhiskyApp()}}}
@Composable fun WhiskyApp(){
 val ctx=LocalContext.current
 val prefs=remember{ctx.getSharedPreferences("whisky_xy",0)}
 var page by remember{mutableStateOf("INICIO")}
 var x by remember{mutableFloatStateOf(2.6f)}
 var y by remember{mutableFloatStateOf(2.7f)}
 var apps by remember{mutableStateOf(emptyList<ResolveInfo>())}
 var chosen by remember{mutableStateOf(prefs.getStringSet("games",emptySet())?.toSet()?:emptySet())}
 fun scan(){val i=Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER);@Suppress("DEPRECATION") val a=ctx.packageManager.queryIntentActivities(i,0);apps=a.filter{it.activityInfo.packageName!=ctx.packageName}.distinctBy{it.activityInfo.packageName}.sortedBy{it.loadLabel(ctx.packageManager).toString()}}
 fun toggle(p:String){val n=chosen.toMutableSet();if(!n.add(p))n.remove(p);chosen=n;prefs.edit().putStringSet("games",n).apply()}
 MaterialTheme(colorScheme=darkColorScheme(primary=purple,secondary=lime,background=Color(0xFF080410),surface=panel)){
  Box(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0xFF29103D),Color(0xFF080410),Color(0xFF050B18))))){
   Column(Modifier.fillMaxSize().padding(16.dp)){
    Text("WHISKY XY",fontSize=27.sp,fontWeight=FontWeight.Black,color=Color.White)
    Text("CYBER EDITION • POTENCIA • CONTROL",fontSize=10.sp,color=purple)
    Spacer(Modifier.height(18.dp))
    Row(horizontalArrangement=Arrangement.spacedBy(5.dp)){listOf("INICIO","JUEGOS","SENSIBILIDAD","SISTEMA").forEach{p->Button(onClick={page=p},colors=ButtonDefaults.buttonColors(containerColor=if(page==p)purple else panel),contentPadding=PaddingValues(horizontal=9.dp,vertical=8.dp)){Text(p,fontSize=9.sp)}}}
    Spacer(Modifier.height(18.dp))
    when(page){
     "INICIO"->{Text("BIENVENIDO A WHISKY XY",color=lime,fontSize=20.sp,fontWeight=FontWeight.Bold);Text("Tu centro gamer multidispositivo",color=Color.White);Spacer(Modifier.height(18.dp));Card(colors=CardDefaults.cardColors(containerColor=panel)){Column(Modifier.padding(18.dp)){Text("PANEL CYBER",color=purple,fontSize=18.sp,fontWeight=FontWeight.Black);Text("Biblioteca de juegos • Ajustes XY • Información del dispositivo",color=Color.White);Button(onClick={page="JUEGOS";scan()}){Text("ABRIR BIBLIOTECA")}}}}
     "JUEGOS"->{Text("BIBLIOTECA DE JUEGOS",color=lime,fontSize=19.sp,fontWeight=FontWeight.Bold);Button(onClick={scan()}){Text("BUSCAR APLICACIONES")};LazyColumn{items(apps){app->val pkg=app.activityInfo.packageName;Row(Modifier.fillMaxWidth().padding(vertical=4.dp).background(panel,RoundedCornerShape(12.dp)).clickable{toggle(pkg)}.padding(12.dp),verticalAlignment=Alignment.CenterVertically){Column(Modifier.weight(1f)){Text(app.loadLabel(ctx.packageManager).toString(),color=Color.White,fontWeight=FontWeight.Bold);Text(pkg,color=Color.LightGray,fontSize=9.sp)};Text(if(pkg in chosen)"AÑADIDO" else "AÑADIR",color=lime)}}}}
     "SENSIBILIDAD"->{Text("SENSIBILIDAD X / Y",color=lime,fontSize=20.sp,fontWeight=FontWeight.Bold);Text("Valores de referencia internos; no cambian la configuración de otros juegos.",color=Color.LightGray,fontSize=12.sp);Text("EJE X: %.2f".format(x),color=Color.White);Slider(value=x,onValueChange={x=it},valueRange=0.5f..10f);Text("EJE Y: %.2f".format(y),color=Color.White);Slider(value=y,onValueChange={y=it},valueRange=0.5f..10f)}
     else->{Text("INFORMACIÓN DEL SISTEMA",color=lime,fontSize=20.sp,fontWeight=FontWeight.Bold);Text("Modelo: ${android.os.Build.MODEL}",color=Color.White);Text("Fabricante: ${android.os.Build.MANUFACTURER}",color=Color.White);Text("Android: ${android.os.Build.VERSION.RELEASE}",color=Color.White);Text("WHISKY XY 2.0",color=Color.White)}
    }
    Spacer(Modifier.weight(1f));Text("WHISKY XY • CYBER EDITION 2.0",color=Color.Gray,fontSize=10.sp,modifier=Modifier.align(Alignment.CenterHorizontally))
   }
  }
 }
}