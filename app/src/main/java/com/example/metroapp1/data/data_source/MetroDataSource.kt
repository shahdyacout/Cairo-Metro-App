package data.data_source


import data.model.StationDTO

interface MetroDataSource {

    fun loadStation(): List<StationDTO>
    fun getTravelTime(): Int
}