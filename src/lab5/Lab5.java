package lab5;


import java.io.*;
import java.util.*;

public class Lab5 {
    public static void main(String[] args) {//аргументы командной строки приходят сюда
        try {// создаем объект appconfig
            AppConfig config = parseArguments(args);
            List<Reader> readers = createReaders(config.getInputFiles());//получаем список ридеров
            TextAnalyzer analyzer = new TextAnalyzer();//создаем анализатор текста, который будет считать количество символов

            try (MultiReader multiReader = new MultiReader(readers)) {//заворачиваем ридеры в мультиридер
                Map<Character, Integer> results = analyzer.analyze(multiReader, config);
               //сортируем
                results = sortResults(results, config);
                //выводим
                outputResults(results, config);
            }

        } catch (Exception e) {
            System.err.println("Ошибка: " + e.getMessage());
        }
    }

    private static AppConfig parseArguments(String[] args) throws IOException {
        AppConfig.Builder builder = new AppConfig.Builder();//создаем новый билдер чтобы накапливать конфигурацию
        boolean hasFiles = false;//флаг чтобы убедиться что хотя бы один файл передан
        //перебираем каждый аргумент строки
        for (int i = 0; i < args.length; i++) {
            String arg = args[i];
            //обработка аргументов
            if (arg.startsWith("-")) {//не флаг
                switch (arg) {//устанавлиаем флаги в билдер
                    case "-count": builder.setSortByCount(true); break;
                    case "-desc": builder.setDescending(true); break;
                    case "-out":
                        if (i + 1 >= args.length)
                            throw new IllegalArgumentException("После -out нужно указать имя файла");
                        builder.setOutputFile(new File(args[++i]));
                        break;
                    case "-horizontal": builder.setHorizontal(true); break;
                    case "-all": builder.setAllChars(true); break;
                    case "-ignoreCase": builder.setIgnoreCase(true); break;
                    default: throw new IllegalArgumentException("Неизвестный флаг: " + arg);
                }
            } else {//если не - то это путь к файлу
                File file = new File(arg);
                if (!file.exists()) throw new FileNotFoundException("Файл не найден: " + arg); //проверяем, существует ли файл на диске, если нет, выбрасываем ошибку

                builder.addInputFile(file);
                hasFiles = true;
            }
        }

        if (!hasFiles) throw new IllegalArgumentException("Нужно указать хотя бы один входной файл.");
        return builder.build();//возвращем готовый appconfig с полной конфигурацией
    }

    private static List<Reader> createReaders(List<File> files) throws FileNotFoundException {
        List<Reader> readers = new ArrayList<>();//список с ридерами
        for (File file : files) {//перебираем список файлов из appconfig.getinputfiles() на каждый файл создаем конкретный ридер
            readers.add(new FileReader(file));//добавляем в список
        }
        return readers;//готовый список ридеров который потом предается в мультиридер чтобы читать их как один поток
    }

    private static Map<Character, Integer> sortResults(Map<Character, Integer> results, AppConfig config) {
        List<Map.Entry<Character, Integer>> entries = new ArrayList<>(results.entrySet());//преобразуем мап в лист(сортировка)

        entries.sort((e1, e2) -> {
            int compareResult;
            if (config.isSortByCount()) {
                compareResult = Integer.compare(e1.getValue(), e2.getValue());//по количеству
            } else {
                compareResult = Character.compare(e1.getKey(), e2.getKey());//по символу
            }
            return config.isDescending() ? -compareResult : compareResult;//развораичваем знак сравнения
        });

        Map<Character, Integer> sorted = new LinkedHashMap<>();//создаем linkedhashMap тк она сохраняет порядок вставки, это важно тк нам нужно выводить результат в отсортиованом виде
        //проходим по отсортированным записям  и копируем в linkedhashmap
        for (Map.Entry<Character, Integer> entry : entries) {
            sorted.put(entry.getKey(), entry.getValue());
        }

        return sorted;//возвращаем отсортированный результат
    }

    private static void outputResults(Map<Character, Integer> results, AppConfig config) throws IOException {
        try (PrintWriter writer = config.getOutputFile() != null ?//если не нулл значит был указан -out и создаем printwriter на файл
                new PrintWriter(config.getOutputFile()) : //выводим в в файл
                new PrintWriter(System.out)) { //выводим в консоль

            GraphWriter graphWriter = config.isHorizontal() ?
                    new HorizontalGraph(writer) :
                    new VerticalGraph(writer);

            graphWriter.writeResults(results);
        }
    }
}

