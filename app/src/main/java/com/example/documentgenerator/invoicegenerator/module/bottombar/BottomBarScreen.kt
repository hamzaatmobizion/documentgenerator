package com.example.documentgenerator.invoicegenerator.module.bottombar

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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.documentgenerator.invoicegenerator.module.dataclasses.CompanyDataViewModel
import com.example.documentgenerator.invoicegenerator.module.dataclasses.CustomerDataViewModel
import com.example.documentgenerator.invoicegenerator.module.dataclasses.NavItems
import com.example.documentgenerator.invoicegenerator.module.dataclasses.ProductDataViewModel
import com.example.documentgenerator.invoicegenerator.module.screens.CompanyScreen
import com.example.documentgenerator.invoicegenerator.module.screens.CustomerScreen
import com.example.documentgenerator.invoicegenerator.module.screens.OrderScreen
import com.example.documentgenerator.invoicegenerator.module.screens.ProductScreen

@Composable
fun BottomBarScreen(customerDataViewModel: CustomerDataViewModel,companyDataViewModel: CompanyDataViewModel, productDataViewModel: ProductDataViewModel) {
//    val customerDataViewModel: CustomerDataViewModel = viewModel()
//    val companyDataViewModel: CompanyDataViewModel = viewModel()
//    val productDataViewModel: ProductDataViewModel = viewModel()
    val navigationList= listOf(
        NavItems("Order", Icons.Filled.ShoppingCart, Icons.Outlined.ShoppingCart),
        NavItems("Products", Icons.Filled.Share, Icons.Outlined.Share),
        NavItems("Customer", Icons.Filled.Person, Icons.Outlined.Person),
        NavItems("Companies", Icons.Filled.Home, Icons.Outlined.Home),
    )
    var selectedIndex by remember { mutableStateOf(0) }

    Scaffold (

        bottomBar = {
            NavigationBar {
                navigationList.forEachIndexed { index, navItems ->
                    NavigationBarItem(
                        selected = selectedIndex == index,
                        onClick = {
                            selectedIndex = index
                        },
                        icon = {
                            Icon(imageVector = if (index==selectedIndex){
                                navItems.selectedIcon
                            }else{
                                navItems.unSelectedIcon
                            }, contentDescription = "icon")
                        },

                        label = { Text(navItems.label)  },
                    )
                }

            }
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { }) {

            Icon(
                Icons.Filled.Add,
                contentDescription = "floating_action_button",
//                modifier = Modifier
//                    .background(color = Color.Cyan),

            )
            }

        },




    ){innerPadding->

        ContentScreens(modifier = Modifier.padding(innerPadding), selectedIndex, customerDataViewModel = customerDataViewModel, companyDataViewModel = companyDataViewModel, productDataViewModel = productDataViewModel)

    }
}

@Composable
fun ContentScreens(modifier: Modifier = Modifier, selectedIndex:Int,  customerDataViewModel: CustomerDataViewModel,companyDataViewModel: CompanyDataViewModel, productDataViewModel: ProductDataViewModel){
    when(selectedIndex){
        0-> OrderScreen(modifier,customerDataViewModel , companyDataViewModel, productDataViewModel)
        1-> ProductScreen(modifier, productDataViewModel)
        2-> CustomerScreen(modifier,customerDataViewModel)
        3-> CompanyScreen(modifier, companyDataViewModel)
    }
}