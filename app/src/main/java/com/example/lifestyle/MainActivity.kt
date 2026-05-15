@Composable
fun DessertClickerApp() {

    var revenue by rememberSaveable { mutableStateOf(0) }
    var dessertsSold by rememberSaveable { mutableStateOf(0) }
    var currentDessertIndex by rememberSaveable { mutableStateOf(0) }

    var currentDessertImageId by rememberSaveable {
        mutableStateOf(desserts[currentDessertIndex].imageId)
    }

    var currentDessertPrice by rememberSaveable {
        mutableStateOf(desserts[currentDessertIndex].price)
    }

    // UI Layout
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Image(
            painter = painterResource(id = currentDessertImageId),
            contentDescription = "Dessert Image",
            modifier = Modifier
                .clickable {

                    // Update revenue and desserts sold
                    revenue += currentDessertPrice
                    dessertsSold++

                    // Move to next dessert if applicable
                    if (currentDessertIndex < desserts.lastIndex &&
                        dessertsSold >= desserts[currentDessertIndex + 1].startProductionAmount
                    ) {
                        currentDessertIndex++
                        currentDessertImageId = desserts[currentDessertIndex].imageId
                        currentDessertPrice = desserts[currentDessertIndex].price
                    }
                }
        )

        Text(text = "Desserts sold: $dessertsSold")
        Text(text = "Total revenue: $revenue")
    }
}