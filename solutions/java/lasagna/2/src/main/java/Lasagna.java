public class Lasagna {
    
    public int expectedMinutesInOven(){
        return 40;
    }

   
    public int remainingMinutesInOven(int minutes){
        int expectedMinutes = expectedMinutesInOven();
        return expectedMinutes - minutes;
        
    }

   
    public int preparationTimeInMinutes(int layers){
        return layers * 2;
    }

    
      public int totalTimeInMinutes(int layers, int minutes) {
        return preparationTimeInMinutes(layers) + minutes;
    }
}
