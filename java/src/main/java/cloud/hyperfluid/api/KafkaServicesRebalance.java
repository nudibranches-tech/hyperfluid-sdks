// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.ApproveKafkaRebalanceRequest;
import cloud.hyperfluid.models.KafkaRebalanceResponse;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code kafka_services.rebalance} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class KafkaServicesRebalance {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public KafkaServicesRebalance(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/rebalance}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @return the response body
     */
    public KafkaRebalanceResponse retrieve(final UUID kafkaServiceId) {
        return retrieve(kafkaServiceId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/rebalance}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public KafkaRebalanceResponse retrieve(
            final UUID kafkaServiceId, final RequestOptions requestOptions) {
        return exchangeRetrieve(kafkaServiceId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<KafkaRebalanceResponse> exchangeRetrieve(
            final UUID kafkaServiceId, final RequestOptions requestOptions) {
        Objects.requireNonNull(kafkaServiceId, "kafka_service_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/kafka-services")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "kafka_service_id",
                                        Utils.encodePathParam(
                                                "kafka_service_id",
                                                kafkaServiceId,
                                                "simple",
                                                false)))
                        .addPathSegments("rebalance")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(KafkaRebalanceResponse.class);
    }

    /**
     * {@code POST /api/v1/kafka-services/{kafka_service_id}/rebalance}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @return the response body
     */
    public KafkaRebalanceResponse create(final UUID kafkaServiceId) {
        return create(kafkaServiceId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/kafka-services/{kafka_service_id}/rebalance}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public KafkaRebalanceResponse create(
            final UUID kafkaServiceId, final RequestOptions requestOptions) {
        return exchangeCreate(kafkaServiceId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<KafkaRebalanceResponse> exchangeCreate(
            final UUID kafkaServiceId, final RequestOptions requestOptions) {
        Objects.requireNonNull(kafkaServiceId, "kafka_service_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/kafka-services")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "kafka_service_id",
                                        Utils.encodePathParam(
                                                "kafka_service_id",
                                                kafkaServiceId,
                                                "simple",
                                                false)))
                        .addPathSegments("rebalance")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "500")
                .options(requestOptions)
                .returning(KafkaRebalanceResponse.class);
    }

    /**
     * {@code POST /api/v1/kafka-services/{kafka_service_id}/rebalance/approve}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param approveKafkaRebalanceRequest the request body
     * @return the response body
     */
    public KafkaRebalanceResponse approve(
            final UUID kafkaServiceId,
            final ApproveKafkaRebalanceRequest approveKafkaRebalanceRequest) {
        return approve(kafkaServiceId, approveKafkaRebalanceRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/kafka-services/{kafka_service_id}/rebalance/approve}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param approveKafkaRebalanceRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public KafkaRebalanceResponse approve(
            final UUID kafkaServiceId,
            final ApproveKafkaRebalanceRequest approveKafkaRebalanceRequest,
            final RequestOptions requestOptions) {
        return exchangeApprove(kafkaServiceId, approveKafkaRebalanceRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<KafkaRebalanceResponse> exchangeApprove(
            final UUID kafkaServiceId,
            final ApproveKafkaRebalanceRequest approveKafkaRebalanceRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(kafkaServiceId, "kafka_service_id");
        Objects.requireNonNull(approveKafkaRebalanceRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/kafka-services")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "kafka_service_id",
                                        Utils.encodePathParam(
                                                "kafka_service_id",
                                                kafkaServiceId,
                                                "simple",
                                                false)))
                        .addPathSegments("rebalance/approve")
                        .build();
        return client.call("POST", url)
                .json(approveKafkaRebalanceRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "403",
                        "404",
                        "409",
                        "422",
                        "500")
                .options(requestOptions)
                .returning(KafkaRebalanceResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/rebalance}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<KafkaRebalanceResponse> retrieve(final UUID kafkaServiceId) {
            return retrieve(kafkaServiceId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/rebalance}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<KafkaRebalanceResponse> retrieve(
                final UUID kafkaServiceId, final RequestOptions requestOptions) {
            return KafkaServicesRebalance.this
                    .exchangeRetrieve(kafkaServiceId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/kafka-services/{kafka_service_id}/rebalance}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<KafkaRebalanceResponse> create(final UUID kafkaServiceId) {
            return create(kafkaServiceId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/kafka-services/{kafka_service_id}/rebalance}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<KafkaRebalanceResponse> create(
                final UUID kafkaServiceId, final RequestOptions requestOptions) {
            return KafkaServicesRebalance.this
                    .exchangeCreate(kafkaServiceId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/kafka-services/{kafka_service_id}/rebalance/approve}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param approveKafkaRebalanceRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<KafkaRebalanceResponse> approve(
                final UUID kafkaServiceId,
                final ApproveKafkaRebalanceRequest approveKafkaRebalanceRequest) {
            return approve(kafkaServiceId, approveKafkaRebalanceRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/kafka-services/{kafka_service_id}/rebalance/approve}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param approveKafkaRebalanceRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<KafkaRebalanceResponse> approve(
                final UUID kafkaServiceId,
                final ApproveKafkaRebalanceRequest approveKafkaRebalanceRequest,
                final RequestOptions requestOptions) {
            return KafkaServicesRebalance.this
                    .exchangeApprove(kafkaServiceId, approveKafkaRebalanceRequest, requestOptions)
                    .sendRaw();
        }
    }
}
