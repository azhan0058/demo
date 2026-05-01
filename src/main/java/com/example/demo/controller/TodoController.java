@RestController
@RequestMapping("/todo")
public class TodoController {

    @Autowired
    private UserDataService service;

    @GetMapping("/{userId}")
    public List<Todo> getTodo(@PathVariable String userId) {
        return service.getTodos(userId);
    }

    @PostMapping("/{userId}")
    public UserData addTodo(@PathVariable String userId, @RequestBody Todo todo) {
        return service.addTodo(userId, todo);
    }

    @PatchMapping("/{userId}/{todoId}")
    public UserData updateTodo(
            @PathVariable String userId,
            @PathVariable String todoId,
            @RequestBody Map<String, Boolean> body) {

        return service.updateTodo(userId, todoId, body.get("status"));
    }

    @DeleteMapping("/{userId}/{todoId}")
    public UserData deleteTodo(
            @PathVariable String userId,
            @PathVariable String todoId) {

        return service.deleteTodo(userId, todoId);
    }
}