// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.models.CreatePostgresqlDataContainerRequestBody;
import cloud.hyperfluid.models.DataContainerOverview;

import okhttp3.HttpUrl;

import java.util.Objects;

/**
 * The {@code postgresql_create_postgresql_data_container} operations, blocking. {@link
 * #withRawResponse()} has the same methods returning the status and headers along with the body.
 */
public final class PostgresqlCreatePostgresqlDataContainer {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public PostgresqlCreatePostgresqlDataContainer(HyperfluidHttpClient client) {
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
     * Create a PostgreSQL data container, and wait for its catalog to be ready.
     *
     * <p>Deprecated: <code>POST /api/v1/data-docks/{data_dock_id}/catalogs</code> declares the same
     * catalog without blocking.
     *
     * @param createPostgresqlDataContainerRequestBody the request body
     * @return the response body
     * @deprecated the API deprecates this operation.
     */
    @Deprecated
    public DataContainerOverview createPostgresqlDataContainer(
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
     * @return the response body
     * @deprecated the API deprecates this operation.
     */
    @Deprecated
    public DataContainerOverview createPostgresqlDataContainer(
            final CreatePostgresqlDataContainerRequestBody createPostgresqlDataContainerRequestBody,
            final RequestOptions requestOptions) {
        return exchangeCreatePostgresqlDataContainer(
                        createPostgresqlDataContainerRequestBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<DataContainerOverview> exchangeCreatePostgresqlDataContainer(
            final CreatePostgresqlDataContainerRequestBody createPostgresqlDataContainerRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(createPostgresqlDataContainerRequestBody, "body");
        HttpUrl url =
                client.newUrlBuilder().addPathSegments("api/v1/data-containers/postgresql").build();
        return client.call("POST", url)
                .json(createPostgresqlDataContainerRequestBody)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "500")
                .options(requestOptions)
                .returning(DataContainerOverview.class);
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
         * @return the status, headers and body
         * @deprecated the API deprecates this operation.
         */
        @Deprecated
        public ApiResponse<DataContainerOverview> createPostgresqlDataContainer(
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
         * @return the status, headers and body
         * @deprecated the API deprecates this operation.
         */
        @Deprecated
        public ApiResponse<DataContainerOverview> createPostgresqlDataContainer(
                final CreatePostgresqlDataContainerRequestBody
                        createPostgresqlDataContainerRequestBody,
                final RequestOptions requestOptions) {
            return PostgresqlCreatePostgresqlDataContainer.this
                    .exchangeCreatePostgresqlDataContainer(
                            createPostgresqlDataContainerRequestBody, requestOptions)
                    .sendRaw();
        }
    }
}
