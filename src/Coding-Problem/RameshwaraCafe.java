import java.util.ArrayDeque;
import java.util.Queue;

public class RameshwaraCafe {
    public static void main(String[] args) {
        System.out.println("Hello Java");

        int[] time ={600,600,601,601,601,615,616,616,617,617};  // null ,{ }
        int seatRequird = findMimimumSeatRequired(time);
        System.out.println(seatRequird);
    }

    public static  int findMimimumSeatRequired(int[] time){
        if(time==null){
            return 0;
        }
    ArrayDeque<Integer> seatQueue = new ArrayDeque<Integer>();
        int minute = 0;
        int addedHouse =0;
        int hours = 0;
        int seatRequird =0;
        for(int selectTime: time){
            if(!seatQueue.isEmpty()){
                if(seatQueue.peek()<=selectTime){
                    seatQueue.poll();
                }
                else{
                minute = selectTime % 100;
                addedHouse = (minute+10) / 60;
                minute =(minute+10)%60;
                hours = selectTime/100;
                hours = (hours+addedHouse)*100;
                int seatEnmpyTime = hours+minute;
                seatQueue.offer(seatEnmpyTime);
                seatRequird = Math.max(seatRequird , seatQueue.size());
                }
            }
            else{
                minute = selectTime % 100;
                addedHouse = (minute+10) / 60;
                minute =(minute+10)%60;
                hours = selectTime/100;
                hours = (hours+addedHouse)*100;
                int seatEnmpyTime = hours+minute;
                seatQueue.offer(seatEnmpyTime);
                seatRequird = Math.max(seatRequird , seatQueue.size());
            }
        }
        return seatRequird;
    }
}