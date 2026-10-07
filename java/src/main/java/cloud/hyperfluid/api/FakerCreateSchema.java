// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateFakerSchemaRequest;
import cloud.hyperfluid.models.FakerSchemaOverview;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code faker_create_schema} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class FakerCreateSchema {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public FakerCreateSchema(HyperfluidHttpClient client) {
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
     * {@code POST /api/v1/data-containers/faker/{data_container_id}/schemas}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param createFakerSchemaRequest the request body
     * @return the response body
     */
    public FakerSchemaOverview createDataContainerFakerSchema(
            final UUID dataContainerId, final CreateFakerSchemaRequest createFakerSchemaRequest) {
        return createDataContainerFakerSchema(
                dataContainerId, createFakerSchemaRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/data-containers/faker/{data_container_id}/schemas}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param createFakerSchemaRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public FakerSchemaOverview createDataContainerFakerSchema(
            final UUID dataContainerId,
            final CreateFakerSchemaRequest createFakerSchemaRequest,
            final RequestOptions requestOptions) {
        return exchangeCreateDataContainerFakerSchema(
                        dataContainerId, createFakerSchemaRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<FakerSchemaOverview> exchangeCreateDataContainerFakerSchema(
            final UUID dataContainerId,
            final CreateFakerSchemaRequest createFakerSchemaRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(dataContainerId, "data_container_id");
        Objects.requireNonNull(createFakerSchemaRequest, "body");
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
                        .build();
        return client.call("POST", url)
                .json(createFakerSchemaRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(FakerSchemaOverview.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code POST /api/v1/data-containers/faker/{data_container_id}/schemas}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param createFakerSchemaRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<FakerSchemaOverview> createDataContainerFakerSchema(
                final UUID dataContainerId,
                final CreateFakerSchemaRequest createFakerSchemaRequest) {
            return createDataContainerFakerSchema(
                    dataContainerId, createFakerSchemaRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/data-containers/faker/{data_container_id}/schemas}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param createFakerSchemaRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<FakerSchemaOverview> createDataContainerFakerSchema(
                final UUID dataContainerId,
                final CreateFakerSchemaRequest createFakerSchemaRequest,
                final RequestOptions requestOptions) {
            return FakerCreateSchema.this
                    .exchangeCreateDataContainerFakerSchema(
                            dataContainerId, createFakerSchemaRequest, requestOptions)
                    .sendRaw();
        }
    }
}
