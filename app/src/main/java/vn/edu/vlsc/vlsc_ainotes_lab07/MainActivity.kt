package vn.edu.vlsc.vlsc_ainotes_lab07

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import kotlinx.coroutines.launch
import vn.edu.vlsc.vlsc_ainotes_lab07.databinding.ActivityMainBinding
import vn.edu.vlsc.vlsc_ainotes_lab07.ui.adapter.NoteAdapter
import vn.edu.vlsc.vlsc_ainotes_lab07.viewmodel.NoteViewModel

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val viewModel: NoteViewModel by viewModels()
    private lateinit var noteAdapter: NoteAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        noteAdapter = NoteAdapter()
        binding.recyclerNotes.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = noteAdapter
        }

        binding.btnSave.setOnClickListener {
            val title = binding.edtTitle.text.toString()
            val content = binding.edtContent.text.toString()
            if (title.isNotBlank() && content.isNotBlank()) {
                viewModel.addNote(title, content)
                binding.edtTitle.text?.clear()
                binding.edtContent.text?.clear()
            }
        }

        lifecycleScope.launch {
            viewModel.notesFlow.collect { notes ->
                noteAdapter.submitList(notes)
                binding.tvStatus.text = "Tổng số Note: ${notes.size}"
            }
        }
    }
}
