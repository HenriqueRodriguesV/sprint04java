package br.com.hospital.api;

import static spark.Spark.*;

import br.com.hospital.beans.Paciente;
import br.com.hospital.service.PacienteService;
import java.sql.SQLException;

public class ApiMain {

    private static final PacienteService pacienteService = new PacienteService();

    public static void main(String[] args) {
        port(4567); // Porta padrão do Spark

        // Configuração para tratar JSON
        before((request, response) -> response.type("application/json"));

        // Endpoint de teste
        get("/hello", (req, res) -> "Hello World");

        // Inicializa as rotas de Medico
        ApiMedico.main(args);

        // CRUD para Paciente
        path("/pacientes", () -> {
            // POST: Cadastrar novo paciente
            post("", (req, res) -> {
                try {
                    Paciente paciente = JsonUtil.fromJson(req.body(), Paciente.class);
                    pacienteService.cadastrar(paciente);
                    res.status(201); // Created
                    return JsonUtil.toJson(paciente);
                } catch (IllegalArgumentException e) {
                    res.status(400); // Bad Request
                    return JsonUtil.toJson(new ErrorResponse(e.getMessage()));
                } catch (Exception e) {
                    res.status(500); // Internal Server Error
                    return JsonUtil.toJson(new ErrorResponse("Erro ao cadastrar paciente: " + e.getMessage()));
                }
            });

            // GET: Listar todos os pacientes
            get("", (req, res) -> {
                try {
                    return JsonUtil.toJson(pacienteService.listar());
                } catch (SQLException e) {
                    res.status(500);
                    return JsonUtil.toJson(new ErrorResponse("Erro ao listar pacientes: " + e.getMessage()));
                }
            });

            // GET: Buscar paciente por ID
            get("/:id", (req, res) -> {
                try {
                    int id = Integer.parseInt(req.params(":id"));
                    Paciente paciente = pacienteService.buscarPorId(id);
                    if (paciente != null) {
                        return JsonUtil.toJson(paciente);
                    } else {
                        res.status(404); // Not Found
                        return JsonUtil.toJson(new ErrorResponse("Paciente não encontrado."));
                    }
                } catch (NumberFormatException e) {
                    res.status(400);
                    return JsonUtil.toJson(new ErrorResponse("ID inválido."));
                } catch (SQLException e) {
                    res.status(500);
                    return JsonUtil.toJson(new ErrorResponse("Erro ao buscar paciente: " + e.getMessage()));
                }
            });

            // PUT: Atualizar paciente
            put("/:id", (req, res) -> {
                try {
                    int id = Integer.parseInt(req.params(":id"));
                    Paciente pacienteAtualizado = JsonUtil.fromJson(req.body(), Paciente.class);
                    if (pacienteAtualizado.getId() != id) {
                        res.status(400);
                        return JsonUtil.toJson(new ErrorResponse("ID no corpo da requisição não corresponde ao ID da URL."));
                    }
                    pacienteService.atualizar(pacienteAtualizado);
                    return JsonUtil.toJson(pacienteAtualizado);
                } catch (NumberFormatException e) {
                    res.status(400);
                    return JsonUtil.toJson(new ErrorResponse("ID inválido."));
                } catch (IllegalArgumentException e) {
                    res.status(404); // Not Found ou Bad Request
                    return JsonUtil.toJson(new ErrorResponse(e.getMessage()));
                } catch (Exception e) {
                    res.status(500);
                    return JsonUtil.toJson(new ErrorResponse("Erro ao atualizar paciente: " + e.getMessage()));
                }
            });

            // DELETE: Remover paciente
            delete("/:id", (req, res) -> {
                try {
                    int id = Integer.parseInt(req.params(":id"));
                    pacienteService.remover(id);
                    res.status(204); // No Content
                    return "";
                } catch (NumberFormatException e) {
                    res.status(400);
                    return JsonUtil.toJson(new ErrorResponse("ID inválido."));
                } catch (SQLException e) {
                    res.status(500);
                    return JsonUtil.toJson(new ErrorResponse("Erro ao remover paciente: " + e.getMessage()));
                }
            });
        });
    }

    // Classe auxiliar para respostas de erro
    private static class ErrorResponse {
        private final String message;

        public ErrorResponse(String message) {
            this.message = message;
        }
    }
}
