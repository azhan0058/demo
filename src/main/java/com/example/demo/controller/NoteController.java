@RestController
@RequestMapping("/note")
public class NoteController {

    @Autowired
    private UserDataService service;

    @GetMapping("/{userId}")
    public List<Note> getNotes(@PathVariable String userId) {
        return service.getNotes(userId);
    }

    @PostMapping("/{userId}")
    public UserData addNote(@PathVariable String userId, @RequestBody Note note) {
        return service.addNote(userId, note);
    }

    @PatchMapping("/{userId}/{noteId}")
    public UserData updateNote(
            @PathVariable String userId,
            @PathVariable String noteId,
            @RequestBody Map<String, String> body) {

        return service.updateNote(userId, noteId, body.get("newText"));
    }

    @DeleteMapping("/{userId}/{noteId}")
    public UserData deleteNote(
            @PathVariable String userId,
            @PathVariable String noteId) {

        return service.deleteNote(userId, noteId);
    }
}