package br.com.hospital.api;

import static spark.Spark.*;

import br.com.hospital.beans.Medico;
import br.com.hospital.service.MedicoService;
import java.sql.SQLException;

public class ApiMedico {

    private static final MedicoService medicoService = new MedicoService();

    public static void main(String[] args) {
        // CRUD para Medico
        path("/medicos", () -> {
            // POST: Cadastrar novo medico
            post("", (req, res) -> {
                try {
                    Medico medico = JsonUtil.fromJson(req.body(), Medico.class);
                    medicoService.cadastrar(medico);
                    res.status(201); // Created
                    return JsonUtil.toJson(medico);
                } catch (IllegalArgumentException e) {
                    res.status(400); // Bad Request
                    return JsonUtil.toJson(new ErrorResponse(e.getMessage()));
                } catch (Exception e) {
                    res.status(500); // Internal Server Error
                    return JsonUtil.toJson(new ErrorResponse("Erro ao cadastrar médico: " + e.getMessage()));
                }
            });

            // GET: Listar todos os medicos
            get("", (req, res) -> {
                try {
                    return JsonUtil.toJson(medicoService.listar());
                } catch (SQLException e) {
                    res.status(500);
                    return JsonUtil.toJson(new ErrorResponse("Erro ao listar médicos: " + e.getMessage()));
                }
            });

            // GET: Buscar medico por ID
            get("/:id", (req, res) -> {
                try {
                    int id = Integer.parseInt(req.params(":id"));
                    Medico medico = medicoService.buscarPorId(id);
                    if (medico != null) {
                        return JsonUtil.toJson(medico);
                    } else {
                        res.status(404); // Not Found
                        return JsonUtil.toJson(new ErrorResponse("Médico não encontrado."));
                    }
                } catch (NumberFormatException e) {
                    res.status(400);
                    return JsonUtil.toJson(new ErrorResponse("ID inválido."));
                } catch (SQLException e) {
                    res.status(500);
                    return JsonUtil.toJson(new ErrorResponse("Erro ao buscar médico: " + e.getMessage()));
                }
            });

            // PUT: Atualizar medico
            put("/:id", (req, res) -> {
                try {
                    int id = Integer.parseInt(req.params(":id"));
                    Medico medicoAtualizado = JsonUtil.fromJson(req.body(), Medico.class);
                    if (medicoAtualizado.getId() != id) {
                        res.status(400);
                        return JsonUtil.toJson(new ErrorResponse("ID no corpo da requisição não corresponde ao ID da URL."));
                    }
                    medicoService.atualizar(medicoAtualizado);
                    return JsonUtil.toJson(medicoAtualizado);
                } catch (NumberFormatException e) {
                    res.status(400);
                    return JsonUtil.toJson(new ErrorResponse("ID inválido."));
                } catch (IllegalArgumentException e) {
                    res.status(404); // Not Found ou Bad Request
                    return JsonUtil.toJson(new ErrorResponse(e.getMessage()));
                } catch (Exception e) {
                    res.status(500);
                    return JsonUtil.toJson(new ErrorResponse("Erro ao atualizar médico: " + e.getMessage()));
                }
            });

            // DELETE: Remover medico
            delete("/:id", (req, res) -> {
                try {
                    int id = Integer.parseInt(req.params(":id"));
                    medicoService.remover(id);
                    res.status(204); // No Content
                    return "";
                } catch (NumberFormatException e) {
                    res.status(400);
                    return JsonUtil.toJson(new ErrorResponse("ID inválido."));
                } catch (SQLException e) {
                    res.status(500);
                    return JsonUtil.toJson(new ErrorResponse("Erro ao remover médico: " + e.getMessage()));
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
