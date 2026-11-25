// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class ImageTrustTest {

    @Test
    void createDigest() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"signatures\":[{\"digest\":\"sample\",\"signed\":false,\"signers\":[\"sample\"]}]}");
        mock.client
                .imageTrust()
                .createDigest(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.DigestSignaturesRequest.class,
                                "{\"digests\":[\"sample\"]}"));
        assertEquals(
                List.of(
                        "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/image-trust/digests"),
                mock.requests);
    }
}
