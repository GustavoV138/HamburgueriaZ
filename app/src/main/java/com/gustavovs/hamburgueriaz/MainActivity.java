package com.gustavovs.hamburgueriaz;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import androidx.activity.ActivityViewModelLazyKt;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.gustavovs.hamburgueriaz.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        somarQtd();
        subtrairQtd();

        finalizarPedido();
    }

    private void somarQtd() {

        binding.button2.setOnClickListener(v -> {
            int qtdBurguersAtual = Integer.parseInt(binding.textView6.getText().toString());
            String qtdBurguersAtt = String.valueOf(qtdBurguersAtual + 1);

            binding.textView6.setText(qtdBurguersAtt);

            String valorFinal = String.valueOf(20 * Integer.parseInt(qtdBurguersAtt));

            binding.textView12.setText(valorFinal);
        });
    }

    private void subtrairQtd() {

        binding.button.setOnClickListener(v -> {
            int qtdBurguersAtual = Integer.parseInt(binding.textView6.getText().toString());
            String qtdBurguersAtt = String.valueOf(qtdBurguersAtual - 1);

            if (qtdBurguersAtual > 0) {
                binding.textView6.setText(qtdBurguersAtt);

                int valorAtual = Integer.parseInt(binding.textView12.getText().toString());

                if (valorAtual > 0) {
                    String valorFinal = String.valueOf(valorAtual - 20);
                    binding.textView12.setText(valorFinal);
                }
            } else {
                return;
            }
        });
    }

    @SuppressLint("DefaultLocale")
    private void finalizarPedido() {
        binding.button3.setOnClickListener(v -> {

            String nomeCliente = binding.editTextText2.getText().toString();
            String temBacon = binding.checkBox.isChecked() ? "Sim" : "Não";
            String temQueijo = binding.checkBox2.isChecked() ? "Sim" : "Não";
            String temOR = binding.checkBox3.isChecked() ? "Sim" : "Não";
            int qtdBurguer = Integer.parseInt(binding.textView6.getText().toString());

            int valorFinal = qtdBurguer * 20;

            if(qtdBurguer == 0 || nomeCliente.isEmpty()) return;

            if(temBacon.equalsIgnoreCase("Sim")) {
                valorFinal += 2;
            }
            if(temQueijo.equalsIgnoreCase("Sim")) {
                valorFinal += 2;
            }
            if(temOR.equalsIgnoreCase("Sim")) {
                valorFinal += 3;
            }

            AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);

            builder.setTitle("Resumo do Pedido:");
            builder.setMessage(String.format("Cliente: %s\n" +
                    "Tem Bacon? %s\n" +
                    "Tem Queijo? %s\n" +
                    "Tem Onion Rings? %s\n" +
                    "Quantidade : %d\n" +
                    "Preço Final: R$%d",
                    nomeCliente, temBacon, temQueijo, temOR, qtdBurguer, valorFinal));

            builder.setPositiveButton("Enviar por Email!", (di, i) -> enviarPedido());
            builder.setNegativeButton("Voltar", (di, i) -> di.dismiss());

            AlertDialog alerta = builder.create();
            alerta.show();
        });
    }

    @SuppressLint("DefaultLocale")
    private void enviarPedido() {

        String nomeCliente = binding.editTextText2.getText().toString();
        String temBacon = binding.checkBox.isChecked() ? "Sim" : "Não";
        String temQueijo = binding.checkBox2.isChecked() ? "Sim" : "Não";
        String temOR = binding.checkBox3.isChecked() ? "Sim" : "Não";
        int qtdBurguer = Integer.parseInt(binding.textView6.getText().toString());

        int valorFinal = qtdBurguer * 20;

        if(temBacon.equalsIgnoreCase("Sim")) {
            valorFinal += 2;
        }
        if(temQueijo.equalsIgnoreCase("Sim")) {
            valorFinal += 2;
        }
        if(temOR.equalsIgnoreCase("Sim")) {
            valorFinal += 3;
        }

        Intent intent = new Intent(Intent.ACTION_SENDTO);

        intent.setData(Uri.parse("mailto:"));

        intent.putExtra(Intent.EXTRA_EMAIL, new String[]{"email@example.com"});
        intent.putExtra(Intent.EXTRA_SUBJECT, String.format("Pedido de %s", nomeCliente));
        intent.putExtra(Intent.EXTRA_TEXT, String.format("Cliente: %s\n" +
                        "Tem Bacon? %s\n" +
                        "Tem Queijo? %s\n" +
                        "Tem Onion Rings? %s\n" +
                        "Quantidade : %d\n" +
                        "Preço Final: R$%d",
                nomeCliente, temBacon, temQueijo, temOR, qtdBurguer, valorFinal));

        startActivity(intent);

    }
}