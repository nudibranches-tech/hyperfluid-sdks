// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.Page;
import cloud.hyperfluid.Paginator;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CatalogModel;
import cloud.hyperfluid.models.ModelCatalogResponse;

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
     * The models this organization may add, cheapest first.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public ModelCatalogResponse retrieve(final UUID organizationId) {
        return retrieve(organizationId, ModelCatalogRetrieveOptions.none(), RequestOptions.none());
    }

    /**
     * The models this organization may add, cheapest first.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public ModelCatalogResponse retrieve(
            final UUID organizationId, final ModelCatalogRetrieveOptions options) {
        return retrieve(organizationId, options, RequestOptions.none());
    }

    /**
     * The models this organization may add, cheapest first.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ModelCatalogResponse retrieve(
            final UUID organizationId, final RequestOptions requestOptions) {
        return retrieve(organizationId, ModelCatalogRetrieveOptions.none(), requestOptions);
    }

    /**
     * The models this organization may add, cheapest first.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ModelCatalogResponse retrieve(
            final UUID organizationId,
            final ModelCatalogRetrieveOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, options, requestOptions).send();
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
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(ModelCatalogResponse.class);
    }

    /**
     * Iterates over every item of {@link #retrieve}, fetching further pages on demand.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return every item, across pages
     */
    public Paginator<CatalogModel> retrieveIter(final UUID organizationId) {
        return retrieveIter(
                organizationId, ModelCatalogRetrieveOptions.none(), RequestOptions.none());
    }

    /**
     * Iterates over every item of {@link #retrieve}, fetching further pages on demand.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters, the first page's included
     * @return every item, across pages
     */
    public Paginator<CatalogModel> retrieveIter(
            final UUID organizationId, final ModelCatalogRetrieveOptions options) {
        return retrieveIter(organizationId, options, RequestOptions.none());
    }

    /**
     * Iterates over every item of {@link #retrieve}, fetching further pages on demand.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of each call
     * @return every item, across pages
     */
    public Paginator<CatalogModel> retrieveIter(
            final UUID organizationId, final RequestOptions requestOptions) {
        return retrieveIter(organizationId, ModelCatalogRetrieveOptions.none(), requestOptions);
    }

    /**
     * Iterates over every item of {@link #retrieve}, fetching further pages on demand.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters, the first page's included
     * @param requestOptions headers, timeout and retries of each call
     * @return every item, across pages
     */
    public Paginator<CatalogModel> retrieveIter(
            final UUID organizationId,
            final ModelCatalogRetrieveOptions options,
            final RequestOptions requestOptions) {
        return new Paginator<>(() -> pageOfRetrieve(organizationId, options, requestOptions));
    }

    private Page<CatalogModel> pageOfRetrieve(
            final UUID organizationId,
            final ModelCatalogRetrieveOptions options,
            final RequestOptions requestOptions) {
        ModelCatalogResponse response = retrieve(organizationId, options, requestOptions);
        List<CatalogModel> items = itemsOfRetrieve(response);
        Long next = nextOfRetrieve(response, items, options.offset().orElse(0L));
        return Page.of(
                items,
                next == null
                        ? null
                        : () ->
                                pageOfRetrieve(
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
         * The models this organization may add, cheapest first.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ModelCatalogResponse> retrieve(final UUID organizationId) {
            return retrieve(
                    organizationId, ModelCatalogRetrieveOptions.none(), RequestOptions.none());
        }

        /**
         * The models this organization may add, cheapest first.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<ModelCatalogResponse> retrieve(
                final UUID organizationId, final ModelCatalogRetrieveOptions options) {
            return retrieve(organizationId, options, RequestOptions.none());
        }

        /**
         * The models this organization may add, cheapest first.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ModelCatalogResponse> retrieve(
                final UUID organizationId, final RequestOptions requestOptions) {
            return retrieve(organizationId, ModelCatalogRetrieveOptions.none(), requestOptions);
        }

        /**
         * The models this organization may add, cheapest first.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ModelCatalogResponse> retrieve(
                final UUID organizationId,
                final ModelCatalogRetrieveOptions options,
                final RequestOptions requestOptions) {
            return ModelCatalog.this
                    .exchangeRetrieve(organizationId, options, requestOptions)
                    .sendRaw();
        }
    }
}
