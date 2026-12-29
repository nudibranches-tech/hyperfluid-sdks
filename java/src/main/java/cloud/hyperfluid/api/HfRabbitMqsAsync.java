// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateHfRabbitMqCrdRequestBody;
import cloud.hyperfluid.models.HfRabbitMqCrdSpecResponse;
import cloud.hyperfluid.models.HfRabbitMqResponse;
import cloud.hyperfluid.models.PatchHfRabbitMqCrdRequestBody;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code hf_rabbit_mqs} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class HfRabbitMqsAsync {
    private final HfRabbitMqs sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public HfRabbitMqsAsync(HfRabbitMqs sync) {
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
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-rabbitmqs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<HfRabbitMqResponse>> list(
            final UUID organizationId, final UUID harborId) {
        return list(organizationId, harborId, HfRabbitMqsListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-rabbitmqs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<HfRabbitMqResponse>> list(
            final UUID organizationId, final UUID harborId, final HfRabbitMqsListOptions options) {
        return list(organizationId, harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-rabbitmqs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<HfRabbitMqResponse>> list(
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
     * @return the response body, once received
     */
    public CompletableFuture<List<HfRabbitMqResponse>> list(
            final UUID organizationId,
            final UUID harborId,
            final HfRabbitMqsListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, harborId, options, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-rabbitmqs/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createHfRabbitMqCrdRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<HfRabbitMqResponse> createCrd(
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
     * @return the response body, once received
     */
    public CompletableFuture<HfRabbitMqResponse> createCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateHfRabbitMqCrdRequestBody createHfRabbitMqCrdRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateCrd(
                        organizationId, harborId, createHfRabbitMqCrdRequestBody, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param rabbitmqId the {@code rabbitmq_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<HfRabbitMqResponse> retrieve(
            final UUID organizationId, final UUID rabbitmqId) {
        return retrieve(organizationId, rabbitmqId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param rabbitmqId the {@code rabbitmq_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<HfRabbitMqResponse> retrieve(
            final UUID organizationId, final UUID rabbitmqId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, rabbitmqId, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param rabbitmqId the {@code rabbitmq_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<HfRabbitMqCrdSpecResponse> retrieveCrd(
            final UUID organizationId, final UUID rabbitmqId) {
        return retrieveCrd(organizationId, rabbitmqId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param rabbitmqId the {@code rabbitmq_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<HfRabbitMqCrdSpecResponse> retrieveCrd(
            final UUID organizationId, final UUID rabbitmqId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveCrd(organizationId, rabbitmqId, requestOptions).sendAsync();
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param rabbitmqId the {@code rabbitmq_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteCrd(final UUID organizationId, final UUID rabbitmqId) {
        return deleteCrd(organizationId, rabbitmqId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param rabbitmqId the {@code rabbitmq_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteCrd(
            final UUID organizationId, final UUID rabbitmqId, final RequestOptions requestOptions) {
        return sync.exchangeDeleteCrd(organizationId, rabbitmqId, requestOptions).sendAsync();
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param rabbitmqId the {@code rabbitmq_id} path parameter
     * @param patchHfRabbitMqCrdRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateCrd(
            final UUID organizationId,
            final UUID rabbitmqId,
            final PatchHfRabbitMqCrdRequestBody patchHfRabbitMqCrdRequestBody) {
        return updateCrd(
                organizationId, rabbitmqId, patchHfRabbitMqCrdRequestBody, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param rabbitmqId the {@code rabbitmq_id} path parameter
     * @param patchHfRabbitMqCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateCrd(
            final UUID organizationId,
            final UUID rabbitmqId,
            final PatchHfRabbitMqCrdRequestBody patchHfRabbitMqCrdRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateCrd(
                        organizationId, rabbitmqId, patchHfRabbitMqCrdRequestBody, requestOptions)
                .sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> rotateCredentials(
            final UUID organizationId, final UUID rabbitmqId) {
        return rotateCredentials(organizationId, rabbitmqId, RequestOptions.none());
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> rotateCredentials(
            final UUID organizationId, final UUID rabbitmqId, final RequestOptions requestOptions) {
        return sync.exchangeRotateCredentials(organizationId, rabbitmqId, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-rabbitmqs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<HfRabbitMqResponse>>> list(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<HfRabbitMqResponse>>> list(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<HfRabbitMqResponse>>> list(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<HfRabbitMqResponse>>> list(
                final UUID organizationId,
                final UUID harborId,
                final HfRabbitMqsListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, harborId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-rabbitmqs/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createHfRabbitMqCrdRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<HfRabbitMqResponse>> createCrd(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<HfRabbitMqResponse>> createCrd(
                final UUID organizationId,
                final UUID harborId,
                final CreateHfRabbitMqCrdRequestBody createHfRabbitMqCrdRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateCrd(
                            organizationId,
                            harborId,
                            createHfRabbitMqCrdRequestBody,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param rabbitmqId the {@code rabbitmq_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<HfRabbitMqResponse>> retrieve(
                final UUID organizationId, final UUID rabbitmqId) {
            return retrieve(organizationId, rabbitmqId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param rabbitmqId the {@code rabbitmq_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<HfRabbitMqResponse>> retrieve(
                final UUID organizationId,
                final UUID rabbitmqId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, rabbitmqId, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param rabbitmqId the {@code rabbitmq_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<HfRabbitMqCrdSpecResponse>> retrieveCrd(
                final UUID organizationId, final UUID rabbitmqId) {
            return retrieveCrd(organizationId, rabbitmqId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param rabbitmqId the {@code rabbitmq_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<HfRabbitMqCrdSpecResponse>> retrieveCrd(
                final UUID organizationId,
                final UUID rabbitmqId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveCrd(organizationId, rabbitmqId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param rabbitmqId the {@code rabbitmq_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteCrd(
                final UUID organizationId, final UUID rabbitmqId) {
            return deleteCrd(organizationId, rabbitmqId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param rabbitmqId the {@code rabbitmq_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteCrd(
                final UUID organizationId,
                final UUID rabbitmqId,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteCrd(organizationId, rabbitmqId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param rabbitmqId the {@code rabbitmq_id} path parameter
         * @param patchHfRabbitMqCrdRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateCrd(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateCrd(
                final UUID organizationId,
                final UUID rabbitmqId,
                final PatchHfRabbitMqCrdRequestBody patchHfRabbitMqCrdRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateCrd(
                            organizationId,
                            rabbitmqId,
                            patchHfRabbitMqCrdRequestBody,
                            requestOptions)
                    .sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> rotateCredentials(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> rotateCredentials(
                final UUID organizationId,
                final UUID rabbitmqId,
                final RequestOptions requestOptions) {
            return sync.exchangeRotateCredentials(organizationId, rabbitmqId, requestOptions)
                    .sendRawAsync();
        }
    }
}
