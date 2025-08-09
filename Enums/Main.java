package Enums;

public class Main {
    enum days{
        MONDAY(1,"open"),TUESDAY(2),WEDNESDAY(3),THURSDAY(4),
        FRIDAY(5),SATURDAY(6),SUNDAY(7);
        int index;
        String status = "closed";

        private days(int index){
            this.index = index;
        }
        private days(String status){
            this.status = status;
        }
        private days(int index, String status){
            this.index = index;
            this.status = status;
        }
    }

    public static void main(String[] args) {
        days d= days.FRIDAY;
        System.out.println(d.status);

    }
}
