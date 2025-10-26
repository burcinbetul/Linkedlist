public class SinglyLinkedlist {
    QueueNode head;
    QueueNode tail;

    public SinglyLinkedlist(){
        head = null;
        tail = null;

    }
    public void addQueue(String data){
        QueueNode newNode = new QueueNode(data);
        if(this.head==null){
            this.head = newNode;
            this.tail = newNode;
            }
        else {
            this.tail.next = newNode;
            this.tail = newNode;

        }

        }
    public void tolist(){
        QueueNode temp = this.head;
        System.out.println("---Queue list---");

        while(temp != null){
            System.out.println(temp.data);
            temp = temp.next;
            System.out.println("-------");
        }


        }
    }




