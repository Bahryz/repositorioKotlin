import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import com.example.myapplication.R

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 2. Nomes de variáveis e IDs consistentes
        val inputAlcool = findViewById<EditText>(R.id.alcool)
        val inputGasolina = findViewById<EditText>(R.id.gasolina)
        val btnCalcular = findViewById<Button>(R.id.btnCalcular)
        val resultado = findViewById<TextView>(R.id.resultado)

        btnCalcular.setOnClickListener {
            // Converte os valores para Double, tratando a vírgula
            val precoAlcool = inputAlcool.text.toString().replace(',', '.').toDoubleOrNull()
            val precoGasolina = inputGasolina.text.toString().replace(',', '.').toDoubleOrNull()

            // 3. Verifica se os valores não são nulos e são maiores que zero
            if (precoAlcool != null && precoGasolina != null && precoAlcool > 0 && precoGasolina > 0) {

                // 4. Lógica de cálculo direta, sem função aninhada desnecessária
                val razao = precoAlcool / precoGasolina

                if (razao <= 0.7) {
                    resultado.text = "Abasteça com Álcool"
                } else {
                    resultado.text = "Abasteça com Gasolina"
                }

            } else {
                resultado.text = "Por favor, insira valores válidos."
            }

            resultado.visibility = View.VISIBLE
        }
    }
}