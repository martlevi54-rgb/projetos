#include <stdio.h>
#include <string.h>
#include <stdlib.h>
#include <stdint.h>
#include <unistd.h>
#include "../include/operations.h"

int main(int argc, char **argv) {
    char*   comand;

    while (true) {
        show_path();
        while ((comand = readLine())) {
            char*   token = strtok(comand, " ");
            if (strcmp(token, "cd") == 0) {
                if (strcmp((token = strtok(NULL, " ")), "..") == 0) {
                    if (chdir("..") == 0) {
                        show_path();
                        }
                    }
                else {
                    if (chdir(token) == 0) {
                        show_path();
                        }
                    }
                }
                break;
            if (strcmp(token, "-ls") == 0) {
                if (strcmp((token = strtok(NULL, "-")), "a") == 0) {

                    }
                printf("Olá, meu Shell está funcionando!\n");
                break;
                }
            if (strcmp(token, "") == 0) {
                }
            }
        }
    return 0;
    }
