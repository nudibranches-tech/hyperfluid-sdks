// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ManagedPostgresqlCrdSpecResponse;
import cloud.hyperfluid.models.ManagedPostgresqlResponse;
import cloud.hyperfluid.models.PatchManagedPostgresqlCrdRequestBody;
import cloud.hyperfluid.streaming.EventStream;
import cloud.hyperfluid.streaming.SseEvent;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code managed_postgre_sq_ls.managed_postgresqls} operations, without blocking: each method
 * returns a {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class ManagedPostgreSqLsManagedPostgresqlsAsync {
    private final ManagedPostgreSqLsManagedPostgresqls sync;
    private final WithRawResponse withRawResponse;

    private final ManagedPostgreSqLsManagedPostgresqlsExtensionsAsync extensions;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public ManagedPostgreSqLsManagedPostgresqlsAsync(ManagedPostgreSqLsManagedPostgresqls sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.extensions =
                new ManagedPostgreSqLsManagedPostgresqlsExtensionsAsync(sync.extensions());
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
     * The {@code extensions} operations.
     *
     * @return the operations
     */
    public ManagedPostgreSqLsManagedPostgresqlsExtensionsAsync extensions() {
        return extensions;
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ManagedPostgresqlResponse> retrieve(
            final UUID organizationId, final UUID instanceId) {
        return retrieve(organizationId, instanceId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ManagedPostgresqlResponse> retrieve(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, instanceId, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ManagedPostgresqlCrdSpecResponse> retrieveCrd(
            final UUID organizationId, final UUID instanceId) {
        return retrieveCrd(organizationId, instanceId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ManagedPostgresqlCrdSpecResponse> retrieveCrd(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveCrd(organizationId, instanceId, requestOptions).sendAsync();
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteCrd(final UUID organizationId, final UUID instanceId) {
        return deleteCrd(organizationId, instanceId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteCrd(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return sync.exchangeDeleteCrd(organizationId, instanceId, requestOptions).sendAsync();
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param patchManagedPostgresqlCrdRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateCrd(
            final UUID organizationId,
            final UUID instanceId,
            final PatchManagedPostgresqlCrdRequestBody patchManagedPostgresqlCrdRequestBody) {
        return updateCrd(
                organizationId,
                instanceId,
                patchManagedPostgresqlCrdRequestBody,
                RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param patchManagedPostgresqlCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateCrd(
            final UUID organizationId,
            final UUID instanceId,
            final PatchManagedPostgresqlCrdRequestBody patchManagedPostgresqlCrdRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateCrd(
                        organizationId,
                        instanceId,
                        patchManagedPostgresqlCrdRequestBody,
                        requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<EventStream<SseEvent>> listLogs(
            final UUID organizationId, final UUID instanceId) {
        return listLogs(
                organizationId,
                instanceId,
                ManagedPostgreSqLsManagedPostgresqlsListLogsOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<EventStream<SseEvent>> listLogs(
            final UUID organizationId,
            final UUID instanceId,
            final ManagedPostgreSqLsManagedPostgresqlsListLogsOptions options) {
        return listLogs(organizationId, instanceId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<EventStream<SseEvent>> listLogs(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return listLogs(
                organizationId,
                instanceId,
                ManagedPostgreSqLsManagedPostgresqlsListLogsOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<EventStream<SseEvent>> listLogs(
            final UUID organizationId,
            final UUID instanceId,
            final ManagedPostgreSqLsManagedPostgresqlsListLogsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListLogs(organizationId, instanceId, options, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code extensions} operations.
         *
         * @return the operations
         */
        public ManagedPostgreSqLsManagedPostgresqlsExtensionsAsync.WithRawResponse extensions() {
            return ManagedPostgreSqLsManagedPostgresqlsAsync.this.extensions.withRawResponse();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedPostgresqlResponse>> retrieve(
                final UUID organizationId, final UUID instanceId) {
            return retrieve(organizationId, instanceId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedPostgresqlResponse>> retrieve(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, instanceId, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedPostgresqlCrdSpecResponse>> retrieveCrd(
                final UUID organizationId, final UUID instanceId) {
            return retrieveCrd(organizationId, instanceId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedPostgresqlCrdSpecResponse>> retrieveCrd(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveCrd(organizationId, instanceId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteCrd(
                final UUID organizationId, final UUID instanceId) {
            return deleteCrd(organizationId, instanceId, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteCrd(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteCrd(organizationId, instanceId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PATCH
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param patchManagedPostgresqlCrdRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateCrd(
                final UUID organizationId,
                final UUID instanceId,
                final PatchManagedPostgresqlCrdRequestBody patchManagedPostgresqlCrdRequestBody) {
            return updateCrd(
                    organizationId,
                    instanceId,
                    patchManagedPostgresqlCrdRequestBody,
                    RequestOptions.none());
        }

        /**
         * {@code PATCH
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param patchManagedPostgresqlCrdRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateCrd(
                final UUID organizationId,
                final UUID instanceId,
                final PatchManagedPostgresqlCrdRequestBody patchManagedPostgresqlCrdRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateCrd(
                            organizationId,
                            instanceId,
                            patchManagedPostgresqlCrdRequestBody,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EventStream<SseEvent>>> listLogs(
                final UUID organizationId, final UUID instanceId) {
            return listLogs(
                    organizationId,
                    instanceId,
                    ManagedPostgreSqLsManagedPostgresqlsListLogsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EventStream<SseEvent>>> listLogs(
                final UUID organizationId,
                final UUID instanceId,
                final ManagedPostgreSqLsManagedPostgresqlsListLogsOptions options) {
            return listLogs(organizationId, instanceId, options, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EventStream<SseEvent>>> listLogs(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return listLogs(
                    organizationId,
                    instanceId,
                    ManagedPostgreSqLsManagedPostgresqlsListLogsOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EventStream<SseEvent>>> listLogs(
                final UUID organizationId,
                final UUID instanceId,
                final ManagedPostgreSqLsManagedPostgresqlsListLogsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListLogs(organizationId, instanceId, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
