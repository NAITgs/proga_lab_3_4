import java.util.InputMismatchException;
import java.util.Scanner;

import exceptions.InvalidSimulationParametersException;
import simulation.SimulationController;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        try {
            System.out.print("Продолжительность симуляции (дни): ");
            int days = scanner.nextInt();

            System.out.print("Количество елей: ");
            int sprucesCount = scanner.nextInt();

            System.out.print("Общая площадь территории (м^2): ");
            int allArea = scanner.nextInt();

            System.out.print("Начальная температура (°C): ");
            double temperature = scanner.nextDouble();

            System.out.print("Начальная толщина льда (см): ");
            double startIceThickness = scanner.nextDouble();

            System.out.print("Глубина снега на открытой местности (см): ");
            double depthOpenSnow = scanner.nextDouble();

            System.out.print("Глубина снега под елями (см): ");
            double depthShelteredSnow = scanner.nextDouble();
        
            SimulationController simulation = new SimulationController(days, sprucesCount, allArea, temperature, startIceThickness, depthOpenSnow, depthShelteredSnow);
            System.out.print("\n\n\n");
            simulation.run();
        }
        catch (InvalidSimulationParametersException e){
            System.err.println(e.getMessage());
        }
        catch (InputMismatchException e){
            System.err.println("Ошибка: введено некорректное число");
        }
        finally{
            scanner.close();
        }
    }
}