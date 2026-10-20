// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class LlmCreditsBudgetsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"budgets\":[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"limit_micro_credits\":9007199254740993,\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"set_by\":\"platform\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"window\":\"daily\"}]}");
        mock.client
                .llmCredits()
                .budgets()
                .list(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/credits/budgets"),
                mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"limit_micro_credits\":9007199254740993,\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"set_by\":\"platform\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"window\":\"rolling4h\"}");
        mock.client
                .llmCredits()
                .budgets()
                .update(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.SetKeyBudgetBody.class,
                                "{\"api_key_id\":\"00000000-0000-0000-0000-000000000000\",\"credits\":9007199254740993,\"window\":\"monthly\"}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/credits/budgets"),
                mock.requests);
    }

    @Test
    void delete() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .llmCredits()
                .budgets()
                .delete(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/credits/budgets/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }
}
