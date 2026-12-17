package com.example.radioeducation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { RadioEducationApp() }
    }
}

@Composable
fun RadioEducationApp() {
    var language by remember { mutableStateOf("አማርኛ") }
    var fullName by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var school by remember { mutableStateOf("") }
    var grade by remember { mutableStateOf("") }
    var subject by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var notice by remember { mutableStateOf("") }

    MaterialTheme {
        Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp)) {
            Text("Addis Ababa Radio Education", style = MaterialTheme.typography.headlineSmall)
            Text("የሬዲዮ ትምህርት መተግበሪያ", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(16.dp))
            Text("ቋንቋ / Language")
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("አማርኛ", "English", "Afaan Oromo").forEach {
                    FilterChip(selected = language == it, onClick = { language = it }, label = { Text(it) })
                }
            }
            Spacer(Modifier.height(16.dp))
            Text("የመምህር ምዝገባ", style = MaterialTheme.typography.titleLarge)
            OutlinedTextField(fullName, { fullName = it }, label = { Text("ሙሉ ስም") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(phone, { phone = it }, label = { Text("ስልክ ቁጥር") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(school, { school = it }, label = { Text("የት/ቤት ስም") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(grade, { grade = it }, label = { Text("ክፍል") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(subject, { subject = it }, label = { Text("የትምህርት ዓይነት") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(password, { password = it }, label = { Text("Password") }, modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(12.dp))
            Button(onClick = { notice = "ምዝገባው ለከተማ Admin ማጽደቅ ይጠብቃል። (ይህ ሙከራ ብቻ ነው፤ backend አልተገናኘም)" }, modifier = Modifier.fillMaxWidth()) {
                Text("ምዝገባ ላክ")
            }
            Spacer(Modifier.height(20.dp))
            Text("የከተማ Admin", style = MaterialTheme.typography.titleLarge)
            Text("Admin: ነብያት ፈለቀ")
            Text("Admin login እና የመምህራን ማጽደቅ ከbackend ጋር ከተገናኘ በኋላ ይሰራሉ።")
            if (notice.isNotBlank()) Text(notice, color = MaterialTheme.colorScheme.primary)
            Spacer(Modifier.height(12.dp))
            Text("ማስታወሻ፦ ይህ የመጀመሪያ UI prototype ነው። የቀጥታ ምዝገባ፣ የAdmin ደህንነት፣ የሬዲዮ ሰሌዳ እና notifications ገና አልተገናኙም።")
        }
    }
}
