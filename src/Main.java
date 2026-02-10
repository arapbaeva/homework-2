import java.util.ArrayDeque;
import java.util.Arrays;

class DequePrectice {
    public static void main(String[] args) {

        System.out.println("Basic  offer/Peek/Poll");
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        queue.offer(10);
        queue.offer(20);

        System.out.println("Peek (fist element) : " + queue.peek());
        while (!queue.isEmpty()) {
            System.out.println("Poll(deleted) : " + queue.poll());
        }


        System.out.println("Stack Behavior");
        ArrayDeque<String> stack = new ArrayDeque<>();
        stack.push("first");
        stack.push("second");
        stack.push("third");

        while (!stack.isEmpty()) {
            System.out.println("Pop: " + stack.pop());
        }


        System.out.println("Add first/last");
        ArrayDeque<Integer> add = new ArrayDeque<>();
        add.addFirst(10);
        add.addLast(20);
        add.addFirst(5);
        System.out.println("очередь: " + add);


        System.out.println("Offer first/last");
        ArrayDeque<String> th15 = new ArrayDeque<>();
        System.out.println("peek(): " + th15.peek() );
        System.out.println("peekFirst(): " + th15.peekFirst());
        System.out.println("peeLast(): " + th15.peekLast());

        th15.clear();
        System.out.println(" на пустой очереди peekLast: " + th15.peek());


        System.out.println("Poll variants");
        ArrayDeque<Integer> th16 = new ArrayDeque<>(Arrays.asList(1, 2, 3, 4));
        System.out.println("remove first(poll): " + th16.poll());
        System.out.println("remove last(poll): " + th16.peekLast());
        System.out.println("осталось: " + th16);


        System.out.println("remove first last occurrence");
        ArrayDeque<String> th17 = new ArrayDeque<>(Arrays.asList("a", "b", "c", "d", "a"));
        th17.removeFirstOccurrence("b");
        System.out.println("after removeFirstOccurrence('b'): " + th17);
        th17.removeFirstOccurrence("a");
        System.out.println("after removeFirstOccurrence('a'): " + th17);


        System.out.println("isEmpty & size");
        ArrayDeque<Integer> th18 = new ArrayDeque<>();
        System.out.println("пустой? " + th18.isEmpty() + ", Size: " + th18.size());
        th18.add(100);
        System.out.println("после добавления - пустой? " + th18.isEmpty() + "size: " + th18.isEmpty());


        System.out.println("clear deque");
        ArrayDeque<String> dq19 = new ArrayDeque<>(Arrays.asList("Data1", "Data2"));
        dq19.clear();
        System.out.println("После clear(): peek() = " + dq19.peek() + ", isEmpty = " + dq19.isEmpty());


        System.out.println("Palindrome check");
        String word = "cat";
        System.out.println("Слово '" + word + "' палиндром? " + checkPalindrome(word));


        System.out.println("task scheduler");
        addTask("sleep", false);
        addTask("go to the university(urgently)", true);
        addTask("do homework", false);

        processTask();
        processTask();
    }


    public static boolean checkPalindrome(String str) {
        ArrayDeque<Character> deque = new ArrayDeque<>();
        for (char c : str.toLowerCase().toCharArray()) {
            deque.addLast(c);
        }
        while (deque.size() > 1) {
            if (deque.removeFirst() != deque.removeLast()) {
                return false;
            }
        }
        return true;
    }


    static ArrayDeque<String> scheduler = new ArrayDeque<>();
    public static void addTask(String task, boolean highPriority) {
        if (highPriority) {
            scheduler.addFirst(task);
        } else {
            scheduler.addLast(task);
        }
    }

    public static void processTask() {
        if (!scheduler.isEmpty()) {
            System.out.println("do the process: " + scheduler.pollFirst());
        }


    }
}
