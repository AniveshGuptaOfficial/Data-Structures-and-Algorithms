import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Deque;
import java.util.List;
import java.util.Queue;

public class JobSelectionBranchAndBound {
    static class Job {
        int id;
        int deadline;
        int penalty;

        Job(int id, int deadline, int penalty) {
            this.id = id;
            this.deadline = deadline;
            this.penalty = penalty;
        }
    }

    static class Node {
        int level; // next job index to consider
        int penaltySoFar;
        int maxDeadlineUsed;
        int jobsSelected;
        List<Integer> selectedIds;

        Node(int level, int penaltySoFar, int maxDeadlineUsed, int jobsSelected, List<Integer> selectedIds) {
            this.level = level;
            this.penaltySoFar = penaltySoFar;
            this.maxDeadlineUsed = maxDeadlineUsed;
            this.jobsSelected = jobsSelected;
            this.selectedIds = selectedIds;
        }
    }

    // Lower bound on total penalty if we start from this node
    static int lowerBound(Node node, Job[] jobs) {
        return node.penaltySoFar;
    }

    static void solve(Job[] jobs, boolean useLifo) {
        int n = jobs.length;
        int bestPenalty = Integer.MAX_VALUE;
        List<Integer> bestJobs = new ArrayList<>();

        Node root = new Node(0, 0, 0, 0, new ArrayList<>());
        Deque<Node> stack = new ArrayDeque<>();
        Queue<Node> queue = new ArrayDeque<>();

        if (useLifo) {
            stack.push(root);
        } else {
            queue.add(root);
        }

        while (useLifo ? !stack.isEmpty() : !queue.isEmpty()) {
            Node curr = useLifo ? stack.pop() : queue.poll();
            if (lowerBound(curr, jobs) >= bestPenalty) {
                continue;
            }
            if (curr.level == n) {
                if (curr.penaltySoFar < bestPenalty) {
                    bestPenalty = curr.penaltySoFar;
                    bestJobs = curr.selectedIds;
                }
                continue;
            }

            Job job = jobs[curr.level];

            // Branch 1: Include job (if feasible with deadlines)
            int nextDeadline = Math.max(curr.maxDeadlineUsed, job.deadline);
            if (curr.jobsSelected + 1 <= nextDeadline) {
                List<Integer> included = new ArrayList<>(curr.selectedIds);
                included.add(job.id);
                Node includeNode = new Node(curr.level + 1, curr.penaltySoFar, nextDeadline,
                        curr.jobsSelected + 1, included);
                if (includeNode.penaltySoFar < bestPenalty) {
                    if (useLifo) {
                        stack.push(includeNode);
                    } else {
                        queue.add(includeNode);
                    }
                }
            }

            // Branch 2: Exclude job (incur its penalty)
            Node excludeNode = new Node(curr.level + 1, curr.penaltySoFar + job.penalty, curr.maxDeadlineUsed,
                    curr.jobsSelected, new ArrayList<>(curr.selectedIds));
            if (excludeNode.penaltySoFar < bestPenalty) {
                if (useLifo) {
                    stack.push(excludeNode);
                } else {
                    queue.add(excludeNode);
                }
            }
        }

        System.out.println((useLifo ? "LIFO-BB" : "FIFO-BB") + " Job Selection:");
        System.out.println("  Selected job IDs: " + bestJobs);
        System.out.println("  Minimum penalty : " + bestPenalty);
    }

    public static void main(String[] args) {
        Job[] jobs = {
                new Job(1, 2, 5),
                new Job(2, 1, 10),
                new Job(3, 2, 6),
                new Job(4, 1, 3)
        };

        Arrays.sort(jobs, Comparator.comparingInt(j -> j.deadline));

        solve(jobs, true);  // LIFO Branch & Bound
        solve(jobs, false); // FIFO Branch & Bound
    }
}
