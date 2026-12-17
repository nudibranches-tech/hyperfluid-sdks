// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.AbortManagedPostgresqlImportUploadRequestBody;
import cloud.hyperfluid.models.CompleteManagedPostgresqlImportUploadRequestBody;
import cloud.hyperfluid.models.CreateManagedPostgresqlImportCrdRequestBody;
import cloud.hyperfluid.models.ManagedPostgresqlImportCrdResponse;
import cloud.hyperfluid.models.ManagedPostgresqlImportLogsResponse;
import cloud.hyperfluid.models.ManagedPostgresqlImportResponse;
import cloud.hyperfluid.models.ManagedPostgresqlImportSort;
import cloud.hyperfluid.models.ManagedPostgresqlImportsPage;
import cloud.hyperfluid.models.PrepareManagedPostgresqlImportUploadRequestBody;
import cloud.hyperfluid.models.PrepareManagedPostgresqlImportUploadResponse;
import cloud.hyperfluid.models.SortDir;
import cloud.hyperfluid.models.UploadManagedPostgresqlImportResponse;
import cloud.hyperfluid.streaming.Upload;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code managed_postgresql_imports} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class ManagedPostgresqlImports {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public ManagedPostgresqlImports(HyperfluidHttpClient client) {
        this.client = client;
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
     * @return the response body
     */
    public ManagedPostgresqlImportResponse retrieve(
            final UUID organizationId, final UUID importId) {
        return retrieve(organizationId, importId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param importId the {@code import_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ManagedPostgresqlImportResponse retrieve(
            final UUID organizationId, final UUID importId, final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, importId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ManagedPostgresqlImportResponse> exchangeRetrieve(
            final UUID organizationId, final UUID importId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(importId, "import_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("managed-postgresql-imports")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "import_id",
                                        Utils.encodePathParam(
                                                "import_id", importId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(ManagedPostgresqlImportResponse.class);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param importId the {@code import_id} path parameter
     * @return the response body
     */
    public ManagedPostgresqlImportCrdResponse retrieveCrd(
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
     * @return the response body
     */
    public ManagedPostgresqlImportCrdResponse retrieveCrd(
            final UUID organizationId, final UUID importId, final RequestOptions requestOptions) {
        return exchangeRetrieveCrd(organizationId, importId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ManagedPostgresqlImportCrdResponse> exchangeRetrieveCrd(
            final UUID organizationId, final UUID importId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(importId, "import_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("managed-postgresql-imports")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "import_id",
                                        Utils.encodePathParam(
                                                "import_id", importId, "simple", false)))
                        .addPathSegments("crd")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(ManagedPostgresqlImportCrdResponse.class);
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param importId the {@code import_id} path parameter
     */
    public void deleteCrd(final UUID organizationId, final UUID importId) {
        deleteCrd(organizationId, importId, RequestOptions.none());
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param importId the {@code import_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteCrd(
            final UUID organizationId, final UUID importId, final RequestOptions requestOptions) {
        exchangeDeleteCrd(organizationId, importId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteCrd(
            final UUID organizationId, final UUID importId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(importId, "import_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("managed-postgresql-imports")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "import_id",
                                        Utils.encodePathParam(
                                                "import_id", importId, "simple", false)))
                        .addPathSegments("crd")
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param importId the {@code import_id} path parameter
     * @return the response body
     */
    public ManagedPostgresqlImportLogsResponse listLogs(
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
     * @return the response body
     */
    public ManagedPostgresqlImportLogsResponse listLogs(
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
     * @return the response body
     */
    public ManagedPostgresqlImportLogsResponse listLogs(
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
     * @return the response body
     */
    public ManagedPostgresqlImportLogsResponse listLogs(
            final UUID organizationId,
            final UUID importId,
            final ManagedPostgresqlImportsListLogsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListLogs(organizationId, importId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ManagedPostgresqlImportLogsResponse> exchangeListLogs(
            final UUID organizationId,
            final UUID importId,
            final ManagedPostgresqlImportsListLogsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(importId, "import_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("managed-postgresql-imports")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "import_id",
                                        Utils.encodePathParam(
                                                "import_id", importId, "simple", false)))
                        .addPathSegments("logs");
        Long value1 = options.tailLines().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("tail_lines", Utils.serializeQueryParam(value1));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(ManagedPostgresqlImportLogsResponse.class);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
     * @return the page: the response body, its items and the way to the next pages
     */
    public ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsPage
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsPage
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsPage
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsPage
            listOrganizationManagedPostgresqlImports(
                    final UUID organizationId,
                    final UUID managedPostgresqlId,
                    final ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsOptions
                            options,
                    final RequestOptions requestOptions) {
        return pageOfListOrganizationManagedPostgresqlImports(
                exchangeListOrganizationManagedPostgresqlImports(
                                organizationId, managedPostgresqlId, options, requestOptions)
                        .send(),
                organizationId,
                managedPostgresqlId,
                options,
                requestOptions);
    }

    HyperfluidHttpClient.Exchange<ManagedPostgresqlImportsPage>
            exchangeListOrganizationManagedPostgresqlImports(
                    final UUID organizationId,
                    final UUID managedPostgresqlId,
                    final ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsOptions
                            options,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(managedPostgresqlId, "managed_postgresql_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("managed-postgresqls")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "managed_postgresql_id",
                                        Utils.encodePathParam(
                                                "managed_postgresql_id",
                                                managedPostgresqlId,
                                                "simple",
                                                false)))
                        .addPathSegments("imports");
        Long value1 = options.page().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("page", Utils.serializeQueryParam(value1));
        }
        Long value2 = options.limit().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value2));
        }
        ManagedPostgresqlImportSort value3 = options.sort().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("sort", Utils.serializeQueryParam(value3));
        }
        SortDir value4 = options.dir().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("dir", Utils.serializeQueryParam(value4));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(ManagedPostgresqlImportsPage.class);
    }

    private ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsPage
            pageOfListOrganizationManagedPostgresqlImports(
                    ManagedPostgresqlImportsPage response,
                    final UUID organizationId,
                    final UUID managedPostgresqlId,
                    final ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsOptions
                            options,
                    final RequestOptions requestOptions) {
        List<ManagedPostgresqlImportResponse> items =
                itemsOfListOrganizationManagedPostgresqlImports(response);
        Long next =
                nextOfListOrganizationManagedPostgresqlImports(
                        response, items, options.page().orElse(0L));
        return new ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsPage(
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

    static List<ManagedPostgresqlImportResponse> itemsOfListOrganizationManagedPostgresqlImports(
            ManagedPostgresqlImportsPage response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static Long nextOfListOrganizationManagedPostgresqlImports(
            ManagedPostgresqlImportsPage response,
            List<ManagedPostgresqlImportResponse> items,
            Long current) {
        if (items.isEmpty()) {
            return null;
        }
        return current + 1;
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/abort-multipart}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
     * @param abortManagedPostgresqlImportUploadRequestBody the request body
     */
    public void importsAbortMultipartOrganizationManagedPostgresql(
            final UUID organizationId,
            final UUID managedPostgresqlId,
            final AbortManagedPostgresqlImportUploadRequestBody
                    abortManagedPostgresqlImportUploadRequestBody) {
        importsAbortMultipartOrganizationManagedPostgresql(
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
     */
    public void importsAbortMultipartOrganizationManagedPostgresql(
            final UUID organizationId,
            final UUID managedPostgresqlId,
            final AbortManagedPostgresqlImportUploadRequestBody
                    abortManagedPostgresqlImportUploadRequestBody,
            final RequestOptions requestOptions) {
        exchangeImportsAbortMultipartOrganizationManagedPostgresql(
                        organizationId,
                        managedPostgresqlId,
                        abortManagedPostgresqlImportUploadRequestBody,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeImportsAbortMultipartOrganizationManagedPostgresql(
            final UUID organizationId,
            final UUID managedPostgresqlId,
            final AbortManagedPostgresqlImportUploadRequestBody
                    abortManagedPostgresqlImportUploadRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(managedPostgresqlId, "managed_postgresql_id");
        Objects.requireNonNull(abortManagedPostgresqlImportUploadRequestBody, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("managed-postgresqls")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "managed_postgresql_id",
                                        Utils.encodePathParam(
                                                "managed_postgresql_id",
                                                managedPostgresqlId,
                                                "simple",
                                                false)))
                        .addPathSegments("imports/abort-multipart")
                        .build();
        return client.call("POST", url)
                .json(abortManagedPostgresqlImportUploadRequestBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/complete-multipart}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
     * @param completeManagedPostgresqlImportUploadRequestBody the request body
     */
    public void completeUpload(
            final UUID organizationId,
            final UUID managedPostgresqlId,
            final CompleteManagedPostgresqlImportUploadRequestBody
                    completeManagedPostgresqlImportUploadRequestBody) {
        completeUpload(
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
     */
    public void completeUpload(
            final UUID organizationId,
            final UUID managedPostgresqlId,
            final CompleteManagedPostgresqlImportUploadRequestBody
                    completeManagedPostgresqlImportUploadRequestBody,
            final RequestOptions requestOptions) {
        exchangeCompleteUpload(
                        organizationId,
                        managedPostgresqlId,
                        completeManagedPostgresqlImportUploadRequestBody,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeCompleteUpload(
            final UUID organizationId,
            final UUID managedPostgresqlId,
            final CompleteManagedPostgresqlImportUploadRequestBody
                    completeManagedPostgresqlImportUploadRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(managedPostgresqlId, "managed_postgresql_id");
        Objects.requireNonNull(completeManagedPostgresqlImportUploadRequestBody, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("managed-postgresqls")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "managed_postgresql_id",
                                        Utils.encodePathParam(
                                                "managed_postgresql_id",
                                                managedPostgresqlId,
                                                "simple",
                                                false)))
                        .addPathSegments("imports/complete-multipart")
                        .build();
        return client.call("POST", url)
                .json(completeManagedPostgresqlImportUploadRequestBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
     * @param createManagedPostgresqlImportCrdRequestBody the request body
     * @return the response body
     */
    public ManagedPostgresqlImportResponse createCrd(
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
     * @return the response body
     */
    public ManagedPostgresqlImportResponse createCrd(
            final UUID organizationId,
            final UUID managedPostgresqlId,
            final CreateManagedPostgresqlImportCrdRequestBody
                    createManagedPostgresqlImportCrdRequestBody,
            final RequestOptions requestOptions) {
        return exchangeCreateCrd(
                        organizationId,
                        managedPostgresqlId,
                        createManagedPostgresqlImportCrdRequestBody,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ManagedPostgresqlImportResponse> exchangeCreateCrd(
            final UUID organizationId,
            final UUID managedPostgresqlId,
            final CreateManagedPostgresqlImportCrdRequestBody
                    createManagedPostgresqlImportCrdRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(managedPostgresqlId, "managed_postgresql_id");
        Objects.requireNonNull(createManagedPostgresqlImportCrdRequestBody, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("managed-postgresqls")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "managed_postgresql_id",
                                        Utils.encodePathParam(
                                                "managed_postgresql_id",
                                                managedPostgresqlId,
                                                "simple",
                                                false)))
                        .addPathSegments("imports/crd")
                        .build();
        return client.call("POST", url)
                .json(createManagedPostgresqlImportCrdRequestBody)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "500")
                .options(requestOptions)
                .returning(ManagedPostgresqlImportResponse.class);
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/prepare-upload}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
     * @param prepareManagedPostgresqlImportUploadRequestBody the request body
     * @return the response body
     */
    public PrepareManagedPostgresqlImportUploadResponse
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
     * @return the response body
     */
    public PrepareManagedPostgresqlImportUploadResponse
            importsPrepareUploadOrganizationManagedPostgresql(
                    final UUID organizationId,
                    final UUID managedPostgresqlId,
                    final PrepareManagedPostgresqlImportUploadRequestBody
                            prepareManagedPostgresqlImportUploadRequestBody,
                    final RequestOptions requestOptions) {
        return exchangeImportsPrepareUploadOrganizationManagedPostgresql(
                        organizationId,
                        managedPostgresqlId,
                        prepareManagedPostgresqlImportUploadRequestBody,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<PrepareManagedPostgresqlImportUploadResponse>
            exchangeImportsPrepareUploadOrganizationManagedPostgresql(
                    final UUID organizationId,
                    final UUID managedPostgresqlId,
                    final PrepareManagedPostgresqlImportUploadRequestBody
                            prepareManagedPostgresqlImportUploadRequestBody,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(managedPostgresqlId, "managed_postgresql_id");
        Objects.requireNonNull(prepareManagedPostgresqlImportUploadRequestBody, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("managed-postgresqls")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "managed_postgresql_id",
                                        Utils.encodePathParam(
                                                "managed_postgresql_id",
                                                managedPostgresqlId,
                                                "simple",
                                                false)))
                        .addPathSegments("imports/prepare-upload")
                        .build();
        return client.call("POST", url)
                .json(prepareManagedPostgresqlImportUploadRequestBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "500")
                .options(requestOptions)
                .returning(PrepareManagedPostgresqlImportUploadResponse.class);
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
     * @return the response body
     */
    public UploadManagedPostgresqlImportResponse upload(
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
     * @return the response body
     */
    public UploadManagedPostgresqlImportResponse upload(
            final UUID organizationId,
            final UUID managedPostgresqlId,
            final String bucketName,
            final String fileName,
            final Long sizeBytes,
            final Upload body,
            final RequestOptions requestOptions) {
        return exchangeUpload(
                        organizationId,
                        managedPostgresqlId,
                        bucketName,
                        fileName,
                        sizeBytes,
                        body,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<UploadManagedPostgresqlImportResponse> exchangeUpload(
            final UUID organizationId,
            final UUID managedPostgresqlId,
            final String bucketName,
            final String fileName,
            final Long sizeBytes,
            final Upload body,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(managedPostgresqlId, "managed_postgresql_id");
        Objects.requireNonNull(bucketName, "bucket_name");
        Objects.requireNonNull(fileName, "file_name");
        Objects.requireNonNull(sizeBytes, "size_bytes");
        Objects.requireNonNull(body, "body");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("managed-postgresqls")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "managed_postgresql_id",
                                        Utils.encodePathParam(
                                                "managed_postgresql_id",
                                                managedPostgresqlId,
                                                "simple",
                                                false)))
                        .addPathSegments("imports/upload");
        url.addQueryParameter("bucket_name", bucketName);
        url.addQueryParameter("file_name", fileName);
        url.addQueryParameter("size_bytes", Utils.serializeQueryParam(sizeBytes));
        return client.call("PUT", url.build())
                .body(body.toRequestBody("application/octet-stream"))
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "500")
                .options(requestOptions)
                .returning(UploadManagedPostgresqlImportResponse.class);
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
         * @return the status, headers and body
         */
        public ApiResponse<ManagedPostgresqlImportResponse> retrieve(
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
         * @return the status, headers and body
         */
        public ApiResponse<ManagedPostgresqlImportResponse> retrieve(
                final UUID organizationId,
                final UUID importId,
                final RequestOptions requestOptions) {
            return ManagedPostgresqlImports.this
                    .exchangeRetrieve(organizationId, importId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param importId the {@code import_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ManagedPostgresqlImportCrdResponse> retrieveCrd(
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
         * @return the status, headers and body
         */
        public ApiResponse<ManagedPostgresqlImportCrdResponse> retrieveCrd(
                final UUID organizationId,
                final UUID importId,
                final RequestOptions requestOptions) {
            return ManagedPostgresqlImports.this
                    .exchangeRetrieveCrd(organizationId, importId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param importId the {@code import_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteCrd(final UUID organizationId, final UUID importId) {
            return deleteCrd(organizationId, importId, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param importId the {@code import_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteCrd(
                final UUID organizationId,
                final UUID importId,
                final RequestOptions requestOptions) {
            return ManagedPostgresqlImports.this
                    .exchangeDeleteCrd(organizationId, importId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param importId the {@code import_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ManagedPostgresqlImportLogsResponse> listLogs(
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
         * @return the status, headers and body
         */
        public ApiResponse<ManagedPostgresqlImportLogsResponse> listLogs(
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
         * @return the status, headers and body
         */
        public ApiResponse<ManagedPostgresqlImportLogsResponse> listLogs(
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
         * @return the status, headers and body
         */
        public ApiResponse<ManagedPostgresqlImportLogsResponse> listLogs(
                final UUID organizationId,
                final UUID importId,
                final ManagedPostgresqlImportsListLogsOptions options,
                final RequestOptions requestOptions) {
            return ManagedPostgresqlImports.this
                    .exchangeListLogs(organizationId, importId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
         * @return the status, headers and page
         */
        public ApiResponse<ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsPage>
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
         * @return the status, headers and page
         */
        public ApiResponse<ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsPage>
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
         * @return the status, headers and page
         */
        public ApiResponse<ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsPage>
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
         * @return the status, headers and page
         */
        public ApiResponse<ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsPage>
                listOrganizationManagedPostgresqlImports(
                        final UUID organizationId,
                        final UUID managedPostgresqlId,
                        final
                        ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsOptions
                                options,
                        final RequestOptions requestOptions) {
            ApiResponse<ManagedPostgresqlImportsPage> response =
                    exchangeListOrganizationManagedPostgresqlImports(
                                    organizationId, managedPostgresqlId, options, requestOptions)
                            .sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfListOrganizationManagedPostgresqlImports(
                            response.body(),
                            organizationId,
                            managedPostgresqlId,
                            options,
                            requestOptions));
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/abort-multipart}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
         * @param abortManagedPostgresqlImportUploadRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> importsAbortMultipartOrganizationManagedPostgresql(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> importsAbortMultipartOrganizationManagedPostgresql(
                final UUID organizationId,
                final UUID managedPostgresqlId,
                final AbortManagedPostgresqlImportUploadRequestBody
                        abortManagedPostgresqlImportUploadRequestBody,
                final RequestOptions requestOptions) {
            return ManagedPostgresqlImports.this
                    .exchangeImportsAbortMultipartOrganizationManagedPostgresql(
                            organizationId,
                            managedPostgresqlId,
                            abortManagedPostgresqlImportUploadRequestBody,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/complete-multipart}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
         * @param completeManagedPostgresqlImportUploadRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> completeUpload(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> completeUpload(
                final UUID organizationId,
                final UUID managedPostgresqlId,
                final CompleteManagedPostgresqlImportUploadRequestBody
                        completeManagedPostgresqlImportUploadRequestBody,
                final RequestOptions requestOptions) {
            return ManagedPostgresqlImports.this
                    .exchangeCompleteUpload(
                            organizationId,
                            managedPostgresqlId,
                            completeManagedPostgresqlImportUploadRequestBody,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
         * @param createManagedPostgresqlImportCrdRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<ManagedPostgresqlImportResponse> createCrd(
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
         * @return the status, headers and body
         */
        public ApiResponse<ManagedPostgresqlImportResponse> createCrd(
                final UUID organizationId,
                final UUID managedPostgresqlId,
                final CreateManagedPostgresqlImportCrdRequestBody
                        createManagedPostgresqlImportCrdRequestBody,
                final RequestOptions requestOptions) {
            return ManagedPostgresqlImports.this
                    .exchangeCreateCrd(
                            organizationId,
                            managedPostgresqlId,
                            createManagedPostgresqlImportCrdRequestBody,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/prepare-upload}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
         * @param prepareManagedPostgresqlImportUploadRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<PrepareManagedPostgresqlImportUploadResponse>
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
         * @return the status, headers and body
         */
        public ApiResponse<PrepareManagedPostgresqlImportUploadResponse>
                importsPrepareUploadOrganizationManagedPostgresql(
                        final UUID organizationId,
                        final UUID managedPostgresqlId,
                        final PrepareManagedPostgresqlImportUploadRequestBody
                                prepareManagedPostgresqlImportUploadRequestBody,
                        final RequestOptions requestOptions) {
            return ManagedPostgresqlImports.this
                    .exchangeImportsPrepareUploadOrganizationManagedPostgresql(
                            organizationId,
                            managedPostgresqlId,
                            prepareManagedPostgresqlImportUploadRequestBody,
                            requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<UploadManagedPostgresqlImportResponse> upload(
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
         * @return the status, headers and body
         */
        public ApiResponse<UploadManagedPostgresqlImportResponse> upload(
                final UUID organizationId,
                final UUID managedPostgresqlId,
                final String bucketName,
                final String fileName,
                final Long sizeBytes,
                final Upload body,
                final RequestOptions requestOptions) {
            return ManagedPostgresqlImports.this
                    .exchangeUpload(
                            organizationId,
                            managedPostgresqlId,
                            bucketName,
                            fileName,
                            sizeBytes,
                            body,
                            requestOptions)
                    .sendRaw();
        }
    }
}
