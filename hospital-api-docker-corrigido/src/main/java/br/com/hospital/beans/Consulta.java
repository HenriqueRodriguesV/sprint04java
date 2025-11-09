package br.com.hospital.beans;

public class Consulta {
    private int id;
    private String data;
    private Paciente paciente;
    private Medico medico;

    public Consulta(int id, String data, Paciente paciente, Medico medico) {
        this.id = id;
        this.data = data;
        this.paciente = paciente;
        this.medico = medico;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getData() { return data; }
    public void setData(String data) { this.data = data; }

    public Paciente getPaciente() { return paciente; }
    public void setPaciente(Paciente paciente) { this.paciente = paciente; }

    public Medico getMedico() { return medico; }
    public void setMedico(Medico medico) { this.medico = medico; }

    @Override
    public String toString() {
        return "Consulta [id=" + id + ", data=" + data + ", paciente=" + paciente.getNome() +
               ", medico=" + medico.getNome() + "]";
    }
}
