import com.hotel.entity.Reserva;

import java.util.Scanner;

public class Main {
    static int contReservas = 0;
    static Scanner scanner = new Scanner(System.in);
    static Reserva[] reservas = new Reserva[10];
    static int qntReservas = reservas.length;

    public static void main(String[] args) {
        int opcao;
        do {
            do {
                System.out.print("""
                        ------------------------------------------------------------
                        Menu Principal
                        
                        1- Cadastrar nova reserva
                        2- Listar reservas
                        3- Buscar reserva por nome do hospede
                        4- Ordenar reservas por numero de dias (decrescente)
                        0- Sair
                        ------------------------------------------------------------
                        """);
                opcao = validarInput(scanner.nextLine(), -1);
            } while (opcao < 0 || opcao > 4);
            switch (opcao) {
                case 1:
                    Reserva reserva = cadastrarReserva();
                    System.out.printf("%s\n", armazenarReserva(reserva));
                    break;
                case 2:
                    listarReservas();
                    break;
                case 3:
                    Reserva hospede = buscarPorNomeHospede();
                    printarMsg(hospede);
                    break;
                case 4:
                    ordenarReservas();
            }
        } while (opcao != 0);
    }

    private static String armazenarReserva(Reserva reserva) {
        if (contReservas < reservas.length) {
            reservas[contReservas] = reserva;
            contReservas++;
            return "Reserva armazenada com sucesso.";
        } else {
            return "Nao ha quartos disponiveis.";
        }


    }

    private static Reserva buscarPorNomeHospede() {
        System.out.print("Digite o nome do hospede que deseja procurar: ");
        String userInput = scanner.nextLine().toLowerCase();
        for (int i = 0; i < qntReservas && reservas[i] != null; i++) {
            if (userInput.equals(reservas[i].getNomeHospede().toLowerCase())) {
                return reservas[i];
            }
        }
        return null;
    }


    private static Reserva cadastrarReserva() {
        int numeroDias, opcao = 0;
        String nomeHospede, tipoQuarto;
        Reserva reserva = null;
        do {
            switch (opcao) {
                case 0:
                    nomeHospede = obterNomeHospede();
                    tipoQuarto = obterTipoQuarto();
                    numeroDias = obterNumeroDias();
                    reserva = new Reserva(nomeHospede, tipoQuarto, numeroDias);
                    break;
                case 1:
                    reserva.setNomeHospede(obterNomeHospede());
                    break;
                case 2:
                    reserva.setTipoQuarto(obterTipoQuarto());
                    break;
                case 3:
                    reserva.setDiasEstadia(obterNumeroDias());
                    break;
            }

            do {
                System.out.printf("""
                    
                    Confirme os dados:
                    -- Digite um numero especifico para editar --
                    0- Editar todos
                    1- Nome do Hospede: %s
                    2- Tipo de quarto: %s
                    3- Dias de estadia: %d
                       Valor da diaria: R$%.2f
                       Valor total da reserva: R$%.2f
                    4- Para confirmar dados:
                    """, reserva.getNomeHospede(), reserva.getTipoQuarto(), reserva.getDiasEstadia(), reserva.getValorDiaria(), reserva.getValorTotal());
                opcao = validarInput(scanner.nextLine(), -1);
            } while (opcao < 0 || opcao > 4);
        } while (opcao != 4);

        return reserva;
    }

    private static void listarReservas() {
        for (int i = 0; i < qntReservas && reservas[i] != null; i++) {
            System.out.printf("%s", reservas[i].toString());
        }
    }

    private static String obterNomeHospede() {
        System.out.print("Digite o nome do Hospede: ");
        String nomeHospede = scanner.nextLine();
        String[] nomesHospede = nomeHospede.split(" ");
        for (int i = 0; i < nomesHospede.length; i++) {
            nomesHospede[i] = capitalize(nomesHospede[i]);
        }
        return String.join(" ", nomesHospede);
    }

    private static String capitalize(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        return str.substring(0, 1).toUpperCase() + str.substring(1).toLowerCase();
    }

    private static String obterTipoQuarto() {
        int opcaoQuarto;
        String tipoQuarto = "";
        do {
            System.out.print("""
                
                Digite o numero correspondente ao tipo de quarto desejado:
                1- Standard
                2- Luxo
                3- Presidencial
                """);
            opcaoQuarto = validarInput(scanner.nextLine(), -1);
        } while(opcaoQuarto < 1 || opcaoQuarto > 3);
        tipoQuarto = switch (opcaoQuarto) {
            case 1 -> "Standard";
            case 2 -> "Luxo";
            case 3 -> "Presidencial";
            default -> tipoQuarto;
        };

        return tipoQuarto;
    }

    private static int obterNumeroDias() {
        int userInput;
        do {
            System.out.print("Digite o numero de dias da estadia: ");
            userInput = validarInput(scanner.nextLine(), 0);
        } while (userInput < 1);
        return userInput;
    }

    private static void ordenarReservas() {
        Reserva trav;
        for (int i = 0; i < reservas.length && reservas[i] != null; i++) {
            for (int j = i + 1; j < reservas.length && reservas[j] != null; j++) {
                if (reservas[i].getDiasEstadia() < reservas[j].getDiasEstadia()) {
                    trav = reservas[j];
                    reservas[j] = reservas[i];
                    reservas[i] = trav;
                }
            }
        }
    }

    private static int validarInput(String str, int n) {
        try {
            return Integer.parseInt(str.trim());
        } catch (NumberFormatException | NullPointerException e) {
            return n;
        }
    }

    private static void printarMsg(Reserva hospede) {
        if (hospede != null) {
            System.out.printf("Hospede %s encontrado\n%s", hospede.getNomeHospede(), hospede);
        } else {
            System.out.println("Hospede nao encontrado.");
        }
    }


    }
