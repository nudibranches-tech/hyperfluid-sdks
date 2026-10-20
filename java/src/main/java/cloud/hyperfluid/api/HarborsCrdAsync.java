// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateHarborCrdRequestBody;
import cloud.hyperfluid.models.Harbor;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code harbors.crd} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class HarborsCrdAsync {
    private final HarborsCrd sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public HarborsCrdAsync(HarborsCrd sync) {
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
     * {@code POST /api/v1/organizations/{organization_id}/harbors/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createHarborCrdRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<Harbor> create(
            final UUID organizationId,
            final CreateHarborCrdRequestBody createHarborCrdRequestBody) {
        return create(organizationId, createHarborCrdRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createHarborCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Harbor> create(
            final UUID organizationId,
            final CreateHarborCrdRequestBody createHarborCrdRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(organizationId, createHarborCrdRequestBody, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/harbors/crd/{harbor_slug}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborSlug the {@code harbor_slug} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(final UUID organizationId, final String harborSlug) {
        return delete(organizationId, harborSlug, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/harbors/crd/{harbor_slug}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborSlug the {@code harbor_slug} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId,
            final String harborSlug,
            final RequestOptions requestOptions) {
        return sync.exchangeDelete(organizationId, harborSlug, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code POST /api/v1/organizations/{organization_id}/harbors/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createHarborCrdRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Harbor>> create(
                final UUID organizationId,
                final CreateHarborCrdRequestBody createHarborCrdRequestBody) {
            return create(organizationId, createHarborCrdRequestBody, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/harbors/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createHarborCrdRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Harbor>> create(
                final UUID organizationId,
                final CreateHarborCrdRequestBody createHarborCrdRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(organizationId, createHarborCrdRequestBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/harbors/crd/{harbor_slug}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborSlug the {@code harbor_slug} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId, final String harborSlug) {
            return delete(organizationId, harborSlug, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/harbors/crd/{harbor_slug}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborSlug the {@code harbor_slug} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId,
                final String harborSlug,
                final RequestOptions requestOptions) {
            return sync.exchangeDelete(organizationId, harborSlug, requestOptions).sendRawAsync();
        }
    }
}
