import java.util.*;
class Main {
    static List<Integer>[] blocks;
    static int[]pos;
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        blocks = new ArrayList[n];
        pos = new int[n];
        for (int i = 0; i < n; i++) {
            blocks[i] = new ArrayList<>();
            blocks[i].add(i);
            pos[i]=i;
        }
        while (in.hasNext()) {
            String a = in.next();
            if (a.equals("quit"))
                break;
            int case1 = in.nextInt();
            String b = in.next();
            int case2 = in.nextInt();
            combination(a, case1, b, case2);

        }
        for(int i=0;i<n;i++){
            System.out.print(i+":");
            for(int blockID : blocks[i]){
                System.out.print(" "+blockID);
            }
            System.out.println();
        }
    }

    public static void combination(String v1, int a, String v2, int b) {
        if(a==b||pos[a]==pos[b])
            return;

        if(v1.equals("move"))
            clear(a);

        if(v2.equals("onto"))
            clear(b);

        moveStack(a,b);
    }

    public static void clear(int x){
        int p=pos[x];
        while(blocks[p].get(blocks[p].size()-1)!=x){
            int top=blocks[p].remove(blocks[p].size()-1);
            blocks[top].add(top);
            pos[top]=top;
        }
    }

    public static void moveStack(int a,int b){
        int pa=pos[a];
        int pb=pos[b];
        int indexA=blocks[pa].indexOf(a);

        List<Integer> temp=new ArrayList<>(blocks[pa].subList(indexA,blocks[pa].size()));
        int num=blocks[pa].size()-indexA;
        for(int i=0;i<num;i++){
            blocks[pa].remove(blocks[pa].size()-1);
        }

        for(int x:temp){
            blocks[pb].add(x);
            pos[x]=pb;
        }
    }
}