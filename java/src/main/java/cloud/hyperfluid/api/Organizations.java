// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CheckOrganizationNameAvailabilityResponseData;
import cloud.hyperfluid.models.CreateOrganizationRequestBody;
import cloud.hyperfluid.models.Org;
import cloud.hyperfluid.models.OrganizationOverviewResponse;
import cloud.hyperfluid.models.SetOrganizationLogsRetentionRequestBody;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code organizations} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Organizations {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Organizations(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/organizations}.
     *
     * @return the response body
     */
    public List<Org> list() {
        return list(OrganizationsListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations}.
     *
     * @param options the optional parameters
     * @return the response body
     */
    public List<Org> list(final OrganizationsListOptions options) {
        return list(options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<Org> list(final RequestOptions requestOptions) {
        return list(OrganizationsListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations}.
     *
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<Org> list(
            final OrganizationsListOptions options, final RequestOptions requestOptions) {
        return exchangeList(options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<Org>> exchangeList(
            final OrganizationsListOptions options, final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url = client.newUrlBuilder().addPathSegments("api/v1/organizations");
        String value1 = options.name().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("name", value1);
        }
        String value2 = options.slug().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("slug", value2);
        }
        Long value3 = options.limit().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value3));
        }
        Long value4 = options.offset().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("offset", Utils.serializeQueryParam(value4));
        }
        return client.withSecurity(List.of(List.of("shared_secret")))
                .call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<Org>>() {});
    }

    /**
     * {@code POST /api/v1/organizations/crd}.
     *
     * @param createOrganizationRequestBody the request body
     */
    public void createCrd(final CreateOrganizationRequestBody createOrganizationRequestBody) {
        createCrd(createOrganizationRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/crd}.
     *
     * @param createOrganizationRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void createCrd(
            final CreateOrganizationRequestBody createOrganizationRequestBody,
            final RequestOptions requestOptions) {
        exchangeCreateCrd(createOrganizationRequestBody, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeCreateCrd(
            final CreateOrganizationRequestBody createOrganizationRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(createOrganizationRequestBody, "body");
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v1/organizations/crd").build();
        return client.call("POST", url)
                .json(createOrganizationRequestBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "409", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code GET /api/v1/organizations/name-availability}.
     *
     * @param slug the {@code slug} required parameter
     * @return the response body
     */
    public CheckOrganizationNameAvailabilityResponseData checkNameAvailability(final String slug) {
        return checkNameAvailability(slug, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/name-availability}.
     *
     * @param slug the {@code slug} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CheckOrganizationNameAvailabilityResponseData checkNameAvailability(
            final String slug, final RequestOptions requestOptions) {
        return exchangeCheckNameAvailability(slug, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<CheckOrganizationNameAvailabilityResponseData>
            exchangeCheckNameAvailability(final String slug, final RequestOptions requestOptions) {
        Objects.requireNonNull(slug, "slug");
        HttpUrl.Builder url =
                client.newUrlBuilder().addPathSegments("api/v1/organizations/name-availability");
        url.addQueryParameter("slug", slug);
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(CheckOrganizationNameAvailabilityResponseData.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public Org retrieve(final UUID organizationId) {
        return retrieve(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Org retrieve(final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Org> exchangeRetrieve(
            final UUID organizationId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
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
                        .build();
        return client.withSecurity(List.of(List.of("shared_secret")))
                .call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(Org.class);
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     */
    public void deleteCrd(final UUID organizationId) {
        deleteCrd(organizationId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteCrd(final UUID organizationId, final RequestOptions requestOptions) {
        exchangeDeleteCrd(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteCrd(
            final UUID organizationId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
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
                        .addPathSegments("crd")
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * Set (or clear) the org's per-org logs retention (ADR-0020).
     *
     * <p>This is a query-time visibility clamp: the console never surfaces logs older than <code>
     * logs_retention_days</code> to the org's members. Disk retention stays global (30d) —
     * VictoriaLogs OSS has no per-tenant disk retention. <code>null</code> clears the clamp; a
     * value must be within <code>1..=30</code>.
     *
     * <p>Gated by <code>Permission::OrganizationUpdate</code> ("Change organization settings") —
     * the same permission any org-settings mutation requires — plus the org member guard, mirroring
     * the org detail route's scope.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param setOrganizationLogsRetentionRequestBody the request body
     * @return the response body
     */
    public Org updateLogsRetention(
            final UUID organizationId,
            final SetOrganizationLogsRetentionRequestBody setOrganizationLogsRetentionRequestBody) {
        return updateLogsRetention(
                organizationId, setOrganizationLogsRetentionRequestBody, RequestOptions.none());
    }

    /**
     * Set (or clear) the org's per-org logs retention (ADR-0020).
     *
     * <p>This is a query-time visibility clamp: the console never surfaces logs older than <code>
     * logs_retention_days</code> to the org's members. Disk retention stays global (30d) —
     * VictoriaLogs OSS has no per-tenant disk retention. <code>null</code> clears the clamp; a
     * value must be within <code>1..=30</code>.
     *
     * <p>Gated by <code>Permission::OrganizationUpdate</code> ("Change organization settings") —
     * the same permission any org-settings mutation requires — plus the org member guard, mirroring
     * the org detail route's scope.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param setOrganizationLogsRetentionRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Org updateLogsRetention(
            final UUID organizationId,
            final SetOrganizationLogsRetentionRequestBody setOrganizationLogsRetentionRequestBody,
            final RequestOptions requestOptions) {
        return exchangeUpdateLogsRetention(
                        organizationId, setOrganizationLogsRetentionRequestBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Org> exchangeUpdateLogsRetention(
            final UUID organizationId,
            final SetOrganizationLogsRetentionRequestBody setOrganizationLogsRetentionRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(setOrganizationLogsRetentionRequestBody, "body");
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
                        .addPathSegments("logs-retention")
                        .build();
        return client.withSecurity(List.of(List.of("shared_secret")))
                .call("PATCH", url)
                .json(setOrganizationLogsRetentionRequestBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "500")
                .options(requestOptions)
                .returning(Org.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/overview}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public OrganizationOverviewResponse retrieveOverview(final UUID organizationId) {
        return retrieveOverview(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/overview}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public OrganizationOverviewResponse retrieveOverview(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeRetrieveOverview(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<OrganizationOverviewResponse> exchangeRetrieveOverview(
            final UUID organizationId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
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
                        .addPathSegments("overview")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(OrganizationOverviewResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations}.
         *
         * @return the status, headers and body
         */
        public ApiResponse<List<Org>> list() {
            return list(OrganizationsListOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations}.
         *
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<List<Org>> list(final OrganizationsListOptions options) {
            return list(options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<Org>> list(final RequestOptions requestOptions) {
            return list(OrganizationsListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations}.
         *
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<Org>> list(
                final OrganizationsListOptions options, final RequestOptions requestOptions) {
            return Organizations.this.exchangeList(options, requestOptions).sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/crd}.
         *
         * @param createOrganizationRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> createCrd(
                final CreateOrganizationRequestBody createOrganizationRequestBody) {
            return createCrd(createOrganizationRequestBody, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/crd}.
         *
         * @param createOrganizationRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> createCrd(
                final CreateOrganizationRequestBody createOrganizationRequestBody,
                final RequestOptions requestOptions) {
            return Organizations.this
                    .exchangeCreateCrd(createOrganizationRequestBody, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/name-availability}.
         *
         * @param slug the {@code slug} required parameter
         * @return the status, headers and body
         */
        public ApiResponse<CheckOrganizationNameAvailabilityResponseData> checkNameAvailability(
                final String slug) {
            return checkNameAvailability(slug, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/name-availability}.
         *
         * @param slug the {@code slug} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CheckOrganizationNameAvailabilityResponseData> checkNameAvailability(
                final String slug, final RequestOptions requestOptions) {
            return Organizations.this.exchangeCheckNameAvailability(slug, requestOptions).sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Org> retrieve(final UUID organizationId) {
            return retrieve(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Org> retrieve(
                final UUID organizationId, final RequestOptions requestOptions) {
            return Organizations.this.exchangeRetrieve(organizationId, requestOptions).sendRaw();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteCrd(final UUID organizationId) {
            return deleteCrd(organizationId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteCrd(
                final UUID organizationId, final RequestOptions requestOptions) {
            return Organizations.this.exchangeDeleteCrd(organizationId, requestOptions).sendRaw();
        }

        /**
         * Set (or clear) the org's per-org logs retention (ADR-0020).
         *
         * <p>This is a query-time visibility clamp: the console never surfaces logs older than
         * <code>logs_retention_days</code> to the org's members. Disk retention stays global (30d)
         * — VictoriaLogs OSS has no per-tenant disk retention. <code>null</code> clears the clamp;
         * a value must be within <code>1..=30</code>.
         *
         * <p>Gated by <code>Permission::OrganizationUpdate</code> ("Change organization settings")
         * — the same permission any org-settings mutation requires — plus the org member guard,
         * mirroring the org detail route's scope.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param setOrganizationLogsRetentionRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<Org> updateLogsRetention(
                final UUID organizationId,
                final SetOrganizationLogsRetentionRequestBody
                        setOrganizationLogsRetentionRequestBody) {
            return updateLogsRetention(
                    organizationId, setOrganizationLogsRetentionRequestBody, RequestOptions.none());
        }

        /**
         * Set (or clear) the org's per-org logs retention (ADR-0020).
         *
         * <p>This is a query-time visibility clamp: the console never surfaces logs older than
         * <code>logs_retention_days</code> to the org's members. Disk retention stays global (30d)
         * — VictoriaLogs OSS has no per-tenant disk retention. <code>null</code> clears the clamp;
         * a value must be within <code>1..=30</code>.
         *
         * <p>Gated by <code>Permission::OrganizationUpdate</code> ("Change organization settings")
         * — the same permission any org-settings mutation requires — plus the org member guard,
         * mirroring the org detail route's scope.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param setOrganizationLogsRetentionRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Org> updateLogsRetention(
                final UUID organizationId,
                final SetOrganizationLogsRetentionRequestBody
                        setOrganizationLogsRetentionRequestBody,
                final RequestOptions requestOptions) {
            return Organizations.this
                    .exchangeUpdateLogsRetention(
                            organizationId, setOrganizationLogsRetentionRequestBody, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/overview}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<OrganizationOverviewResponse> retrieveOverview(
                final UUID organizationId) {
            return retrieveOverview(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/overview}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<OrganizationOverviewResponse> retrieveOverview(
                final UUID organizationId, final RequestOptions requestOptions) {
            return Organizations.this
                    .exchangeRetrieveOverview(organizationId, requestOptions)
                    .sendRaw();
        }
    }
}
