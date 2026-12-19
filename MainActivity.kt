package com.sairam.astrology

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Stars
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF10172B)
private val Gold = Color(0xFFE8BD69)
private val Cream = Color(0xFFFFF8EB)
private val Muted = Color(0xFFB8C0D4)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { SairamApp() }
    }
}

@Composable
fun SairamApp() {
    var tamil by remember { mutableStateOf(false) }
    var name by remember { mutableStateOf("") }
    var dob by remember { mutableStateOf("") }
    var birthTime by remember { mutableStateOf("") }
    var birthPlace by remember { mutableStateOf("") }
    var showReading by remember { mutableStateOf(false) }
    var chatQuestion by remember { mutableStateOf("") }
    var chatReply by remember { mutableStateOf("") }
    var selectedTab by remember { mutableStateOf(0) }

    val title = if (tamil) "சாய்ராம் ஜோதிட சேவைகள்" else "SAIRAM ASTROLOGY SERVICES"
    val subtitle = if (tamil) "உங்கள் வாழ்க்கைப் பயணத்திற்கு ஒரு வழிகாட்டி" else "A thoughtful guide for your life journey"

    MaterialTheme(colorScheme = darkColorScheme(
        primary = Gold, background = Navy, surface = Color(0xFF1B2540),
        onPrimary = Navy, onBackground = Cream, onSurface = Cream
    )) {
        Scaffold(
            containerColor = Navy,
            bottomBar = {
                NavigationBar(containerColor = Color(0xFF151E34), contentColor = Gold) {
                    NavigationBarItem(selected = selectedTab == 0, onClick = { selectedTab = 0 },
                        icon = { Icon(Icons.Default.Stars, null) }, label = { Text(if (tamil) "முகப்பு" else "Home") })
                    NavigationBarItem(selected = selectedTab == 1, onClick = { selectedTab = 1 },
                        icon = { Icon(Icons.Default.CalendarMonth, null) }, label = { Text(if (tamil) "ஜாதகம்" else "Kundli") })
                    NavigationBarItem(selected = selectedTab == 2, onClick = { selectedTab = 2 },
                        icon = { Icon(Icons.Default.Chat, null) }, label = { Text(if (tamil) "AI ஆலோசனை" else "AI Chat") })
                }
            }
        ) { padding ->
            Column(Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState())) {
                Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Column {
                        Text(title, color = Gold, fontSize = 15.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                        Text(subtitle, color = Muted, fontSize = 11.sp)
                    }
                    OutlinedButton(onClick = { tamil = !tamil }, border = ButtonDefaults.outlinedButtonBorder.copy(brush = Brush.linearGradient(listOf(Gold, Gold)))) {
                        Icon(Icons.Default.Language, null, tint = Gold, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(5.dp))
                        Text(if (tamil) "தமிழ்" else "EN", color = Gold)
                    }
                }

                Image(
                    painter = painterResource(id = R.drawable.sairam_brand),
                    contentDescription = "Sairam Astrology Services branding",
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp).height(190.dp)
                        .background(Navy, RoundedCornerShape(20.dp)),
                    contentScale = ContentScale.Crop
                )

                if (selectedTab == 0 || selectedTab == 1) {
                    Text(if (tamil) "உங்கள் பிறப்பு விவரங்கள்" else "Your birth details", color = Cream, fontSize = 19.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(start = 20.dp, top = 22.dp, bottom = 10.dp))
                    Column(Modifier.padding(horizontal = 16.dp).background(Color(0xFF1B2540), RoundedCornerShape(20.dp)).padding(16.dp)) {
                        EntryField(if (tamil) "பெயர்" else "Name", name, { name = it })
                        EntryField(if (tamil) "பிறந்த தேதி (DD/MM/YYYY)" else "Date of birth (DD/MM/YYYY)", dob, { dob = it })
                        EntryField(if (tamil) "பிறந்த நேரம்" else "Time of birth", birthTime, { birthTime = it })
                        EntryField(if (tamil) "பிறந்த இடம்" else "Place of birth", birthPlace, { birthPlace = it })
                        Button(onClick = { showReading = true }, modifier = Modifier.fillMaxWidth().height(50.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Gold), shape = RoundedCornerShape(14.dp)) {
                            Icon(Icons.Default.AutoAwesome, null)
                            Spacer(Modifier.width(8.dp))
                            Text(if (tamil) "எனது ஜோதிட அறிக்கையை உருவாக்கு" else "Generate my astrology reading", fontWeight = FontWeight.Bold)
                        }
                    }
                    if (showReading) {
                        Card(Modifier.fillMaxWidth().padding(16.dp), colors = CardDefaults.cardColors(containerColor = Color(0xFF25314D))) {
                            Column(Modifier.padding(16.dp)) {
                                Text(if (tamil) "உங்கள் அறிக்கை தயாராகிறது" else "Your reading", color = Gold, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                                Text(if (tamil) "வணக்கம் ${name.ifBlank { "நண்பரே" }}! இது மாதிரி முன்னோட்டம். துல்லியமான ஜாதகக் கணக்கீடு மற்றும் AI அறிக்கைக்கு பிறப்பு விவரங்களை சரிபார்த்து சேவையை இணைக்க வேண்டும்." else "Hello ${name.ifBlank { "there" }}! This is a sample preview. Accurate chart calculations and AI-generated readings will be enabled when the astrology and AI services are connected.", color = Cream, modifier = Modifier.padding(top = 8.dp))
                            }
                        }
                    }
                } else if (selectedTab == 2) {
                    Column(Modifier.padding(20.dp)) {
                        Text(if (tamil) "AI ஜோதிடரிடம் கேளுங்கள்" else "Ask your AI astrologer", color = Cream, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        Text(if (tamil) "திருமணம், தொழில், குடும்பம் மற்றும் ராசிபலன் பற்றி கேளுங்கள்." else "Ask about marriage, career, family and your horoscope.", color = Muted, modifier = Modifier.padding(top = 8.dp))
                        Spacer(Modifier.height(12.dp))
                        OutlinedTextField(
                            value = chatQuestion, onValueChange = { chatQuestion = it },
                            modifier = Modifier.fillMaxWidth(), minLines = 3,
                            label = { Text(if (tamil) "உங்கள் கேள்வி" else "Your question") },
                            placeholder = { Text(if (tamil) "எனது தொழில் முன்னேற்றம் எப்படி இருக்கும்?" else "How might my career progress?") },
                            shape = RoundedCornerShape(14.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Gold, unfocusedBorderColor = Color(0xFF53607A),
                                focusedTextColor = Cream, unfocusedTextColor = Cream,
                                focusedLabelColor = Gold, unfocusedLabelColor = Muted
                            )
                        )
                        Button(
                            onClick = { chatReply = if (tamil)
                                "நன்றி! உங்கள் கேள்வி: “${chatQuestion}”. இது மாதிரி முன்னோட்டம் மட்டுமே. உண்மையான AI பதில்களுக்கு பாதுகாப்பான AI சேவையை சர்வரில் இணைக்க வேண்டும்."
                                else "Thank you! Your question: “${chatQuestion}”. This is a demo preview only. Connect a secure AI service on the backend to receive real AI answers." },
                            enabled = chatQuestion.isNotBlank(),
                            modifier = Modifier.fillMaxWidth().padding(top = 10.dp).height(48.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Gold)
                        ) { Text(if (tamil) "கேள்வி அனுப்பு" else "Send question", fontWeight = FontWeight.Bold) }
                        if (chatReply.isNotBlank()) {
                            Card(Modifier.fillMaxWidth().padding(top = 14.dp), colors = CardDefaults.cardColors(containerColor = Color(0xFF25314D))) {
                                Text(chatReply, color = Cream, modifier = Modifier.padding(16.dp))
                            }
                        }
                    }
                } else {
                    Column(Modifier.padding(20.dp)) {
                        Text(if (tamil) "ஜாதக சேவைகள்" else "Kundli services", color = Cream, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        Text(if (tamil) "ராசி, நட்சத்திரம், லக்னம், ஜாதக கட்டம் மற்றும் தசா புத்தி அறிக்கைகள்." else "Rasi, Nakshatra, Lagna, birth chart and Dasa Bhukti reports.", color = Muted, modifier = Modifier.padding(top = 8.dp))
                        Text(if (tamil) "துல்லியமான கணக்கீடுகளுக்கு பிறப்பு நேரம் மற்றும் இடத்துடன் ஜோதிட கணக்கீட்டு சேவையை இணைக்க வேண்டும்." else "A verified astrology calculation service must be connected to calculate charts accurately from birth time and place.", color = Muted, modifier = Modifier.padding(top = 10.dp))
                    }
                }

                Text(if (tamil) "சிறப்பு சேவைகள்" else "Explore services", color = Cream, fontSize = 18.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(start = 20.dp, top = 10.dp, bottom = 10.dp))
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    ServiceCard("♡", if (tamil) "திருமண பொருத்தம்" else "Marriage match", Modifier.weight(1f))
                    ServiceCard("✧", if (tamil) "தினசரி ராசிபலன்" else "Daily horoscope", Modifier.weight(1f))
                    ServiceCard("₹", if (tamil) "பிரீமியம் அறிக்கை" else "Premium report", Modifier.weight(1f))
                }
                Row(Modifier.fillMaxWidth().padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Lock, null, tint = Gold, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(7.dp))
                    Text(if (tamil) "இலவச அடிப்படை அம்சங்கள் • கட்டண பிரீமியம் அறிக்கைகள்" else "Free basic features • Paid premium reports", color = Muted, fontSize = 11.sp)
                }
                Text(if (tamil) "குறிப்பு: ஜோதிடம் பாரம்பரிய நம்பிக்கை சார்ந்தது; முக்கிய முடிவுகளுக்கு இதை மட்டும் சார்ந்து இருக்க வேண்டாம்." else "Note: Astrology is belief-based guidance, not a scientifically validated prediction. Do not rely on it alone for important decisions.", color = Muted, fontSize = 10.sp, modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp))
                Spacer(Modifier.height(18.dp))
            }
        }
    }
}

@Composable
private fun EntryField(label: String, value: String, onValue: (String) -> Unit) {
    Column(Modifier.fillMaxWidth().padding(bottom = 10.dp)) {
        Text(label, color = Muted, fontSize = 12.sp, modifier = Modifier.padding(bottom = 5.dp))
        OutlinedTextField(value = value, onValueChange = onValue, modifier = Modifier.fillMaxWidth(),
            singleLine = true, shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Gold, unfocusedBorderColor = Color(0xFF53607A),
                focusedTextColor = Cream, unfocusedTextColor = Cream, cursorColor = Gold))
    }
}

@Composable
private fun ServiceCard(symbol: String, label: String, modifier: Modifier = Modifier) {
    Column(modifier.background(Color(0xFF1B2540), RoundedCornerShape(16.dp)).padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Box(Modifier.size(38.dp).background(Color(0xFF34405D), CircleShape), contentAlignment = Alignment.Center) {
            Text(symbol, color = Gold, fontSize = 20.sp)
        }
        Spacer(Modifier.height(8.dp))
        Text(label, color = Cream, fontSize = 11.sp, fontWeight = FontWeight.Medium)
    }
}
