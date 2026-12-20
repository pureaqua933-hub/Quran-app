package com.example.data

object CityData {
    val defaultCity = CityInfo(
        id = "jhelum",
        name = "Jhelum",
        region = "Punjab",
        country = "Pakistan",
        latitude = 32.9405,
        longitude = 73.7276,
        utcOffsetHours = 5.0
    )

    val cities: List<CityInfo> = listOf(
        defaultCity,
        CityInfo("islamabad", "Islamabad", "ICT", "Pakistan", 33.6844, 73.0479, 5.0),
        CityInfo("rawalpindi", "Rawalpindi", "Punjab", "Pakistan", 33.5651, 73.0169, 5.0),
        CityInfo("lahore", "Lahore", "Punjab", "Pakistan", 31.5204, 74.3587, 5.0),
        CityInfo("karachi", "Karachi", "Sindh", "Pakistan", 24.8607, 67.0011, 5.0),
        CityInfo("faisalabad", "Faisalabad", "Punjab", "Pakistan", 31.4504, 73.1350, 5.0),
        CityInfo("multan", "Multan", "Punjab", "Pakistan", 30.1575, 71.5249, 5.0),
        CityInfo("peshawar", "Peshawar", "KPK", "Pakistan", 34.0151, 71.5249, 5.0),
        CityInfo("quetta", "Quetta", "Balochistan", "Pakistan", 30.1798, 66.9750, 5.0),
        CityInfo("gujranwala", "Gujranwala", "Punjab", "Pakistan", 32.1877, 74.1945, 5.0),
        CityInfo("sialkot", "Sialkot", "Punjab", "Pakistan", 32.4945, 74.5229, 5.0),
        CityInfo("gujrat", "Gujrat", "Punjab", "Pakistan", 32.5731, 74.0750, 5.0),
        CityInfo("chakwal", "Chakwal", "Punjab", "Pakistan", 32.9328, 72.8630, 5.0),
        CityInfo("mirpur", "Mirpur", "AJK", "Pakistan", 33.1480, 73.7518, 5.0),
        CityInfo("sargodha", "Sargodha", "Punjab", "Pakistan", 32.0836, 72.6711, 5.0),
        CityInfo("hyderabad", "Hyderabad", "Sindh", "Pakistan", 25.3960, 68.3578, 5.0),
        CityInfo("bahawalpur", "Bahawalpur", "Punjab", "Pakistan", 29.3956, 71.6836, 5.0),
        CityInfo("makkah", "Makkah", "Hejaz", "Saudi Arabia", 21.4225, 39.8262, 3.0),
        CityInfo("madinah", "Madinah", "Hejaz", "Saudi Arabia", 24.4672, 39.6111, 3.0),
        CityInfo("dubai", "Dubai", "Dubai", "UAE", 25.2048, 55.2708, 4.0),
        CityInfo("london", "London", "England", "UK", 51.5072, -0.1276, 0.0),
        CityInfo("birmingham", "Birmingham", "England", "UK", 52.4862, -1.8904, 0.0),
        CityInfo("toronto", "Toronto", "Ontario", "Canada", 43.6532, -79.3832, -5.0),
        CityInfo("new_york", "New York", "NY", "USA", 40.7128, -74.0060, -5.0)
    )

    fun findById(id: String?): CityInfo =
        cities.find { it.id == id } ?: defaultCity
}
