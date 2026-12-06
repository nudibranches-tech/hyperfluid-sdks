// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class LlmTokenBudgetsBudgetsLimitsTest {

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"limits\":[{\"budget_window\":\"month\",\"limit_tokens\":-9007199254740993,\"scope\":\"sample\"}]}");
        mock.client
                .llmTokenBudgets()
                .budgets()
                .limits()
                .retrieve(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/budgets/limits"),
                mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"limits\":[{\"budget_window\":\"month\",\"limit_tokens\":-9007199254740993,\"scope\":\"sample\"}]}");
        mock.client
                .llmTokenBudgets()
                .budgets()
                .limits()
                .update(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.SetSelfLimitsRequest.class,
                                "{\"limits\":[{\"budget_window\":\"month\",\"limit_tokens\":9007199254740993,\"scope\":\"sample\"}]}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/budgets/limits"),
                mock.requests);
    }
}
