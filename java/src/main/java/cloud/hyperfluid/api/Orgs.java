// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.DataDock;
import cloud.hyperfluid.models.RefreshDataDocksResponse;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code orgs} operations, blocking. {@link #withRawResponse()} has the same methods returning
 * the status and headers along with the body.
 */
public final class Orgs {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Orgs(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/orgs/{organization_id}/data-docks}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public List<DataDock> listDataDocks(final UUID organizationId) {
        return listDataDocks(
                organizationId, OrgsListDataDocksOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/data-docks}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public List<DataDock> listDataDocks(
            final UUID organizationId, final OrgsListDataDocksOptions options) {
        return listDataDocks(organizationId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/data-docks}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<DataDock> listDataDocks(
            final UUID organizationId, final RequestOptions requestOptions) {
        return listDataDocks(organizationId, OrgsListDataDocksOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/data-docks}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<DataDock> listDataDocks(
            final UUID organizationId,
            final OrgsListDataDocksOptions options,
            final RequestOptions requestOptions) {
        return exchangeListDataDocks(organizationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<DataDock>> exchangeListDataDocks(
            final UUID organizationId,
            final OrgsListDataDocksOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/orgs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("data-docks");
        String value1 = options.slug().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("slug", value1);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<DataDock>>() {});
    }

    /**
     * {@code POST /api/v1/orgs/{organization_id}/data-docks/refresh}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public RefreshDataDocksResponse refreshDataDocks(final UUID organizationId) {
        return refreshDataDocks(organizationId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/orgs/{organization_id}/data-docks/refresh}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public RefreshDataDocksResponse refreshDataDocks(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeRefreshDataDocks(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<RefreshDataDocksResponse> exchangeRefreshDataDocks(
            final UUID organizationId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/orgs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("data-docks/refresh")
                        .build();
        return client.withSecurity(List.of(List.of("api_key")))
                .call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(RefreshDataDocksResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/orgs/{organization_id}/data-docks}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<DataDock>> listDataDocks(final UUID organizationId) {
            return listDataDocks(
                    organizationId, OrgsListDataDocksOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/data-docks}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<List<DataDock>> listDataDocks(
                final UUID organizationId, final OrgsListDataDocksOptions options) {
            return listDataDocks(organizationId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/data-docks}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<DataDock>> listDataDocks(
                final UUID organizationId, final RequestOptions requestOptions) {
            return listDataDocks(organizationId, OrgsListDataDocksOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/data-docks}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<DataDock>> listDataDocks(
                final UUID organizationId,
                final OrgsListDataDocksOptions options,
                final RequestOptions requestOptions) {
            return Orgs.this
                    .exchangeListDataDocks(organizationId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/orgs/{organization_id}/data-docks/refresh}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<RefreshDataDocksResponse> refreshDataDocks(final UUID organizationId) {
            return refreshDataDocks(organizationId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/orgs/{organization_id}/data-docks/refresh}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<RefreshDataDocksResponse> refreshDataDocks(
                final UUID organizationId, final RequestOptions requestOptions) {
            return Orgs.this.exchangeRefreshDataDocks(organizationId, requestOptions).sendRaw();
        }
    }
}
