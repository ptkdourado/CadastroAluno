package br.murilodev.cadastroaluno.View

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.murilodev.cadastroaluno.R
import com.google.android.material.floatingactionbutton.FloatingActionButton

class AlunoActivity : AppCompatActivity(R.layout.activity_aluno) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val txvNomeAluno = findViewById<TextView>(R.id.txvNomeAluno)
        val txvRaAluno = findViewById<TextView>(R.id.txvRaAluno)

        val fabVolta = findViewById<FloatingActionButton>(R.id.fabVoltar)

        txvNomeAluno.text  = intent.getStringExtra("nomeAluno")
        txvRaAluno.text  = intent.getStringExtra("RAaluno")

        fabVolta.setOnClickListener { finish() }

    }
}