package org.example.user;

import org.example.records.PersonalRecord;
import org.example.user.UserService.PersonalRecordDto;
import org.example.user.UserService.PersonalRecordEntryDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) { this.userService = userService; }

    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        return ResponseEntity.ok(userService.createUser(user));
    }

    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(@PathVariable Long id) {
        return userService.getUser(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/{id}/personal-records")
    public ResponseEntity<User> addPersonalRecord(@PathVariable Long id, @RequestBody PersonalRecordDto dto) {
        return ResponseEntity.ok(userService.addPersonalRecord(id, dto));
    }

    @PostMapping("/{id}/personal-records/{recordId}/entries")
    public ResponseEntity<PersonalRecord> addEntry(@PathVariable Long recordId, @RequestBody PersonalRecordEntryDto dto) {
        var pr = userService.addEntryToRecord(recordId, dto.value(), dto.reps(), dto.date());
        return ResponseEntity.ok(pr);
    }

    @PutMapping("/{id}/personal-records")
    public ResponseEntity<User> updatePersonalRecord(@PathVariable Long id, @RequestBody PersonalRecordDto dto) {
        return ResponseEntity.ok(userService.addOrUpdatePersonalRecord(id, dto));
    }
}
