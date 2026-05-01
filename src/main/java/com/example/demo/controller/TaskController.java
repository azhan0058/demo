@RestController
@RequestMapping("/task")
public class TaskController {

    @Autowired
    private UserDataService service;

    @GetMapping("/{userId}")
    public List<Task> getTasks(@PathVariable String userId) {
        return service.getTasks(userId);
    }

    @PostMapping("/{userId}")
    public UserData addTask(@PathVariable String userId, @RequestBody Task task) {
        return service.addTask(userId, task);
    }

    @PatchMapping("/{userId}/{taskId}")
    public UserData updateTask(
            @PathVariable String userId,
            @PathVariable String taskId,
            @RequestBody Map<String, Boolean> body) {

        return service.updateTask(userId, taskId, body.get("done"));
    }

    @DeleteMapping("/{userId}/{taskId}")
    public UserData deleteTask(
            @PathVariable String userId,
            @PathVariable String taskId) {

        return service.deleteTask(userId, taskId);
    }
}