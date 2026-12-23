import java.util.*;
import java.util.stream.Collectors;
import java.util.Map;


public class Main {
    static void main() {
//        List<BankAccount> accounts = new ArrayList<>(List.of(
//                new SavingAccount("Chingiz", 10000, 20),
//                new CurrentAccount("Amir", 5000),
//                new SavingAccount("Aigerim", 20000, 10),
//                new CurrentAccount("Damir", 5678),
//                new SavingAccount("Nurzhan", 80000, 20),
//                new CurrentAccount("Chingiz", 5000),
//                new SavingAccount("Amir", 10000, 20)
//        ));
//
//        var pq = new PriorityQueue<>(Comparator.comparingInt(BankAccount::getBalance).reversed());
//        for(BankAccount acc : accounts) {
//            pq.offer(acc);
//        }
//
//        System.out.println(pq);
//
//        while (!pq.isEmpty()) {
//            System.out.println(pq.poll());
//        }
//
//        OptionalInt max = accounts.stream()
//                .mapToInt(BankAccount::getBalance)
//                .max();
//
//        System.out.println(max.orElse(0));
//
//        boolean matchAcc = accounts.stream()
//                .anyMatch(acc -> acc instanceof SavingAccount);
//
//        System.out.println(matchAcc);
//
//        Map<String, Integer> collect = accounts.stream()
//                .collect(Collectors.groupingBy(BankAccount::getOwner, Collectors.summingInt(BankAccount::getBalance)));
//
//        System.out.println(collect);
//        System.out.println(findByOwner(accounts, "Ruslan")
//                .map(acc -> acc.getBalance())
//                .orElse(0));
//
//        System.out.println(findByOwner(accounts, "Ruslan")
//                .orElseThrow(() -> new IllegalArgumentException("Бро, здесь такого нету")));
//


        Integer a = 127;
        Integer b = 127;

        Integer c = 128;
        Integer d = 128;

        System.out.println(a == b);
        System.out.println(c == d);

        Map<String, Integer> test = Map.of(
                "Chingiz", 20,
                "Amir", 40,
                "Nurzhan", 50
        );

        System.out.println(test.get("Ruslan"));
        System.out.println(test.getOrDefault("Ruslan", 0));

        List<BankAccount> test2 = new ArrayList<>(List.of(
                new SavingAccount("Chingiz", 20, 20),
                new CurrentAccount("Amir", 200000000)
        ));

        for(BankAccount acc : test2) {
            if(acc.getOwner() == "Chingiz") {
                test2.remove(acc);
            }
        }





    }

    static Optional<BankAccount> findByOwner(List<BankAccount> accounts, String owner) {
        Optional<BankAccount> first = accounts.stream()
                .filter(acc -> acc.getOwner().equals(owner))
                .findFirst();
        return first;
    }


}


