// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ApplyManifestsRequest;
import cloud.hyperfluid.models.ApplyManifestsResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code manifests} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class ManifestsAsync {
    private final Manifests sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public ManifestsAsync(Manifests sync) {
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
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/manifests/apply}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param applyManifestsRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<ApplyManifestsResponse> apply(
            final UUID organizationId,
            final UUID harborId,
            final ApplyManifestsRequest applyManifestsRequest) {
        return apply(
                organizationId,
                harborId,
                applyManifestsRequest,
                ManifestsApplyOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/manifests/apply}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param applyManifestsRequest the request body
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ApplyManifestsResponse> apply(
            final UUID organizationId,
            final UUID harborId,
            final ApplyManifestsRequest applyManifestsRequest,
            final ManifestsApplyOptions options) {
        return apply(
                organizationId, harborId, applyManifestsRequest, options, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/manifests/apply}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param applyManifestsRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ApplyManifestsResponse> apply(
            final UUID organizationId,
            final UUID harborId,
            final ApplyManifestsRequest applyManifestsRequest,
            final RequestOptions requestOptions) {
        return apply(
                organizationId,
                harborId,
                applyManifestsRequest,
                ManifestsApplyOptions.none(),
                requestOptions);
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/manifests/apply}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param applyManifestsRequest the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ApplyManifestsResponse> apply(
            final UUID organizationId,
            final UUID harborId,
            final ApplyManifestsRequest applyManifestsRequest,
            final ManifestsApplyOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeApply(
                        organizationId, harborId, applyManifestsRequest, options, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/manifests/apply}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param applyManifestsRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ApplyManifestsResponse>> apply(
                final UUID organizationId,
                final UUID harborId,
                final ApplyManifestsRequest applyManifestsRequest) {
            return apply(
                    organizationId,
                    harborId,
                    applyManifestsRequest,
                    ManifestsApplyOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/manifests/apply}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param applyManifestsRequest the request body
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ApplyManifestsResponse>> apply(
                final UUID organizationId,
                final UUID harborId,
                final ApplyManifestsRequest applyManifestsRequest,
                final ManifestsApplyOptions options) {
            return apply(
                    organizationId,
                    harborId,
                    applyManifestsRequest,
                    options,
                    RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/manifests/apply}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param applyManifestsRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ApplyManifestsResponse>> apply(
                final UUID organizationId,
                final UUID harborId,
                final ApplyManifestsRequest applyManifestsRequest,
                final RequestOptions requestOptions) {
            return apply(
                    organizationId,
                    harborId,
                    applyManifestsRequest,
                    ManifestsApplyOptions.none(),
                    requestOptions);
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/manifests/apply}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param applyManifestsRequest the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ApplyManifestsResponse>> apply(
                final UUID organizationId,
                final UUID harborId,
                final ApplyManifestsRequest applyManifestsRequest,
                final ManifestsApplyOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeApply(
                            organizationId,
                            harborId,
                            applyManifestsRequest,
                            options,
                            requestOptions)
                    .sendRawAsync();
        }
    }
}
