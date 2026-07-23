package day8;

import java.util.ArrayList;

class Activity {
    int start;
    int end;
    Activity(int start,int end){
        this.start=start;
        this.end=end;
    }
}
public class Solutions{
    public static void ActivitySelection(int start[],int end[]){
        ArrayList<Activity>list=new ArrayList<>();
        for(int i=0;i<start.length;i++){
            list.add(new Activity(start[i],end[i]));
        }
        list.sort((Activity a,Activity b)->a.end -b.end);
        System.out.println("ActivitySelection");
        System.out.println(list.get(0).start+" "+list.get(0).end);
        int count=1;
        int lastend=list.get(0).end;
        for(int i=1;i<list.size();i++){
            if(list.get(i).start>=lastend){
                System.out.println(list.get(i).start+" "+list.get(i).end);
                count++;
                lastend=list.get(i).end;
            }
        }
        System.out.println(count);
    }
public static void main(String[] args){
    int start[]={1,3,0,5,8,5};
    int end[]={2,4,6,7,9,9};
    ActivitySelection(start,end);
}
}