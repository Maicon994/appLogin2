package br.ulbra.applogin;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    EditText edLogin, edPass;
    Button btLogin;

    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        db = new DBHelper(this);

        edLogin = findViewById(R.id.edLogin);
        edPass = findViewById(R.id.edPass);

        btLogin = findViewById(R.id.btLogin);

        btLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String username = edLogin.getText().toString();
                String password = edPass.getText().toString();

                if(username.isEmpty()){

                    Toast.makeText(
                            LoginActivity.this,
                            "Digite o usuário",
                            Toast.LENGTH_SHORT
                    ).show();

                } else if(password.isEmpty()){

                    Toast.makeText(
                            LoginActivity.this,
                            "Digite a senha",
                            Toast.LENGTH_SHORT
                    ).show();

                } else {

                    boolean resultado = db.validarLogin(username, password);

                    if(resultado){

                        Toast.makeText(
                                LoginActivity.this,
                                "LOGIN REALIZADO!",
                                Toast.LENGTH_SHORT
                        ).show();

                    } else {

                        Toast.makeText(
                                LoginActivity.this,
                                "Usuário ou senha incorretos",
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                }
            }
        });
    }
}