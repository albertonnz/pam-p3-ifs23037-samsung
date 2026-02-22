package org.delcom.pam_p3_ifs23037.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import org.delcom.pam_p3_ifs23037.data.DummyData
import org.delcom.pam_p3_ifs23037.data.PhoneData
import org.delcom.pam_p3_ifs23037.helper.RouteHelper
import org.delcom.pam_p3_ifs23037.ui.components.BottomNavComponent
import org.delcom.pam_p3_ifs23037.ui.components.LoadingUI
import org.delcom.pam_p3_ifs23037.ui.components.TopAppBarComponent

@Composable
fun ProductDetailScreen(
    navController: NavHostController,
    productName: String
) {

    var product by remember { mutableStateOf<PhoneData?>(null) }

    LaunchedEffect(Unit) {
        product = DummyData.getPhonesData().find { it.nama == productName }
        if (product == null) {
            RouteHelper.back(navController)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {

        if (product != null) {

            TopAppBarComponent(
                navController = navController,
                title = productName,
                showBackButton = true
            )

            Box(
                modifier = Modifier.weight(1f)
            ) {
                ProductDetailUI(product!!)
            }

            BottomNavComponent(navController = navController)

        } else {
            LoadingUI()
        }
    }
}

@Composable
fun ProductDetailUI(product: PhoneData) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {

        // 🔹 Product Image
        Image(
            painter = painterResource(id = product.gambar),
            contentDescription = product.nama,
            modifier = Modifier
                .fillMaxWidth()
                .height(260.dp),
            contentScale = ContentScale.Fit
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = product.nama,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        // 🔹 Description Card
        DetailCard(
            title = "Description",
            content = product.deskripsi
        )

        // 🔹 Specification Card
        DetailCard(
            title = "Specifications",
            content = product.spesifikasi
        )

        // 🔹 Price Card
        DetailCard(
            title = "Price",
            content = product.harga,
            highlight = true
        )
    }
}

@Composable
fun DetailCard(
    title: String,
    content: String,
    highlight: Boolean = false
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 20.dp),
        elevation = CardDefaults.cardElevation(6.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold
            )

            HorizontalDivider(
                modifier = Modifier.padding(vertical = 8.dp)
            )

            Text(
                text = content,
                style = if (highlight)
                    MaterialTheme.typography.titleMedium.copy(
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold
                    )
                else
                    MaterialTheme.typography.bodyMedium
            )
        }
    }
}