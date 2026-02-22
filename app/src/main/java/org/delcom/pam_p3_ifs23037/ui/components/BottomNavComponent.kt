package org.delcom.pam_p3_ifs23037.ui.components

import android.content.res.Configuration
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Smartphone
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Smartphone
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import org.delcom.pam_p3_ifs23037.helper.ConstHelper
import org.delcom.pam_p3_ifs23037.helper.RouteHelper
import org.delcom.pam_p3_ifs23037.ui.theme.SamsungTheme

sealed class MenuBottomNav(
    val route: String,
    val title: String,
    val icon: ImageVector,
    val iconActive: ImageVector,
) {
    object Home : MenuBottomNav(
        ConstHelper.RouteNames.Home.path,
        "Home",
        Icons.Outlined.Home,
        Icons.Filled.Home
    )

    object Products : MenuBottomNav(
        ConstHelper.RouteNames.Products.path,
        "Products",
        Icons.Outlined.Smartphone,
        Icons.Filled.Smartphone
    )

    object Profile : MenuBottomNav(
        ConstHelper.RouteNames.Profile.path,
        "Profile",
        Icons.Outlined.Person,
        Icons.Filled.Person
    )
}

@Composable
fun BottomNavComponent(navController: NavHostController) {

    val items = listOf(
        MenuBottomNav.Home,
        MenuBottomNav.Products,
        MenuBottomNav.Profile
    )

    val currentRoute = navController.currentBackStackEntry?.destination?.route

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(
                elevation = 8.dp,
                shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp)
            ),
        shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp),
        tonalElevation = 2.dp,
        color = MaterialTheme.colorScheme.surface
    ) {

        NavigationBar(
            containerColor = MaterialTheme.colorScheme.surface,
            tonalElevation = 0.dp
        ) {

            items.forEach { screen ->

                val selected = currentRoute?.startsWith(screen.route) == true

                val animatedHeight by animateDpAsState(
                    targetValue = if (selected) 56.dp else 48.dp,
                    label = "NavHeight"
                )

                NavigationBarItem(
                    selected = selected,
                    onClick = {
                        RouteHelper.to(navController, screen.route, true)
                    },
                    icon = {
                        NavigationIcon(
                            selected = selected,
                            screen = screen
                        )
                    },
                    modifier = Modifier.height(animatedHeight),
                    alwaysShowLabel = true,
                    label = {
                        Text(text = screen.title)
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MaterialTheme.colorScheme.primary,
                        selectedTextColor = MaterialTheme.colorScheme.primary,
                        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        indicatorColor = Color.Transparent
                    )
                )
            }
        }
    }
}

@Composable
fun NavigationIcon(
    selected: Boolean,
    screen: MenuBottomNav
) {
    Box(
        modifier = Modifier.size(48.dp),
        contentAlignment = Alignment.Center
    ) {

        if (selected) {
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .clip(CircleShape)
                    .background(
                        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f)
                    )
                    .border(
                        1.dp,
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.4f),
                        CircleShape
                    )
            )
        }

        Icon(
            imageVector = if (selected) screen.iconActive else screen.icon,
            contentDescription = screen.title,
            modifier = Modifier.size(24.dp),
            tint = if (selected)
                MaterialTheme.colorScheme.primary
            else
                MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewBottomNav() {
    SamsungTheme {
        BottomNavComponent(
            navController = NavHostController(LocalContext.current)
        )
    }
}

@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
fun PreviewBottomNavDark() {
    SamsungTheme(darkTheme = true) {
        BottomNavComponent(
            navController = NavHostController(LocalContext.current)
        )
    }
}