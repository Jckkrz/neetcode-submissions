class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Deque<Integer> stack = new ArrayDeque<>();

        for(int i = 0; i < asteroids.length; i++){
        boolean alive = true;

        while (alive && !stack.isEmpty()
                && stack.peek() > 0 && asteroids[i] < 0) {

            if (stack.peek() < -asteroids[i]) {
                stack.pop();
            }
            else if (stack.peek() == -asteroids[i]) {
                stack.pop();
             alive = false;
            }
          else {
             alive = false;
          }
}

if (alive) {
    stack.push(asteroids[i]);
}
        }

        int[] result = new int[stack.size()];

        for(int i = stack.size() - 1; i >= 0; i--){
            result[i] = stack.pop();
        }

        return result;
    }
}