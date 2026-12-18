#include "../include/operations.h"
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <stddef.h>
#include <unistd.h>

extern char* readLine() {
    size_t  capacity = 16;
    size_t  size = 0;
    char*   text = malloc(capacity);
    if (!text) return NULL;
    int     c;
    while ((c = getchar()) != '\n' && c != EOF) {
        if (size + 1 >= capacity) {
            size_t      new_capacity = 2 * capacity;
            char*       temp_text = realloc(text, new_capacity);
            if (!temp_text) {
                free(text);
                return NULL;
            }
            capacity = new_capacity;
            text = temp_text;
            }
        text[size++] = (char)c;
        }
    if (c == '\n' || c == EOF) {
        text[size] = '\0';
        }
    return text;
    }
extern int show_path() {
    char    path[512];
    if (getcwd(path, sizeof(path)) != NULL) {
        char    *current_path = strcat(path, " > ");
        if (write(STDOUT_FILENO, path, strlen(current_path)) < 1) {
            return -1;
            }
        }
    }