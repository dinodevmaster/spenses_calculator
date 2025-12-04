import java.util.Scanner;

public class CalculadoraGastos {
    private static final int MAX_GASTOS = 20;
    private static final double PRESUPUESTO_INICIAL = 0.0;

    private static String[] descripciones = new String[MAX_GASTOS];
    private static double[] montos= new double[MAX_GASTOS];
    private static String[] categorias = new String[MAX_GASTOS];
    private static int totalGastos = 0;
    private static double presupuestoActual = PRESUPUESTO_INICIAL;

    public static void main(String[] args) {
        principal();
    }

    private static void principal(){
        Scanner sc = new Scanner(System.in);
        int opcion;

        System.out.println("================================");
        System.out.println("CALCULADORA DE GASTOS PERSONALES");
        System.out.println("================================");
        System.out.println("Presupuesto inicial: $ " + PRESUPUESTO_INICIAL);

        do {
            mostrarMenu();
            opcion = leerOpcion(sc);

            switch (opcion){
                case 1:
                    agregarGasto(sc);
                    break;
                case 2:
                    verGastos();
                    break;
                case 3:
                    verCategoria(sc);
                    break;
                case 4:
                    verResumen();
                    break;
                case 5:
                    cambiarPresupuesto(sc);
                    break;
                case 6:
                    System.out.println("Gracias por usar la calculadora!!!");
                    break;
                default:
                    System.out.println("Opción invalida");
            }
        } while (opcion != 6);
        sc.close();
    }

    private static void mostrarMenu(){
        System.out.println("--- MENU ---");
        System.out.println("1.- Agregar gasto");
        System.out.println("2.- Ver gastos");
        System.out.println("3.- Ver gastos por categoria");
        System.out.println("4.- Ver resumen");
        System.out.println("5.- Cambiar presupuesto");
        System.out.println("6.- Terminar");
        System.out.println("Presupuesto disponible: $ " + presupuestoActual);
        System.out.print("Opción: ");
    }

    private static int leerOpcion(Scanner sc){
        int opcion = 0;

        while (opcion < 1 || opcion > 6){
            if (sc.hasNextInt()){
                opcion = sc.nextInt();
                if (opcion < 1 || opcion > 6){
                    System.out.println("Selecciona 1-6");
                }
            } else {
                System.out.println("Opción incorrecta");
                sc.next();
            }
        }
    return opcion;
    }

    private static void agregarGasto(Scanner sc){
        if (totalGastos >= MAX_GASTOS){
            System.out.println("Gatos máximo excedido!!!");
            return;
        }

        if(presupuestoActual == 0){
            System.out.println("*** Sin presupuesto para gastar, seleciona opción 5 ***");
            principal();
        }

        sc.nextLine();

        System.out.println("--- AGREGAR GASTO ---");
        System.out.println("En qué gastaste:");
        String descripcion = sc.nextLine();

        while (descripcion.trim().isEmpty()){
            System.out.println("En qué gastaste");
            descripcion = sc.nextLine();
        }
        System.out.print("Cuanto gastaste? $");
        double monto = leerMonto(sc);

        System.out.println("Categorias");
        System.out.println("1.- Comida");
        System.out.println("2.- Transporte");
        System.out.println("3.- Entretenimiento");
        System.out.println("4.- Salud");
        System.out.println("5.- Otro");
        System.out.println("¿Categoria asignada?");

        int cat = leerCategoriaValida(sc);
        String categoria = "";

        if (cat == 1){
            categoria = "Comida";
        } else if (cat == 2) {
            categoria = "Transporte";
        } else if (cat == 3) {
            categoria = "Entretenimietno";
        } else if (cat == 4) {
            categoria = "Salud";
        } else {
            categoria = "Otro";
        }

        descripciones[totalGastos] = descripcion;
        montos[totalGastos] = monto;
        categorias[totalGastos] = categoria;
        totalGastos++;

        presupuestoActual = presupuestoActual - monto;
        System.out.println("Gasto registrado");
        System.out.println("Gastaste: $" + monto);
        System.out.println("Restante: $" + presupuestoActual);

        if(presupuestoActual<0){
            System.out.println("Presupuesto Excedido!!!");
        } else if (presupuestoActual < PRESUPUESTO_INICIAL * 0.2){
            System.out.println("Presupuesto limite 20%");
        }
    }

    private static double leerMonto(Scanner sc){
        double monto = -1;

        while (monto <= 0){
            if(sc.hasNextDouble()){
                monto = sc.nextDouble();
                if (monto <= 0){
                    System.out.println("Monto menor a 0");
                }
            } else {
                System.out.println("Número invalido");
                sc.next();
            }
        }
        return monto;
    }

    private static int leerCategoriaValida(Scanner sc){
        int opcion = 0;

        while (opcion < 1 || opcion > 5){
            if(sc.hasNextInt()){
                opcion = sc.nextInt();
                if(opcion < 1 || opcion > 5){
                    System.out.println("Entre 1-5");
                }
            } else {
                System.out.println("Dato incorrecto");
                sc.next();
            }
        }
        return opcion;
    }

    private static void verGastos(){
        System.out.println("--- GASTOS ---");

        if  (totalGastos == 0){
            System.out.println("Sin gastos registrados");
            return;
        }

        for (int i = 0; i <totalGastos; i++){
            System.out.println((i + 1) + ". " + descripciones[i] +
            " - $" + montos[i] +
            " (" + categorias[i] + ")");
        }
    }

    private static void verCategoria(Scanner sc){
        if(totalGastos == 0) {
            System.out.println("Sin registro de gastos");
            return;
        }

            System.out.println("--- POR CATEGORIA ---");
            System.out.println("1.- Comida");
            System.out.println("2.- Transporte");
            System.out.println("3.- Entretenimietno");
            System.out.println("4.- Salud");
            System.out.println("5.- Otro");
            System.out.print("¿Elige categoria? ");

            int cat = leerCategoriaValida(sc);
            String categoriaElegida = "";

            if(cat == 1) categoriaElegida = "Comida";
            else if(cat == 2) categoriaElegida = "Transporte";
            else if(cat == 3) categoriaElegida = "Entretenimietno";
            else if(cat == 4) categoriaElegida = "Salud";
            else if(cat == 5) categoriaElegida = "Otro";

            System.out.println("\nGastos en: " + categoriaElegida);

            double totalCat = 0;
            int contador = 0;

            for (int i = 0; i < totalGastos; i++){
                if (categorias[i].equals(categoriaElegida)){
                    contador++;
                    System.out.println(contador + ". " + descripciones[i] + " - $" + montos[i]);
                    totalCat += montos[i];
                }
            }
            if (contador == 0){
                System.out.println("Sin gastos en esta categoria");
            } else {
                System.out.println("\nTotal en: " + categoriaElegida + ": $" + totalCat);
                String texto = (contador == 1) ? " gasto" : " gastos";
                System.out.println("Tienes " + contador + texto + " en esta categoria");
            }
    }

    private static void verResumen(){
        System.out.println("==================");
        System.out.println("RESUMEN FINANCIERO");
        System.out.println("==================");

        if (totalGastos==0) {
            System.out.println("Sin gastos");
            return;
        }

            double totalGastado = 0;
            double mayor = montos[0];
            double menor = montos[0];

            for (int i = 0; i < totalGastos; i++){
                totalGastado += montos[i];
                if (montos[i] > mayor){
                    mayor = montos[i];
                }

                if (montos[i] < mayor){
                    menor = montos[i];
                }

                double promedio = totalGastado / totalGastos;
                double porcentaje = (totalGastado / PRESUPUESTO_INICIAL) * 100;

                System.out.println("Total gastado: $" + totalGastado);
                System.out.println("Presupuesto inicial: $" + PRESUPUESTO_INICIAL);
                System.out.println("Restan: $" + presupuestoActual);
                System.out.println("Porcentaje gastado: $" + porcentaje +"%");
                System.out.println("Promedio por gasto: $" + promedio);
                System.out.println("Gasto más alto: $" + mayor);
                System.out.println("Gasto más bajo: $" + menor);
                System.out.println("# gastos: " + totalGastos);

                System.out.println("Por categoria");
                mostarTotalesPorCategoria();

            }
    }

    private static void mostarTotalesPorCategoria(){
        String[] cats = {"Comida", "Transporte", "Entretenimietno", "Salud", "Otro"};

        for (int i = 0; i < cats.length; i++) {
            double totalCat = 0;
            int cantidad = 0;

            for (int j = 0; j < totalGastos; j++) {
                if(categorias[j].equals(cats[i])){
                    totalCat += montos[i];
                    cantidad++;
                }
            }
            if (cantidad > 0){
                String texto  = (cantidad == 1) ? " gasto" : " gastos";
                System.out.println("  " + cats[i] + ": $ " + totalCat + " (" + cantidad + texto + ")");
            }
        }
    }

    private static void cambiarPresupuesto(Scanner sc){
        System.out.println("--- AGREGAR PRESUPUESTO ---");
        System.out.println("Presupuesto actual: $" + presupuestoActual);
        System.out.println("¿Nuevo presupuesto?");

        double nuevo = leerMonto(sc);
        double diferencia = nuevo - presupuestoActual;

        presupuestoActual = nuevo;

        System.out.println("Presupuesto nuevo: $" + presupuestoActual);

        if(diferencia > 0){
            System.out.println("Aumentaste presupuesto: $" + diferencia);
        } else if (diferencia < 0) {
            System.out.println("Redujiste presupuesto: $" + (diferencia * -1));
        } else {
            System.out.println("Mismo presupuesto");
        }
    }
}