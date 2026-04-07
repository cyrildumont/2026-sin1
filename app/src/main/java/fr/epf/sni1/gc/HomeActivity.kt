package fr.epf.sni1.gc

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import fr.epf.sni1.gc.model.Client
import fr.epf.sni1.gc.model.generateClients

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val addButton = findViewById<Button>(R.id.home_add_button)
        val listButton = findViewById<Button>(R.id.home_list_button)

        addButton.setOnClickListener {
            val intent = Intent(this, AddClientActivity::class.java)
            startActivity(intent)
        }
        listButton.setOnClickListener {
            val intent = Intent(this, ListClientsActivity::class.java)
            startActivity(intent)
        }

        val clients = generateClients(20)
        val clients1 = Client.generate()

    }
}