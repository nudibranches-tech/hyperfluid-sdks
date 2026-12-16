// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.InventoryKind;
import cloud.hyperfluid.models.InventoryStatus;
import cloud.hyperfluid.models.OrgHomeResponse;
import cloud.hyperfluid.models.OrgResourcesResponse;
import cloud.hyperfluid.models.ResourceSort;
import cloud.hyperfluid.models.SortDir;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code inventory} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Inventory {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Inventory(HyperfluidHttpClient client) {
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
     * What the caller has deployed in the organization: counts per kind and environment, what needs
     * attention and what was created lately. Read from the database only, and limited to what the
     * caller's own list pages would show.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public OrgHomeResponse retrieveOrganizationOverview(final UUID organizationId) {
        return retrieveOrganizationOverview(
                organizationId,
                InventoryRetrieveOrganizationOverviewOptions.none(),
                RequestOptions.none());
    }

    /**
     * What the caller has deployed in the organization: counts per kind and environment, what needs
     * attention and what was created lately. Read from the database only, and limited to what the
     * caller's own list pages would show.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public OrgHomeResponse retrieveOrganizationOverview(
            final UUID organizationId, final InventoryRetrieveOrganizationOverviewOptions options) {
        return retrieveOrganizationOverview(organizationId, options, RequestOptions.none());
    }

    /**
     * What the caller has deployed in the organization: counts per kind and environment, what needs
     * attention and what was created lately. Read from the database only, and limited to what the
     * caller's own list pages would show.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public OrgHomeResponse retrieveOrganizationOverview(
            final UUID organizationId, final RequestOptions requestOptions) {
        return retrieveOrganizationOverview(
                organizationId,
                InventoryRetrieveOrganizationOverviewOptions.none(),
                requestOptions);
    }

    /**
     * What the caller has deployed in the organization: counts per kind and environment, what needs
     * attention and what was created lately. Read from the database only, and limited to what the
     * caller's own list pages would show.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public OrgHomeResponse retrieveOrganizationOverview(
            final UUID organizationId,
            final InventoryRetrieveOrganizationOverviewOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieveOrganizationOverview(organizationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<OrgHomeResponse> exchangeRetrieveOrganizationOverview(
            final UUID organizationId,
            final InventoryRetrieveOrganizationOverviewOptions options,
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
                        .addPathSegments("overview");
        UUID value1 = options.environmentId().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("environment_id", Utils.serializeQueryParam(value1));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500", "503")
                .options(requestOptions)
                .returning(OrgHomeResponse.class);
    }

    /**
     * The resources the caller may see, with the filters of the home page.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public OrgResourcesResponse listOrganizationResources(final UUID organizationId) {
        return listOrganizationResources(
                organizationId,
                InventoryListOrganizationResourcesOptions.none(),
                RequestOptions.none());
    }

    /**
     * The resources the caller may see, with the filters of the home page.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public OrgResourcesResponse listOrganizationResources(
            final UUID organizationId, final InventoryListOrganizationResourcesOptions options) {
        return listOrganizationResources(organizationId, options, RequestOptions.none());
    }

    /**
     * The resources the caller may see, with the filters of the home page.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public OrgResourcesResponse listOrganizationResources(
            final UUID organizationId, final RequestOptions requestOptions) {
        return listOrganizationResources(
                organizationId, InventoryListOrganizationResourcesOptions.none(), requestOptions);
    }

    /**
     * The resources the caller may see, with the filters of the home page.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public OrgResourcesResponse listOrganizationResources(
            final UUID organizationId,
            final InventoryListOrganizationResourcesOptions options,
            final RequestOptions requestOptions) {
        return exchangeListOrganizationResources(organizationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<OrgResourcesResponse> exchangeListOrganizationResources(
            final UUID organizationId,
            final InventoryListOrganizationResourcesOptions options,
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
                        .addPathSegments("resources");
        Boolean value1 = options.mine().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("mine", Utils.serializeQueryParam(value1));
        }
        String value2 = options.q().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("q", value2);
        }
        Long value3 = options.page().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("page", Utils.serializeQueryParam(value3));
        }
        Long value4 = options.perPage().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("per_page", Utils.serializeQueryParam(value4));
        }
        ResourceSort value5 = options.sort().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("sort", Utils.serializeQueryParam(value5));
        }
        SortDir value6 = options.dir().orElse(null);
        if (value6 != null) {
            url.addQueryParameter("dir", Utils.serializeQueryParam(value6));
        }
        List<InventoryKind> value7 = options.kind().orElse(null);
        if (value7 != null) {
            Utils.addExplodedQueryParameter(url, "kind", value7);
        }
        List<UUID> value8 = options.environmentId().orElse(null);
        if (value8 != null) {
            Utils.addExplodedQueryParameter(url, "environment_id", value8);
        }
        List<InventoryStatus> value9 = options.status().orElse(null);
        if (value9 != null) {
            Utils.addExplodedQueryParameter(url, "status", value9);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "500", "503")
                .options(requestOptions)
                .returning(OrgResourcesResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * What the caller has deployed in the organization: counts per kind and environment, what
         * needs attention and what was created lately. Read from the database only, and limited to
         * what the caller's own list pages would show.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<OrgHomeResponse> retrieveOrganizationOverview(
                final UUID organizationId) {
            return retrieveOrganizationOverview(
                    organizationId,
                    InventoryRetrieveOrganizationOverviewOptions.none(),
                    RequestOptions.none());
        }

        /**
         * What the caller has deployed in the organization: counts per kind and environment, what
         * needs attention and what was created lately. Read from the database only, and limited to
         * what the caller's own list pages would show.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<OrgHomeResponse> retrieveOrganizationOverview(
                final UUID organizationId,
                final InventoryRetrieveOrganizationOverviewOptions options) {
            return retrieveOrganizationOverview(organizationId, options, RequestOptions.none());
        }

        /**
         * What the caller has deployed in the organization: counts per kind and environment, what
         * needs attention and what was created lately. Read from the database only, and limited to
         * what the caller's own list pages would show.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<OrgHomeResponse> retrieveOrganizationOverview(
                final UUID organizationId, final RequestOptions requestOptions) {
            return retrieveOrganizationOverview(
                    organizationId,
                    InventoryRetrieveOrganizationOverviewOptions.none(),
                    requestOptions);
        }

        /**
         * What the caller has deployed in the organization: counts per kind and environment, what
         * needs attention and what was created lately. Read from the database only, and limited to
         * what the caller's own list pages would show.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<OrgHomeResponse> retrieveOrganizationOverview(
                final UUID organizationId,
                final InventoryRetrieveOrganizationOverviewOptions options,
                final RequestOptions requestOptions) {
            return Inventory.this
                    .exchangeRetrieveOrganizationOverview(organizationId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * The resources the caller may see, with the filters of the home page.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<OrgResourcesResponse> listOrganizationResources(
                final UUID organizationId) {
            return listOrganizationResources(
                    organizationId,
                    InventoryListOrganizationResourcesOptions.none(),
                    RequestOptions.none());
        }

        /**
         * The resources the caller may see, with the filters of the home page.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<OrgResourcesResponse> listOrganizationResources(
                final UUID organizationId,
                final InventoryListOrganizationResourcesOptions options) {
            return listOrganizationResources(organizationId, options, RequestOptions.none());
        }

        /**
         * The resources the caller may see, with the filters of the home page.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<OrgResourcesResponse> listOrganizationResources(
                final UUID organizationId, final RequestOptions requestOptions) {
            return listOrganizationResources(
                    organizationId,
                    InventoryListOrganizationResourcesOptions.none(),
                    requestOptions);
        }

        /**
         * The resources the caller may see, with the filters of the home page.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<OrgResourcesResponse> listOrganizationResources(
                final UUID organizationId,
                final InventoryListOrganizationResourcesOptions options,
                final RequestOptions requestOptions) {
            return Inventory.this
                    .exchangeListOrganizationResources(organizationId, options, requestOptions)
                    .sendRaw();
        }
    }
}
