// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.SystemOneRequest;
import cloud.hyperfluid.models.SystemOneResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code decisions} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class DecisionsAsync {
    private final Decisions sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public DecisionsAsync(Decisions sync) {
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
     * Ask an organization's own decision <code>ModelServing</code> one or more closed questions
     * about a state.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param systemOneRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<SystemOneResponse> decideModelServing(
            final UUID organizationId, final String name, final SystemOneRequest systemOneRequest) {
        return decideModelServing(organizationId, name, systemOneRequest, RequestOptions.none());
    }

    /**
     * Ask an organization's own decision <code>ModelServing</code> one or more closed questions
     * about a state.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param systemOneRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SystemOneResponse> decideModelServing(
            final UUID organizationId,
            final String name,
            final SystemOneRequest systemOneRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeDecideModelServing(
                        organizationId, name, systemOneRequest, requestOptions)
                .sendAsync();
    }

    /**
     * Ask a platform shared decision model (e.g. <code>decide-s</code>) one or more closed
     * questions about a state. Metered and, when priced, debited per decision to the calling
     * organization by the gateway (§7).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param systemOneRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<SystemOneResponse> decideSharedModel(
            final UUID organizationId, final String name, final SystemOneRequest systemOneRequest) {
        return decideSharedModel(organizationId, name, systemOneRequest, RequestOptions.none());
    }

    /**
     * Ask a platform shared decision model (e.g. <code>decide-s</code>) one or more closed
     * questions about a state. Metered and, when priced, debited per decision to the calling
     * organization by the gateway (§7).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param systemOneRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SystemOneResponse> decideSharedModel(
            final UUID organizationId,
            final String name,
            final SystemOneRequest systemOneRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeDecideSharedModel(
                        organizationId, name, systemOneRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Ask an organization's own decision <code>ModelServing</code> one or more closed questions
         * about a state.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param systemOneRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SystemOneResponse>> decideModelServing(
                final UUID organizationId,
                final String name,
                final SystemOneRequest systemOneRequest) {
            return decideModelServing(
                    organizationId, name, systemOneRequest, RequestOptions.none());
        }

        /**
         * Ask an organization's own decision <code>ModelServing</code> one or more closed questions
         * about a state.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param systemOneRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SystemOneResponse>> decideModelServing(
                final UUID organizationId,
                final String name,
                final SystemOneRequest systemOneRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeDecideModelServing(
                            organizationId, name, systemOneRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Ask a platform shared decision model (e.g. <code>decide-s</code>) one or more closed
         * questions about a state. Metered and, when priced, debited per decision to the calling
         * organization by the gateway (§7).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param systemOneRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SystemOneResponse>> decideSharedModel(
                final UUID organizationId,
                final String name,
                final SystemOneRequest systemOneRequest) {
            return decideSharedModel(organizationId, name, systemOneRequest, RequestOptions.none());
        }

        /**
         * Ask a platform shared decision model (e.g. <code>decide-s</code>) one or more closed
         * questions about a state. Metered and, when priced, debited per decision to the calling
         * organization by the gateway (§7).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param systemOneRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SystemOneResponse>> decideSharedModel(
                final UUID organizationId,
                final String name,
                final SystemOneRequest systemOneRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeDecideSharedModel(
                            organizationId, name, systemOneRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
