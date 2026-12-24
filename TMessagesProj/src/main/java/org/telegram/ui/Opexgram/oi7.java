package org.telegram.ui.Opexgram;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public abstract class oi7 {
    public static final hf3 a = new hf3((byte) 5);

    public static pj1 a(oj1 oj1Var, boolean z) {
        int oldSize = oj1Var.getOldListSize();
        int newSize = oj1Var.getNewListSize();
        ArrayList snakes = new ArrayList();
        ArrayList stack = new ArrayList();
        rj1 range = new rj1();
        range.a = 0;
        range.b = oldSize;
        range.c = 0;
        range.d = newSize;
        stack.add(range);
        int max = oldSize + newSize + Math.abs(oldSize - newSize);
        int[] forward = new int[max * 2];
        int[] backward = new int[max * 2];
        ArrayList rangePool = new ArrayList();
        while (!stack.isEmpty()) {
            rj1 range2 = (rj1) nv1.h(1, stack);
            int oldStart = range2.a;
            int oldEnd = range2.b;
            int newStart = range2.c;
            int newEnd = range2.d;
            int oldSize2 = oldEnd - oldStart;
            int newSize2 = newEnd - newStart;
            sj1 snake = null;
            if (oldSize2 >= 1 && newSize2 >= 1) {
                int diff = oldSize2 - newSize2;
                int max2 = oldSize2 + newSize2 + 1;
                int middle = max2 / 2;
                int dLimit = middle + 1;
                Arrays.fill(forward, max - dLimit, max + dLimit, 0);
                Arrays.fill(backward, (max - dLimit) + diff, (max + dLimit) + diff, oldSize2);
                boolean checkForSnake = (diff % 2) != 0;
                int d = 0;
                while (d < dLimit) {
                    boolean found = false;
                    for (int k = -d; k <= d; k += 2) {
                        int x;
                        boolean removal;
                        if (k == -d || (k != d && forward[max + k - 1] < forward[max + k + 1])) {
                            x = forward[max + k + 1];
                            removal = false;
                        } else {
                            x = forward[max + k - 1] + 1;
                            removal = true;
                        }
                        int y = x - k;
                        while (x < oldSize2 && y < newSize2 && oj1Var.areItemsTheSame(oldStart + x, newStart + y)) {
                            x++;
                            y++;
                        }
                        forward[max + k] = x;
                        if (checkForSnake && k >= diff - d + 1 && k <= diff + d - 1) {
                            int bx = backward[max + k];
                            if (x >= bx) {
                                snake = new sj1();
                                snake.a = bx;
                                snake.b = bx - k;
                                snake.c = x - bx;
                                snake.d = removal;
                                snake.e = false;
                                found = true;
                                break;
                            }
                        }
                    }
                    if (found) {
                        break;
                    }
                    for (int k = -d; k <= d; k += 2) {
                        int diag = k + diff;
                        int x;
                        boolean reverseFlag;
                        if (k == d || (k != -d && backward[max + diag - 1] < backward[max + diag + 1])) {
                            x = backward[max + diag - 1];
                            reverseFlag = false;
                        } else {
                            x = backward[max + diag + 1] - 1;
                            reverseFlag = true;
                        }
                        int y = x - diag;
                        while (x > 0 && y > 0 && oj1Var.areItemsTheSame(oldStart + x - 1, newStart + y - 1)) {
                            x--;
                            y--;
                        }
                        backward[max + diag] = x;
                        if (!checkForSnake && diag >= -d && diag <= d) {
                            int fx = forward[max + diag];
                            if (fx >= x) {
                                snake = new sj1();
                                snake.a = x;
                                snake.b = x - diag;
                                snake.c = fx - x;
                                snake.d = reverseFlag;
                                snake.e = true;
                                found = true;
                                break;
                            }
                        }
                    }
                    if (found) {
                        break;
                    }
                    d++;
                }
                if (snake == null) {
                    le6.f("DiffUtil hit an unexpected case while trying to calculate the optimal path. Please make sure your data is not changing during the diff calculation.");
                    return null;
                }
            }
            if (snake != null) {
                if (snake.c > 0) {
                    snakes.add(snake);
                }
                snake.a += range2.a;
                snake.b += range2.c;
                rj1 newRange;
                if (rangePool.isEmpty()) {
                    newRange = new rj1();
                } else {
                    newRange = (rj1) nv1.h(1, rangePool);
                }
                newRange.a = range2.a;
                newRange.c = range2.c;
                if (snake.e) {
                    newRange.b = snake.a;
                    newRange.d = snake.b;
                } else if (snake.d) {
                    newRange.b = snake.a - 1;
                    newRange.d = snake.b;
                } else {
                    newRange.b = snake.a;
                    newRange.d = snake.b - 1;
                }
                stack.add(newRange);
                if (snake.e) {
                    if (snake.d) {
                        range2.a = snake.a + snake.c + 1;
                        range2.c = snake.b + snake.c;
                    } else {
                        range2.a = snake.a + snake.c;
                        range2.c = snake.b + snake.c + 1;
                    }
                } else {
                    range2.a = snake.a + snake.c;
                    range2.c = snake.b + snake.c;
                }
                stack.add(range2);
            } else {
                rangePool.add(range2);
            }
        }
        Collections.sort(snakes, a);
        return new pj1(oj1Var, snakes, forward, backward, z);
    }
}
