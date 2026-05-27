package br.ulbra.applogin;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegistrarActivity extends AppCompatActivity {

    EditText edNome, edUser, edPass1, edPass2;
    Button btSalvar;

    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registrar);

        db = new DBHelper(this);

        edNome = findViewById(R.id.edNome);
        edUser = findViewById(R.id.edUser);
        edPass1 = findViewById(R.id.edPass1);
        edPass2 = findViewById(R.id.edPass2);

        btSalvar = findViewById(R.id.btSalvar);

        btSalvar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String username = edUser.getText().toString();
                String senha1 = edPass1.getText().toString();
                String senha2 = edPass2.getText().toString();

                if(username.isEmpty()){

                    Toast.makeText(
                            RegistrarActivity.this,
                            "Digite o usuário",
                            Toast.LENGTH_SHORT
                    ).show();

                } else if(senha1.isEmpty() || senha2.isEmpty()){

                    Toast.makeText(
                            RegistrarActivity.this,
                            "Digite as senhas",
                            Toast.LENGTH_SHORT
                    ).show();

                } else if(!senha1.equals(senha2)){

                    Toast.makeText(
                            RegistrarActivity.this,
                            "As senhas são diferentes",
                            Toast.LENGTH_SHORT
                    ).show();

                } else {

                    long resultado = db.criarUtilizador(username, senha1);

                    if(resultado > 0){

                        Toast.makeText(
                                RegistrarActivity.this,
                                "Usuário cadastrado!",
                                Toast.LENGTH_SHORT
                        ).show();

                        finish();

                    } else {

                        Toast.makeText(
                                RegistrarActivity.this,
                                "Erro ao cadastrar",
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                }
            }
        });
    }
}