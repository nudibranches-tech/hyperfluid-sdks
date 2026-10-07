// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.Page;
import cloud.hyperfluid.Paginator;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateManagedPostgresqlBackupCrdRequestBody;
import cloud.hyperfluid.models.ManagedPostgresqlBackupCrdResponse;
import cloud.hyperfluid.models.ManagedPostgresqlBackupResponse;
import cloud.hyperfluid.models.ManagedPostgresqlBackupsPage;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code managed_postgresql_backups} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class ManagedPostgresqlBackups {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public ManagedPostgresqlBackups(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/organizations/{organization_id}/managed-postgresql-backups/{backup_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param backupId the {@code backup_id} path parameter
     * @return the response body
     */
    public ManagedPostgresqlBackupResponse retrieve(
            final UUID organizationId, final UUID backupId) {
        return retrieve(organizationId, backupId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/managed-postgresql-backups/{backup_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param backupId the {@code backup_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ManagedPostgresqlBackupResponse retrieve(
            final UUID organizationId, final UUID backupId, final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, backupId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ManagedPostgresqlBackupResponse> exchangeRetrieve(
            final UUID organizationId, final UUID backupId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(backupId, "backup_id");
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
                        .addPathSegments("managed-postgresql-backups")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "backup_id",
                                        Utils.encodePathParam(
                                                "backup_id", backupId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(ManagedPostgresqlBackupResponse.class);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/managed-postgresql-backups/{backup_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param backupId the {@code backup_id} path parameter
     * @return the response body
     */
    public ManagedPostgresqlBackupCrdResponse retrieveCrd(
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
     * @return the response body
     */
    public ManagedPostgresqlBackupCrdResponse retrieveCrd(
            final UUID organizationId, final UUID backupId, final RequestOptions requestOptions) {
        return exchangeRetrieveCrd(organizationId, backupId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ManagedPostgresqlBackupCrdResponse> exchangeRetrieveCrd(
            final UUID organizationId, final UUID backupId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(backupId, "backup_id");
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
                        .addPathSegments("managed-postgresql-backups")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "backup_id",
                                        Utils.encodePathParam(
                                                "backup_id", backupId, "simple", false)))
                        .addPathSegments("crd")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(ManagedPostgresqlBackupCrdResponse.class);
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/managed-postgresql-backups/{backup_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param backupId the {@code backup_id} path parameter
     */
    public void deleteCrd(final UUID organizationId, final UUID backupId) {
        deleteCrd(organizationId, backupId, RequestOptions.none());
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/managed-postgresql-backups/{backup_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param backupId the {@code backup_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteCrd(
            final UUID organizationId, final UUID backupId, final RequestOptions requestOptions) {
        exchangeDeleteCrd(organizationId, backupId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteCrd(
            final UUID organizationId, final UUID backupId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(backupId, "backup_id");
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
                        .addPathSegments("managed-postgresql-backups")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "backup_id",
                                        Utils.encodePathParam(
                                                "backup_id", backupId, "simple", false)))
                        .addPathSegments("crd")
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/backups}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
     * @return the response body
     */
    public ManagedPostgresqlBackupsPage listOrganizationManagedPostgresqlBackups(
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
     * @return the response body
     */
    public ManagedPostgresqlBackupsPage listOrganizationManagedPostgresqlBackups(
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
     * @return the response body
     */
    public ManagedPostgresqlBackupsPage listOrganizationManagedPostgresqlBackups(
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
     * @return the response body
     */
    public ManagedPostgresqlBackupsPage listOrganizationManagedPostgresqlBackups(
            final UUID organizationId,
            final UUID managedPostgresqlId,
            final ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListOrganizationManagedPostgresqlBackups(
                        organizationId, managedPostgresqlId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ManagedPostgresqlBackupsPage>
            exchangeListOrganizationManagedPostgresqlBackups(
                    final UUID organizationId,
                    final UUID managedPostgresqlId,
                    final ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsOptions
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
                        .addPathSegments("backups");
        Long value1 = options.page().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("page", Utils.serializeQueryParam(value1));
        }
        Long value2 = options.limit().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value2));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(ManagedPostgresqlBackupsPage.class);
    }

    /**
     * Iterates over every item of {@link #listOrganizationManagedPostgresqlBackups}, fetching
     * further pages on demand.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
     * @return every item, across pages
     */
    public Paginator<ManagedPostgresqlBackupResponse> listOrganizationManagedPostgresqlBackupsIter(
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
    public Paginator<ManagedPostgresqlBackupResponse> listOrganizationManagedPostgresqlBackupsIter(
            final UUID organizationId,
            final UUID managedPostgresqlId,
            final ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsOptions options) {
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
    public Paginator<ManagedPostgresqlBackupResponse> listOrganizationManagedPostgresqlBackupsIter(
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
    public Paginator<ManagedPostgresqlBackupResponse> listOrganizationManagedPostgresqlBackupsIter(
            final UUID organizationId,
            final UUID managedPostgresqlId,
            final ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsOptions options,
            final RequestOptions requestOptions) {
        return new Paginator<>(
                () ->
                        pageOfListOrganizationManagedPostgresqlBackups(
                                organizationId, managedPostgresqlId, options, requestOptions));
    }

    private Page<ManagedPostgresqlBackupResponse> pageOfListOrganizationManagedPostgresqlBackups(
            final UUID organizationId,
            final UUID managedPostgresqlId,
            final ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsOptions options,
            final RequestOptions requestOptions) {
        ManagedPostgresqlBackupsPage response =
                listOrganizationManagedPostgresqlBackups(
                        organizationId, managedPostgresqlId, options, requestOptions);
        List<ManagedPostgresqlBackupResponse> items =
                itemsOfListOrganizationManagedPostgresqlBackups(response);
        Long next =
                nextOfListOrganizationManagedPostgresqlBackups(
                        response, items, options.page().orElse(0L));
        return Page.of(
                items,
                next == null
                        ? null
                        : () ->
                                pageOfListOrganizationManagedPostgresqlBackups(
                                        organizationId,
                                        managedPostgresqlId,
                                        options.toBuilder().page(next).build(),
                                        requestOptions));
    }

    static List<ManagedPostgresqlBackupResponse> itemsOfListOrganizationManagedPostgresqlBackups(
            ManagedPostgresqlBackupsPage response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static Long nextOfListOrganizationManagedPostgresqlBackups(
            ManagedPostgresqlBackupsPage response,
            List<ManagedPostgresqlBackupResponse> items,
            Long current) {
        if (items.isEmpty()) {
            return null;
        }
        return current + 1;
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/backups/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
     * @param createManagedPostgresqlBackupCrdRequestBody the request body
     * @return the response body
     */
    public ManagedPostgresqlBackupResponse createCrd(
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
     * @return the response body
     */
    public ManagedPostgresqlBackupResponse createCrd(
            final UUID organizationId,
            final UUID managedPostgresqlId,
            final CreateManagedPostgresqlBackupCrdRequestBody
                    createManagedPostgresqlBackupCrdRequestBody,
            final RequestOptions requestOptions) {
        return exchangeCreateCrd(
                        organizationId,
                        managedPostgresqlId,
                        createManagedPostgresqlBackupCrdRequestBody,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ManagedPostgresqlBackupResponse> exchangeCreateCrd(
            final UUID organizationId,
            final UUID managedPostgresqlId,
            final CreateManagedPostgresqlBackupCrdRequestBody
                    createManagedPostgresqlBackupCrdRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(managedPostgresqlId, "managed_postgresql_id");
        Objects.requireNonNull(createManagedPostgresqlBackupCrdRequestBody, "body");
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
                        .addPathSegments("backups/crd")
                        .build();
        return client.call("POST", url)
                .json(createManagedPostgresqlBackupCrdRequestBody)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "500")
                .options(requestOptions)
                .returning(ManagedPostgresqlBackupResponse.class);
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
         * @return the status, headers and body
         */
        public ApiResponse<ManagedPostgresqlBackupResponse> retrieve(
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
         * @return the status, headers and body
         */
        public ApiResponse<ManagedPostgresqlBackupResponse> retrieve(
                final UUID organizationId,
                final UUID backupId,
                final RequestOptions requestOptions) {
            return ManagedPostgresqlBackups.this
                    .exchangeRetrieve(organizationId, backupId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresql-backups/{backup_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param backupId the {@code backup_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ManagedPostgresqlBackupCrdResponse> retrieveCrd(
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
         * @return the status, headers and body
         */
        public ApiResponse<ManagedPostgresqlBackupCrdResponse> retrieveCrd(
                final UUID organizationId,
                final UUID backupId,
                final RequestOptions requestOptions) {
            return ManagedPostgresqlBackups.this
                    .exchangeRetrieveCrd(organizationId, backupId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/managed-postgresql-backups/{backup_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param backupId the {@code backup_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteCrd(final UUID organizationId, final UUID backupId) {
            return deleteCrd(organizationId, backupId, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/managed-postgresql-backups/{backup_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param backupId the {@code backup_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteCrd(
                final UUID organizationId,
                final UUID backupId,
                final RequestOptions requestOptions) {
            return ManagedPostgresqlBackups.this
                    .exchangeDeleteCrd(organizationId, backupId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/backups}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ManagedPostgresqlBackupsPage> listOrganizationManagedPostgresqlBackups(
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
         * @return the status, headers and body
         */
        public ApiResponse<ManagedPostgresqlBackupsPage> listOrganizationManagedPostgresqlBackups(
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
         * @return the status, headers and body
         */
        public ApiResponse<ManagedPostgresqlBackupsPage> listOrganizationManagedPostgresqlBackups(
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
         * @return the status, headers and body
         */
        public ApiResponse<ManagedPostgresqlBackupsPage> listOrganizationManagedPostgresqlBackups(
                final UUID organizationId,
                final UUID managedPostgresqlId,
                final ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsOptions
                        options,
                final RequestOptions requestOptions) {
            return ManagedPostgresqlBackups.this
                    .exchangeListOrganizationManagedPostgresqlBackups(
                            organizationId, managedPostgresqlId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/backups/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param managedPostgresqlId the {@code managed_postgresql_id} path parameter
         * @param createManagedPostgresqlBackupCrdRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<ManagedPostgresqlBackupResponse> createCrd(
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
         * @return the status, headers and body
         */
        public ApiResponse<ManagedPostgresqlBackupResponse> createCrd(
                final UUID organizationId,
                final UUID managedPostgresqlId,
                final CreateManagedPostgresqlBackupCrdRequestBody
                        createManagedPostgresqlBackupCrdRequestBody,
                final RequestOptions requestOptions) {
            return ManagedPostgresqlBackups.this
                    .exchangeCreateCrd(
                            organizationId,
                            managedPostgresqlId,
                            createManagedPostgresqlBackupCrdRequestBody,
                            requestOptions)
                    .sendRaw();
        }
    }
}
