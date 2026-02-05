public class Main {
    public static void main(String[] args) {
        short [] a = new short[9];
        short value = 3;
        for (int i = 0; i < a.length; i++){
//                if (i % 2 != 0){
                   a [i] = value;
                   value += 2;
                }
        float [] x = new float[17];
        for (int i = 0; i < x.length; i++){
        x[i] = (float) Math.random() * (6.0f - (-13.0f)) + (-13.0f);
        }

        //loop working with
        double [][] b = new double [9][17];
        for (int i = 0; i < a.length; i++ ) {  // rows
            for (int j = 0; j < b[i].length; j++) { //columns

            if (a[i] == 21){
                b[i][j] =Math.tan(Math.pow(Math.PI* Math.cbrt(x[j]),2));
            }else if (a[i] == 5 || a[i] == 7 || a[i] == 13 || a[i] == 19) {
                b[i][j] = Math.log(Math.pow(2 * Math.pow((Math.PI / 2) * Math.abs(a[i]), a[i]), 2));
            }else {
                b[i][j] =  Math.pow(Math.cbrt(Math.tan(Math.pow((x[j] - 4) / x[j], x[j]))),(3.0 / 4.0) * (Math.asin((x[j] - 3.5) / 19.0) - 1));
            }
        }
        }

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 17; j++) {
                System.out.printf("%8.2f", b[i][j]);
                System.out.print("   ");
            }
            System.out.println();
        }


    }
}
