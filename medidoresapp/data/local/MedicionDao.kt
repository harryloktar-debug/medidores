package com.example.medidoresapp.data.local



    import androidx.room.Dao
            import androidx.room.Insert
            import androidx.room.OnConflictStrategy
            import androidx.room.Query
            import kotlinx.coroutines.flow.Flow

            @Dao
            interface MedicionDao {

                @Insert(
                    onConflict = OnConflictStrategy.REPLACE
                )
                suspend fun insertar(
                    medicion: MedicionEntity
                )

                @Query(
                    "SELECT * FROM mediciones ORDER BY id DESC"
                )
                fun obtenerMediciones():
                        Flow<List<MedicionEntity>>

}