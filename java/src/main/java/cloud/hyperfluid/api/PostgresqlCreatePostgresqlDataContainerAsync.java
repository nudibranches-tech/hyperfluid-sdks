// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreatePostgresqlDataContainerRequestBody;
import cloud.hyperfluid.models.DataContainerOverview;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code postgresql_create_postgresql_data_container} operations, without blocking: each method
 * returns a {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class PostgresqlCreatePostgresqlDataContainerAsync {
    private final PostgresqlCreatePostgresqlDataContainer sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public PostgresqlCreatePostgresqlDataContainerAsync(
            PostgresqlCreatePostgresqlDataContainer sync) {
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
     * Create a PostgreSQL data container, and wait for its catalog to be ready.
     *
     * <p>Deprecated: <code>POST /api/v1/data-docks/{data_dock_id}/catalogs</code> declares the same
     * catalog without blocking.
     *
     * @param createPostgresqlDataContainerRequestBody the request body
     * @return the response body, once received
     * @deprecated the API deprecates this operation.
     */
    @Deprecated
    public CompletableFuture<DataContainerOverview> createPostgresqlDataContainer(
            final CreatePostgresqlDataContainerRequestBody
                    createPostgresqlDataContainerRequestBody) {
        return createPostgresqlDataContainer(
                createPostgresqlDataContainerRequestBody, RequestOptions.none());
    }

    /**
     * Create a PostgreSQL data container, and wait for its catalog to be ready.
     *
     * <p>Deprecated: <code>POST /api/v1/data-docks/{data_dock_id}/catalogs</code> declares the same
     * catalog without blocking.
     *
     * @param createPostgresqlDataContainerRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     * @deprecated the API deprecates this operation.
     */
    @Deprecated
    public CompletableFuture<DataContainerOverview> createPostgresqlDataContainer(
            final CreatePostgresqlDataContainerRequestBody createPostgresqlDataContainerRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreatePostgresqlDataContainer(
                        createPostgresqlDataContainerRequestBody, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Create a PostgreSQL data container, and wait for its catalog to be ready.
         *
         * <p>Deprecated: <code>POST /api/v1/data-docks/{data_dock_id}/catalogs</code> declares the
         * same catalog without blocking.
         *
         * @param createPostgresqlDataContainerRequestBody the request body
         * @return the status, headers and body, once received
         * @deprecated the API deprecates this operation.
         */
        @Deprecated
        public CompletableFuture<ApiResponse<DataContainerOverview>> createPostgresqlDataContainer(
                final CreatePostgresqlDataContainerRequestBody
                        createPostgresqlDataContainerRequestBody) {
            return createPostgresqlDataContainer(
                    createPostgresqlDataContainerRequestBody, RequestOptions.none());
        }

        /**
         * Create a PostgreSQL data container, and wait for its catalog to be ready.
         *
         * <p>Deprecated: <code>POST /api/v1/data-docks/{data_dock_id}/catalogs</code> declares the
         * same catalog without blocking.
         *
         * @param createPostgresqlDataContainerRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         * @deprecated the API deprecates this operation.
         */
        @Deprecated
        public CompletableFuture<ApiResponse<DataContainerOverview>> createPostgresqlDataContainer(
                final CreatePostgresqlDataContainerRequestBody
                        createPostgresqlDataContainerRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCreatePostgresqlDataContainer(
                            createPostgresqlDataContainerRequestBody, requestOptions)
                    .sendRawAsync();
        }
    }
}
