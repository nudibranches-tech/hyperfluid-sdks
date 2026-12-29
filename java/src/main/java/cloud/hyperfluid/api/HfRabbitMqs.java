// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateHfRabbitMqCrdRequestBody;
import cloud.hyperfluid.models.HfRabbitMqCrdSpecResponse;
import cloud.hyperfluid.models.HfRabbitMqResponse;
import cloud.hyperfluid.models.PatchHfRabbitMqCrdRequestBody;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code hf_rabbit_mqs} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class HfRabbitMqs {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public HfRabbitMqs(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-rabbitmqs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<HfRabbitMqResponse> list(final UUID organizationId, final UUID harborId) {
        return list(organizationId, harborId, HfRabbitMqsListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-rabbitmqs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public List<HfRabbitMqResponse> list(
            final UUID organizationId, final UUID harborId, final HfRabbitMqsListOptions options) {
        return list(organizationId, harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-rabbitmqs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<HfRabbitMqResponse> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return list(organizationId, harborId, HfRabbitMqsListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-rabbitmqs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<HfRabbitMqResponse> list(
            final UUID organizationId,
            final UUID harborId,
            final HfRabbitMqsListOptions options,
            final RequestOptions requestOptions) {
        return exchangeList(organizationId, harborId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<HfRabbitMqResponse>> exchangeList(
            final UUID organizationId,
            final UUID harborId,
            final HfRabbitMqsListOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("hf-rabbitmqs");
        String value1 = options.slug().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("slug", value1);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<HfRabbitMqResponse>>() {});
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-rabbitmqs/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createHfRabbitMqCrdRequestBody the request body
     * @return the response body
     */
    public HfRabbitMqResponse createCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateHfRabbitMqCrdRequestBody createHfRabbitMqCrdRequestBody) {
        return createCrd(
                organizationId, harborId, createHfRabbitMqCrdRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-rabbitmqs/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createHfRabbitMqCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public HfRabbitMqResponse createCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateHfRabbitMqCrdRequestBody createHfRabbitMqCrdRequestBody,
            final RequestOptions requestOptions) {
        return exchangeCreateCrd(
                        organizationId, harborId, createHfRabbitMqCrdRequestBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<HfRabbitMqResponse> exchangeCreateCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateHfRabbitMqCrdRequestBody createHfRabbitMqCrdRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(createHfRabbitMqCrdRequestBody, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("hf-rabbitmqs/crd")
                        .build();
        return client.call("POST", url)
                .json(createHfRabbitMqCrdRequestBody)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "500")
                .options(requestOptions)
                .returning(HfRabbitMqResponse.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param rabbitmqId the {@code rabbitmq_id} path parameter
     * @return the response body
     */
    public HfRabbitMqResponse retrieve(final UUID organizationId, final UUID rabbitmqId) {
        return retrieve(organizationId, rabbitmqId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param rabbitmqId the {@code rabbitmq_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public HfRabbitMqResponse retrieve(
            final UUID organizationId, final UUID rabbitmqId, final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, rabbitmqId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<HfRabbitMqResponse> exchangeRetrieve(
            final UUID organizationId, final UUID rabbitmqId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(rabbitmqId, "rabbitmq_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("hf-rabbitmqs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "rabbitmq_id",
                                        Utils.encodePathParam(
                                                "rabbitmq_id", rabbitmqId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(HfRabbitMqResponse.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param rabbitmqId the {@code rabbitmq_id} path parameter
     * @return the response body
     */
    public HfRabbitMqCrdSpecResponse retrieveCrd(final UUID organizationId, final UUID rabbitmqId) {
        return retrieveCrd(organizationId, rabbitmqId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param rabbitmqId the {@code rabbitmq_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public HfRabbitMqCrdSpecResponse retrieveCrd(
            final UUID organizationId, final UUID rabbitmqId, final RequestOptions requestOptions) {
        return exchangeRetrieveCrd(organizationId, rabbitmqId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<HfRabbitMqCrdSpecResponse> exchangeRetrieveCrd(
            final UUID organizationId, final UUID rabbitmqId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(rabbitmqId, "rabbitmq_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("hf-rabbitmqs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "rabbitmq_id",
                                        Utils.encodePathParam(
                                                "rabbitmq_id", rabbitmqId, "simple", false)))
                        .addPathSegments("crd")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(HfRabbitMqCrdSpecResponse.class);
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param rabbitmqId the {@code rabbitmq_id} path parameter
     */
    public void deleteCrd(final UUID organizationId, final UUID rabbitmqId) {
        deleteCrd(organizationId, rabbitmqId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param rabbitmqId the {@code rabbitmq_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteCrd(
            final UUID organizationId, final UUID rabbitmqId, final RequestOptions requestOptions) {
        exchangeDeleteCrd(organizationId, rabbitmqId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteCrd(
            final UUID organizationId, final UUID rabbitmqId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(rabbitmqId, "rabbitmq_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("hf-rabbitmqs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "rabbitmq_id",
                                        Utils.encodePathParam(
                                                "rabbitmq_id", rabbitmqId, "simple", false)))
                        .addPathSegments("crd")
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param rabbitmqId the {@code rabbitmq_id} path parameter
     * @param patchHfRabbitMqCrdRequestBody the request body
     */
    public void updateCrd(
            final UUID organizationId,
            final UUID rabbitmqId,
            final PatchHfRabbitMqCrdRequestBody patchHfRabbitMqCrdRequestBody) {
        updateCrd(organizationId, rabbitmqId, patchHfRabbitMqCrdRequestBody, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param rabbitmqId the {@code rabbitmq_id} path parameter
     * @param patchHfRabbitMqCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void updateCrd(
            final UUID organizationId,
            final UUID rabbitmqId,
            final PatchHfRabbitMqCrdRequestBody patchHfRabbitMqCrdRequestBody,
            final RequestOptions requestOptions) {
        exchangeUpdateCrd(organizationId, rabbitmqId, patchHfRabbitMqCrdRequestBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeUpdateCrd(
            final UUID organizationId,
            final UUID rabbitmqId,
            final PatchHfRabbitMqCrdRequestBody patchHfRabbitMqCrdRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(rabbitmqId, "rabbitmq_id");
        Objects.requireNonNull(patchHfRabbitMqCrdRequestBody, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("hf-rabbitmqs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "rabbitmq_id",
                                        Utils.encodePathParam(
                                                "rabbitmq_id", rabbitmqId, "simple", false)))
                        .addPathSegments("crd")
                        .build();
        return client.call("PATCH", url)
                .json(patchHfRabbitMqCrdRequestBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * Rotate the broker's admin password.
     *
     * <p>The request is asynchronous: the platform changes the password on the running broker, then
     * updates the connection secrets in place. The broker stays available; clients holding the old
     * password must reconnect with the new one.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param rabbitmqId the {@code rabbitmq_id} path parameter
     */
    public void rotateCredentials(final UUID organizationId, final UUID rabbitmqId) {
        rotateCredentials(organizationId, rabbitmqId, RequestOptions.none());
    }

    /**
     * Rotate the broker's admin password.
     *
     * <p>The request is asynchronous: the platform changes the password on the running broker, then
     * updates the connection secrets in place. The broker stays available; clients holding the old
     * password must reconnect with the new one.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param rabbitmqId the {@code rabbitmq_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void rotateCredentials(
            final UUID organizationId, final UUID rabbitmqId, final RequestOptions requestOptions) {
        exchangeRotateCredentials(organizationId, rabbitmqId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeRotateCredentials(
            final UUID organizationId, final UUID rabbitmqId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(rabbitmqId, "rabbitmq_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("hf-rabbitmqs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "rabbitmq_id",
                                        Utils.encodePathParam(
                                                "rabbitmq_id", rabbitmqId, "simple", false)))
                        .addPathSegments("rotate-credentials")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-rabbitmqs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<HfRabbitMqResponse>> list(
                final UUID organizationId, final UUID harborId) {
            return list(
                    organizationId, harborId, HfRabbitMqsListOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-rabbitmqs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<List<HfRabbitMqResponse>> list(
                final UUID organizationId,
                final UUID harborId,
                final HfRabbitMqsListOptions options) {
            return list(organizationId, harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-rabbitmqs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<HfRabbitMqResponse>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return list(organizationId, harborId, HfRabbitMqsListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-rabbitmqs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<HfRabbitMqResponse>> list(
                final UUID organizationId,
                final UUID harborId,
                final HfRabbitMqsListOptions options,
                final RequestOptions requestOptions) {
            return HfRabbitMqs.this
                    .exchangeList(organizationId, harborId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-rabbitmqs/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createHfRabbitMqCrdRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<HfRabbitMqResponse> createCrd(
                final UUID organizationId,
                final UUID harborId,
                final CreateHfRabbitMqCrdRequestBody createHfRabbitMqCrdRequestBody) {
            return createCrd(
                    organizationId,
                    harborId,
                    createHfRabbitMqCrdRequestBody,
                    RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-rabbitmqs/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createHfRabbitMqCrdRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<HfRabbitMqResponse> createCrd(
                final UUID organizationId,
                final UUID harborId,
                final CreateHfRabbitMqCrdRequestBody createHfRabbitMqCrdRequestBody,
                final RequestOptions requestOptions) {
            return HfRabbitMqs.this
                    .exchangeCreateCrd(
                            organizationId,
                            harborId,
                            createHfRabbitMqCrdRequestBody,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param rabbitmqId the {@code rabbitmq_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<HfRabbitMqResponse> retrieve(
                final UUID organizationId, final UUID rabbitmqId) {
            return retrieve(organizationId, rabbitmqId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param rabbitmqId the {@code rabbitmq_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<HfRabbitMqResponse> retrieve(
                final UUID organizationId,
                final UUID rabbitmqId,
                final RequestOptions requestOptions) {
            return HfRabbitMqs.this
                    .exchangeRetrieve(organizationId, rabbitmqId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param rabbitmqId the {@code rabbitmq_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<HfRabbitMqCrdSpecResponse> retrieveCrd(
                final UUID organizationId, final UUID rabbitmqId) {
            return retrieveCrd(organizationId, rabbitmqId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param rabbitmqId the {@code rabbitmq_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<HfRabbitMqCrdSpecResponse> retrieveCrd(
                final UUID organizationId,
                final UUID rabbitmqId,
                final RequestOptions requestOptions) {
            return HfRabbitMqs.this
                    .exchangeRetrieveCrd(organizationId, rabbitmqId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param rabbitmqId the {@code rabbitmq_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteCrd(final UUID organizationId, final UUID rabbitmqId) {
            return deleteCrd(organizationId, rabbitmqId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param rabbitmqId the {@code rabbitmq_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteCrd(
                final UUID organizationId,
                final UUID rabbitmqId,
                final RequestOptions requestOptions) {
            return HfRabbitMqs.this
                    .exchangeDeleteCrd(organizationId, rabbitmqId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param rabbitmqId the {@code rabbitmq_id} path parameter
         * @param patchHfRabbitMqCrdRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateCrd(
                final UUID organizationId,
                final UUID rabbitmqId,
                final PatchHfRabbitMqCrdRequestBody patchHfRabbitMqCrdRequestBody) {
            return updateCrd(
                    organizationId,
                    rabbitmqId,
                    patchHfRabbitMqCrdRequestBody,
                    RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param rabbitmqId the {@code rabbitmq_id} path parameter
         * @param patchHfRabbitMqCrdRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateCrd(
                final UUID organizationId,
                final UUID rabbitmqId,
                final PatchHfRabbitMqCrdRequestBody patchHfRabbitMqCrdRequestBody,
                final RequestOptions requestOptions) {
            return HfRabbitMqs.this
                    .exchangeUpdateCrd(
                            organizationId,
                            rabbitmqId,
                            patchHfRabbitMqCrdRequestBody,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * Rotate the broker's admin password.
         *
         * <p>The request is asynchronous: the platform changes the password on the running broker,
         * then updates the connection secrets in place. The broker stays available; clients holding
         * the old password must reconnect with the new one.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param rabbitmqId the {@code rabbitmq_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> rotateCredentials(
                final UUID organizationId, final UUID rabbitmqId) {
            return rotateCredentials(organizationId, rabbitmqId, RequestOptions.none());
        }

        /**
         * Rotate the broker's admin password.
         *
         * <p>The request is asynchronous: the platform changes the password on the running broker,
         * then updates the connection secrets in place. The broker stays available; clients holding
         * the old password must reconnect with the new one.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param rabbitmqId the {@code rabbitmq_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> rotateCredentials(
                final UUID organizationId,
                final UUID rabbitmqId,
                final RequestOptions requestOptions) {
            return HfRabbitMqs.this
                    .exchangeRotateCredentials(organizationId, rabbitmqId, requestOptions)
                    .sendRaw();
        }
    }
}
