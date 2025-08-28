package com.example.documentgenerator.invoicegenerator.module.bottombar

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.material3.FabPosition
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
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.documentgenerator.invoicegenerator.module.dataclasses.NavItems
import com.example.documentgenerator.invoicegenerator.module.navigation.ContentScreens
import com.example.documentgenerator.invoicegenerator.module.navigation.MainScreensNavigation
import com.example.documentgenerator.invoicegenerator.module.navigation.NavigationRoutes
import com.example.documentgenerator.invoicegenerator.module.screens.AddCompanyScreen
import com.example.documentgenerator.invoicegenerator.module.screens.AddCustomerScreen
import com.example.documentgenerator.invoicegenerator.module.screens.AddProductScreen
import com.example.documentgenerator.invoicegenerator.module.screens.CompanyScreen
import com.example.documentgenerator.invoicegenerator.module.screens.CustomerScreen
import com.example.documentgenerator.invoicegenerator.module.screens.OrderScreen
import com.example.documentgenerator.invoicegenerator.module.screens.ProductScreen
import com.example.documentgenerator.invoicegenerator.module.viewmodel.CompanyDataViewModel
import com.example.documentgenerator.invoicegenerator.module.viewmodel.CustomerDataViewModel
import com.example.documentgenerator.invoicegenerator.module.viewmodel.OrderDataViewModel
import com.example.documentgenerator.invoicegenerator.module.viewmodel.ProductDataViewModel

@Composable
fun BottomBarScreen(
    customerDataViewModel: CustomerDataViewModel,
    companyDataViewModel: CompanyDataViewModel,
    productDataViewModel: ProductDataViewModel,
    orderDataViewModel: OrderDataViewModel
) {
    val navigationList = listOf(
        NavItems("Order", Icons.Filled.ShoppingCart, Icons.Outlined.ShoppingCart, NavigationRoutes.ordersScreen),
        NavItems("Products", Icons.Filled.Share, Icons.Outlined.Share, NavigationRoutes.productsScreen),
        NavItems("Customer", Icons.Filled.Person, Icons.Outlined.Person, NavigationRoutes.customersScreen),
        NavItems("Companies", Icons.Filled.Home, Icons.Outlined.Home, NavigationRoutes.companiesScreen),
    )
    var selectedIndex by remember { mutableStateOf(0) }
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

                when(selectedIndex){
                    1-> navController.navigate(NavigationRoutes.AddProductScreen)
                    2-> navController.navigate(NavigationRoutes.AddCustomerScreen)
                    3-> navController.navigate(NavigationRoutes.AddCompanyScreen)

                }

            }) {

                Icon(
                    Icons.Filled.Add,
                    contentDescription = "floating_action_button",
//                modifier = Modifier
//                    .background(color = Color.Cyan),

                )
            }

        },


        ) { innerPadding ->

        ContentScreens(
            navController,
            modifier = Modifier.padding(paddingValues = innerPadding),
            selectedIndex,
            customerDataViewModel = customerDataViewModel,
            companyDataViewModel = companyDataViewModel,
            productDataViewModel = productDataViewModel,
//            orderDataViewModel = orderDataViewModel
        )

    }
}






//@Composable
//fun ContentScreens(
//    modifier: Modifier = Modifier,
//    selectedIndex: Int,
//    customerDataViewModel: CustomerDataViewModel,
//    companyDataViewModel: CompanyDataViewModel,
//    productDataViewModel: ProductDataViewModel,
//    orderDataViewModel: OrderDataViewModel
//) {
//    when (selectedIndex) {
//        0 -> OrderScreen(
//            modifier,
//            customerDataViewModel,
//            companyDataViewModel,
//            productDataViewModel,
//            orderDataViewModel
//        )
//
//        1 -> ProductScreen(modifier, productDataViewModel)
//        2 -> CustomerScreen(modifier, customerDataViewModel)
//        3 -> CompanyScreen(modifier, companyDataViewModel)
//    }
//}
