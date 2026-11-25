// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.DigestSignaturesRequest;
import cloud.hyperfluid.models.DigestSignaturesResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code image_trust} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class ImageTrustAsync {
    private final ImageTrust sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public ImageTrustAsync(ImageTrust sync) {
        this.sync = sync;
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
     * @return the response body, once received
     */
    public CompletableFuture<DigestSignaturesResponse> createDigest(
            final UUID organizationId, final DigestSignaturesRequest digestSignaturesRequest) {
        return createDigest(organizationId, digestSignaturesRequest, RequestOptions.none());
    }

    /**
     * Whether each digest is signed by a signer trusted for the organization, and by whom.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param digestSignaturesRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<DigestSignaturesResponse> createDigest(
            final UUID organizationId,
            final DigestSignaturesRequest digestSignaturesRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateDigest(organizationId, digestSignaturesRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Whether each digest is signed by a signer trusted for the organization, and by whom.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param digestSignaturesRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DigestSignaturesResponse>> createDigest(
                final UUID organizationId, final DigestSignaturesRequest digestSignaturesRequest) {
            return createDigest(organizationId, digestSignaturesRequest, RequestOptions.none());
        }

        /**
         * Whether each digest is signed by a signer trusted for the organization, and by whom.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param digestSignaturesRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DigestSignaturesResponse>> createDigest(
                final UUID organizationId,
                final DigestSignaturesRequest digestSignaturesRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateDigest(
                            organizationId, digestSignaturesRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
