// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.models.CreateIcebergDataContainerRequestBody;
import cloud.hyperfluid.models.DataContainerOverview;

import okhttp3.HttpUrl;

import java.util.Objects;

/**
 * The {@code iceberg_create_iceberg_data_container} operations, blocking. {@link
 * #withRawResponse()} has the same methods returning the status and headers along with the body.
 */
public final class IcebergCreateIcebergDataContainer {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public IcebergCreateIcebergDataContainer(HyperfluidHttpClient client) {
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
     * Create an Iceberg data container, and wait for its catalog to be ready.
     *
     * <p>Deprecated: <code>POST /api/v1/data-docks/{data_dock_id}/catalogs</code> declares the same
     * catalog without blocking.
     *
     * @param createIcebergDataContainerRequestBody the request body
     * @return the response body
     * @deprecated the API deprecates this operation.
     */
    @Deprecated
    public DataContainerOverview createIcebergDataContainer(
            final CreateIcebergDataContainerRequestBody createIcebergDataContainerRequestBody) {
        return createIcebergDataContainer(
                createIcebergDataContainerRequestBody, RequestOptions.none());
    }

    /**
     * Create an Iceberg data container, and wait for its catalog to be ready.
     *
     * <p>Deprecated: <code>POST /api/v1/data-docks/{data_dock_id}/catalogs</code> declares the same
     * catalog without blocking.
     *
     * @param createIcebergDataContainerRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     * @deprecated the API deprecates this operation.
     */
    @Deprecated
    public DataContainerOverview createIcebergDataContainer(
            final CreateIcebergDataContainerRequestBody createIcebergDataContainerRequestBody,
            final RequestOptions requestOptions) {
        return exchangeCreateIcebergDataContainer(
                        createIcebergDataContainerRequestBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<DataContainerOverview> exchangeCreateIcebergDataContainer(
            final CreateIcebergDataContainerRequestBody createIcebergDataContainerRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(createIcebergDataContainerRequestBody, "body");
        HttpUrl url =
                client.newUrlBuilder().addPathSegments("api/v1/data-containers/iceberg").build();
        return client.call("POST", url)
                .json(createIcebergDataContainerRequestBody)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "422",
                        "500")
                .options(requestOptions)
                .returning(DataContainerOverview.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Create an Iceberg data container, and wait for its catalog to be ready.
         *
         * <p>Deprecated: <code>POST /api/v1/data-docks/{data_dock_id}/catalogs</code> declares the
         * same catalog without blocking.
         *
         * @param createIcebergDataContainerRequestBody the request body
         * @return the status, headers and body
         * @deprecated the API deprecates this operation.
         */
        @Deprecated
        public ApiResponse<DataContainerOverview> createIcebergDataContainer(
                final CreateIcebergDataContainerRequestBody createIcebergDataContainerRequestBody) {
            return createIcebergDataContainer(
                    createIcebergDataContainerRequestBody, RequestOptions.none());
        }

        /**
         * Create an Iceberg data container, and wait for its catalog to be ready.
         *
         * <p>Deprecated: <code>POST /api/v1/data-docks/{data_dock_id}/catalogs</code> declares the
         * same catalog without blocking.
         *
         * @param createIcebergDataContainerRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         * @deprecated the API deprecates this operation.
         */
        @Deprecated
        public ApiResponse<DataContainerOverview> createIcebergDataContainer(
                final CreateIcebergDataContainerRequestBody createIcebergDataContainerRequestBody,
                final RequestOptions requestOptions) {
            return IcebergCreateIcebergDataContainer.this
                    .exchangeCreateIcebergDataContainer(
                            createIcebergDataContainerRequestBody, requestOptions)
                    .sendRaw();
        }
    }
}
