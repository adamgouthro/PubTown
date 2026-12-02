
import androidx.room3.RoomDatabase
import androidx.room3.Database
import com.example.pubtown.data.dao.pubdao
import com.example.pubtown.data.entity.pub

@Database(entities = [pub::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): pubdao
}