class HomeWork3 {
    public static void main(String[] args) {

        int blackBox = 32768;
        System.out.println("Значение переменной blackBox с типом int = " + blackBox);
        byte greenBox = 127;
        System.out.println("Значение переменной greenBox с типом byte = " + greenBox);
        short yellowBox = 32767;
        System.out.println("Значение переменной yellowBox с типом short = " + yellowBox);
        long brownBox = 1000000000000000000L;
        System.out.println("Значение переменной brownBox с типом short = " + brownBox);
        float blueBox = 3.3333333f;
        System.out.println("Значение переменной blueBox с типом short = " + blueBox);
        double silverBox = 6.6666666666666666;
        System.out.println("Значение переменной silverBox с типом short = " + silverBox);

        float a = 27.12f;
        long b = 987678965549L;
        float c = 2.786f;
        short d = 569;
        short e = 159;
        short f = 27897;
        byte g = 67;

        byte studentsLP = 23;
        byte studentsAS = 27;
        byte studentsEA = 30;
        short sheetsOfPaper = 480;
        int answer = sheetsOfPaper / (studentsLP + studentsAS + studentsEA);
        System.out.println("На каждого ученика рассчитано " + answer + " листов бумаги");

        short bottlesPer20Minute = (16 / 2) * 20;
        System.out.println("За 20 минут машина произвела " + bottlesPer20Minute + " штук бутылок");
        short bottlesPerDay = (16 / 2) * (60 * 24);
        System.out.println("За сутки машина произвела " + bottlesPerDay + " штук бутылок");
        int bottlesPer3Day = (16 / 2) * (60 * (24 * 3));
        System.out.println("За трое суток машина произвела " + bottlesPer3Day + " штук бутылок");
        long bottlesPerMonth = (16 / 2) * (60 * (24 * 30));
        System.out.println("За месяц машина произвела " + bottlesPerMonth + " штук бутылок");

        byte cansOfPaint = 120;
        byte brownPaintPerClassroom = 4;
        byte whitePaintPerClassroom = 2;
        int numberOfClasses = cansOfPaint / (brownPaintPerClassroom + whitePaintPerClassroom);
        short totalBrownPaintCans = 4 * 20;
        short totalWhitePaintCans = 2 * 20;
        System.out.println("В школе, где " + numberOfClasses + " классов, нужно " + totalWhitePaintCans + " банок белой краски и " + totalBrownPaintCans + " банок коричневой краски.");

        short bananas = 5 * (1 * 80);
        float cupOfMilk = 200 * (100 / 105f);
        short iceCream = 2 * 100;
        short eggs = 4 * (1 * 70);
        float breakfastWeight = bananas + cupOfMilk + iceCream + eggs;
        float breakfastWeightInKg = breakfastWeight / 1000;
        System.out.println("Вес завтрака в граммах " + breakfastWeight + " , а в килограммах " + breakfastWeightInKg);

        byte weightLoss = 7;
        short easyMod = 250;
        short hardMod = 500;
        int durationEasyMod = (weightLoss * 1000) / easyMod;
        int durationHardMod = (weightLoss * 1000) / hardMod;
        System.out.println("При дефиците калорий в " + easyMod + " граммов, понадобится " + durationEasyMod + " дней, при дефиците калорий в " + hardMod + " граммов, понадобится " + durationHardMod + " дней.");

        int incomeMasha = 67760;
        int incomeDenis = 83690;
        int incomeKristina = 76230;
        int annualIncreaseMasha = (incomeMasha / 100) * 10;
        int annualIncreaseDenis = (incomeDenis / 100) * 10;
        int annualIncreaseKristina = (incomeKristina / 100) * 10;
        System.out.println("Маша теперь получает " + (incomeMasha + annualIncreaseMasha) + " рублей, ее годовой доход вырос на " + (annualIncreaseMasha * 12) + " рублей.");
        System.out.println("Денис теперь получает " + (incomeDenis + annualIncreaseDenis) + " рублей, его годовой доход вырос на " + (annualIncreaseDenis * 12) + " рублей.");
        System.out.println("Кристина теперь получает " + (incomeKristina + annualIncreaseKristina) + " рублей, ее годовой доход вырос на " + (annualIncreaseKristina * 12) + " рублей.");


    }
}