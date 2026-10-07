// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateFakerTableStructuredRequest;
import cloud.hyperfluid.models.FakerTableOverview;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code faker_create_table_structured} operations, blocking. {@link #withRawResponse()} has
 * the same methods returning the status and headers along with the body.
 */
public final class FakerCreateTableStructured {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public FakerCreateTableStructured(HyperfluidHttpClient client) {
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
     * {@code POST
     * /api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}/tables/structured}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param schemaId the {@code schema_id} path parameter
     * @param createFakerTableStructuredRequest the request body
     * @return the response body
     */
    public FakerTableOverview createFakerTableStructured(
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
     * @return the response body
     */
    public FakerTableOverview createFakerTableStructured(
            final UUID dataContainerId,
            final UUID schemaId,
            final CreateFakerTableStructuredRequest createFakerTableStructuredRequest,
            final RequestOptions requestOptions) {
        return exchangeCreateFakerTableStructured(
                        dataContainerId,
                        schemaId,
                        createFakerTableStructuredRequest,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<FakerTableOverview> exchangeCreateFakerTableStructured(
            final UUID dataContainerId,
            final UUID schemaId,
            final CreateFakerTableStructuredRequest createFakerTableStructuredRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(dataContainerId, "data_container_id");
        Objects.requireNonNull(schemaId, "schema_id");
        Objects.requireNonNull(createFakerTableStructuredRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/data-containers/faker")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "data_container_id",
                                        Utils.encodePathParam(
                                                "data_container_id",
                                                dataContainerId,
                                                "simple",
                                                false)))
                        .addPathSegments("schemas")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "schema_id",
                                        Utils.encodePathParam(
                                                "schema_id", schemaId, "simple", false)))
                        .addPathSegments("tables/structured")
                        .build();
        return client.call("POST", url)
                .json(createFakerTableStructuredRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(FakerTableOverview.class);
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
         * @return the status, headers and body
         */
        public ApiResponse<FakerTableOverview> createFakerTableStructured(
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
         * @return the status, headers and body
         */
        public ApiResponse<FakerTableOverview> createFakerTableStructured(
                final UUID dataContainerId,
                final UUID schemaId,
                final CreateFakerTableStructuredRequest createFakerTableStructuredRequest,
                final RequestOptions requestOptions) {
            return FakerCreateTableStructured.this
                    .exchangeCreateFakerTableStructured(
                            dataContainerId,
                            schemaId,
                            createFakerTableStructuredRequest,
                            requestOptions)
                    .sendRaw();
        }
    }
}
