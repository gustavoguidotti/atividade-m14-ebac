package com.hotel.entity;

public class Reserva {
    private String nomeHospede;
    private String tipoQuarto;
    private int diasEstadia;
    private double valorDiaria;
    private double valorTotal;
    public Reserva (String nomeHospede, String tipoQuarto, int diasEstadia) {
        this.nomeHospede = nomeHospede;
        this.tipoQuarto = tipoQuarto;
        this.diasEstadia = diasEstadia;
        this.valorDiaria = obterValorDiaria(tipoQuarto);
        this.valorTotal = calcTotal(diasEstadia, valorDiaria);
    }

    private double calcTotal(int diasEstadia, double valorDiaria) {
        return diasEstadia * valorDiaria;
    }

    private static double obterValorDiaria(String tipoQuarto) {
        return switch (tipoQuarto) {
            case "Standard" -> 90.90;
            case "Luxo" -> 129.90;
            case "Presidencial" -> 199.90;
            default -> 0;
        };
    }

    // GETTERS--------------------------------
    public String getNomeHospede() {
        return nomeHospede;
    }
    public String getTipoQuarto() {
        return tipoQuarto;
    }
    public int getDiasEstadia() { return diasEstadia;}
    public double getValorDiaria() { return valorDiaria;}
    public double getValorTotal() {
        return valorTotal;
    }
    //---------------------------------------

    // SETTERS--------------------------------
    public void setNomeHospede(String nomeHospede) {
        this.nomeHospede = nomeHospede;
    }
    public void setTipoQuarto(String tipoQuarto) {
        this.tipoQuarto = tipoQuarto;
        this.valorDiaria = obterValorDiaria(tipoQuarto);
        this.valorTotal = calcTotal(diasEstadia, valorDiaria);
    }
    public void setDiasEstadia(int diasEstadia) {
        this.diasEstadia = diasEstadia;
        this.valorTotal = calcTotal(diasEstadia, valorDiaria);
    }
    //---------------------------------------

    @Override
    public String toString() {
        return String.format("""
                
                Nome do hospede: %s
                Tipo de quarto: %s
                Dias de estadia: %d
                Valor da diaria: R$%.2f
                Valor total da reserva: R$%.2f
                """, nomeHospede, tipoQuarto, diasEstadia, valorDiaria, valorTotal)
                ;
    }
}
