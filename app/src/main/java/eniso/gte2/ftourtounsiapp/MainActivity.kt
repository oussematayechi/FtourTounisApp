package eniso.gte2.ftourtounsiapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Show toast message
        Toast.makeText(this, "Cette application a été développée par Oussema Tayechi et Mohamed Ali Jaziri", Toast.LENGTH_LONG).show()

        // Set up edge-to-edge window insets
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Set up button click listener using findViewById
        val startButton: Button = findViewById(R.id.strtbtn)
        startButton.setOnClickListener {
            val authenticationIntent = Intent(this, AuthenticationActivity::class.java)
            startActivity(authenticationIntent)
        }
    }
}