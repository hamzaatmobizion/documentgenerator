package com.example.documentgenerator.invoicegenerator.module.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.Inventory
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.outlined.Business
import androidx.compose.material.icons.outlined.Inventory2
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.documentgenerator.R
import com.example.documentgenerator.invoicegenerator.module.dataclasses.NavItems
import com.example.documentgenerator.invoicegenerator.module.navigation.ContentBottomScreens
import com.example.documentgenerator.invoicegenerator.module.navigation.NavigationRoutes


@Composable
fun HomeScreen(
    parentNavHostController: NavHostController,
    defaultTabIndex: Int = 0 // <- New
) {
    val navigationList = listOf(
        NavItems(
            stringResource(R.string.orders),
            Icons.Filled.ShoppingCart,
            Icons.Outlined.ShoppingCart,
            NavigationRoutes.ordersScreen
        ),
        NavItems(
            stringResource(R.string.products),
            Icons.Filled.Inventory,
            Icons.Outlined.Inventory2,
            NavigationRoutes.productsScreen
        ),
        NavItems(
            stringResource(R.string.customers),
            Icons.Filled.Person,
            Icons.Outlined.Person,
            NavigationRoutes.customersScreen
        ),
        NavItems(
            stringResource(R.string.companies),
            Icons.Filled.Business,
            Icons.Outlined.Business,
            NavigationRoutes.companiesScreen
        ),
    )
    var selectedIndex by remember { mutableStateOf(defaultTabIndex) }
    val context = LocalContext.current
    val navController = rememberNavController()

    Scaffold(

        bottomBar = {
            NavigationBar (
//                containerColor = colorResource(R.color.main_color)
            ){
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
//                        colors = NavigationBarItemDefaults.colors(
//                            selectedIconColor = colorResource(R.color.text_color),
//                            unselectedIconColor = colorResource(R.color.background_color),
//                            selectedTextColor = colorResource(R.color.text_color),
//                            unselectedTextColor = colorResource(R.color.background_color),
//                            indicatorColor = colorResource(R.color.background_color)
//                        )
                    )
                }

            }
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {

                when (selectedIndex) {
                    0-> parentNavHostController.navigate(NavigationRoutes.AddOrderScreen+ "/-1")
                    1 -> parentNavHostController.navigate(NavigationRoutes.AddProductScreen+ "/-1")
                    2 -> parentNavHostController.navigate(NavigationRoutes.AddCustomerScreen + "/-1")
                    3 -> parentNavHostController.navigate(NavigationRoutes.AddCompanyScreen + "/-1")

                }

            },
//                containerColor = colorResource(R.color.background_color),
//                contentColor = colorResource(R.color.main_color),
                elevation = FloatingActionButtonDefaults.elevation(10.dp)
            ) {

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
