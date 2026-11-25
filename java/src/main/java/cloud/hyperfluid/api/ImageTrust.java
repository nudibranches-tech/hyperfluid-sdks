// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.DigestSignaturesRequest;
import cloud.hyperfluid.models.DigestSignaturesResponse;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code image_trust} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class ImageTrust {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public ImageTrust(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();
    }

    /**
     * The same operations, returning the status and headers along with the body.
     *
     * @return the operations
     */
    public WithRawResponse withRawResponse() {
        return withRawResponse;
    }

    /**
     * Whether each digest is signed by a signer trusted for the organization, and by whom.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param digestSignaturesRequest the request body
     * @return the response body
     */
    public DigestSignaturesResponse createDigest(
            final UUID organizationId, final DigestSignaturesRequest digestSignaturesRequest) {
        return createDigest(organizationId, digestSignaturesRequest, RequestOptions.none());
    }

    /**
     * Whether each digest is signed by a signer trusted for the organization, and by whom.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param digestSignaturesRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public DigestSignaturesResponse createDigest(
            final UUID organizationId,
            final DigestSignaturesRequest digestSignaturesRequest,
            final RequestOptions requestOptions) {
        return exchangeCreateDigest(organizationId, digestSignaturesRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<DigestSignaturesResponse> exchangeCreateDigest(
            final UUID organizationId,
            final DigestSignaturesRequest digestSignaturesRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(digestSignaturesRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/orgs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("image-trust/digests")
                        .build();
        return client.call("POST", url)
                .json(digestSignaturesRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403")
                .options(requestOptions)
                .returning(DigestSignaturesResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Whether each digest is signed by a signer trusted for the organization, and by whom.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param digestSignaturesRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<DigestSignaturesResponse> createDigest(
                final UUID organizationId, final DigestSignaturesRequest digestSignaturesRequest) {
            return createDigest(organizationId, digestSignaturesRequest, RequestOptions.none());
        }

        /**
         * Whether each digest is signed by a signer trusted for the organization, and by whom.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param digestSignaturesRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<DigestSignaturesResponse> createDigest(
                final UUID organizationId,
                final DigestSignaturesRequest digestSignaturesRequest,
                final RequestOptions requestOptions) {
            return ImageTrust.this
                    .exchangeCreateDigest(organizationId, digestSignaturesRequest, requestOptions)
                    .sendRaw();
        }
    }
}
