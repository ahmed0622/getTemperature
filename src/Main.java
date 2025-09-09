public class Main {
    public static void main(String[] args) {
       int[] californiaWeather = {86,83,80,80};
       int[] minnesotaWeather = {73,73,75,78};
        System.out.println(getTemperatures(californiaWeather,83));
        System.out.println(getTemperatures(minnesotaWeather,78));
    }

    public static boolean getTemperatures(int[] temperature, int target) {
        for (int i = 0; i < temperature.length; i++) {
            if(temperature[i] == target) {
                System.out.println(temperature[i]);
            }
        }
        return true;
    }
}