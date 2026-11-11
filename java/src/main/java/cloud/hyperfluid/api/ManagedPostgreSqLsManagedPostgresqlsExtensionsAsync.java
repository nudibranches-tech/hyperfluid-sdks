// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ManagedPostgresqlExtensionsResponse;
import cloud.hyperfluid.models.SetManagedPostgresqlExtensionsRequestBody;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code managed_postgre_sq_ls.managed_postgresqls.extensions} operations, without blocking:
 * each method returns a {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class ManagedPostgreSqLsManagedPostgresqlsExtensionsAsync {
    private final ManagedPostgreSqLsManagedPostgresqlsExtensions sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public ManagedPostgreSqLsManagedPostgresqlsExtensionsAsync(
            ManagedPostgreSqLsManagedPostgresqlsExtensions sync) {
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
     * {@code GET
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/extensions}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ManagedPostgresqlExtensionsResponse> list(
            final UUID organizationId, final UUID instanceId) {
        return list(organizationId, instanceId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/extensions}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ManagedPostgresqlExtensionsResponse> list(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, instanceId, requestOptions).sendAsync();
    }

    /**
     * {@code PUT
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/extensions}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param setManagedPostgresqlExtensionsRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> update(
            final UUID organizationId,
            final UUID instanceId,
            final SetManagedPostgresqlExtensionsRequestBody
                    setManagedPostgresqlExtensionsRequestBody) {
        return update(
                organizationId,
                instanceId,
                setManagedPostgresqlExtensionsRequestBody,
                RequestOptions.none());
    }

    /**
     * {@code PUT
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/extensions}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param setManagedPostgresqlExtensionsRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> update(
            final UUID organizationId,
            final UUID instanceId,
            final SetManagedPostgresqlExtensionsRequestBody
                    setManagedPostgresqlExtensionsRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(
                        organizationId,
                        instanceId,
                        setManagedPostgresqlExtensionsRequestBody,
                        requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/extensions}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedPostgresqlExtensionsResponse>> list(
                final UUID organizationId, final UUID instanceId) {
            return list(organizationId, instanceId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/extensions}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedPostgresqlExtensionsResponse>> list(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, instanceId, requestOptions).sendRawAsync();
        }

        /**
         * {@code PUT
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/extensions}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param setManagedPostgresqlExtensionsRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> update(
                final UUID organizationId,
                final UUID instanceId,
                final SetManagedPostgresqlExtensionsRequestBody
                        setManagedPostgresqlExtensionsRequestBody) {
            return update(
                    organizationId,
                    instanceId,
                    setManagedPostgresqlExtensionsRequestBody,
                    RequestOptions.none());
        }

        /**
         * {@code PUT
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/extensions}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param setManagedPostgresqlExtensionsRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> update(
                final UUID organizationId,
                final UUID instanceId,
                final SetManagedPostgresqlExtensionsRequestBody
                        setManagedPostgresqlExtensionsRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(
                            organizationId,
                            instanceId,
                            setManagedPostgresqlExtensionsRequestBody,
                            requestOptions)
                    .sendRawAsync();
        }
    }
}
