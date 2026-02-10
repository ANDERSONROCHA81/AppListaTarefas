package com.andersonrocha.applistatarefas

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.andersonrocha.applistatarefas.database.TarefaDAO
import com.andersonrocha.applistatarefas.databinding.ActivityAdicionarTarefaBinding
import com.andersonrocha.applistatarefas.databinding.ActivityMainBinding
import com.andersonrocha.applistatarefas.model.Tarefa

class AdicionarTarefaActivity : AppCompatActivity() {

    private val binding by lazy {
        ActivityAdicionarTarefaBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.btnSalvar.setOnClickListener {
            if (binding.editTarefa.text.isNotEmpty()){
                val descricao = binding.editTarefa.text.toString()
                val tarefa = Tarefa(-1, descricao, "default")
                val tarefaDAO = TarefaDAO(this)

                if (tarefaDAO.salvar(tarefa)){
                    Toast.makeText(this, "Tarefa cadastrada com sucesso", Toast.LENGTH_SHORT).show()
                    finish()
                }
            }else{
                Toast.makeText(this, "Preencha uma tarefa", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
