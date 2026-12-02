// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ContainerAppArgocdResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code argo_cd} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class ArgoCdAsync {
    private final ArgoCd sync;
    private final WithRawResponse withRawResponse;

    private final ArgoCdApplicationsAsync applications;

    private final ArgoCdConnectionAsync connection;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public ArgoCdAsync(ArgoCd sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.applications = new ArgoCdApplicationsAsync(sync.applications());

        this.connection = new ArgoCdConnectionAsync(sync.connection());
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
     * The {@code applications} operations.
     *
     * @return the operations
     */
    public ArgoCdApplicationsAsync applications() {
        return applications;
    }

    /**
     * The {@code connection} operations.
     *
     * @return the operations
     */
    public ArgoCdConnectionAsync connection() {
        return connection;
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/argocd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ContainerAppArgocdResponse> retrieve(
            final UUID organizationId, final UUID appId) {
        return retrieve(organizationId, appId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/argocd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ContainerAppArgocdResponse> retrieve(
            final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, appId, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code applications} operations.
         *
         * @return the operations
         */
        public ArgoCdApplicationsAsync.WithRawResponse applications() {
            return ArgoCdAsync.this.applications.withRawResponse();
        }

        /**
         * The {@code connection} operations.
         *
         * @return the operations
         */
        public ArgoCdConnectionAsync.WithRawResponse connection() {
            return ArgoCdAsync.this.connection.withRawResponse();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/argocd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ContainerAppArgocdResponse>> retrieve(
                final UUID organizationId, final UUID appId) {
            return retrieve(organizationId, appId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/container-apps/{app_id}/argocd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ContainerAppArgocdResponse>> retrieve(
                final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, appId, requestOptions).sendRawAsync();
        }
    }
}
