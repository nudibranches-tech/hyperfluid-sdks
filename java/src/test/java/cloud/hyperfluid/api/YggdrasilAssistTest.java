// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class YggdrasilAssistTest {

    @Test
    void createAnswer() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/json", "{\"answer\":\"sample\"}");
        mock.client
                .yggdrasil()
                .assist()
                .createAnswer(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.DraftQuestionRequest.class,
                                "{\"question\":\"sample\",\"sentence\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/assist/answers"),
                mock.requests);
    }

    @Test
    void createDraft() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "text/event-stream",
                        "data:"
                            + " {\"type\":\"capability\",\"purpose\":\"sample\",\"slug\":\"sample\",\"title\":\"sample\"}\n\n");
        try (var stream =
                mock.client
                        .yggdrasil()
                        .assist()
                        .createDraft(
                                java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                                java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                                PerseidMock.decode(
                                        cloud.hyperfluid.models.DraftRequest.class,
                                        "{\"sentence\":\"sample\"}"))) {
            stream.forEach(event -> {});
        }
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/assist/drafts"),
                mock.requests);
    }
}
