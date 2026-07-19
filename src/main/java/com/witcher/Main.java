package com.witcher;

public class Main {

    public static void main(String[] args) {
        if (args.length < 1) {
            throw new IllegalArgumentException("Необходимо указать окружение!");
        }
        var deployEnv = args[0];
        if (deployEnv.equalsIgnoreCase("prod")) {
            throw new IllegalStateException("QA не должны ставить сборки в PROD!");
        }
        System.out.printf("Произвожу деплой на стенд %s", deployEnv);
    }
}
