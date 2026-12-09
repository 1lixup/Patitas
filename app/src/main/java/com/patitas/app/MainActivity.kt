package com.patitas.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Cream = Color(0xFFFFF8F0)
private val Peach = Color(0xFFFFDCCB)
private val Coral = Color(0xFFE98770)
private val Ink = Color(0xFF493B36)
private val Muted = Color(0xFF8C7C74)
private val Mint = Color(0xFFDDEFE4)

data class Pet(
    val name: String,
    val kind: String,
    val age: String,
    val location: String,
    val emoji: String,
    val color: Color,
    val description: String
)

private val pets = listOf(
    Pet("Luna", "Perra", "2 años", "San Juan", "🐶", Peach, "Cariñosa, juguetona y lista para encontrar una familia."),
    Pet("Michi", "Gato", "8 meses", "Capital", "🐱", Mint, "Un gatito curioso que ama las siestas y los mimos."),
    Pet("Toby", "Perro", "1 año", "Rivadavia", "🐕", Color(0xFFFFE9A8), "Muy compañero. Se lleva bien con otros animales."),
    Pet("Nube", "Gata", "3 años", "Rawson", "🐈", Color(0xFFE8E0F5), "Tranquila y dulce, busca un hogar lleno de amor.")
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { PatitasApp() }
    }
}

@Composable
fun PatitasApp() {
    var search by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("Todos") }
    var selectedPet by remember { mutableStateOf<Pet?>(null) }
    var tab by remember { mutableStateOf("Inicio") }
    var favorites by remember { mutableStateOf(setOf<String>()) }
    var showPublish by remember { mutableStateOf(false) }
    var publicationNotice by remember { mutableStateOf("") }
    var showReview by remember { mutableStateOf(false) }
    var reviewQueue by remember { mutableStateOf(listOf("Rocky · Perro · Capital", "Mora · Gata · Rawson")) }
    var reviewMessage by remember { mutableStateOf("") }

    val filteredPets = pets.filter { pet ->
        (category == "Todos" || pet.kind.contains(category, ignoreCase = true)) &&
            (pet.name.contains(search, ignoreCase = true) ||
                pet.location.contains(search, ignoreCase = true) ||
                pet.kind.contains(search, ignoreCase = true))
    }

    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Coral,
            secondary = Color(0xFF86B99A),
            background = Cream,
            surface = Color.White,
            onBackground = Ink,
            onSurface = Ink
        )
    ) {
        Surface(modifier = Modifier.fillMaxSize(), color = Cream) {
            if (selectedPet != null) {
                PetDetail(pet = selectedPet!!, isFavorite = favorites.contains(selectedPet!!.name),
                    onFavorite = {
                        val name = selectedPet!!.name
                        favorites = if (favorites.contains(name)) favorites - name else favorites + name
                    },
                    onBack = { selectedPet = null })
            } else {
                Column(modifier = Modifier.fillMaxSize()) {
                    LazyColumn(
                        modifier = Modifier.weight(1f),
                        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 22.dp, bottom = 18.dp),
                        verticalArrangement = Arrangement.spacedBy(18.dp)
                    ) {
                        if (publicationNotice.isNotBlank()) {
                            item {
                                Text(
                                    publicationNotice,
                                    modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(Mint).padding(13.dp),
                                    color = Ink,
                                    fontSize = 13.sp
                                )
                            }
                        }
                        item {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text("¡Hola! 🐾", color = Coral, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                                    Text("Un hogar, una nueva\nhistoria de amor", color = Ink, fontSize = 27.sp, fontWeight = FontWeight.ExtraBold, lineHeight = 32.sp)
                                }
                                Box(
                                    modifier = Modifier.size(64.dp).clip(CircleShape).background(Peach),
                                    contentAlignment = Alignment.Center
                                ) { Text("🐾", fontSize = 32.sp) }
                            }
                        }
                        item {
                            Row(
                                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(22.dp)).background(Color(0xFFFFE9DE)).padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text("Adoptá, no compres", fontWeight = FontWeight.ExtraBold, fontSize = 18.sp, color = Ink)
                                    Spacer(Modifier.height(5.dp))
                                    Text("Tu mejor amigo puede estar esperándote.", color = Muted, fontSize = 13.sp)
                                }
                                Text("💗", fontSize = 38.sp)
                            }
                        }
                        item {
                            OutlinedTextField(
                                value = search,
                                onValueChange = { search = it },
                                modifier = Modifier.fillMaxWidth(),
                                placeholder = { Text("Buscar por nombre o localidad...") },
                                leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Buscar") },
                                shape = RoundedCornerShape(18.dp),
                                singleLine = true,
                                colors = OutlinedTextFieldDefaults.colors(
                                    unfocusedContainerColor = Color.White,
                                    focusedContainerColor = Color.White,
                                    unfocusedBorderColor = Color(0xFFF0E2D9),
                                    focusedBorderColor = Coral
                                )
                            )
                        }
                        item {
                            Text("¿A quién querés conocer?", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                            Spacer(Modifier.height(10.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                listOf("Todos", "Perro", "Gato").forEach { option ->
                                    FilterChip(
                                        selected = category == option,
                                        onClick = { category = option },
                                        label = { Text(if (option == "Perro") "🐶 Perros" else if (option == "Gato") "🐱 Gatos" else "🐾 Todos") },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = Peach,
                                            selectedLabelColor = Ink
                                        )
                                    )
                                }
                            }
                        }
                        item {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(if (tab == "Favoritos") "Tus favoritos" else "Esperan una familia", fontWeight = FontWeight.ExtraBold, fontSize = 20.sp, modifier = Modifier.weight(1f))
                                Text("Ver todos", color = Coral, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                        val shownPets = if (tab == "Favoritos") filteredPets.filter { favorites.contains(it.name) } else filteredPets
                        if (shownPets.isEmpty()) {
                            item { Text("Todavía no hay animalitos en esta lista. 💕", color = Muted, modifier = Modifier.padding(vertical = 20.dp)) }
                        } else {
                            items(shownPets) { pet ->
                                PetCard(pet, favorites.contains(pet.name), onFavorite = {
                                    favorites = if (favorites.contains(pet.name)) favorites - pet.name else favorites + pet.name
                                }, onClick = { selectedPet = pet })
                            }
                        }
                    }
                    NavigationBar(containerColor = Color.White) {
                        listOf("Inicio", "Favoritos", "Publicar", "Revisión", "Perfil").forEach { destination ->
                            NavigationBarItem(
                                selected = tab == destination,
                                onClick = { when (destination) { "Publicar" -> showPublish = true; "Revisión" -> showReview = true; else -> tab = destination } },
                                icon = {
                                    Icon(
                                        when (destination) {
                                            "Favoritos" -> Icons.Default.Favorite
                                            "Publicar" -> Icons.Default.Pets
                                            "Revisión" -> Icons.Default.Search
                                            "Perfil" -> Icons.Default.Person
                                            else -> Icons.Default.Home
                                        },
                                        contentDescription = destination
                                    )
                                },
                                label = { Text(destination) },
                                colors = NavigationBarItemDefaults.colors(selectedIconColor = Coral, selectedTextColor = Coral, indicatorColor = Peach)
                            )
                        }
                    }
                }
                if (showPublish) {
                    PublishDialog(
                        onDismiss = { showPublish = false },
                        onSubmit = { publicationNotice = "¡Listo! Tu publicación quedó pendiente de revisión. Todavía no será visible para otros usuarios."; showPublish = false }
                    )
                }
                if (showReview) {
                    ReviewDialog(
                        pendingItems = reviewQueue,
                        message = reviewMessage,
                        onDismiss = { showReview = false },
                        onDecision = { item, approved, reviewer ->
                            reviewQueue = reviewQueue - item
                            reviewMessage = if (approved) "$item fue aprobada por $reviewer (demostración)." else "$item fue rechazada por $reviewer (demostración)."
                        }
                    )
                }
            }
        }
    }
}


@Composable
fun ReviewDialog(
    pendingItems: List<String>,
    message: String,
    onDismiss: () -> Unit,
    onDecision: (String, Boolean, String) -> Unit
) {
    var reviewerType by remember { mutableStateOf("Administrador") }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Panel de revisión 🛡️", fontWeight = FontWeight.ExtraBold) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("Acceso de demostración: elegí el tipo de revisor para probar el flujo.", color = Muted, fontSize = 13.sp)
                Text("Tipo de revisor", fontWeight = FontWeight.Bold)
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf("Administrador", "Protectora verificada").forEach { role ->
                        FilterChip(
                            selected = reviewerType == role,
                            onClick = { reviewerType = role },
                            label = { Text(if (role == "Protectora verificada") "Protectora" else "Admin") }
                        )
                    }
                }
                Text("Pendientes: ${pendingItems.size}", fontWeight = FontWeight.Bold)
                if (pendingItems.isEmpty()) {
                    Text("¡No hay publicaciones pendientes! 💗", color = Muted)
                } else {
                    pendingItems.forEach { item ->
                        Column(
                            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp))
                                .background(Color.White).padding(10.dp),
                            verticalArrangement = Arrangement.spacedBy(7.dp)
                        ) {
                            Text(item, fontWeight = FontWeight.Bold)
                            Text("Estado: pendiente de verificación", color = Coral, fontSize = 12.sp)
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Button(
                                    onClick = { onDecision(item, true, reviewerType) },
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6EAA82)),
                                    modifier = Modifier.weight(1f)
                                ) { Text("Aprobar") }
                                OutlinedButton(
                                    onClick = { onDecision(item, false, reviewerType) },
                                    modifier = Modifier.weight(1f)
                                ) { Text("Rechazar") }
                            }
                        }
                    }
                }
                if (message.isNotBlank()) {
                    Text(message, color = Ink, fontSize = 12.sp)
                }
                Text(
                    "Importante: este panel es una maqueta local. En producción, el servidor deberá validar la identidad, el rol y la verificación de cada protectora; no alcanza con elegir un rol en pantalla.",
                    color = Muted,
                    fontSize = 11.sp,
                    lineHeight = 15.sp
                )
            }
        },
        confirmButton = { TextButton(onClick = onDismiss) { Text("Cerrar") } },
        containerColor = Cream
    )
}

@Composable
fun PublishDialog(onDismiss: () -> Unit, onSubmit: () -> Unit) {
    var name by remember { mutableStateOf("") }
    var kind by remember { mutableStateOf("Perro") }
    var age by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Publicar un animalito 🐾", fontWeight = FontWeight.ExtraBold) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(9.dp)) {
                Text("Completá los datos. Tu publicación será revisada antes de aparecer en adopciones.", color = Muted, fontSize = 13.sp)
                OutlinedTextField(name, { name = it }, label = { Text("Nombre") }, singleLine = true)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("Perro", "Gato").forEach { option ->
                        FilterChip(selected = kind == option, onClick = { kind = option }, label = { Text(option) })
                    }
                }
                OutlinedTextField(age, { age = it }, label = { Text("Edad aproximada") }, singleLine = true)
                OutlinedTextField(location, { location = it }, label = { Text("Localidad") }, singleLine = true)
                OutlinedTextField(description, { description = it }, label = { Text("Descripción") }, minLines = 2)
                Text("🔎 Estado: pendiente de verificación", color = Coral, fontWeight = FontWeight.Bold, fontSize = 12.sp)
            }
        },
        confirmButton = {
            Button(
                onClick = onSubmit,
                enabled = name.isNotBlank() && age.isNotBlank() && location.isNotBlank() && description.isNotBlank(),
                colors = ButtonDefaults.buttonColors(containerColor = Coral)
            ) { Text("Enviar a revisión") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancelar") } },
        containerColor = Cream
    )
}

@Composable
fun PetCard(pet: Pet, isFavorite: Boolean, onFavorite: () -> Unit, onClick: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(22.dp)).background(Color.White)
            .clickable { onClick() }.padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(modifier = Modifier.size(104.dp).clip(RoundedCornerShape(18.dp)).background(pet.color), contentAlignment = Alignment.Center) {
            Text(pet.emoji, fontSize = 54.sp)
        }
        Spacer(Modifier.width(13.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(pet.name, fontSize = 19.sp, fontWeight = FontWeight.ExtraBold)
            Text("${pet.kind} • ${pet.age}", color = Muted, fontSize = 13.sp)
            Spacer(Modifier.height(5.dp))
            Text("📍 ${pet.location}", color = Muted, fontSize = 12.sp)
            Spacer(Modifier.height(7.dp))
            Text("Conocer ♥", color = Coral, fontWeight = FontWeight.Bold, fontSize = 13.sp)
        }
        IconButton(onClick = onFavorite) {
            Icon(Icons.Default.Favorite, contentDescription = "Favorito", tint = if (isFavorite) Coral else Color(0xFFD9CFC9))
        }
    }
}

@Composable
fun PetDetail(pet: Pet, isFavorite: Boolean, onFavorite: () -> Unit, onBack: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize().padding(22.dp)) {
        Text("← Volver", color = Coral, fontWeight = FontWeight.Bold, modifier = Modifier.clickable { onBack() }.padding(vertical = 10.dp))
        Spacer(Modifier.height(20.dp))
        Box(modifier = Modifier.fillMaxWidth().height(250.dp).clip(RoundedCornerShape(28.dp)).background(pet.color), contentAlignment = Alignment.Center) {
            Text(pet.emoji, fontSize = 112.sp)
        }
        Spacer(Modifier.height(22.dp))
        Text(pet.name, fontSize = 30.sp, fontWeight = FontWeight.ExtraBold)
        Text("${pet.kind} • ${pet.age} • 📍 ${pet.location}", color = Muted)
        Spacer(Modifier.height(18.dp))
        Text("¡Hola! Soy ${pet.name} 💕", fontSize = 19.sp, fontWeight = FontWeight.Bold)
        Text(pet.description, color = Muted, fontSize = 15.sp, lineHeight = 23.sp)
        Spacer(Modifier.weight(1f))
        OutlinedButton(onClick = onFavorite, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp)) {
            Icon(Icons.Default.Favorite, contentDescription = null, tint = Coral)
            Spacer(Modifier.width(8.dp))
            Text(if (isFavorite) "Quitar de favoritos" else "Guardar en favoritos")
        }
        Spacer(Modifier.height(10.dp))
        Button(onClick = { }, modifier = Modifier.fillMaxWidth().height(54.dp), shape = RoundedCornerShape(16.dp), colors = ButtonDefaults.buttonColors(containerColor = Coral)) {
            Text("Quiero conocer a ${pet.name} 💗", fontWeight = FontWeight.Bold)
        }
    }
}
