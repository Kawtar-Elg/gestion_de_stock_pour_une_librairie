import android.app.AlertDialog
import android.graphics.Color
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.CheckBox
import android.widget.RadioButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.gestion_de_stock_pour_une_ibrairie.AdapterLivres
import com.example.gestion_de_stock_pour_une_ibrairie.Livre
import com.example.gestion_de_stock_pour_une_librairie.R
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {

    private lateinit var rvLivres: RecyclerView
    private lateinit var titre: TextInputEditText
    private lateinit var prix: TextInputEditText
    private lateinit var imageUrl: TextInputEditText
    private lateinit var disponibleAjout: CheckBox
    private lateinit var modeSombre: RadioButton
    private lateinit var ajouter: Button
    private lateinit var adapterLivres: AdapterLivres
    private val livres = mutableListOf<Livre>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initializeViews()
        setupRecyclerView()
        setupListeners()
        ajouterLivresExemples()
    }

    private fun initializeViews() {
        rvLivres = findViewById(R.id.rvLivres)
        titre = findViewById(R.id.titre)
        prix = findViewById(R.id.prix)
        imageUrl = findViewById(R.id.imageUrl)
        disponibleAjout = findViewById(R.id.disponibleAjout)
        modeSombre = findViewById(R.id.modeSombre)
        ajouter = findViewById(R.id.ajouter)
    }

    private fun setupRecyclerView() {
        adapterLivres = AdapterLivres(livres) { livre ->
            afficherDialogueInfos(livre)
        }
        rvLivres.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = adapterLivres
        }
    }

    private fun setupListeners() {
        ajouter.setOnClickListener {
            ajouterLivre()
        }

        modeSombre.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                Toast.makeText(this, "Mode sombre activé", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun ajouterLivre() {
        val titreText = titre.text.toString().trim()
        val prixText = prix.text.toString().trim()
        val imageUrlText = imageUrl.text.toString().trim()
        val disponible = disponibleAjout.isChecked

        // Validation des champs
        if (titreText.isEmpty()) {
            titre.error = "Le titre ne peut pas être vide"
            return
        }

        if (prixText.isEmpty()) {
            prix.error = "Le prix ne peut pas être vide"
            return
        }

        val prixValue = prixText.toDoubleOrNull()
        if (prixValue == null || prixValue <= 0) {
            prix.error = "Le prix doit être supérieur à 0"
            return
        }

        if (imageUrlText.isEmpty()) {
            imageUrl.error = "L'URL de l'image ne peut pas être vide"
            return
        }

        if (!Patterns.WEB_URL.matcher(imageUrlText).matches()) {
            imageUrl.error = "URL invalide"
            return
        }

        // Créer et ajouter le livre
        val nouveauLivre = Livre(titreText, prixValue, imageUrlText, disponible)
        adapterLivres.ajouterLivre(nouveauLivre)

        // Réinitialiser les champs
        titre.text?.clear()
        prix.text?.clear()
        imageUrl.text?.clear()
        disponibleAjout.isChecked = false

        Toast.makeText(this, "Livre ajouté avec succès", Toast.LENGTH_SHORT).show()
    }

    private fun afficherDialogueInfos(livre: Livre) {
        val dialogView = layoutInflater.inflate(R.layout.dialog_livre_info, null)

        val titreDialog = dialogView.findViewById<TextView>(R.id.titreDialog)
        val prixDialog = dialogView.findViewById<TextView>(R.id.prixDialog)
        val disponibiliteDialog = dialogView.findViewById<TextView>(R.id.disponibiliteDialog)

        titreDialog.text = "Titre: ${livre.titre}"
        prixDialog.text = "Prix: ${livre.prix} DH"

        if (livre.disponible) {
            disponibiliteDialog.text = "Disponible"
            disponibiliteDialog.setTextColor(Color.GREEN)
        } else {
            disponibiliteDialog.text = "Non disponible"
            disponibiliteDialog.setTextColor(Color.RED)
        }

        AlertDialog.Builder(this)
            .setTitle("Informations du livre")
            .setView(dialogView)
            .setPositiveButton("OK", null)
            .show()
    }

    private fun ajouterLivresExemples() {
        val livresExemples = listOf(
            Livre("L'Étranger", 150.0, "https://example.com/etranger.jpg", true),
            Livre("1984", 180.0, "https://example.com/1984.jpg", true),
            Livre("Le Petit Prince", 120.0, "https://example.com/petitprince.jpg", false)
        )
        livresExemples.forEach { livre ->
            adapterLivres.ajouterLivre(livre)
        }
    }
}