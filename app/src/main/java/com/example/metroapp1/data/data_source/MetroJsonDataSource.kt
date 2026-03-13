package data.data_source

import android.content.Context
import com.google.gson.Gson
import data.MetroDto
import data.model.StationDTO

class MetroJsonDataSource(private val context: Context) : MetroDataSource {

    private val gson = Gson()

    private val dto: MetroDto by lazy {
        val json = context.assets.open("cairo_metro_structured (2).json")
            .bufferedReader()
            .use { it.readText() }
        gson.fromJson(json, MetroDto::class.java)
    }

    override fun loadStation(): List<StationDTO> = dto.stations
    override fun getTravelTime(): Int = dto.travel_time_between_stations_minutes
}