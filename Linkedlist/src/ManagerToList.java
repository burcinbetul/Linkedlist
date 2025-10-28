public class ManagerToList {
    public ListNode heal;
    public ListNode tail;

    public ManagerToList() {
        heal = null;
        tail = null;

    }

    public void add(String data) {
        ListNode newNode = new ListNode(data);
        if (heal == null) {
            heal = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        System.out.println("Added " + data);
    }

    public void toList() {
        ListNode temp = this.heal;
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }

    public void delete(String deletedeData) {
        if (heal == null) {
            System.out.println("The list is empty.");
            return;
        }
        ListNode current = heal;
        ListNode previous = null;

        if (current != null && current.data.equals(deletedeData)) {
            heal = current.next;
            if (current == tail) {
                tail = null;
            }
            System.out.println("Deleted " + deletedeData);
            return;
        }
        while (current != null && !current.data.equals(deletedeData)) {
            previous = current;
            current = current.next;

        }
        if (current != null) {
            previous.next = current.next;

            if (current == tail) {
                tail = previous;
            }

            System.out.println("Deleted " + deletedeData);
        } else {
            System.out.println(deletedeData + "not found in list. ");

        }


    }
}



