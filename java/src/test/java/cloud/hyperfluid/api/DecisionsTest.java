// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class DecisionsTest {

    @Test
    void decideModelServing() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"answers\":[{\"index\":-2147483648,\"options\":[{\"label\":\"sample\",\"probability\":12345.6789012345}],\"type\":\"score\"}],\"id\":\"sample\",\"model\":\"sample\",\"object\":\"sample\",\"usage\":{\"decisions\":2147483647,\"prompt_tokens\":-9007199254740993}}");
        mock.client
                .decisions()
                .decideModelServing(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "name",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.DecisionRequest.class,
                                "{\"questions\":[{\"question\":\"sample\",\"type\":\"noul\"}],\"state\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/model-servings/name/decisions"),
                mock.requests);
    }

    @Test
    void decideSharedModel() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"answers\":[{\"index\":-2147483648,\"options\":[{\"label\":\"sample\",\"probability\":12345.6789012345}],\"type\":\"score\"}],\"id\":\"sample\",\"model\":\"sample\",\"object\":\"sample\",\"usage\":{\"decisions\":2147483647,\"prompt_tokens\":-9007199254740993}}");
        mock.client
                .decisions()
                .decideSharedModel(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "name",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.DecisionRequest.class,
                                "{\"questions\":[{\"question\":\"sample\",\"type\":\"noul\"}],\"state\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/shared-models/name/decisions"),
                mock.requests);
    }
}
