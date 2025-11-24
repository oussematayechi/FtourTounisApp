package eniso.gte2.ftourtounsiapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText
import java.text.SimpleDateFormat
import java.util.*

class AuthenticationActivity : AppCompatActivity() {

    private lateinit var nameInput: TextInputEditText
    private lateinit var passwordInput: TextInputEditText
    private lateinit var loginButton: Button
    private lateinit var currentDateText: TextView

    // Set YOUR password here
    private val correctPassword = "123456"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_authentication)

        initializeViews()
        setupCurrentDate()
        setupClickListeners()
    }

    private fun initializeViews() {
        nameInput = findViewById(R.id.nameInput)  // ← YOU MUST RENAME IN XML
        passwordInput = findViewById(R.id.passwordInput)
        loginButton = findViewById(R.id.loginButton)
        currentDateText = findViewById(R.id.currentDate)
    }

    private fun setupCurrentDate() {
        val dateFormat = SimpleDateFormat("EEEE, MMMM d, yyyy", Locale.FRENCH)
        val currentDate = dateFormat.format(Date())
        currentDateText.text = currentDate
    }

    private fun setupClickListeners() {
        loginButton.setOnClickListener {
            attemptLogin()
        }
    }

    private fun attemptLogin() {
        val name = nameInput.text.toString().trim()
        val password = passwordInput.text.toString().trim()

        // Validate name
        if (name.isEmpty()) {
            Toast.makeText(this, "Veuillez entrer votre nom", Toast.LENGTH_SHORT).show()
            return
        }

        // Validate password not empty
        if (password.isEmpty()) {
            Toast.makeText(this, "Veuillez entrer votre mot de passe", Toast.LENGTH_SHORT).show()
            return
        }

        // Check correct password
        if (password == correctPassword) {
            Toast.makeText(this, "Connexion réussie !", Toast.LENGTH_SHORT).show()

            val intent = Intent(this, RestaurantDetailActivity::class.java)
            startActivity(intent)
            finish()
        } else {
            Toast.makeText(this, "Mot de passe incorrect !", Toast.LENGTH_SHORT).show()
        }
    }}


