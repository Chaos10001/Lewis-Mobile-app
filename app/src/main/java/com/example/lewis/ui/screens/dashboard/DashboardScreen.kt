package com.example.lewis.ui.screens.dashboard

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import com.example.lewis.R
import com.example.lewis.ui.screens.dashboard.home.HomeScreen
import com.example.lewis.ui.screens.dashboard.product.ProductScreen
import com.example.lewis.ui.screens.dashboard.settings.SettingsScreen

sealed class BottomNavItem(
    val route: String,
    val title: String,
    val iconResId: Int
){
    object Home : BottomNavItem("home", "Home", R.drawable.ic_home)
    object Product : BottomNavItem("product", "Product", R.drawable.ic_profile)
    object Settings : BottomNavItem("settings", "Settings", R.drawable.ic_settings)
}
@Composable
fun DashboardScreen(onLogout: () -> Unit){
    val bottomNavItem =listOf(
        BottomNavItem.Home,
        BottomNavItem.Product,
        BottomNavItem.Settings
    )

//    Remember which tab is selected
    val (selectedTab, setSelectedTab) = rememberSaveable {
        mutableStateOf(BottomNavItem.Home.route)
    }

    Scaffold(
        bottomBar = {
            NavigationBar {
                bottomNavItem.forEach { item ->
                    NavigationBarItem(
                        selected = selectedTab == item.route,
                        onClick = {setSelectedTab(item.route)},
                        icon = {
                            Icon(
                                painter = painterResource(id = item.iconResId),
                                contentDescription = item.title
                            )
                        },
                        label = { Text(text = item.title) }
                    )
                }
            }
        }
    ) { innerPadding ->
        when (selectedTab){
            BottomNavItem.Home.route -> HomeScreen(
                modifier= Modifier.padding(innerPadding),
                onLogout = onLogout
            )
            BottomNavItem.Product.route -> ProductScreen(
                modifier= Modifier.padding(innerPadding),
            )
            BottomNavItem.Settings.route -> SettingsScreen(
                modifier= Modifier.padding(innerPadding),
            )

        }
    }
}