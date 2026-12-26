



class Node{

    int data;
    Node next;

    Node(int val){
        data = val;
        next = null;
    }
}

class LL{

    Node head;
    Node tail;
    int size;

    LL(){
        head = null;
        tail = null;
        size = 0;
    }


    public void addLast(int val){

        Node newnode = new Node(val);

        if(head == null)
        {
            head = newnode;
            tail = newnode;
            size++;
        }
        else
        {
            Node temp = head;

            while(temp.next != null){
                temp = temp.next;
            }
            temp.next = newnode;
            tail = newnode;
            size++;

        }
    }


    public void addFirst(int val){

        Node newnode = new Node(val);

        if (head == null){
            head = newnode;
            tail = newnode;
            size++;
        }else{
            newnode.next = head;
            head = newnode;
            size++;
        }
    }

    public void add(int val , int pos){

        Node newnode = new Node(val);

        if(head == null && pos == 0 && pos <= size && pos>= 0){
            head = newnode;
            tail = newnode;
            size++;
        
        }else if(head == null){
            System.out.println("List is empty cant add at pos : " + pos);
        
        }
        else if(pos == 0){
            newnode.next = head;
            head = newnode;
            size++;
        }
        else
        {
            if(pos <= size && pos >= 0){
                int i = 0;
                Node temp = head;
                while( i != pos-1){
                    temp = temp.next;
                    i++;
                }
                newnode.next = temp.next;
                temp.next = newnode;
                size++;
            }else{
                System.out.println("Invalid Position try again");
            }
        }

    }



    public void printList(){
        Node temp = head;

        while(temp.next != null){
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.print(temp.data + " -> null");
        System.out.println();
    }
    

    














}


public class hey {
    public static void main(String args[]){

        LL list1 = new LL();

        list1.addLast(1);
        list1.addLast(2);
        list1.addLast(3);
        list1.addLast(4);
        list1.addLast(5);
        list1.addFirst(0);

        list1.add(500,0);
        list1.add(10,2);
        list1.add(20,8);


        list1.printList();


    }
}
