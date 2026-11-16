// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class AiAgentsChannelsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"allow_platform_tools\":false,\"discord\":{\"state\":{\"configured\":false,\"settled\":false}},\"matrix\":{\"relogin_pending\":false,\"relogin_required\":true,\"state\":{\"configured\":false,\"settled\":false}},\"slack\":{\"state\":{\"configured\":false,\"settled\":true}}}");
        mock.client
                .aiAgents()
                .channels()
                .list(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/channels"),
                mock.requests);
    }

    @Test
    void updateDiscord() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"allow_platform_tools\":false,\"discord\":{\"state\":{\"configured\":false,\"settled\":false}},\"matrix\":{\"relogin_pending\":false,\"relogin_required\":true,\"state\":{\"configured\":false,\"settled\":false}},\"slack\":{\"state\":{\"configured\":false,\"settled\":true}}}");
        mock.client
                .aiAgents()
                .channels()
                .updateDiscord(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.AiAgentDiscordChannelConfig.class, "{}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/channels/discord"),
                mock.requests);
    }

    @Test
    void deleteDiscord() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"allow_platform_tools\":false,\"discord\":{\"state\":{\"configured\":false,\"settled\":false}},\"matrix\":{\"relogin_pending\":false,\"relogin_required\":true,\"state\":{\"configured\":false,\"settled\":false}},\"slack\":{\"state\":{\"configured\":false,\"settled\":true}}}");
        mock.client
                .aiAgents()
                .channels()
                .deleteDiscord(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/channels/discord"),
                mock.requests);
    }
}
