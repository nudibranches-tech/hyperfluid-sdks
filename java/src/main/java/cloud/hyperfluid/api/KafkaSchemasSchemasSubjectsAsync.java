// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CheckKafkaSchemaCompatibilityRequest;
import cloud.hyperfluid.models.KafkaSchemaCompatibilityCheckResponse;
import cloud.hyperfluid.models.KafkaSchemaCompatibilityResponse;
import cloud.hyperfluid.models.KafkaSchemaResponse;
import cloud.hyperfluid.models.KafkaSchemaSubjectsResponse;
import cloud.hyperfluid.models.KafkaSchemaVersionsResponse;
import cloud.hyperfluid.models.RegisterKafkaSchemaRequest;
import cloud.hyperfluid.models.RegisterKafkaSchemaResponse;
import cloud.hyperfluid.models.SetKafkaSchemaCompatibilityRequest;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code kafka_schemas.schemas.subjects} operations, without blocking: each method returns a
 * {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class KafkaSchemasSchemasSubjectsAsync {
    private final KafkaSchemasSchemasSubjects sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public KafkaSchemasSchemasSubjectsAsync(KafkaSchemasSchemasSubjects sync) {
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
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/schemas/subjects}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<KafkaSchemaSubjectsResponse> list(final UUID kafkaServiceId) {
        return list(kafkaServiceId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/schemas/subjects}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<KafkaSchemaSubjectsResponse> list(
            final UUID kafkaServiceId, final RequestOptions requestOptions) {
        return sync.exchangeList(kafkaServiceId, requestOptions).sendAsync();
    }

    /**
     * {@code PUT
     * /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/compatibility}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param subject the {@code subject} path parameter
     * @param setKafkaSchemaCompatibilityRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<KafkaSchemaCompatibilityResponse> updateCompatibility(
            final UUID kafkaServiceId,
            final String subject,
            final SetKafkaSchemaCompatibilityRequest setKafkaSchemaCompatibilityRequest) {
        return updateCompatibility(
                kafkaServiceId, subject, setKafkaSchemaCompatibilityRequest, RequestOptions.none());
    }

    /**
     * {@code PUT
     * /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/compatibility}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param subject the {@code subject} path parameter
     * @param setKafkaSchemaCompatibilityRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<KafkaSchemaCompatibilityResponse> updateCompatibility(
            final UUID kafkaServiceId,
            final String subject,
            final SetKafkaSchemaCompatibilityRequest setKafkaSchemaCompatibilityRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateCompatibility(
                        kafkaServiceId, subject, setKafkaSchemaCompatibilityRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/compatibility-check}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param subject the {@code subject} path parameter
     * @param checkKafkaSchemaCompatibilityRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<KafkaSchemaCompatibilityCheckResponse> checkKafkaCompatibility(
            final UUID kafkaServiceId,
            final String subject,
            final CheckKafkaSchemaCompatibilityRequest checkKafkaSchemaCompatibilityRequest) {
        return checkKafkaCompatibility(
                kafkaServiceId,
                subject,
                checkKafkaSchemaCompatibilityRequest,
                RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/compatibility-check}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param subject the {@code subject} path parameter
     * @param checkKafkaSchemaCompatibilityRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<KafkaSchemaCompatibilityCheckResponse> checkKafkaCompatibility(
            final UUID kafkaServiceId,
            final String subject,
            final CheckKafkaSchemaCompatibilityRequest checkKafkaSchemaCompatibilityRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCheckKafkaCompatibility(
                        kafkaServiceId,
                        subject,
                        checkKafkaSchemaCompatibilityRequest,
                        requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/versions}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param subject the {@code subject} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<KafkaSchemaVersionsResponse> listVersions(
            final UUID kafkaServiceId, final String subject) {
        return listVersions(kafkaServiceId, subject, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/versions}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param subject the {@code subject} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<KafkaSchemaVersionsResponse> listVersions(
            final UUID kafkaServiceId, final String subject, final RequestOptions requestOptions) {
        return sync.exchangeListVersions(kafkaServiceId, subject, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/versions}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param subject the {@code subject} path parameter
     * @param registerKafkaSchemaRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<RegisterKafkaSchemaResponse> createVersion(
            final UUID kafkaServiceId,
            final String subject,
            final RegisterKafkaSchemaRequest registerKafkaSchemaRequest) {
        return createVersion(
                kafkaServiceId, subject, registerKafkaSchemaRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/versions}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param subject the {@code subject} path parameter
     * @param registerKafkaSchemaRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RegisterKafkaSchemaResponse> createVersion(
            final UUID kafkaServiceId,
            final String subject,
            final RegisterKafkaSchemaRequest registerKafkaSchemaRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateVersion(
                        kafkaServiceId, subject, registerKafkaSchemaRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/versions/{version}}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param subject the {@code subject} path parameter
     * @param version the {@code version} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<KafkaSchemaResponse> retrieveVersion(
            final UUID kafkaServiceId, final String subject, final String version) {
        return retrieveVersion(kafkaServiceId, subject, version, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/versions/{version}}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param subject the {@code subject} path parameter
     * @param version the {@code version} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<KafkaSchemaResponse> retrieveVersion(
            final UUID kafkaServiceId,
            final String subject,
            final String version,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveVersion(kafkaServiceId, subject, version, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/schemas/subjects}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaSchemaSubjectsResponse>> list(
                final UUID kafkaServiceId) {
            return list(kafkaServiceId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/schemas/subjects}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaSchemaSubjectsResponse>> list(
                final UUID kafkaServiceId, final RequestOptions requestOptions) {
            return sync.exchangeList(kafkaServiceId, requestOptions).sendRawAsync();
        }

        /**
         * {@code PUT
         * /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/compatibility}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param subject the {@code subject} path parameter
         * @param setKafkaSchemaCompatibilityRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaSchemaCompatibilityResponse>> updateCompatibility(
                final UUID kafkaServiceId,
                final String subject,
                final SetKafkaSchemaCompatibilityRequest setKafkaSchemaCompatibilityRequest) {
            return updateCompatibility(
                    kafkaServiceId,
                    subject,
                    setKafkaSchemaCompatibilityRequest,
                    RequestOptions.none());
        }

        /**
         * {@code PUT
         * /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/compatibility}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param subject the {@code subject} path parameter
         * @param setKafkaSchemaCompatibilityRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaSchemaCompatibilityResponse>> updateCompatibility(
                final UUID kafkaServiceId,
                final String subject,
                final SetKafkaSchemaCompatibilityRequest setKafkaSchemaCompatibilityRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateCompatibility(
                            kafkaServiceId,
                            subject,
                            setKafkaSchemaCompatibilityRequest,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/compatibility-check}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param subject the {@code subject} path parameter
         * @param checkKafkaSchemaCompatibilityRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaSchemaCompatibilityCheckResponse>>
                checkKafkaCompatibility(
                        final UUID kafkaServiceId,
                        final String subject,
                        final CheckKafkaSchemaCompatibilityRequest
                                checkKafkaSchemaCompatibilityRequest) {
            return checkKafkaCompatibility(
                    kafkaServiceId,
                    subject,
                    checkKafkaSchemaCompatibilityRequest,
                    RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/compatibility-check}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param subject the {@code subject} path parameter
         * @param checkKafkaSchemaCompatibilityRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaSchemaCompatibilityCheckResponse>>
                checkKafkaCompatibility(
                        final UUID kafkaServiceId,
                        final String subject,
                        final CheckKafkaSchemaCompatibilityRequest
                                checkKafkaSchemaCompatibilityRequest,
                        final RequestOptions requestOptions) {
            return sync.exchangeCheckKafkaCompatibility(
                            kafkaServiceId,
                            subject,
                            checkKafkaSchemaCompatibilityRequest,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/versions}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param subject the {@code subject} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaSchemaVersionsResponse>> listVersions(
                final UUID kafkaServiceId, final String subject) {
            return listVersions(kafkaServiceId, subject, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/versions}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param subject the {@code subject} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaSchemaVersionsResponse>> listVersions(
                final UUID kafkaServiceId,
                final String subject,
                final RequestOptions requestOptions) {
            return sync.exchangeListVersions(kafkaServiceId, subject, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/versions}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param subject the {@code subject} path parameter
         * @param registerKafkaSchemaRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RegisterKafkaSchemaResponse>> createVersion(
                final UUID kafkaServiceId,
                final String subject,
                final RegisterKafkaSchemaRequest registerKafkaSchemaRequest) {
            return createVersion(
                    kafkaServiceId, subject, registerKafkaSchemaRequest, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/versions}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param subject the {@code subject} path parameter
         * @param registerKafkaSchemaRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RegisterKafkaSchemaResponse>> createVersion(
                final UUID kafkaServiceId,
                final String subject,
                final RegisterKafkaSchemaRequest registerKafkaSchemaRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateVersion(
                            kafkaServiceId, subject, registerKafkaSchemaRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/versions/{version}}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param subject the {@code subject} path parameter
         * @param version the {@code version} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaSchemaResponse>> retrieveVersion(
                final UUID kafkaServiceId, final String subject, final String version) {
            return retrieveVersion(kafkaServiceId, subject, version, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/versions/{version}}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param subject the {@code subject} path parameter
         * @param version the {@code version} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaSchemaResponse>> retrieveVersion(
                final UUID kafkaServiceId,
                final String subject,
                final String version,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveVersion(kafkaServiceId, subject, version, requestOptions)
                    .sendRawAsync();
        }
    }
}
