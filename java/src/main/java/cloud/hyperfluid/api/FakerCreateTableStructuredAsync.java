// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateFakerTableStructuredRequest;
import cloud.hyperfluid.models.FakerTableOverview;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code faker_create_table_structured} operations, without blocking: each method returns a
 * {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class FakerCreateTableStructuredAsync {
    private final FakerCreateTableStructured sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public FakerCreateTableStructuredAsync(FakerCreateTableStructured sync) {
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
     * {@code POST
     * /api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}/tables/structured}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param schemaId the {@code schema_id} path parameter
     * @param createFakerTableStructuredRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<FakerTableOverview> createFakerTableStructured(
            final UUID dataContainerId,
            final UUID schemaId,
            final CreateFakerTableStructuredRequest createFakerTableStructuredRequest) {
        return createFakerTableStructured(
                dataContainerId,
                schemaId,
                createFakerTableStructuredRequest,
                RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}/tables/structured}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param schemaId the {@code schema_id} path parameter
     * @param createFakerTableStructuredRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<FakerTableOverview> createFakerTableStructured(
            final UUID dataContainerId,
            final UUID schemaId,
            final CreateFakerTableStructuredRequest createFakerTableStructuredRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateFakerTableStructured(
                        dataContainerId,
                        schemaId,
                        createFakerTableStructuredRequest,
                        requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code POST
         * /api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}/tables/structured}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param schemaId the {@code schema_id} path parameter
         * @param createFakerTableStructuredRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FakerTableOverview>> createFakerTableStructured(
                final UUID dataContainerId,
                final UUID schemaId,
                final CreateFakerTableStructuredRequest createFakerTableStructuredRequest) {
            return createFakerTableStructured(
                    dataContainerId,
                    schemaId,
                    createFakerTableStructuredRequest,
                    RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}/tables/structured}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param schemaId the {@code schema_id} path parameter
         * @param createFakerTableStructuredRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FakerTableOverview>> createFakerTableStructured(
                final UUID dataContainerId,
                final UUID schemaId,
                final CreateFakerTableStructuredRequest createFakerTableStructuredRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateFakerTableStructured(
                            dataContainerId,
                            schemaId,
                            createFakerTableStructuredRequest,
                            requestOptions)
                    .sendRawAsync();
        }
    }
}
