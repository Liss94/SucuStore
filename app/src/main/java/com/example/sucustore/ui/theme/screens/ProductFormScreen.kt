package com.example.sucustore.ui.theme.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.sucustore.data.db.entity.Product
import com.example.sucustore.ui.components.FormField
import com.example.sucustore.util.Validators

@Composable
fun ProductFormScreen(
    existing: Product? = null,
    onSave: suspend (Product) -> Unit,
    onBack: () -> Unit
) {
    var name by remember { mutableStateOf(existing?.name ?: "") }
    var desc by remember { mutableStateOf(existing?.description ?: "") }
    var price by remember { mutableStateOf(existing?.price?.toString() ?: "") }
    var stock by remember { mutableStateOf(existing?.stock?.toString() ?: "") }
    var imageUri by remember { mutableStateOf(existing?.imageUri?.let(Uri::parse)) }
    var eName by remember { mutableStateOf<String?>(null) }
    var eDesc by remember { mutableStateOf<String?>(null) }
    var ePrice by remember { mutableStateOf<String?>(null) }
    var eStock by remember { mutableStateOf<String?>(null) }
    val scope = rememberCoroutineScope()

    val picker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia(),
        onResult = { uri -> if (uri != null) imageUri = uri }
    )

    Column(Modifier.padding(16.dp)) {
        Text(if (existing == null) "Nuevo producto" else "Editar producto", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(8.dp))
        FormField("Nombre", name, { name = it; eName = Validators.nonEmpty("Nombre", it)?.message })
        Spacer(Modifier.height(8.dp))
        FormField("Descripción", desc, { desc = it; eDesc = Validators.nonEmpty("Descripción", it)?.message })
        Spacer(Modifier.height(8.dp))
        FormField("Precio", price, { price = it; ePrice = Validators.price(it)?.message })
        Spacer(Modifier.height(8.dp))
        FormField("Stock", stock, { stock = it; eStock = Validators.stock(it)?.message })
        Spacer(Modifier.height(8.dp))
        OutlinedButton(onClick = {
            picker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
        }) { Text(if (imageUri == null) "Elegir imagen" else "Cambiar imagen") }

        Spacer(Modifier.height(12.dp))
        Button(onClick = {
            eName = Validators.nonEmpty("Nombre", name)?.message
            eDesc = Validators.nonEmpty("Descripción", desc)?.message
            ePrice = Validators.price(price)?.message
            eStock = Validators.stock(stock)?.message
            if (listOf(eName, eDesc, ePrice, eStock).all { it == null }) {
                scope.launch {
                    val p = Product(
                        id = existing?.id ?: 0,
                        name = name,
                        description = desc,
                        price = price.toDouble(),
                        stock = stock.toInt(),
                        imageUri = imageUri?.toString()
                    )
                    onSave(p)
                    onBack()
                }
            }
        }, modifier = Modifier.fillMaxWidth()) { Text("Guardar") }
    }
}