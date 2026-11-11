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
                        "{\"answers\":{\"alpha\":{\"type\":\"choice\",\"choice\":\"sample\",\"confidence\":0.1,\"probabilities\":{\"alpha\":0.1}}},\"model\":\"sample\",\"usage\":{\"input_tokens\":-9007199254740993,\"output_tokens\":-9007199254740993}}");
        mock.client
                .decisions()
                .decideModelServing(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "name",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.SystemOneRequest.class,
                                "{\"questions\":{\"alpha\":{\"type\":\"choice\"}},\"state\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}}"));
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
                        "{\"answers\":{\"alpha\":{\"type\":\"choice\",\"choice\":\"sample\",\"confidence\":0.1,\"probabilities\":{\"alpha\":0.1}}},\"model\":\"sample\",\"usage\":{\"input_tokens\":-9007199254740993,\"output_tokens\":-9007199254740993}}");
        mock.client
                .decisions()
                .decideSharedModel(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "name",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.SystemOneRequest.class,
                                "{\"questions\":{\"alpha\":{\"type\":\"choice\"}},\"state\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/shared-models/name/decisions"),
                mock.requests);
    }
}
