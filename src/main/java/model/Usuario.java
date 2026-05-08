package model;

public class Usuario {
    private int codigo;
    private String login;
    private String senha;
    private String sexo;

    public Usuario() {
        codigo = -1;
        login = "";
        senha = "";
        sexo = "";
    }

    public Usuario(int codigo, String login, String senha, String sexo) {
        setCodigo(codigo);
        setLogin(login);
        setSenha(senha);
        setSexo(sexo);
    }

    public int getCodigo() { return codigo; }
    public void setCodigo(int codigo) { this.codigo = codigo; }

    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }

    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }

    public String getSexo() { return sexo; }
    public void setSexo(String sexo) { this.sexo = sexo; }

    @Override
    public String toString() {
        return "Usuario: " + login + " | Sexo: " + sexo;
    }

    @Override
    public boolean equals(Object obj) {
        return (this.getCodigo() == ((Usuario) obj).getCodigo());
    }
}