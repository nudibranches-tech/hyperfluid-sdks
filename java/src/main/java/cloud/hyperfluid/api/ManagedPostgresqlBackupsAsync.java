// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.AsyncPage;
import cloud.hyperfluid.AsyncPaginator;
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
     * @return the response body, once received
     */
    public CompletableFuture<ManagedPostgresqlBackupsPage> listOrganizationManagedPostgresqlBackups(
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
     * @return the response body, once received
     */
    public CompletableFuture<ManagedPostgresqlBackupsPage> listOrganizationManagedPostgresqlBackups(
            final UUID organizationId,
            final UUID managedPostgresqlId,
            final ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsOptions options) {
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
     * @return the response body, once received
     */
    public CompletableFuture<ManagedPostgresqlBackupsPage> listOrganizationManagedPostgresqlBackups(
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
     * @return the response body, once received
     */
    public CompletableFuture<ManagedPostgresqlBackupsPage> listOrganizationManagedPostgresqlBackups(
            final UUID organizationId,
            final UUID managedPostgresqlId,
            final ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationManagedPostgresqlBackups(
                        organizationId, managedPostgresqlId, options, requestOptions)
                .sendAsync();
    }

    /**
     * Iterates over every item of {@link #listOrganizationManagedPostgresqlBackups}, fetching
     * further pages on demand.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
     * @return every item, across pages
     */
    public AsyncPaginator<ManagedPostgresqlBackupResponse>
            listOrganizationManagedPostgresqlBackupsIter(
                    final UUID organizationId, final UUID managedPostgresqlId) {
        return listOrganizationManagedPostgresqlBackupsIter(
                organizationId,
                managedPostgresqlId,
                ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Iterates over every item of {@link #listOrganizationManagedPostgresqlBackups}, fetching
     * further pages on demand.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
     * @param options the optional parameters, the first page's included
     * @return every item, across pages
     */
    public AsyncPaginator<ManagedPostgresqlBackupResponse>
            listOrganizationManagedPostgresqlBackupsIter(
                    final UUID organizationId,
                    final UUID managedPostgresqlId,
                    final ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsOptions
                            options) {
        return listOrganizationManagedPostgresqlBackupsIter(
                organizationId, managedPostgresqlId, options, RequestOptions.none());
    }

    /**
     * Iterates over every item of {@link #listOrganizationManagedPostgresqlBackups}, fetching
     * further pages on demand.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
     * @param requestOptions headers, timeout and retries of each call
     * @return every item, across pages
     */
    public AsyncPaginator<ManagedPostgresqlBackupResponse>
            listOrganizationManagedPostgresqlBackupsIter(
                    final UUID organizationId,
                    final UUID managedPostgresqlId,
                    final RequestOptions requestOptions) {
        return listOrganizationManagedPostgresqlBackupsIter(
                organizationId,
                managedPostgresqlId,
                ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsOptions.none(),
                requestOptions);
    }

    /**
     * Iterates over every item of {@link #listOrganizationManagedPostgresqlBackups}, fetching
     * further pages on demand.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
     * @param options the optional parameters, the first page's included
     * @param requestOptions headers, timeout and retries of each call
     * @return every item, across pages
     */
    public AsyncPaginator<ManagedPostgresqlBackupResponse>
            listOrganizationManagedPostgresqlBackupsIter(
                    final UUID organizationId,
                    final UUID managedPostgresqlId,
                    final ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsOptions
                            options,
                    final RequestOptions requestOptions) {
        return new AsyncPaginator<>(
                () ->
                        pageOfListOrganizationManagedPostgresqlBackups(
                                organizationId, managedPostgresqlId, options, requestOptions));
    }

    private CompletableFuture<AsyncPage<ManagedPostgresqlBackupResponse>>
            pageOfListOrganizationManagedPostgresqlBackups(
                    final UUID organizationId,
                    final UUID managedPostgresqlId,
                    final ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsOptions
                            options,
                    final RequestOptions requestOptions) {
        return listOrganizationManagedPostgresqlBackups(
                        organizationId, managedPostgresqlId, options, requestOptions)
                .thenApply(
                        response -> {
                            List<ManagedPostgresqlBackupResponse> items =
                                    ManagedPostgresqlBackups
                                            .itemsOfListOrganizationManagedPostgresqlBackups(
                                                    response);
                            Long next =
                                    ManagedPostgresqlBackups
                                            .nextOfListOrganizationManagedPostgresqlBackups(
                                                    response, items, options.page().orElse(0L));
                            return AsyncPage.of(
                                    items,
                                    next == null
                                            ? null
                                            : () ->
                                                    pageOfListOrganizationManagedPostgresqlBackups(
                                                            organizationId,
                                                            managedPostgresqlId,
                                                            options.toBuilder().page(next).build(),
                                                            requestOptions));
                        });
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedPostgresqlBackupsPage>>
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedPostgresqlBackupsPage>>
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedPostgresqlBackupsPage>>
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedPostgresqlBackupsPage>>
                listOrganizationManagedPostgresqlBackups(
                        final UUID organizationId,
                        final UUID managedPostgresqlId,
                        final
                        ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsOptions
                                options,
                        final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationManagedPostgresqlBackups(
                            organizationId, managedPostgresqlId, options, requestOptions)
                    .sendRawAsync();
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
