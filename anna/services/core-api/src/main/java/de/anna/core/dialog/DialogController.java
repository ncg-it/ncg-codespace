package de.anna.core.dialog;

import de.anna.core.voice.VoiceAdapterException;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/dialog")
class DialogController {

    private final DialogService dialogService;

    DialogController(DialogService dialogService) {
        this.dialogService = dialogService;
    }

    @PostMapping("/turns")
    DialogTurnResponse createTurn(@Valid @RequestBody DialogTurnRequest request) {
        return dialogService.handle(request);
    }

    @ExceptionHandler(VoiceAdapterException.class)
    ProblemDetail voiceUnavailable(VoiceAdapterException e) {
        ProblemDetail problem = ProblemDetail.forStatus(HttpStatus.SERVICE_UNAVAILABLE);
        problem.setTitle("Sprachdienst vorübergehend nicht erreichbar");
        return problem;
    }
}
