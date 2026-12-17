// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AbortManagedPostgresqlImportUploadRequestBody;
import cloud.hyperfluid.models.CompleteManagedPostgresqlImportUploadRequestBody;
import cloud.hyperfluid.models.CreateManagedPostgresqlImportCrdRequestBody;
import cloud.hyperfluid.models.ManagedPostgresqlImportCrdResponse;
import cloud.hyperfluid.models.ManagedPostgresqlImportLogsResponse;
import cloud.hyperfluid.models.ManagedPostgresqlImportResponse;
import cloud.hyperfluid.models.ManagedPostgresqlImportsPage;
import cloud.hyperfluid.models.PrepareManagedPostgresqlImportUploadRequestBody;
import cloud.hyperfluid.models.PrepareManagedPostgresqlImportUploadResponse;
import cloud.hyperfluid.models.UploadManagedPostgresqlImportResponse;
import cloud.hyperfluid.streaming.Upload;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code managed_postgresql_imports} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class ManagedPostgresqlImportsAsync {
    private final ManagedPostgresqlImports sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public ManagedPostgresqlImportsAsync(ManagedPostgresqlImports sync) {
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
     * {@code GET /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param importId the {@code import_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ManagedPostgresqlImportResponse> retrieve(
            final UUID organizationId, final UUID importId) {
        return retrieve(organizationId, importId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param importId the {@code import_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ManagedPostgresqlImportResponse> retrieve(
            final UUID organizationId, final UUID importId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, importId, requestOptions).sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param importId the {@code import_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ManagedPostgresqlImportCrdResponse> retrieveCrd(
            final UUID organizationId, final UUID importId) {
        return retrieveCrd(organizationId, importId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param importId the {@code import_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ManagedPostgresqlImportCrdResponse> retrieveCrd(
            final UUID organizationId, final UUID importId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveCrd(organizationId, importId, requestOptions).sendAsync();
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param importId the {@code import_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteCrd(final UUID organizationId, final UUID importId) {
        return deleteCrd(organizationId, importId, RequestOptions.none());
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param importId the {@code import_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteCrd(
            final UUID organizationId, final UUID importId, final RequestOptions requestOptions) {
        return sync.exchangeDeleteCrd(organizationId, importId, requestOptions).sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param importId the {@code import_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ManagedPostgresqlImportLogsResponse> listLogs(
            final UUID organizationId, final UUID importId) {
        return listLogs(
                organizationId,
                importId,
                ManagedPostgresqlImportsListLogsOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param importId the {@code import_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ManagedPostgresqlImportLogsResponse> listLogs(
            final UUID organizationId,
            final UUID importId,
            final ManagedPostgresqlImportsListLogsOptions options) {
        return listLogs(organizationId, importId, options, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param importId the {@code import_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ManagedPostgresqlImportLogsResponse> listLogs(
            final UUID organizationId, final UUID importId, final RequestOptions requestOptions) {
        return listLogs(
                organizationId,
                importId,
                ManagedPostgresqlImportsListLogsOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param importId the {@code import_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ManagedPostgresqlImportLogsResponse> listLogs(
            final UUID organizationId,
            final UUID importId,
            final ManagedPostgresqlImportsListLogsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListLogs(organizationId, importId, options, requestOptions).sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
     * @return the page, once received
     */
    public CompletableFuture<
                    ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsAsyncPage>
            listOrganizationManagedPostgresqlImports(
                    final UUID organizationId, final UUID managedPostgresqlId) {
        return listOrganizationManagedPostgresqlImports(
                organizationId,
                managedPostgresqlId,
                ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<
                    ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsAsyncPage>
            listOrganizationManagedPostgresqlImports(
                    final UUID organizationId,
                    final UUID managedPostgresqlId,
                    final ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsOptions
                            options) {
        return listOrganizationManagedPostgresqlImports(
                organizationId, managedPostgresqlId, options, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<
                    ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsAsyncPage>
            listOrganizationManagedPostgresqlImports(
                    final UUID organizationId,
                    final UUID managedPostgresqlId,
                    final RequestOptions requestOptions) {
        return listOrganizationManagedPostgresqlImports(
                organizationId,
                managedPostgresqlId,
                ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<
                    ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsAsyncPage>
            listOrganizationManagedPostgresqlImports(
                    final UUID organizationId,
                    final UUID managedPostgresqlId,
                    final ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsOptions
                            options,
                    final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationManagedPostgresqlImports(
                        organizationId, managedPostgresqlId, options, requestOptions)
                .sendAsync()
                .thenApply(
                        response ->
                                pageOfListOrganizationManagedPostgresqlImports(
                                        response,
                                        organizationId,
                                        managedPostgresqlId,
                                        options,
                                        requestOptions));
    }

    private ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsAsyncPage
            pageOfListOrganizationManagedPostgresqlImports(
                    ManagedPostgresqlImportsPage response,
                    final UUID organizationId,
                    final UUID managedPostgresqlId,
                    final ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsOptions
                            options,
                    final RequestOptions requestOptions) {
        List<ManagedPostgresqlImportResponse> items =
                ManagedPostgresqlImports.itemsOfListOrganizationManagedPostgresqlImports(response);
        Long next =
                ManagedPostgresqlImports.nextOfListOrganizationManagedPostgresqlImports(
                        response, items, options.page().orElse(0L));
        return new ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                listOrganizationManagedPostgresqlImports(
                                        organizationId,
                                        managedPostgresqlId,
                                        options.toBuilder().page(next).build(),
                                        requestOptions));
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/abort-multipart}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
     * @param abortManagedPostgresqlImportUploadRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> importsAbortMultipartOrganizationManagedPostgresql(
            final UUID organizationId,
            final UUID managedPostgresqlId,
            final AbortManagedPostgresqlImportUploadRequestBody
                    abortManagedPostgresqlImportUploadRequestBody) {
        return importsAbortMultipartOrganizationManagedPostgresql(
                organizationId,
                managedPostgresqlId,
                abortManagedPostgresqlImportUploadRequestBody,
                RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/abort-multipart}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
     * @param abortManagedPostgresqlImportUploadRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> importsAbortMultipartOrganizationManagedPostgresql(
            final UUID organizationId,
            final UUID managedPostgresqlId,
            final AbortManagedPostgresqlImportUploadRequestBody
                    abortManagedPostgresqlImportUploadRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeImportsAbortMultipartOrganizationManagedPostgresql(
                        organizationId,
                        managedPostgresqlId,
                        abortManagedPostgresqlImportUploadRequestBody,
                        requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/complete-multipart}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
     * @param completeManagedPostgresqlImportUploadRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> completeUpload(
            final UUID organizationId,
            final UUID managedPostgresqlId,
            final CompleteManagedPostgresqlImportUploadRequestBody
                    completeManagedPostgresqlImportUploadRequestBody) {
        return completeUpload(
                organizationId,
                managedPostgresqlId,
                completeManagedPostgresqlImportUploadRequestBody,
                RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/complete-multipart}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
     * @param completeManagedPostgresqlImportUploadRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> completeUpload(
            final UUID organizationId,
            final UUID managedPostgresqlId,
            final CompleteManagedPostgresqlImportUploadRequestBody
                    completeManagedPostgresqlImportUploadRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCompleteUpload(
                        organizationId,
                        managedPostgresqlId,
                        completeManagedPostgresqlImportUploadRequestBody,
                        requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
     * @param createManagedPostgresqlImportCrdRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<ManagedPostgresqlImportResponse> createCrd(
            final UUID organizationId,
            final UUID managedPostgresqlId,
            final CreateManagedPostgresqlImportCrdRequestBody
                    createManagedPostgresqlImportCrdRequestBody) {
        return createCrd(
                organizationId,
                managedPostgresqlId,
                createManagedPostgresqlImportCrdRequestBody,
                RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
     * @param createManagedPostgresqlImportCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ManagedPostgresqlImportResponse> createCrd(
            final UUID organizationId,
            final UUID managedPostgresqlId,
            final CreateManagedPostgresqlImportCrdRequestBody
                    createManagedPostgresqlImportCrdRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateCrd(
                        organizationId,
                        managedPostgresqlId,
                        createManagedPostgresqlImportCrdRequestBody,
                        requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/prepare-upload}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
     * @param prepareManagedPostgresqlImportUploadRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<PrepareManagedPostgresqlImportUploadResponse>
            importsPrepareUploadOrganizationManagedPostgresql(
                    final UUID organizationId,
                    final UUID managedPostgresqlId,
                    final PrepareManagedPostgresqlImportUploadRequestBody
                            prepareManagedPostgresqlImportUploadRequestBody) {
        return importsPrepareUploadOrganizationManagedPostgresql(
                organizationId,
                managedPostgresqlId,
                prepareManagedPostgresqlImportUploadRequestBody,
                RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/prepare-upload}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
     * @param prepareManagedPostgresqlImportUploadRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PrepareManagedPostgresqlImportUploadResponse>
            importsPrepareUploadOrganizationManagedPostgresql(
                    final UUID organizationId,
                    final UUID managedPostgresqlId,
                    final PrepareManagedPostgresqlImportUploadRequestBody
                            prepareManagedPostgresqlImportUploadRequestBody,
                    final RequestOptions requestOptions) {
        return sync.exchangeImportsPrepareUploadOrganizationManagedPostgresql(
                        organizationId,
                        managedPostgresqlId,
                        prepareManagedPostgresqlImportUploadRequestBody,
                        requestOptions)
                .sendAsync();
    }

    /**
     * {@code PUT
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/upload}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
     * @param bucketName the {@code bucket_name} required parameter
     * @param fileName the {@code file_name} required parameter
     * @param sizeBytes the {@code size_bytes} required parameter
     * @param body the request body
     * @return the response body, once received
     */
    public CompletableFuture<UploadManagedPostgresqlImportResponse> upload(
            final UUID organizationId,
            final UUID managedPostgresqlId,
            final String bucketName,
            final String fileName,
            final Long sizeBytes,
            final Upload body) {
        return upload(
                organizationId,
                managedPostgresqlId,
                bucketName,
                fileName,
                sizeBytes,
                body,
                RequestOptions.none());
    }

    /**
     * {@code PUT
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/upload}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
     * @param bucketName the {@code bucket_name} required parameter
     * @param fileName the {@code file_name} required parameter
     * @param sizeBytes the {@code size_bytes} required parameter
     * @param body the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<UploadManagedPostgresqlImportResponse> upload(
            final UUID organizationId,
            final UUID managedPostgresqlId,
            final String bucketName,
            final String fileName,
            final Long sizeBytes,
            final Upload body,
            final RequestOptions requestOptions) {
        return sync.exchangeUpload(
                        organizationId,
                        managedPostgresqlId,
                        bucketName,
                        fileName,
                        sizeBytes,
                        body,
                        requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param importId the {@code import_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedPostgresqlImportResponse>> retrieve(
                final UUID organizationId, final UUID importId) {
            return retrieve(organizationId, importId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param importId the {@code import_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedPostgresqlImportResponse>> retrieve(
                final UUID organizationId,
                final UUID importId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, importId, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param importId the {@code import_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedPostgresqlImportCrdResponse>> retrieveCrd(
                final UUID organizationId, final UUID importId) {
            return retrieveCrd(organizationId, importId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param importId the {@code import_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedPostgresqlImportCrdResponse>> retrieveCrd(
                final UUID organizationId,
                final UUID importId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveCrd(organizationId, importId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param importId the {@code import_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteCrd(
                final UUID organizationId, final UUID importId) {
            return deleteCrd(organizationId, importId, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param importId the {@code import_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteCrd(
                final UUID organizationId,
                final UUID importId,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteCrd(organizationId, importId, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param importId the {@code import_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedPostgresqlImportLogsResponse>> listLogs(
                final UUID organizationId, final UUID importId) {
            return listLogs(
                    organizationId,
                    importId,
                    ManagedPostgresqlImportsListLogsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param importId the {@code import_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedPostgresqlImportLogsResponse>> listLogs(
                final UUID organizationId,
                final UUID importId,
                final ManagedPostgresqlImportsListLogsOptions options) {
            return listLogs(organizationId, importId, options, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param importId the {@code import_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedPostgresqlImportLogsResponse>> listLogs(
                final UUID organizationId,
                final UUID importId,
                final RequestOptions requestOptions) {
            return listLogs(
                    organizationId,
                    importId,
                    ManagedPostgresqlImportsListLogsOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param importId the {@code import_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedPostgresqlImportLogsResponse>> listLogs(
                final UUID organizationId,
                final UUID importId,
                final ManagedPostgresqlImportsListLogsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListLogs(organizationId, importId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
         * @return the status, headers and page, once received
         */
        public CompletableFuture<
                        ApiResponse<
                                ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsAsyncPage>>
                listOrganizationManagedPostgresqlImports(
                        final UUID organizationId, final UUID managedPostgresqlId) {
            return listOrganizationManagedPostgresqlImports(
                    organizationId,
                    managedPostgresqlId,
                    ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<
                        ApiResponse<
                                ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsAsyncPage>>
                listOrganizationManagedPostgresqlImports(
                        final UUID organizationId,
                        final UUID managedPostgresqlId,
                        final
                        ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsOptions
                                options) {
            return listOrganizationManagedPostgresqlImports(
                    organizationId, managedPostgresqlId, options, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<
                        ApiResponse<
                                ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsAsyncPage>>
                listOrganizationManagedPostgresqlImports(
                        final UUID organizationId,
                        final UUID managedPostgresqlId,
                        final RequestOptions requestOptions) {
            return listOrganizationManagedPostgresqlImports(
                    organizationId,
                    managedPostgresqlId,
                    ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<
                        ApiResponse<
                                ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsAsyncPage>>
                listOrganizationManagedPostgresqlImports(
                        final UUID organizationId,
                        final UUID managedPostgresqlId,
                        final
                        ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsOptions
                                options,
                        final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationManagedPostgresqlImports(
                            organizationId, managedPostgresqlId, options, requestOptions)
                    .sendRawAsync()
                    .thenApply(
                            response ->
                                    new ApiResponse<>(
                                            response.statusCode(),
                                            response.headers(),
                                            pageOfListOrganizationManagedPostgresqlImports(
                                                    response.body(),
                                                    organizationId,
                                                    managedPostgresqlId,
                                                    options,
                                                    requestOptions)));
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/abort-multipart}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
         * @param abortManagedPostgresqlImportUploadRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>>
                importsAbortMultipartOrganizationManagedPostgresql(
                        final UUID organizationId,
                        final UUID managedPostgresqlId,
                        final AbortManagedPostgresqlImportUploadRequestBody
                                abortManagedPostgresqlImportUploadRequestBody) {
            return importsAbortMultipartOrganizationManagedPostgresql(
                    organizationId,
                    managedPostgresqlId,
                    abortManagedPostgresqlImportUploadRequestBody,
                    RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/abort-multipart}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
         * @param abortManagedPostgresqlImportUploadRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>>
                importsAbortMultipartOrganizationManagedPostgresql(
                        final UUID organizationId,
                        final UUID managedPostgresqlId,
                        final AbortManagedPostgresqlImportUploadRequestBody
                                abortManagedPostgresqlImportUploadRequestBody,
                        final RequestOptions requestOptions) {
            return sync.exchangeImportsAbortMultipartOrganizationManagedPostgresql(
                            organizationId,
                            managedPostgresqlId,
                            abortManagedPostgresqlImportUploadRequestBody,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/complete-multipart}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
         * @param completeManagedPostgresqlImportUploadRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> completeUpload(
                final UUID organizationId,
                final UUID managedPostgresqlId,
                final CompleteManagedPostgresqlImportUploadRequestBody
                        completeManagedPostgresqlImportUploadRequestBody) {
            return completeUpload(
                    organizationId,
                    managedPostgresqlId,
                    completeManagedPostgresqlImportUploadRequestBody,
                    RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/complete-multipart}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
         * @param completeManagedPostgresqlImportUploadRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> completeUpload(
                final UUID organizationId,
                final UUID managedPostgresqlId,
                final CompleteManagedPostgresqlImportUploadRequestBody
                        completeManagedPostgresqlImportUploadRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCompleteUpload(
                            organizationId,
                            managedPostgresqlId,
                            completeManagedPostgresqlImportUploadRequestBody,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
         * @param createManagedPostgresqlImportCrdRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedPostgresqlImportResponse>> createCrd(
                final UUID organizationId,
                final UUID managedPostgresqlId,
                final CreateManagedPostgresqlImportCrdRequestBody
                        createManagedPostgresqlImportCrdRequestBody) {
            return createCrd(
                    organizationId,
                    managedPostgresqlId,
                    createManagedPostgresqlImportCrdRequestBody,
                    RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
         * @param createManagedPostgresqlImportCrdRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ManagedPostgresqlImportResponse>> createCrd(
                final UUID organizationId,
                final UUID managedPostgresqlId,
                final CreateManagedPostgresqlImportCrdRequestBody
                        createManagedPostgresqlImportCrdRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateCrd(
                            organizationId,
                            managedPostgresqlId,
                            createManagedPostgresqlImportCrdRequestBody,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/prepare-upload}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
         * @param prepareManagedPostgresqlImportUploadRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PrepareManagedPostgresqlImportUploadResponse>>
                importsPrepareUploadOrganizationManagedPostgresql(
                        final UUID organizationId,
                        final UUID managedPostgresqlId,
                        final PrepareManagedPostgresqlImportUploadRequestBody
                                prepareManagedPostgresqlImportUploadRequestBody) {
            return importsPrepareUploadOrganizationManagedPostgresql(
                    organizationId,
                    managedPostgresqlId,
                    prepareManagedPostgresqlImportUploadRequestBody,
                    RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/prepare-upload}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
         * @param prepareManagedPostgresqlImportUploadRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PrepareManagedPostgresqlImportUploadResponse>>
                importsPrepareUploadOrganizationManagedPostgresql(
                        final UUID organizationId,
                        final UUID managedPostgresqlId,
                        final PrepareManagedPostgresqlImportUploadRequestBody
                                prepareManagedPostgresqlImportUploadRequestBody,
                        final RequestOptions requestOptions) {
            return sync.exchangeImportsPrepareUploadOrganizationManagedPostgresql(
                            organizationId,
                            managedPostgresqlId,
                            prepareManagedPostgresqlImportUploadRequestBody,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PUT
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/upload}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
         * @param bucketName the {@code bucket_name} required parameter
         * @param fileName the {@code file_name} required parameter
         * @param sizeBytes the {@code size_bytes} required parameter
         * @param body the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UploadManagedPostgresqlImportResponse>> upload(
                final UUID organizationId,
                final UUID managedPostgresqlId,
                final String bucketName,
                final String fileName,
                final Long sizeBytes,
                final Upload body) {
            return upload(
                    organizationId,
                    managedPostgresqlId,
                    bucketName,
                    fileName,
                    sizeBytes,
                    body,
                    RequestOptions.none());
        }

        /**
         * {@code PUT
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/upload}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
         * @param bucketName the {@code bucket_name} required parameter
         * @param fileName the {@code file_name} required parameter
         * @param sizeBytes the {@code size_bytes} required parameter
         * @param body the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UploadManagedPostgresqlImportResponse>> upload(
                final UUID organizationId,
                final UUID managedPostgresqlId,
                final String bucketName,
                final String fileName,
                final Long sizeBytes,
                final Upload body,
                final RequestOptions requestOptions) {
            return sync.exchangeUpload(
                            organizationId,
                            managedPostgresqlId,
                            bucketName,
                            fileName,
                            sizeBytes,
                            body,
                            requestOptions)
                    .sendRawAsync();
        }
    }
}
