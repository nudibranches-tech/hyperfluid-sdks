// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class AiAgentsChannelsSlackTest {

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"allow_platform_tools\":false,\"discord\":{\"state\":{\"configured\":false,\"settled\":false}},\"matrix\":{\"relogin_pending\":false,\"relogin_required\":true,\"state\":{\"configured\":false,\"settled\":false}},\"slack\":{\"state\":{\"configured\":false,\"settled\":true}}}");
        mock.client
                .aiAgents()
                .channels()
                .slack()
                .update(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.AiAgentSlackChannelConfig.class, "{}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/channels/slack"),
                mock.requests);
    }

    @Test
    void delete() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"allow_platform_tools\":false,\"discord\":{\"state\":{\"configured\":false,\"settled\":false}},\"matrix\":{\"relogin_pending\":false,\"relogin_required\":true,\"state\":{\"configured\":false,\"settled\":false}},\"slack\":{\"state\":{\"configured\":false,\"settled\":true}}}");
        mock.client
                .aiAgents()
                .channels()
                .slack()
                .delete(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/channels/slack"),
                mock.requests);
    }

    @Test
    void retrieveManifest() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"app_token_scope\":\"sample\",\"manifest\":\"sample\",\"notes\":[\"sample\"]}");
        mock.client
                .aiAgents()
                .channels()
                .slack()
                .retrieveManifest(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/channels/slack/manifest"),
                mock.requests);
    }
}
