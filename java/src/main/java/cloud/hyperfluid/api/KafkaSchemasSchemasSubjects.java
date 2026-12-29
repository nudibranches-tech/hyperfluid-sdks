// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CheckKafkaSchemaCompatibilityRequest;
import cloud.hyperfluid.models.KafkaSchemaCompatibilityCheckResponse;
import cloud.hyperfluid.models.KafkaSchemaCompatibilityResponse;
import cloud.hyperfluid.models.KafkaSchemaResponse;
import cloud.hyperfluid.models.KafkaSchemaSubjectsResponse;
import cloud.hyperfluid.models.KafkaSchemaVersionsResponse;
import cloud.hyperfluid.models.RegisterKafkaSchemaRequest;
import cloud.hyperfluid.models.RegisterKafkaSchemaResponse;
import cloud.hyperfluid.models.SetKafkaSchemaCompatibilityRequest;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code kafka_schemas.schemas.subjects} operations, blocking. {@link #withRawResponse()} has
 * the same methods returning the status and headers along with the body.
 */
public final class KafkaSchemasSchemasSubjects {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public KafkaSchemasSchemasSubjects(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/schemas/subjects}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @return the response body
     */
    public KafkaSchemaSubjectsResponse list(final UUID kafkaServiceId) {
        return list(kafkaServiceId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/schemas/subjects}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public KafkaSchemaSubjectsResponse list(
            final UUID kafkaServiceId, final RequestOptions requestOptions) {
        return exchangeList(kafkaServiceId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<KafkaSchemaSubjectsResponse> exchangeList(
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
                        .addPathSegments("schemas/subjects")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "503")
                .options(requestOptions)
                .returning(KafkaSchemaSubjectsResponse.class);
    }

    /**
     * {@code PUT
     * /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/compatibility}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param subject the {@code subject} path parameter
     * @param setKafkaSchemaCompatibilityRequest the request body
     * @return the response body
     */
    public KafkaSchemaCompatibilityResponse updateCompatibility(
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
     * @return the response body
     */
    public KafkaSchemaCompatibilityResponse updateCompatibility(
            final UUID kafkaServiceId,
            final String subject,
            final SetKafkaSchemaCompatibilityRequest setKafkaSchemaCompatibilityRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdateCompatibility(
                        kafkaServiceId, subject, setKafkaSchemaCompatibilityRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<KafkaSchemaCompatibilityResponse> exchangeUpdateCompatibility(
            final UUID kafkaServiceId,
            final String subject,
            final SetKafkaSchemaCompatibilityRequest setKafkaSchemaCompatibilityRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(kafkaServiceId, "kafka_service_id");
        Objects.requireNonNull(subject, "subject");
        Objects.requireNonNull(setKafkaSchemaCompatibilityRequest, "body");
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
                        .addPathSegments("schemas/subjects")
                        .addPathSegment(Utils.pathSegment("subject", subject))
                        .addPathSegments("compatibility")
                        .build();
        return client.call("PUT", url)
                .json(setKafkaSchemaCompatibilityRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "403",
                        "404",
                        "409",
                        "422",
                        "503")
                .options(requestOptions)
                .returning(KafkaSchemaCompatibilityResponse.class);
    }

    /**
     * {@code POST
     * /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/compatibility-check}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param subject the {@code subject} path parameter
     * @param checkKafkaSchemaCompatibilityRequest the request body
     * @return the response body
     */
    public KafkaSchemaCompatibilityCheckResponse checkKafkaCompatibility(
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
     * @return the response body
     */
    public KafkaSchemaCompatibilityCheckResponse checkKafkaCompatibility(
            final UUID kafkaServiceId,
            final String subject,
            final CheckKafkaSchemaCompatibilityRequest checkKafkaSchemaCompatibilityRequest,
            final RequestOptions requestOptions) {
        return exchangeCheckKafkaCompatibility(
                        kafkaServiceId,
                        subject,
                        checkKafkaSchemaCompatibilityRequest,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<KafkaSchemaCompatibilityCheckResponse>
            exchangeCheckKafkaCompatibility(
                    final UUID kafkaServiceId,
                    final String subject,
                    final CheckKafkaSchemaCompatibilityRequest checkKafkaSchemaCompatibilityRequest,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(kafkaServiceId, "kafka_service_id");
        Objects.requireNonNull(subject, "subject");
        Objects.requireNonNull(checkKafkaSchemaCompatibilityRequest, "body");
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
                        .addPathSegments("schemas/subjects")
                        .addPathSegment(Utils.pathSegment("subject", subject))
                        .addPathSegments("compatibility-check")
                        .build();
        return client.call("POST", url)
                .json(checkKafkaSchemaCompatibilityRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "422",
                        "503")
                .options(requestOptions)
                .returning(KafkaSchemaCompatibilityCheckResponse.class);
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/versions}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param subject the {@code subject} path parameter
     * @return the response body
     */
    public KafkaSchemaVersionsResponse listVersions(
            final UUID kafkaServiceId, final String subject) {
        return listVersions(kafkaServiceId, subject, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/versions}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param subject the {@code subject} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public KafkaSchemaVersionsResponse listVersions(
            final UUID kafkaServiceId, final String subject, final RequestOptions requestOptions) {
        return exchangeListVersions(kafkaServiceId, subject, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<KafkaSchemaVersionsResponse> exchangeListVersions(
            final UUID kafkaServiceId, final String subject, final RequestOptions requestOptions) {
        Objects.requireNonNull(kafkaServiceId, "kafka_service_id");
        Objects.requireNonNull(subject, "subject");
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
                        .addPathSegments("schemas/subjects")
                        .addPathSegment(Utils.pathSegment("subject", subject))
                        .addPathSegments("versions")
                        .build();
        return client.call("GET", url)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "403",
                        "404",
                        "409",
                        "422",
                        "503")
                .options(requestOptions)
                .returning(KafkaSchemaVersionsResponse.class);
    }

    /**
     * {@code POST /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/versions}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param subject the {@code subject} path parameter
     * @param registerKafkaSchemaRequest the request body
     * @return the response body
     */
    public RegisterKafkaSchemaResponse createVersion(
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
     * @return the response body
     */
    public RegisterKafkaSchemaResponse createVersion(
            final UUID kafkaServiceId,
            final String subject,
            final RegisterKafkaSchemaRequest registerKafkaSchemaRequest,
            final RequestOptions requestOptions) {
        return exchangeCreateVersion(
                        kafkaServiceId, subject, registerKafkaSchemaRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<RegisterKafkaSchemaResponse> exchangeCreateVersion(
            final UUID kafkaServiceId,
            final String subject,
            final RegisterKafkaSchemaRequest registerKafkaSchemaRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(kafkaServiceId, "kafka_service_id");
        Objects.requireNonNull(subject, "subject");
        Objects.requireNonNull(registerKafkaSchemaRequest, "body");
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
                        .addPathSegments("schemas/subjects")
                        .addPathSegment(Utils.pathSegment("subject", subject))
                        .addPathSegments("versions")
                        .build();
        return client.call("POST", url)
                .json(registerKafkaSchemaRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "422",
                        "503")
                .options(requestOptions)
                .returning(RegisterKafkaSchemaResponse.class);
    }

    /**
     * {@code GET
     * /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/versions/{version}}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param subject the {@code subject} path parameter
     * @param version the {@code version} path parameter
     * @return the response body
     */
    public KafkaSchemaResponse retrieveVersion(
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
     * @return the response body
     */
    public KafkaSchemaResponse retrieveVersion(
            final UUID kafkaServiceId,
            final String subject,
            final String version,
            final RequestOptions requestOptions) {
        return exchangeRetrieveVersion(kafkaServiceId, subject, version, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<KafkaSchemaResponse> exchangeRetrieveVersion(
            final UUID kafkaServiceId,
            final String subject,
            final String version,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(kafkaServiceId, "kafka_service_id");
        Objects.requireNonNull(subject, "subject");
        Objects.requireNonNull(version, "version");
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
                        .addPathSegments("schemas/subjects")
                        .addPathSegment(Utils.pathSegment("subject", subject))
                        .addPathSegments("versions")
                        .addPathSegment(Utils.pathSegment("version", version))
                        .build();
        return client.call("GET", url)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "422",
                        "503")
                .options(requestOptions)
                .returning(KafkaSchemaResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/schemas/subjects}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<KafkaSchemaSubjectsResponse> list(final UUID kafkaServiceId) {
            return list(kafkaServiceId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/schemas/subjects}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<KafkaSchemaSubjectsResponse> list(
                final UUID kafkaServiceId, final RequestOptions requestOptions) {
            return KafkaSchemasSchemasSubjects.this
                    .exchangeList(kafkaServiceId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PUT
         * /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/compatibility}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param subject the {@code subject} path parameter
         * @param setKafkaSchemaCompatibilityRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<KafkaSchemaCompatibilityResponse> updateCompatibility(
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
         * @return the status, headers and body
         */
        public ApiResponse<KafkaSchemaCompatibilityResponse> updateCompatibility(
                final UUID kafkaServiceId,
                final String subject,
                final SetKafkaSchemaCompatibilityRequest setKafkaSchemaCompatibilityRequest,
                final RequestOptions requestOptions) {
            return KafkaSchemasSchemasSubjects.this
                    .exchangeUpdateCompatibility(
                            kafkaServiceId,
                            subject,
                            setKafkaSchemaCompatibilityRequest,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/compatibility-check}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param subject the {@code subject} path parameter
         * @param checkKafkaSchemaCompatibilityRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<KafkaSchemaCompatibilityCheckResponse> checkKafkaCompatibility(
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
         * @return the status, headers and body
         */
        public ApiResponse<KafkaSchemaCompatibilityCheckResponse> checkKafkaCompatibility(
                final UUID kafkaServiceId,
                final String subject,
                final CheckKafkaSchemaCompatibilityRequest checkKafkaSchemaCompatibilityRequest,
                final RequestOptions requestOptions) {
            return KafkaSchemasSchemasSubjects.this
                    .exchangeCheckKafkaCompatibility(
                            kafkaServiceId,
                            subject,
                            checkKafkaSchemaCompatibilityRequest,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/versions}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param subject the {@code subject} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<KafkaSchemaVersionsResponse> listVersions(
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
         * @return the status, headers and body
         */
        public ApiResponse<KafkaSchemaVersionsResponse> listVersions(
                final UUID kafkaServiceId,
                final String subject,
                final RequestOptions requestOptions) {
            return KafkaSchemasSchemasSubjects.this
                    .exchangeListVersions(kafkaServiceId, subject, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/versions}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param subject the {@code subject} path parameter
         * @param registerKafkaSchemaRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<RegisterKafkaSchemaResponse> createVersion(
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
         * @return the status, headers and body
         */
        public ApiResponse<RegisterKafkaSchemaResponse> createVersion(
                final UUID kafkaServiceId,
                final String subject,
                final RegisterKafkaSchemaRequest registerKafkaSchemaRequest,
                final RequestOptions requestOptions) {
            return KafkaSchemasSchemasSubjects.this
                    .exchangeCreateVersion(
                            kafkaServiceId, subject, registerKafkaSchemaRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/kafka-services/{kafka_service_id}/schemas/subjects/{subject}/versions/{version}}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param subject the {@code subject} path parameter
         * @param version the {@code version} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<KafkaSchemaResponse> retrieveVersion(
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
         * @return the status, headers and body
         */
        public ApiResponse<KafkaSchemaResponse> retrieveVersion(
                final UUID kafkaServiceId,
                final String subject,
                final String version,
                final RequestOptions requestOptions) {
            return KafkaSchemasSchemasSubjects.this
                    .exchangeRetrieveVersion(kafkaServiceId, subject, version, requestOptions)
                    .sendRaw();
        }
    }
}
