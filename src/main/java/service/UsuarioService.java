package service;

import com.google.gson.Gson;
import dao.UsuarioDAO;
import model.Usuario;
import spark.Request;
import spark.Response;
import java.util.List;

public class UsuarioService {

    private UsuarioDAO usuarioDAO = new UsuarioDAO();
    private Gson gson = new Gson();

    // POST /usuario/insert
    public String insert(Request request, Response response) {
        try {
            String login  = request.queryParams("login");
            String senha  = request.queryParams("senha");
            String sexo   = request.queryParams("sexo");

            Usuario u = new Usuario();
            u.setLogin(login);
            u.setSenha(senha);
            u.setSexo(sexo);

            usuarioDAO.insert(u);
            response.status(200);
            return "Usuário cadastrado com sucesso!";
        } catch (Exception e) {
            response.status(500);
            return "Erro ao cadastrar usuário: " + e.getMessage();
        }
    }

    // GET /usuario/:codigo
    public String get(Request request, Response response) {
        try {
            int codigo = Integer.parseInt(request.params(":codigo"));
            Usuario u = usuarioDAO.get(codigo);
            if (u != null) {
                response.type("application/json");
                return gson.toJson(u);
            } else {
                response.status(404);
                return "Usuário não encontrado.";
            }
        } catch (Exception e) {
            response.status(500);
            return "Erro: " + e.getMessage();
        }
    }

    // GET /usuario/list
    public String getAll(Request request, Response response) {
        try {
            List<Usuario> lista = usuarioDAO.getAll();
            response.type("application/json");
            return gson.toJson(lista);
        } catch (Exception e) {
            response.status(500);
            return "Erro: " + e.getMessage();
        }
    }

    // GET /usuario/delete/:codigo
    public String delete(Request request, Response response) {
        try {
            int codigo = Integer.parseInt(request.params(":codigo"));
            usuarioDAO.delete(codigo);
            return "Usuário excluído com sucesso!";
        } catch (Exception e) {
            response.status(500);
            return "Erro: " + e.getMessage();
        }
    }
}