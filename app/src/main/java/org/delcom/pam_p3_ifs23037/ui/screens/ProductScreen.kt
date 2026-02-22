package org.delcom.pam_p3_ifs23037.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import org.delcom.pam_p3_ifs23037.data.DummyData
import org.delcom.pam_p3_ifs23037.data.PhoneData
import org.delcom.pam_p3_ifs23037.helper.ConstHelper
import org.delcom.pam_p3_ifs23037.helper.RouteHelper
import org.delcom.pam_p3_ifs23037.ui.components.BottomNavComponent
import org.delcom.pam_p3_ifs23037.ui.components.TopAppBarComponent

@Composable
fun ProductsScreen(
    navController: NavHostController,
) {

    var products by remember { mutableStateOf(DummyData.getPhonesData()) }
    var searchQuery by remember { mutableStateOf("") }

    fun onOpen(productName: String) {
        RouteHelper.to(
            navController = navController,
            destination = ConstHelper.RouteNames.ProductDetail.createRoute(productName)
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {

        // 🔹 Top Bar
        TopAppBarComponent(
            navController = navController,
            title = "All Products",
            showBackButton = false,
            withSearch = true,
            searchQuery = searchQuery,
            onSearchQueryChange = { query ->
                searchQuery = query
                products = DummyData.getPhonesData().filter {
                    it.nama.lowercase().contains(query.lowercase())
                }
            }
        )

        // 🔹 Product List
        Box(
            modifier = Modifier.weight(1f)
        ) {
            ProductListUI(
                products = products,
                onOpen = ::onOpen
            )
        }

        // 🔹 Bottom Nav
        BottomNavComponent(navController = navController)
    }
}

@Composable
fun ProductListUI(
    products: List<PhoneData>,
    onOpen: (String) -> Unit
) {
    if (products.isEmpty()) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "No products found",
                style = MaterialTheme.typography.bodyLarge
            )
        }
    } else {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            items(products) { product ->
                ProductItemUI(product, onOpen)
            }
        }
    }
}

@Composable
fun ProductItemUI(
    product: PhoneData,
    onOpen: (String) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp)
            .clickable { onOpen(product.nama) },
        elevation = CardDefaults.cardElevation(6.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {

            Image(
                painter = painterResource(id = product.gambar),
                contentDescription = product.nama,
                modifier = Modifier
                    .size(90.dp)
                    .clip(MaterialTheme.shapes.medium),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = product.nama,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = product.deskripsi,
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = product.harga,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}