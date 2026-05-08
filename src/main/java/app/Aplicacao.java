package app;

import static spark.Spark.*;
import service.UsuarioService;

public class Aplicacao {

    private static UsuarioService usuarioService = new UsuarioService();

    public static void main(String[] args) {
        port(6789);
        staticFiles.location("/public");

        post("/usuario/insert",        (req, res) -> usuarioService.insert(req, res));
        get("/usuario/:codigo",        (req, res) -> usuarioService.get(req, res));
        get("/usuario/list",           (req, res) -> usuarioService.getAll(req, res));
        get("/usuario/delete/:codigo", (req, res) -> usuarioService.delete(req, res));
    }
}