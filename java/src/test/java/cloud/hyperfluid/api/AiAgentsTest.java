// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class AiAgentsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"budgets\":{},\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"data_sources\":[{\"data_dock_id\":\"00000000-0000-0000-0000-000000000000\",\"slug\":\"sample\"}],\"desired_state\":\"Running\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"inference\":{\"provider\":\"sample\"},\"interfaces\":[\"sample\"],\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"owner_user_id\":\"sample\",\"question_set\":[\"sample\"],\"slug\":\"sample\",\"status\":{\"phase\":\"sample\"},\"system_prompt\":\"sample\",\"tools\":[\"sample\"],\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}]");
        mock.client
                .aiAgents()
                .list(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents"),
                mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"budgets\":{},\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"data_sources\":[{\"data_dock_id\":\"00000000-0000-0000-0000-000000000000\",\"slug\":\"sample\"}],\"desired_state\":\"Running\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"inference\":{\"provider\":\"sample\"},\"interfaces\":[\"sample\"],\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"owner_user_id\":\"sample\",\"question_set\":[\"sample\"],\"slug\":\"sample\",\"status\":{\"phase\":\"sample\"},\"system_prompt\":\"sample\",\"tools\":[\"sample\"],\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .aiAgents()
                .create(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateAiAgentRequest.class,
                                "{\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"inference\":{\"provider\":\"sample\"}}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents"),
                mock.requests);
    }

    @Test
    void listCapabilities() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"capabilities\":[{\"capability\":\"sample\",\"default_enabled\":false,\"description\":\"sample\",\"name\":\"sample\",\"needs_data_source\":false,\"preamble\":\"sample\",\"tools\":[\"sample\"]}]}");
        mock.client
                .aiAgents()
                .listCapabilities(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/capabilities"),
                mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"budgets\":{},\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"data_sources\":[{\"data_dock_id\":\"00000000-0000-0000-0000-000000000000\",\"slug\":\"sample\"}],\"desired_state\":\"Running\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"inference\":{\"provider\":\"sample\"},\"interfaces\":[\"sample\"],\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"owner_user_id\":\"sample\",\"question_set\":[\"sample\"],\"slug\":\"sample\",\"status\":{\"phase\":\"sample\"},\"system_prompt\":\"sample\",\"tools\":[\"sample\"],\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .aiAgents()
                .retrieve(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void delete() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .aiAgents()
                .delete(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"budgets\":{},\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"data_sources\":[{\"data_dock_id\":\"00000000-0000-0000-0000-000000000000\",\"slug\":\"sample\"}],\"desired_state\":\"Running\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"inference\":{\"provider\":\"sample\"},\"interfaces\":[\"sample\"],\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"owner_user_id\":\"sample\",\"question_set\":[\"sample\"],\"slug\":\"sample\",\"status\":{\"phase\":\"sample\"},\"system_prompt\":\"sample\",\"tools\":[\"sample\"],\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .aiAgents()
                .update(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpdateAiAgentRequest.class, "{}"));
        assertEquals(
                List.of(
                        "PATCH"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void ask() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"answer\":\"sample\",\"session_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"}");
        mock.client
                .aiAgents()
                .ask(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.AskAiAgentRequest.class,
                                "{\"question\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/ask"),
                mock.requests);
    }

    @Test
    void listMailStats() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"enabled\":false,\"errors\":9007199254740993,\"ignored_senders\":-9007199254740993,\"received\":-9007199254740993,\"replied\":9007199254740993}");
        mock.client
                .aiAgents()
                .listMailStats(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/mail-stats"),
                mock.requests);
    }

    @Test
    void retrieveMemory() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/json", "{}");
        mock.client
                .aiAgents()
                .retrieveMemory(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/memory"),
                mock.requests);
    }

    @Test
    void listSessions() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"sessions\":[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"interface\":\"sample\",\"last_activity_at\":\"2024-03-15T10:30:45.123+02:00\",\"turns\":9007199254740993}]}");
        mock.client
                .aiAgents()
                .listSessions(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/sessions"),
                mock.requests);
    }

    @Test
    void retrieveSession() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"turns\":[{\"content\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"role\":\"sample\"}]}");
        mock.client
                .aiAgents()
                .retrieveSession(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void deleteSession() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .aiAgents()
                .deleteSession(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }
}
