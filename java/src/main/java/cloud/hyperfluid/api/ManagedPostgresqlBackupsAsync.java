// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateManagedPostgresqlBackupCrdRequestBody;
import cloud.hyperfluid.models.ManagedPostgresqlBackupCrdResponse;
import cloud.hyperfluid.models.ManagedPostgresqlBackupResponse;
import cloud.hyperfluid.models.ManagedPostgresqlBackupsPage;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code managed_postgresql_backups} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class ManagedPostgresqlBackupsAsync {
    private final ManagedPostgresqlBackups sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public ManagedPostgresqlBackupsAsync(ManagedPostgresqlBackups sync) {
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
     * {@code GET /api/v1/organizations/{organization_id}/managed-postgresql-backups/{backup_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param backupId the {@code backup_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ManagedPostgresqlBackupResponse> retrieve(
            final UUID organizationId, final UUID backupId) {
        return retrieve(organizationId, backupId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/managed-postgresql-backups/{backup_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param backupId the {@code backup_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ManagedPostgresqlBackupResponse> retrieve(
            final UUID organizationId, final UUID backupId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, backupId, requestOptions).sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/managed-postgresql-backups/{backup_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param backupId the {@code backup_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ManagedPostgresqlBackupCrdResponse> retrieveCrd(
            final UUID organizationId, final UUID backupId) {
        return retrieveCrd(organizationId, backupId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/managed-postgresql-backups/{backup_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param backupId the {@code backup_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ManagedPostgresqlBackupCrdResponse> retrieveCrd(
            final UUID organizationId, final UUID backupId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveCrd(organizationId, backupId, requestOptions).sendAsync();
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/managed-postgresql-backups/{backup_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param backupId the {@code backup_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteCrd(final UUID organizationId, final UUID backupId) {
        return deleteCrd(organizationId, backupId, RequestOptions.none());
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/managed-postgresql-backups/{backup_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param backupId the {@code backup_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteCrd(
            final UUID organizationId, final UUID backupId, final RequestOptions requestOptions) {
        return sync.exchangeDeleteCrd(organizationId, backupId, requestOptions).sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/backups}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
     * @return the page, once received
     */
    public CompletableFuture<
                    ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsAsyncPage>
            listOrganizationManagedPostgresqlBackups(
                    final UUID organizationId, final UUID managedPostgresqlId) {
        return listOrganizationManagedPostgresqlBackups(
                organizationId,
                managedPostgresqlId,
                ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/backups}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<
                    ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsAsyncPage>
            listOrganizationManagedPostgresqlBackups(
                    final UUID organizationId,
                    final UUID managedPostgresqlId,
                    final ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsOptions
                            options) {
        return listOrganizationManagedPostgresqlBackups(
                organizationId, managedPostgresqlId, options, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/backups}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<
                    ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsAsyncPage>
            listOrganizationManagedPostgresqlBackups(
                    final UUID organizationId,
                    final UUID managedPostgresqlId,
                    final RequestOptions requestOptions) {
        return listOrganizationManagedPostgresqlBackups(
                organizationId,
                managedPostgresqlId,
                ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/backups}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<
                    ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsAsyncPage>
            listOrganizationManagedPostgresqlBackups(
                    final UUID organizationId,
                    final UUID managedPostgresqlId,
                    final ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsOptions
                            options,
                    final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationManagedPostgresqlBackups(
                        organizationId, managedPostgresqlId, options, requestOptions)
                .sendAsync()
                .thenApply(
                        response ->
                                pageOfListOrganizationManagedPostgresqlBackups(
                                        response,
                                        organizationId,
                                        managedPostgresqlId,
                                        options,
                                        requestOptions));
    }

    private ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsAsyncPage
            pageOfListOrganizationManagedPostgresqlBackups(
                    ManagedPostgresqlBackupsPage response,
                    final UUID organizationId,
                    final UUID managedPostgresqlId,
                    final ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsOptions
                            options,
                    final RequestOptions requestOptions) {
        List<ManagedPostgresqlBackupResponse> items =
                ManagedPostgresqlBackups.itemsOfListOrganizationManagedPostgresqlBackups(response);
        Long next =
                ManagedPostgresqlBackups.nextOfListOrganizationManagedPostgresqlBackups(
                        response, items, options.page().orElse(0L));
        return new ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                listOrganizationManagedPostgresqlBackups(
                                        organizationId,
                                        managedPostgresqlId,
                                        options.toBuilder().page(next).build(),
                                        requestOptions));
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/backups/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
     * @param createManagedPostgresqlBackupCrdRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<ManagedPostgresqlBackupResponse> createCrd(
            final UUID organizationId,
            final UUID managedPostgresqlId,
            final CreateManagedPostgresqlBackupCrdRequestBody
                    createManagedPostgresqlBackupCrdRequestBody) {
        return createCrd(
                organizationId,
                managedPostgresqlId,
                createManagedPostgresqlBackupCrdRequestBody,
                RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/backups/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
     * @param createManagedPostgresqlBackupCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ManagedPostgresqlBackupResponse> createCrd(
            final UUID organizationId,
            final UUID managedPostgresqlId,
            final CreateManagedPostgresqlBackupCrdRequestBody
                    createManagedPostgresqlBackupCrdRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateCrd(
                        organizationId,
                        managedPostgresqlId,
                        createManagedPostgresqlBackupCrdRequestBody,
                        requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresql-backups/{backup_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param backupId the {@code backup_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedPostgresqlBackupResponse>> retrieve(
                final UUID organizationId, final UUID backupId) {
            return retrieve(organizationId, backupId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresql-backups/{backup_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param backupId the {@code backup_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedPostgresqlBackupResponse>> retrieve(
                final UUID organizationId,
                final UUID backupId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, backupId, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresql-backups/{backup_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param backupId the {@code backup_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedPostgresqlBackupCrdResponse>> retrieveCrd(
                final UUID organizationId, final UUID backupId) {
            return retrieveCrd(organizationId, backupId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresql-backups/{backup_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param backupId the {@code backup_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedPostgresqlBackupCrdResponse>> retrieveCrd(
                final UUID organizationId,
                final UUID backupId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveCrd(organizationId, backupId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/managed-postgresql-backups/{backup_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param backupId the {@code backup_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteCrd(
                final UUID organizationId, final UUID backupId) {
            return deleteCrd(organizationId, backupId, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/managed-postgresql-backups/{backup_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param backupId the {@code backup_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteCrd(
                final UUID organizationId,
                final UUID backupId,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteCrd(organizationId, backupId, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/backups}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
         * @return the status, headers and page, once received
         */
        public CompletableFuture<
                        ApiResponse<
                                ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsAsyncPage>>
                listOrganizationManagedPostgresqlBackups(
                        final UUID organizationId, final UUID managedPostgresqlId) {
            return listOrganizationManagedPostgresqlBackups(
                    organizationId,
                    managedPostgresqlId,
                    ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/backups}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<
                        ApiResponse<
                                ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsAsyncPage>>
                listOrganizationManagedPostgresqlBackups(
                        final UUID organizationId,
                        final UUID managedPostgresqlId,
                        final
                        ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsOptions
                                options) {
            return listOrganizationManagedPostgresqlBackups(
                    organizationId, managedPostgresqlId, options, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/backups}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<
                        ApiResponse<
                                ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsAsyncPage>>
                listOrganizationManagedPostgresqlBackups(
                        final UUID organizationId,
                        final UUID managedPostgresqlId,
                        final RequestOptions requestOptions) {
            return listOrganizationManagedPostgresqlBackups(
                    organizationId,
                    managedPostgresqlId,
                    ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/backups}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<
                        ApiResponse<
                                ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsAsyncPage>>
                listOrganizationManagedPostgresqlBackups(
                        final UUID organizationId,
                        final UUID managedPostgresqlId,
                        final
                        ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsOptions
                                options,
                        final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationManagedPostgresqlBackups(
                            organizationId, managedPostgresqlId, options, requestOptions)
                    .sendRawAsync()
                    .thenApply(
                            response ->
                                    new ApiResponse<>(
                                            response.statusCode(),
                                            response.headers(),
                                            pageOfListOrganizationManagedPostgresqlBackups(
                                                    response.body(),
                                                    organizationId,
                                                    managedPostgresqlId,
                                                    options,
                                                    requestOptions)));
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/backups/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
         * @param createManagedPostgresqlBackupCrdRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedPostgresqlBackupResponse>> createCrd(
                final UUID organizationId,
                final UUID managedPostgresqlId,
                final CreateManagedPostgresqlBackupCrdRequestBody
                        createManagedPostgresqlBackupCrdRequestBody) {
            return createCrd(
                    organizationId,
                    managedPostgresqlId,
                    createManagedPostgresqlBackupCrdRequestBody,
                    RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/backups/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
         * @param createManagedPostgresqlBackupCrdRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedPostgresqlBackupResponse>> createCrd(
                final UUID organizationId,
                final UUID managedPostgresqlId,
                final CreateManagedPostgresqlBackupCrdRequestBody
                        createManagedPostgresqlBackupCrdRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateCrd(
                            organizationId,
                            managedPostgresqlId,
                            createManagedPostgresqlBackupCrdRequestBody,
                            requestOptions)
                    .sendRawAsync();
        }
    }
}
