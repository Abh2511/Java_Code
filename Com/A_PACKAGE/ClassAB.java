package Com.A_PACKAGE;

import java.util.HashMap;
import java.util.*;
import java.util.HashMap;
public class ClassAB
{
    HashMap<Integer,ArrayList<String>> map =new HashMap<Integer ,ArrayList<String>>();
    public void likePosts(int postId, String userName)
    {
        if(map.containsKey(postId))
        {
            ArrayList<String> a1 = map.get(postId);
            a1.add(userName);
        }
        else
        {
            ArrayList<String> a1 = new ArrayList<String>();
            a1.add(userName);
            map.put(postId,a1);
        }

    }
    public void showLikes(int postId)
    {
        ArrayList<String> a1 = map.get(postId);
        if(a1!= null && a1.isEmpty())
            System.out.println(postId+" "+a1);
        else
            System.out.println("For postId : "+postId+" there are still no likes");
    }

    public static void main(String[] args)
    {
        ClassAB obj = new ClassAB();
        obj.likePosts(101,"kishna");
        obj.likePosts(101,"John");
        obj.likePosts(102,"Ahmed");
        obj.likePosts(101,"Raju");

        obj.showLikes(101);
        obj.showLikes(102);
        obj.showLikes(103);
    }
}
