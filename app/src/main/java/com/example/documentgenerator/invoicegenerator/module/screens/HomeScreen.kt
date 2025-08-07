package com.example.documentgenerator.invoicegenerator.module.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.documentgenerator.invoicegenerator.module.dataclasses.NavItems
import com.example.documentgenerator.invoicegenerator.module.navigation.ContentBottomScreens
import com.example.documentgenerator.invoicegenerator.module.navigation.ContentScreens
import com.example.documentgenerator.invoicegenerator.module.navigation.MainScreensNavigation
import com.example.documentgenerator.invoicegenerator.module.navigation.NavigationRoutes
import com.example.documentgenerator.invoicegenerator.module.viewmodel.CompanyDataViewModel
import com.example.documentgenerator.invoicegenerator.module.viewmodel.CustomerDataViewModel
import com.example.documentgenerator.invoicegenerator.module.viewmodel.OrderDataViewModel
import com.example.documentgenerator.invoicegenerator.module.viewmodel.ProductDataViewModel


@Composable
fun HomeScreen(
    parentNavHostController: NavHostController,
    defaultTabIndex: Int = 0 // <- New
) {
    val navigationList = listOf(
        NavItems(
            "Order",
            Icons.Filled.ShoppingCart,
            Icons.Outlined.ShoppingCart,
            NavigationRoutes.ordersScreen
        ),
        NavItems(
            "Products",
            Icons.Filled.Share,
            Icons.Outlined.Share,
            NavigationRoutes.productsScreen
        ),
        NavItems(
            "Customer",
            Icons.Filled.Person,
            Icons.Outlined.Person,
            NavigationRoutes.customersScreen
        ),
        NavItems(
            "Companies",
            Icons.Filled.Home,
            Icons.Outlined.Home,
            NavigationRoutes.companiesScreen
        ),
    )
    var selectedIndex by remember { mutableStateOf(defaultTabIndex) }
    val context = LocalContext.current
    val navController = rememberNavController()

    Scaffold(

        bottomBar = {
            NavigationBar {
                navigationList.forEachIndexed { index, navItems ->
                    NavigationBarItem(
                        selected = selectedIndex == index,
                        onClick = {
                            selectedIndex = index

                        },
                        icon = {
                            Icon(
                                imageVector = if (index == selectedIndex) {
                                    navItems.selectedIcon
                                } else {
                                    navItems.unSelectedIcon
                                }, contentDescription = "icon"
                            )
                        },

                        label = { Text(navItems.label) },
                    )
                }

            }
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {

                when (selectedIndex) {
                    1 -> parentNavHostController.navigate(NavigationRoutes.AddProductScreen+ "/-1")
                    2 -> parentNavHostController.navigate(NavigationRoutes.AddCustomerScreen + "/-1")
                    3 -> parentNavHostController.navigate(NavigationRoutes.AddCompanyScreen + "/-1")

                }

            }) {

                Icon(
                    Icons.Filled.Add,
                    contentDescription = "floating_action_button",

                )
            }

        },


        ) { innerPadding ->

        ContentBottomScreens(
            navController,
            parentNavHostController = parentNavHostController, // <-- Add this
            modifier = Modifier.padding(paddingValues = innerPadding),
            selectedIndex,
        )
    }
}
