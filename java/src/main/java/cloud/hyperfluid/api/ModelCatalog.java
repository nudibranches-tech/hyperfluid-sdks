// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CatalogModel;
import cloud.hyperfluid.models.ModelCatalogResponse;
import cloud.hyperfluid.models.ModelCatalogSort;
import cloud.hyperfluid.models.SortDir;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code model_catalog} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class ModelCatalog {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public ModelCatalog(HyperfluidHttpClient client) {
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
     * The models this organization may add, cheapest first unless <code>sort</code> asks otherwise.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the page: the response body, its items and the way to the next pages
     */
    public ModelCatalogRetrievePage retrieve(final UUID organizationId) {
        return retrieve(organizationId, ModelCatalogRetrieveOptions.none(), RequestOptions.none());
    }

    /**
     * The models this organization may add, cheapest first unless <code>sort</code> asks otherwise.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public ModelCatalogRetrievePage retrieve(
            final UUID organizationId, final ModelCatalogRetrieveOptions options) {
        return retrieve(organizationId, options, RequestOptions.none());
    }

    /**
     * The models this organization may add, cheapest first unless <code>sort</code> asks otherwise.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public ModelCatalogRetrievePage retrieve(
            final UUID organizationId, final RequestOptions requestOptions) {
        return retrieve(organizationId, ModelCatalogRetrieveOptions.none(), requestOptions);
    }

    /**
     * The models this organization may add, cheapest first unless <code>sort</code> asks otherwise.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public ModelCatalogRetrievePage retrieve(
            final UUID organizationId,
            final ModelCatalogRetrieveOptions options,
            final RequestOptions requestOptions) {
        return pageOfRetrieve(
                exchangeRetrieve(organizationId, options, requestOptions).send(),
                organizationId,
                options,
                requestOptions);
    }

    HyperfluidHttpClient.Exchange<ModelCatalogResponse> exchangeRetrieve(
            final UUID organizationId,
            final ModelCatalogRetrieveOptions options,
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
                        .addPathSegments("sapience/model-catalog");
        String value1 = options.search().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("search", value1);
        }
        String value2 = options.vendor().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("vendor", value2);
        }
        Long value3 = options.limit().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value3));
        }
        Long value4 = options.offset().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("offset", Utils.serializeQueryParam(value4));
        }
        ModelCatalogSort value5 = options.sort().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("sort", Utils.serializeQueryParam(value5));
        }
        SortDir value6 = options.dir().orElse(null);
        if (value6 != null) {
            url.addQueryParameter("dir", Utils.serializeQueryParam(value6));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(ModelCatalogResponse.class);
    }

    private ModelCatalogRetrievePage pageOfRetrieve(
            ModelCatalogResponse response,
            final UUID organizationId,
            final ModelCatalogRetrieveOptions options,
            final RequestOptions requestOptions) {
        List<CatalogModel> items = itemsOfRetrieve(response);
        Long next = nextOfRetrieve(response, items, options.offset().orElse(0L));
        return new ModelCatalogRetrievePage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                retrieve(
                                        organizationId,
                                        options.toBuilder().offset(next).build(),
                                        requestOptions));
    }

    static List<CatalogModel> itemsOfRetrieve(ModelCatalogResponse response) {
        return Utils.optional(response.models()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static Long nextOfRetrieve(
            ModelCatalogResponse response, List<CatalogModel> items, Long current) {
        if (items.isEmpty()) {
            return null;
        }
        Long next = current + items.size();
        long total = Utils.optional(response.total()).map(Number::longValue).orElse(Long.MAX_VALUE);
        if (next >= total) {
            return null;
        }
        return next;
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The models this organization may add, cheapest first unless <code>sort</code> asks
         * otherwise.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and page
         */
        public ApiResponse<ModelCatalogRetrievePage> retrieve(final UUID organizationId) {
            return retrieve(
                    organizationId, ModelCatalogRetrieveOptions.none(), RequestOptions.none());
        }

        /**
         * The models this organization may add, cheapest first unless <code>sort</code> asks
         * otherwise.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page
         */
        public ApiResponse<ModelCatalogRetrievePage> retrieve(
                final UUID organizationId, final ModelCatalogRetrieveOptions options) {
            return retrieve(organizationId, options, RequestOptions.none());
        }

        /**
         * The models this organization may add, cheapest first unless <code>sort</code> asks
         * otherwise.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<ModelCatalogRetrievePage> retrieve(
                final UUID organizationId, final RequestOptions requestOptions) {
            return retrieve(organizationId, ModelCatalogRetrieveOptions.none(), requestOptions);
        }

        /**
         * The models this organization may add, cheapest first unless <code>sort</code> asks
         * otherwise.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<ModelCatalogRetrievePage> retrieve(
                final UUID organizationId,
                final ModelCatalogRetrieveOptions options,
                final RequestOptions requestOptions) {
            ApiResponse<ModelCatalogResponse> response =
                    exchangeRetrieve(organizationId, options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfRetrieve(response.body(), organizationId, options, requestOptions));
        }
    }
}
