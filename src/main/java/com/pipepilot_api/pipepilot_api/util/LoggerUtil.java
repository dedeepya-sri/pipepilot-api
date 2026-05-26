package com.pipepilot.util;

import org.springframework.stereotype.Component;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

@Component
public class LoggerUtil {

    private static final String FILE = "logs/pipeline.log";

    public void log(String msg) {
        try {
            FileWriter fw = new FileWriter(FILE, true);
            fw.write(msg + "\n");
            fw.close();
        } catch (Exception e) {
            System.out.println("Log error");
        }
    }

    public List<String> readLogs() {
        List<String> logs = new ArrayList<>();

        try {
            BufferedReader br = new BufferedReader(new FileReader(FILE));
            String line;
            while ((line = br.readLine()) != null) {
                logs.add(line);
            }
        } catch (Exception e) {
            logs.add("No logs found");
        }

        return logs;
    }
}