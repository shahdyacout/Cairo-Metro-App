package domain

import domain.model.Stations

interface MetroRepository{
    fun getStations() : List<Stations>
    fun getTravelTime(): Int
}