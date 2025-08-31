package Classes;

import java.util.ArrayList;
import java.util.List;


public class RuntimeDataStore {
    public static class Entry {
        public String varName;
        public List<Object> items;
        public int id;

        public Entry(String varName, List<Object> items, int id) {
            this.varName = varName;
            this.items = items;
            this.id = id;
        }


        public String findKeyForValue(String literal) {
            for (Object obj : items) {
                if (obj instanceof object_literal) {
                    object_literal ol = (object_literal) obj;

                    for (int i = 0; i < ol.getIdList().size(); i++) {
                        String key = ol.getIdList().get(i);
                        String value = ol.getValuesList().get(i).generateJS();

                        if ((value.startsWith("\"") && value.endsWith("\"")) ||
                                (value.startsWith("'") && value.endsWith("'"))) {
                            value = value.substring(1, value.length() - 1);
                        }

                        if (literal.equals(value)) {
                            return varName + "." + key;
                        }
                    }
                }
            }
            return null;
        }
    }

    private static List<Entry> store = new ArrayList<>();
    private static int nextId = 0;

    public static void add(String varName, List<Object> items) {
        store.add(new Entry(varName, items, nextId++));
    }

    public static Entry get(String varName) {
        for (Entry e : store) if (e.varName.equals(varName)) return e;
        return null;
    }

    public static void printRuntimeStore() {
        System.out.println("=== RuntimeDataStore Contents ===");
        for (RuntimeDataStore.Entry entry : RuntimeDataStore.store) {
            System.out.println("Variable: " + entry.varName + " | ID: " + entry.id);
            System.out.println("Items:");
            for (Object obj : entry.items) {
                if (obj instanceof object_literal) {
                    object_literal ol = (object_literal) obj;
                    System.out.print("  { ");
                    for (int i = 0; i < ol.getIdList().size(); i++) {
                        System.out.print(ol.getIdList().get(i) + ": " + ol.getValuesList().get(i).generateJS());
                        if (i < ol.getIdList().size() - 1) System.out.print(", ");
                    }
                    System.out.println(" }");
                } else {
                    System.out.println("  " + obj.toString());
                }
            }
            System.out.println("-----------------------------");
        }
    }
}
