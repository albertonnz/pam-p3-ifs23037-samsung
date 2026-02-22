package org.delcom.pam_p3_ifs23037.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import org.delcom.pam_p3_ifs23037.helper.ConstHelper
import org.delcom.pam_p3_ifs23037.ui.components.BottomNavComponent
import org.delcom.pam_p3_ifs23037.ui.components.TopAppBarComponent

@Composable
fun HomeScreen(
    navController: NavHostController,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {

        // 🔹 Top App Bar
        TopAppBarComponent(
            navController = navController,
            title = "Samsung Catalog",
            showBackButton = false
        )

        // 🔹 Content
        Box(
            modifier = Modifier.weight(1f)
        ) {
            HomeUI(navController)
        }

        // 🔹 Bottom Navigation
        BottomNavComponent(navController = navController)
    }
}

@Composable
fun HomeUI(navController: NavHostController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        // 🔵 Banner
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp),
            elevation = CardDefaults.cardElevation(8.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Column(
                modifier = Modifier.padding(24.dp)
            ) {

                Text(
                    text = "Samsung Official Store",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onPrimary,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Discover the latest Galaxy smartphones with premium performance and design.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f)
                )
            }
        }

        // 🔹 Section Title
        Text(
            text = "Shop by Series",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // 🔹 Categories
        Column {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                CategoryCard("Galaxy S", navController)
                CategoryCard("Galaxy A", navController)
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                CategoryCard("Galaxy Z", navController)
                CategoryCard("All Products", navController)
            }
        }
    }
}

@Composable
fun CategoryCard(
    title: String,
    navController: NavHostController
) {
    Card(
        modifier = Modifier
            .width(150.dp)
            .height(90.dp)
            .clickable {
                navController.navigate(ConstHelper.RouteNames.Products.path)
            },
        elevation = CardDefaults.cardElevation(6.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Medium
            )
        }
    }
}