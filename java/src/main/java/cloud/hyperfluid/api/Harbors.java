// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.DataDockExternalResponseData;
import cloud.hyperfluid.models.EnableSqlEngineRequest;
import cloud.hyperfluid.models.EnableSqlEngineResponse;
import cloud.hyperfluid.models.EnvironmentDirectoryEntry;
import cloud.hyperfluid.models.EnvironmentGovernance;
import cloud.hyperfluid.models.Harbor;
import cloud.hyperfluid.models.HarborNetworkIsolationResponse;
import cloud.hyperfluid.models.SetHarborNetworkIsolationRequest;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code harbors} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Harbors {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final HarborsCrd crd;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Harbors(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.crd = new HarborsCrd(client);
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
     * The {@code crd} operations.
     *
     * @return the operations
     */
    public HarborsCrd crd() {
        return crd;
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/data-docks}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<DataDockExternalResponseData> listDataDocks(final UUID harborId) {
        return listDataDocks(harborId, HarborsListDataDocksOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/data-docks}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public List<DataDockExternalResponseData> listDataDocks(
            final UUID harborId, final HarborsListDataDocksOptions options) {
        return listDataDocks(harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/data-docks}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<DataDockExternalResponseData> listDataDocks(
            final UUID harborId, final RequestOptions requestOptions) {
        return listDataDocks(harborId, HarborsListDataDocksOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/data-docks}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<DataDockExternalResponseData> listDataDocks(
            final UUID harborId,
            final HarborsListDataDocksOptions options,
            final RequestOptions requestOptions) {
        return exchangeListDataDocks(harborId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<DataDockExternalResponseData>> exchangeListDataDocks(
            final UUID harborId,
            final HarborsListDataDocksOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("data-docks");
        String value1 = options.slug().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("slug", value1);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<DataDockExternalResponseData>>() {});
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/sql-engine/enable}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param enableSqlEngineRequest the request body
     * @return the response body
     */
    public EnableSqlEngineResponse enableSqlEngine(
            final UUID harborId, final EnableSqlEngineRequest enableSqlEngineRequest) {
        return enableSqlEngine(harborId, enableSqlEngineRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/harbors/{harbor_id}/sql-engine/enable}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param enableSqlEngineRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public EnableSqlEngineResponse enableSqlEngine(
            final UUID harborId,
            final EnableSqlEngineRequest enableSqlEngineRequest,
            final RequestOptions requestOptions) {
        return exchangeEnableSqlEngine(harborId, enableSqlEngineRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<EnableSqlEngineResponse> exchangeEnableSqlEngine(
            final UUID harborId,
            final EnableSqlEngineRequest enableSqlEngineRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(enableSqlEngineRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("sql-engine/enable")
                        .build();
        return client.call("POST", url)
                .json(enableSqlEngineRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "422",
                        "429",
                        "500")
                .options(requestOptions)
                .returning(EnableSqlEngineResponse.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/environments/directory}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public List<EnvironmentDirectoryEntry> listOrganizationEnvironmentsDirectory(
            final UUID organizationId) {
        return listOrganizationEnvironmentsDirectory(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/environments/directory}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<EnvironmentDirectoryEntry> listOrganizationEnvironmentsDirectory(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeListOrganizationEnvironmentsDirectory(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<EnvironmentDirectoryEntry>>
            exchangeListOrganizationEnvironmentsDirectory(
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
                        .addPathSegments("environments/directory")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<EnvironmentDirectoryEntry>>() {});
    }

    /**
     * Lists the harbors the caller may read: all of them with an org-wide <code>harbor:read</code>,
     * otherwise only those a harbor-scoped grant reaches.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public List<Harbor> list(final UUID organizationId) {
        return list(organizationId, HarborsListOptions.none(), RequestOptions.none());
    }

    /**
     * Lists the harbors the caller may read: all of them with an org-wide <code>harbor:read</code>,
     * otherwise only those a harbor-scoped grant reaches.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public List<Harbor> list(final UUID organizationId, final HarborsListOptions options) {
        return list(organizationId, options, RequestOptions.none());
    }

    /**
     * Lists the harbors the caller may read: all of them with an org-wide <code>harbor:read</code>,
     * otherwise only those a harbor-scoped grant reaches.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<Harbor> list(final UUID organizationId, final RequestOptions requestOptions) {
        return list(organizationId, HarborsListOptions.none(), requestOptions);
    }

    /**
     * Lists the harbors the caller may read: all of them with an org-wide <code>harbor:read</code>,
     * otherwise only those a harbor-scoped grant reaches.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<Harbor> list(
            final UUID organizationId,
            final HarborsListOptions options,
            final RequestOptions requestOptions) {
        return exchangeList(organizationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<Harbor>> exchangeList(
            final UUID organizationId,
            final HarborsListOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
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
                        .addPathSegments("harbors");
        String value1 = options.name().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("name", value1);
        }
        String value2 = options.slug().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("slug", value2);
        }
        String value3 = options.q().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("q", value3);
        }
        Long value4 = options.limit().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value4));
        }
        Long value5 = options.offset().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("offset", Utils.serializeQueryParam(value5));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<Harbor>>() {});
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/governance}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public EnvironmentGovernance retrieveGovernance(
            final UUID organizationId, final UUID harborId) {
        return retrieveGovernance(organizationId, harborId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/governance}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public EnvironmentGovernance retrieveGovernance(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeRetrieveGovernance(organizationId, harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<EnvironmentGovernance> exchangeRetrieveGovernance(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("governance")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(EnvironmentGovernance.class);
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/governance}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param environmentGovernance the request body
     * @return the response body
     */
    public EnvironmentGovernance updateGovernance(
            final UUID organizationId,
            final UUID harborId,
            final EnvironmentGovernance environmentGovernance) {
        return updateGovernance(
                organizationId, harborId, environmentGovernance, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/governance}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param environmentGovernance the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public EnvironmentGovernance updateGovernance(
            final UUID organizationId,
            final UUID harborId,
            final EnvironmentGovernance environmentGovernance,
            final RequestOptions requestOptions) {
        return exchangeUpdateGovernance(
                        organizationId, harborId, environmentGovernance, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<EnvironmentGovernance> exchangeUpdateGovernance(
            final UUID organizationId,
            final UUID harborId,
            final EnvironmentGovernance environmentGovernance,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(environmentGovernance, "body");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("governance")
                        .build();
        return client.call("PUT", url)
                .json(environmentGovernance)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(EnvironmentGovernance.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/network-isolation}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public HarborNetworkIsolationResponse retrieveNetworkIsolation(
            final UUID organizationId, final UUID harborId) {
        return retrieveNetworkIsolation(organizationId, harborId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/network-isolation}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public HarborNetworkIsolationResponse retrieveNetworkIsolation(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeRetrieveNetworkIsolation(organizationId, harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<HarborNetworkIsolationResponse> exchangeRetrieveNetworkIsolation(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("network-isolation")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(HarborNetworkIsolationResponse.class);
    }

    /**
     * Switch a harbor between <code>lenient</code> and <code>strict</code> east-west isolation.
     *
     * <p>Writes <code>spec.networkIsolation</code> on the Harbor CR; the operator re-renders the
     * network policies of the harbor's workloads on its next reconcile.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param setHarborNetworkIsolationRequest the request body
     * @return the response body
     */
    public HarborNetworkIsolationResponse updateNetworkIsolation(
            final UUID organizationId,
            final UUID harborId,
            final SetHarborNetworkIsolationRequest setHarborNetworkIsolationRequest) {
        return updateNetworkIsolation(
                organizationId, harborId, setHarborNetworkIsolationRequest, RequestOptions.none());
    }

    /**
     * Switch a harbor between <code>lenient</code> and <code>strict</code> east-west isolation.
     *
     * <p>Writes <code>spec.networkIsolation</code> on the Harbor CR; the operator re-renders the
     * network policies of the harbor's workloads on its next reconcile.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param setHarborNetworkIsolationRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public HarborNetworkIsolationResponse updateNetworkIsolation(
            final UUID organizationId,
            final UUID harborId,
            final SetHarborNetworkIsolationRequest setHarborNetworkIsolationRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdateNetworkIsolation(
                        organizationId, harborId, setHarborNetworkIsolationRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<HarborNetworkIsolationResponse> exchangeUpdateNetworkIsolation(
            final UUID organizationId,
            final UUID harborId,
            final SetHarborNetworkIsolationRequest setHarborNetworkIsolationRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(setHarborNetworkIsolationRequest, "body");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("network-isolation")
                        .build();
        return client.call("PUT", url)
                .json(setHarborNetworkIsolationRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(HarborNetworkIsolationResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code crd} operations.
         *
         * @return the operations
         */
        public HarborsCrd.WithRawResponse crd() {
            return Harbors.this.crd.withRawResponse();
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/data-docks}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<DataDockExternalResponseData>> listDataDocks(final UUID harborId) {
            return listDataDocks(
                    harborId, HarborsListDataDocksOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/data-docks}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<List<DataDockExternalResponseData>> listDataDocks(
                final UUID harborId, final HarborsListDataDocksOptions options) {
            return listDataDocks(harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/data-docks}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<DataDockExternalResponseData>> listDataDocks(
                final UUID harborId, final RequestOptions requestOptions) {
            return listDataDocks(harborId, HarborsListDataDocksOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/data-docks}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<DataDockExternalResponseData>> listDataDocks(
                final UUID harborId,
                final HarborsListDataDocksOptions options,
                final RequestOptions requestOptions) {
            return Harbors.this.exchangeListDataDocks(harborId, options, requestOptions).sendRaw();
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/sql-engine/enable}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param enableSqlEngineRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<EnableSqlEngineResponse> enableSqlEngine(
                final UUID harborId, final EnableSqlEngineRequest enableSqlEngineRequest) {
            return enableSqlEngine(harborId, enableSqlEngineRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/harbors/{harbor_id}/sql-engine/enable}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param enableSqlEngineRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<EnableSqlEngineResponse> enableSqlEngine(
                final UUID harborId,
                final EnableSqlEngineRequest enableSqlEngineRequest,
                final RequestOptions requestOptions) {
            return Harbors.this
                    .exchangeEnableSqlEngine(harborId, enableSqlEngineRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/environments/directory}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<EnvironmentDirectoryEntry>> listOrganizationEnvironmentsDirectory(
                final UUID organizationId) {
            return listOrganizationEnvironmentsDirectory(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/environments/directory}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<EnvironmentDirectoryEntry>> listOrganizationEnvironmentsDirectory(
                final UUID organizationId, final RequestOptions requestOptions) {
            return Harbors.this
                    .exchangeListOrganizationEnvironmentsDirectory(organizationId, requestOptions)
                    .sendRaw();
        }

        /**
         * Lists the harbors the caller may read: all of them with an org-wide <code>harbor:read
         * </code>, otherwise only those a harbor-scoped grant reaches.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<Harbor>> list(final UUID organizationId) {
            return list(organizationId, HarborsListOptions.none(), RequestOptions.none());
        }

        /**
         * Lists the harbors the caller may read: all of them with an org-wide <code>harbor:read
         * </code>, otherwise only those a harbor-scoped grant reaches.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<List<Harbor>> list(
                final UUID organizationId, final HarborsListOptions options) {
            return list(organizationId, options, RequestOptions.none());
        }

        /**
         * Lists the harbors the caller may read: all of them with an org-wide <code>harbor:read
         * </code>, otherwise only those a harbor-scoped grant reaches.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<Harbor>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return list(organizationId, HarborsListOptions.none(), requestOptions);
        }

        /**
         * Lists the harbors the caller may read: all of them with an org-wide <code>harbor:read
         * </code>, otherwise only those a harbor-scoped grant reaches.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<Harbor>> list(
                final UUID organizationId,
                final HarborsListOptions options,
                final RequestOptions requestOptions) {
            return Harbors.this.exchangeList(organizationId, options, requestOptions).sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/governance}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<EnvironmentGovernance> retrieveGovernance(
                final UUID organizationId, final UUID harborId) {
            return retrieveGovernance(organizationId, harborId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/governance}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<EnvironmentGovernance> retrieveGovernance(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return Harbors.this
                    .exchangeRetrieveGovernance(organizationId, harborId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/governance}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param environmentGovernance the request body
         * @return the status, headers and body
         */
        public ApiResponse<EnvironmentGovernance> updateGovernance(
                final UUID organizationId,
                final UUID harborId,
                final EnvironmentGovernance environmentGovernance) {
            return updateGovernance(
                    organizationId, harborId, environmentGovernance, RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/governance}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param environmentGovernance the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<EnvironmentGovernance> updateGovernance(
                final UUID organizationId,
                final UUID harborId,
                final EnvironmentGovernance environmentGovernance,
                final RequestOptions requestOptions) {
            return Harbors.this
                    .exchangeUpdateGovernance(
                            organizationId, harborId, environmentGovernance, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/network-isolation}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<HarborNetworkIsolationResponse> retrieveNetworkIsolation(
                final UUID organizationId, final UUID harborId) {
            return retrieveNetworkIsolation(organizationId, harborId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/network-isolation}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<HarborNetworkIsolationResponse> retrieveNetworkIsolation(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return Harbors.this
                    .exchangeRetrieveNetworkIsolation(organizationId, harborId, requestOptions)
                    .sendRaw();
        }

        /**
         * Switch a harbor between <code>lenient</code> and <code>strict</code> east-west isolation.
         *
         * <p>Writes <code>spec.networkIsolation</code> on the Harbor CR; the operator re-renders
         * the network policies of the harbor's workloads on its next reconcile.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param setHarborNetworkIsolationRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<HarborNetworkIsolationResponse> updateNetworkIsolation(
                final UUID organizationId,
                final UUID harborId,
                final SetHarborNetworkIsolationRequest setHarborNetworkIsolationRequest) {
            return updateNetworkIsolation(
                    organizationId,
                    harborId,
                    setHarborNetworkIsolationRequest,
                    RequestOptions.none());
        }

        /**
         * Switch a harbor between <code>lenient</code> and <code>strict</code> east-west isolation.
         *
         * <p>Writes <code>spec.networkIsolation</code> on the Harbor CR; the operator re-renders
         * the network policies of the harbor's workloads on its next reconcile.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param setHarborNetworkIsolationRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<HarborNetworkIsolationResponse> updateNetworkIsolation(
                final UUID organizationId,
                final UUID harborId,
                final SetHarborNetworkIsolationRequest setHarborNetworkIsolationRequest,
                final RequestOptions requestOptions) {
            return Harbors.this
                    .exchangeUpdateNetworkIsolation(
                            organizationId,
                            harborId,
                            setHarborNetworkIsolationRequest,
                            requestOptions)
                    .sendRaw();
        }
    }
}
