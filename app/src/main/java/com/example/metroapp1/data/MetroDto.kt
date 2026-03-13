package data

import data.model.StationDTO

data class MetroDto (
    val stations : List<StationDTO>,
    val travel_time_between_stations_minutes : Int
)