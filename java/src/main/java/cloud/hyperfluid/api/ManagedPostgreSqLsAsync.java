// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateManagedPostgresqlCrdRequestBody;
import cloud.hyperfluid.models.ManagedPostgresqlCrdSpecResponse;
import cloud.hyperfluid.models.ManagedPostgresqlResponse;
import cloud.hyperfluid.models.PatchManagedPostgresqlCrdRequestBody;
import cloud.hyperfluid.streaming.EventStream;
import cloud.hyperfluid.streaming.SseEvent;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code managed_postgre_sq_ls} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class ManagedPostgreSqLsAsync {
    private final ManagedPostgreSqLs sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public ManagedPostgreSqLsAsync(ManagedPostgreSqLs sync) {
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
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<ManagedPostgresqlResponse>>
            listOrganizationHarborManagedPostgresqls(
                    final UUID organizationId, final UUID harborId) {
        return listOrganizationHarborManagedPostgresqls(
                organizationId, harborId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<ManagedPostgresqlResponse>>
            listOrganizationHarborManagedPostgresqls(
                    final UUID organizationId,
                    final UUID harborId,
                    final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationHarborManagedPostgresqls(
                        organizationId, harborId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createManagedPostgresqlCrdRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<ManagedPostgresqlResponse> createManagedPostgresqlCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateManagedPostgresqlCrdRequestBody createManagedPostgresqlCrdRequestBody) {
        return createManagedPostgresqlCrd(
                organizationId,
                harborId,
                createManagedPostgresqlCrdRequestBody,
                RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createManagedPostgresqlCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ManagedPostgresqlResponse> createManagedPostgresqlCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateManagedPostgresqlCrdRequestBody createManagedPostgresqlCrdRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateManagedPostgresqlCrd(
                        organizationId,
                        harborId,
                        createManagedPostgresqlCrdRequestBody,
                        requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ManagedPostgresqlResponse> retrieveOrganizationManagedPostgresql(
            final UUID organizationId, final UUID instanceId) {
        return retrieveOrganizationManagedPostgresql(
                organizationId, instanceId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ManagedPostgresqlResponse> retrieveOrganizationManagedPostgresql(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveOrganizationManagedPostgresql(
                        organizationId, instanceId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ManagedPostgresqlCrdSpecResponse>
            retrieveOrganizationManagedPostgresqlCrd(
                    final UUID organizationId, final UUID instanceId) {
        return retrieveOrganizationManagedPostgresqlCrd(
                organizationId, instanceId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ManagedPostgresqlCrdSpecResponse>
            retrieveOrganizationManagedPostgresqlCrd(
                    final UUID organizationId,
                    final UUID instanceId,
                    final RequestOptions requestOptions) {
        return sync.exchangeRetrieveOrganizationManagedPostgresqlCrd(
                        organizationId, instanceId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationManagedPostgresqlCrd(
            final UUID organizationId, final UUID instanceId) {
        return deleteOrganizationManagedPostgresqlCrd(
                organizationId, instanceId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationManagedPostgresqlCrd(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return sync.exchangeDeleteOrganizationManagedPostgresqlCrd(
                        organizationId, instanceId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param patchManagedPostgresqlCrdRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateOrganizationManagedPostgresqlCrd(
            final UUID organizationId,
            final UUID instanceId,
            final PatchManagedPostgresqlCrdRequestBody patchManagedPostgresqlCrdRequestBody) {
        return updateOrganizationManagedPostgresqlCrd(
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
    public CompletableFuture<Void> updateOrganizationManagedPostgresqlCrd(
            final UUID organizationId,
            final UUID instanceId,
            final PatchManagedPostgresqlCrdRequestBody patchManagedPostgresqlCrdRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateOrganizationManagedPostgresqlCrd(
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
    public CompletableFuture<EventStream<SseEvent>> listOrganizationManagedPostgresqlLogs(
            final UUID organizationId, final UUID instanceId) {
        return listOrganizationManagedPostgresqlLogs(
                organizationId,
                instanceId,
                ManagedPostgreSqLsListOrganizationManagedPostgresqlLogsOptions.none(),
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
    public CompletableFuture<EventStream<SseEvent>> listOrganizationManagedPostgresqlLogs(
            final UUID organizationId,
            final UUID instanceId,
            final ManagedPostgreSqLsListOrganizationManagedPostgresqlLogsOptions options) {
        return listOrganizationManagedPostgresqlLogs(
                organizationId, instanceId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<EventStream<SseEvent>> listOrganizationManagedPostgresqlLogs(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return listOrganizationManagedPostgresqlLogs(
                organizationId,
                instanceId,
                ManagedPostgreSqLsListOrganizationManagedPostgresqlLogsOptions.none(),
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
    public CompletableFuture<EventStream<SseEvent>> listOrganizationManagedPostgresqlLogs(
            final UUID organizationId,
            final UUID instanceId,
            final ManagedPostgreSqLsListOrganizationManagedPostgresqlLogsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationManagedPostgresqlLogs(
                        organizationId, instanceId, options, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ManagedPostgresqlResponse>>>
                listOrganizationHarborManagedPostgresqls(
                        final UUID organizationId, final UUID harborId) {
            return listOrganizationHarborManagedPostgresqls(
                    organizationId, harborId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ManagedPostgresqlResponse>>>
                listOrganizationHarborManagedPostgresqls(
                        final UUID organizationId,
                        final UUID harborId,
                        final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationHarborManagedPostgresqls(
                            organizationId, harborId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createManagedPostgresqlCrdRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedPostgresqlResponse>> createManagedPostgresqlCrd(
                final UUID organizationId,
                final UUID harborId,
                final CreateManagedPostgresqlCrdRequestBody createManagedPostgresqlCrdRequestBody) {
            return createManagedPostgresqlCrd(
                    organizationId,
                    harborId,
                    createManagedPostgresqlCrdRequestBody,
                    RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createManagedPostgresqlCrdRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedPostgresqlResponse>> createManagedPostgresqlCrd(
                final UUID organizationId,
                final UUID harborId,
                final CreateManagedPostgresqlCrdRequestBody createManagedPostgresqlCrdRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateManagedPostgresqlCrd(
                            organizationId,
                            harborId,
                            createManagedPostgresqlCrdRequestBody,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedPostgresqlResponse>>
                retrieveOrganizationManagedPostgresql(
                        final UUID organizationId, final UUID instanceId) {
            return retrieveOrganizationManagedPostgresql(
                    organizationId, instanceId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedPostgresqlResponse>>
                retrieveOrganizationManagedPostgresql(
                        final UUID organizationId,
                        final UUID instanceId,
                        final RequestOptions requestOptions) {
            return sync.exchangeRetrieveOrganizationManagedPostgresql(
                            organizationId, instanceId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedPostgresqlCrdSpecResponse>>
                retrieveOrganizationManagedPostgresqlCrd(
                        final UUID organizationId, final UUID instanceId) {
            return retrieveOrganizationManagedPostgresqlCrd(
                    organizationId, instanceId, RequestOptions.none());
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
        public CompletableFuture<ApiResponse<ManagedPostgresqlCrdSpecResponse>>
                retrieveOrganizationManagedPostgresqlCrd(
                        final UUID organizationId,
                        final UUID instanceId,
                        final RequestOptions requestOptions) {
            return sync.exchangeRetrieveOrganizationManagedPostgresqlCrd(
                            organizationId, instanceId, requestOptions)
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
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationManagedPostgresqlCrd(
                final UUID organizationId, final UUID instanceId) {
            return deleteOrganizationManagedPostgresqlCrd(
                    organizationId, instanceId, RequestOptions.none());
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
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationManagedPostgresqlCrd(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteOrganizationManagedPostgresqlCrd(
                            organizationId, instanceId, requestOptions)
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
        public CompletableFuture<ApiResponse<Void>> updateOrganizationManagedPostgresqlCrd(
                final UUID organizationId,
                final UUID instanceId,
                final PatchManagedPostgresqlCrdRequestBody patchManagedPostgresqlCrdRequestBody) {
            return updateOrganizationManagedPostgresqlCrd(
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
        public CompletableFuture<ApiResponse<Void>> updateOrganizationManagedPostgresqlCrd(
                final UUID organizationId,
                final UUID instanceId,
                final PatchManagedPostgresqlCrdRequestBody patchManagedPostgresqlCrdRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateOrganizationManagedPostgresqlCrd(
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
        public CompletableFuture<ApiResponse<EventStream<SseEvent>>>
                listOrganizationManagedPostgresqlLogs(
                        final UUID organizationId, final UUID instanceId) {
            return listOrganizationManagedPostgresqlLogs(
                    organizationId,
                    instanceId,
                    ManagedPostgreSqLsListOrganizationManagedPostgresqlLogsOptions.none(),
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
        public CompletableFuture<ApiResponse<EventStream<SseEvent>>>
                listOrganizationManagedPostgresqlLogs(
                        final UUID organizationId,
                        final UUID instanceId,
                        final ManagedPostgreSqLsListOrganizationManagedPostgresqlLogsOptions
                                options) {
            return listOrganizationManagedPostgresqlLogs(
                    organizationId, instanceId, options, RequestOptions.none());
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
        public CompletableFuture<ApiResponse<EventStream<SseEvent>>>
                listOrganizationManagedPostgresqlLogs(
                        final UUID organizationId,
                        final UUID instanceId,
                        final RequestOptions requestOptions) {
            return listOrganizationManagedPostgresqlLogs(
                    organizationId,
                    instanceId,
                    ManagedPostgreSqLsListOrganizationManagedPostgresqlLogsOptions.none(),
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
        public CompletableFuture<ApiResponse<EventStream<SseEvent>>>
                listOrganizationManagedPostgresqlLogs(
                        final UUID organizationId,
                        final UUID instanceId,
                        final ManagedPostgreSqLsListOrganizationManagedPostgresqlLogsOptions
                                options,
                        final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationManagedPostgresqlLogs(
                            organizationId, instanceId, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
