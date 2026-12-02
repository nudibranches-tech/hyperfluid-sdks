// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ArgocdConnectionResponse;
import cloud.hyperfluid.models.ArgocdConnectionTestResponse;
import cloud.hyperfluid.models.PutArgocdConnectionRequest;
import cloud.hyperfluid.models.TestArgocdConnectionRequest;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code argo_cd.connection} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class ArgoCdConnectionAsync {
    private final ArgoCdConnection sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public ArgoCdConnectionAsync(ArgoCdConnection sync) {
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
     * {@code GET /api/v1/organizations/{organization_id}/argocd/connection}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ArgocdConnectionResponse> retrieve(final UUID organizationId) {
        return retrieve(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/argocd/connection}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ArgocdConnectionResponse> retrieve(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, requestOptions).sendAsync();
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/argocd/connection}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param putArgocdConnectionRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<ArgocdConnectionResponse> update(
            final UUID organizationId,
            final PutArgocdConnectionRequest putArgocdConnectionRequest) {
        return update(
                organizationId,
                putArgocdConnectionRequest,
                ArgoCdConnectionUpdateOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/argocd/connection}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param putArgocdConnectionRequest the request body
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ArgocdConnectionResponse> update(
            final UUID organizationId,
            final PutArgocdConnectionRequest putArgocdConnectionRequest,
            final ArgoCdConnectionUpdateOptions options) {
        return update(organizationId, putArgocdConnectionRequest, options, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/argocd/connection}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param putArgocdConnectionRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ArgocdConnectionResponse> update(
            final UUID organizationId,
            final PutArgocdConnectionRequest putArgocdConnectionRequest,
            final RequestOptions requestOptions) {
        return update(
                organizationId,
                putArgocdConnectionRequest,
                ArgoCdConnectionUpdateOptions.none(),
                requestOptions);
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/argocd/connection}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param putArgocdConnectionRequest the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ArgocdConnectionResponse> update(
            final UUID organizationId,
            final PutArgocdConnectionRequest putArgocdConnectionRequest,
            final ArgoCdConnectionUpdateOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(
                        organizationId, putArgocdConnectionRequest, options, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/argocd/connection}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(final UUID organizationId) {
        return delete(organizationId, ArgoCdConnectionDeleteOptions.none(), RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/argocd/connection}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId, final ArgoCdConnectionDeleteOptions options) {
        return delete(organizationId, options, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/argocd/connection}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId, final RequestOptions requestOptions) {
        return delete(organizationId, ArgoCdConnectionDeleteOptions.none(), requestOptions);
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/argocd/connection}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId,
            final ArgoCdConnectionDeleteOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeDelete(organizationId, options, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/argocd/connection/test}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param testArgocdConnectionRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<ArgocdConnectionTestResponse> test(
            final UUID organizationId,
            final TestArgocdConnectionRequest testArgocdConnectionRequest) {
        return test(organizationId, testArgocdConnectionRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/argocd/connection/test}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param testArgocdConnectionRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ArgocdConnectionTestResponse> test(
            final UUID organizationId,
            final TestArgocdConnectionRequest testArgocdConnectionRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeTest(organizationId, testArgocdConnectionRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/argocd/connection}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ArgocdConnectionResponse>> retrieve(
                final UUID organizationId) {
            return retrieve(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/argocd/connection}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ArgocdConnectionResponse>> retrieve(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, requestOptions).sendRawAsync();
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/argocd/connection}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param putArgocdConnectionRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ArgocdConnectionResponse>> update(
                final UUID organizationId,
                final PutArgocdConnectionRequest putArgocdConnectionRequest) {
            return update(
                    organizationId,
                    putArgocdConnectionRequest,
                    ArgoCdConnectionUpdateOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/argocd/connection}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param putArgocdConnectionRequest the request body
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ArgocdConnectionResponse>> update(
                final UUID organizationId,
                final PutArgocdConnectionRequest putArgocdConnectionRequest,
                final ArgoCdConnectionUpdateOptions options) {
            return update(
                    organizationId, putArgocdConnectionRequest, options, RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/argocd/connection}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param putArgocdConnectionRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ArgocdConnectionResponse>> update(
                final UUID organizationId,
                final PutArgocdConnectionRequest putArgocdConnectionRequest,
                final RequestOptions requestOptions) {
            return update(
                    organizationId,
                    putArgocdConnectionRequest,
                    ArgoCdConnectionUpdateOptions.none(),
                    requestOptions);
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/argocd/connection}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param putArgocdConnectionRequest the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ArgocdConnectionResponse>> update(
                final UUID organizationId,
                final PutArgocdConnectionRequest putArgocdConnectionRequest,
                final ArgoCdConnectionUpdateOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(
                            organizationId, putArgocdConnectionRequest, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/argocd/connection}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(final UUID organizationId) {
            return delete(
                    organizationId, ArgoCdConnectionDeleteOptions.none(), RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/argocd/connection}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId, final ArgoCdConnectionDeleteOptions options) {
            return delete(organizationId, options, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/argocd/connection}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId, final RequestOptions requestOptions) {
            return delete(organizationId, ArgoCdConnectionDeleteOptions.none(), requestOptions);
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/argocd/connection}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId,
                final ArgoCdConnectionDeleteOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeDelete(organizationId, options, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/argocd/connection/test}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param testArgocdConnectionRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ArgocdConnectionTestResponse>> test(
                final UUID organizationId,
                final TestArgocdConnectionRequest testArgocdConnectionRequest) {
            return test(organizationId, testArgocdConnectionRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/argocd/connection/test}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param testArgocdConnectionRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ArgocdConnectionTestResponse>> test(
                final UUID organizationId,
                final TestArgocdConnectionRequest testArgocdConnectionRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeTest(organizationId, testArgocdConnectionRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
