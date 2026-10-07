// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.AsyncPage;
import cloud.hyperfluid.AsyncPaginator;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CatalogModel;
import cloud.hyperfluid.models.ModelCatalogResponse;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code model_catalog} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class ModelCatalogAsync {
    private final ModelCatalog sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public ModelCatalogAsync(ModelCatalog sync) {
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
     * The models this organization may add, cheapest first.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ModelCatalogResponse> retrieve(final UUID organizationId) {
        return retrieve(organizationId, ModelCatalogRetrieveOptions.none(), RequestOptions.none());
    }

    /**
     * The models this organization may add, cheapest first.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ModelCatalogResponse> retrieve(
            final UUID organizationId, final ModelCatalogRetrieveOptions options) {
        return retrieve(organizationId, options, RequestOptions.none());
    }

    /**
     * The models this organization may add, cheapest first.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ModelCatalogResponse> retrieve(
            final UUID organizationId, final RequestOptions requestOptions) {
        return retrieve(organizationId, ModelCatalogRetrieveOptions.none(), requestOptions);
    }

    /**
     * The models this organization may add, cheapest first.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ModelCatalogResponse> retrieve(
            final UUID organizationId,
            final ModelCatalogRetrieveOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, options, requestOptions).sendAsync();
    }

    /**
     * Iterates over every item of {@link #retrieve}, fetching further pages on demand.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return every item, across pages
     */
    public AsyncPaginator<CatalogModel> retrieveIter(final UUID organizationId) {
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
    public AsyncPaginator<CatalogModel> retrieveIter(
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
    public AsyncPaginator<CatalogModel> retrieveIter(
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
    public AsyncPaginator<CatalogModel> retrieveIter(
            final UUID organizationId,
            final ModelCatalogRetrieveOptions options,
            final RequestOptions requestOptions) {
        return new AsyncPaginator<>(() -> pageOfRetrieve(organizationId, options, requestOptions));
    }

    private CompletableFuture<AsyncPage<CatalogModel>> pageOfRetrieve(
            final UUID organizationId,
            final ModelCatalogRetrieveOptions options,
            final RequestOptions requestOptions) {
        return retrieve(organizationId, options, requestOptions)
                .thenApply(
                        response -> {
                            List<CatalogModel> items = ModelCatalog.itemsOfRetrieve(response);
                            Long next =
                                    ModelCatalog.nextOfRetrieve(
                                            response, items, options.offset().orElse(0L));
                            return AsyncPage.of(
                                    items,
                                    next == null
                                            ? null
                                            : () ->
                                                    pageOfRetrieve(
                                                            organizationId,
                                                            options.toBuilder()
                                                                    .offset(next)
                                                                    .build(),
                                                            requestOptions));
                        });
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The models this organization may add, cheapest first.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ModelCatalogResponse>> retrieve(
                final UUID organizationId) {
            return retrieve(
                    organizationId, ModelCatalogRetrieveOptions.none(), RequestOptions.none());
        }

        /**
         * The models this organization may add, cheapest first.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ModelCatalogResponse>> retrieve(
                final UUID organizationId, final ModelCatalogRetrieveOptions options) {
            return retrieve(organizationId, options, RequestOptions.none());
        }

        /**
         * The models this organization may add, cheapest first.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ModelCatalogResponse>> retrieve(
                final UUID organizationId, final RequestOptions requestOptions) {
            return retrieve(organizationId, ModelCatalogRetrieveOptions.none(), requestOptions);
        }

        /**
         * The models this organization may add, cheapest first.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ModelCatalogResponse>> retrieve(
                final UUID organizationId,
                final ModelCatalogRetrieveOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, options, requestOptions).sendRawAsync();
        }
    }
}
