package parkingmanagementapp;

public class CustomLinkedList {
    private VehicleNode head;
    private int size;

    public CustomLinkedList() {
        this.head = null;
        this.size = 0;
    }

    public int getSize() {
        return size;
    }

    public VehicleNode getHead() {
        return head;
    }

    // Insert new node at the end of the linked list
    public void add(String plateNumber, String vehicleType, String ownerName, long entryTime) {
        VehicleNode newNode = new VehicleNode(plateNumber, vehicleType, ownerName, entryTime);
        if (head == null) {
            head = newNode;
        } else {
            VehicleNode current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
    }

    // Manual Linear Search inspecting memory nodes directly
    public VehicleNode search(String plateNumber) {
        VehicleNode current = head;
        while (current != null) {
            if (current.plateNumber.equalsIgnoreCase(plateNumber)) {
                return current;
            }
            current = current.next;
        }
        return null;
    }

    // Manual Node Deletion by Plate Number
    public boolean remove(String plateNumber) {
        if (head == null) return false;

        if (head.plateNumber.equalsIgnoreCase(plateNumber)) {
            head = head.next;
            size--;
            return true;
        }

        VehicleNode current = head;
        while (current.next != null) {
            if (current.next.plateNumber.equalsIgnoreCase(plateNumber)) {
                current.next = current.next.next;
                size--;
                return true;
            }
            current = current.next;
        }
        return false;
    }

    // Insertion Sort vehicles alphabetically by Plate Number (A -> Z)
    public void insertionSortByPlate() {
        if (head == null || head.next == null) {
            return; // List is empty or has only 1 vehicle
        }

        VehicleNode sorted = null;
        VehicleNode current = head;

        while (current != null) {
            VehicleNode nextNode = current.next;

            if (sorted == null || current.plateNumber.compareToIgnoreCase(sorted.plateNumber) <= 0) {
                current.next = sorted;
                sorted = current;
            } else {
                VehicleNode temp = sorted;
                while (temp.next != null && temp.next.plateNumber.compareToIgnoreCase(current.plateNumber) < 0) {
                    temp = temp.next;
                }
                current.next = temp.next;
                temp.next = current;
            }

            current = nextNode;
        }

        head = sorted;
    }
}