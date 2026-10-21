// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.PermissionPolicyView;
import cloud.hyperfluid.models.UpdatePermissionPolicyRequest;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code dev_workstations_agent_chat.permission_policy} operations, without blocking: each
 * method returns a {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class DevWorkstationsAgentChatPermissionPolicyAsync {
    private final DevWorkstationsAgentChatPermissionPolicy sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public DevWorkstationsAgentChatPermissionPolicyAsync(
            DevWorkstationsAgentChatPermissionPolicy sync) {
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
     * {@code GET /api/dev/workstations/{id}/agent/permission-policy}.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<PermissionPolicyView> retrieve(final UUID id) {
        return retrieve(id, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/permission-policy}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PermissionPolicyView> retrieve(
            final UUID id, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(id, requestOptions).sendAsync();
    }

    /**
     * {@code PUT /api/dev/workstations/{id}/agent/permission-policy}.
     *
     * @param id the {@code id} path parameter
     * @param updatePermissionPolicyRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<PermissionPolicyView> update(
            final UUID id, final UpdatePermissionPolicyRequest updatePermissionPolicyRequest) {
        return update(id, updatePermissionPolicyRequest, RequestOptions.none());
    }

    /**
     * {@code PUT /api/dev/workstations/{id}/agent/permission-policy}.
     *
     * @param id the {@code id} path parameter
     * @param updatePermissionPolicyRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PermissionPolicyView> update(
            final UUID id,
            final UpdatePermissionPolicyRequest updatePermissionPolicyRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(id, updatePermissionPolicyRequest, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/permission-policy/reset-session}.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> resetSession(final UUID id) {
        return resetSession(id, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/permission-policy/reset-session}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> resetSession(
            final UUID id, final RequestOptions requestOptions) {
        return sync.exchangeResetSession(id, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/dev/workstations/{id}/agent/permission-policy}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PermissionPolicyView>> retrieve(final UUID id) {
            return retrieve(id, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/permission-policy}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PermissionPolicyView>> retrieve(
                final UUID id, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(id, requestOptions).sendRawAsync();
        }

        /**
         * {@code PUT /api/dev/workstations/{id}/agent/permission-policy}.
         *
         * @param id the {@code id} path parameter
         * @param updatePermissionPolicyRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PermissionPolicyView>> update(
                final UUID id, final UpdatePermissionPolicyRequest updatePermissionPolicyRequest) {
            return update(id, updatePermissionPolicyRequest, RequestOptions.none());
        }

        /**
         * {@code PUT /api/dev/workstations/{id}/agent/permission-policy}.
         *
         * @param id the {@code id} path parameter
         * @param updatePermissionPolicyRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PermissionPolicyView>> update(
                final UUID id,
                final UpdatePermissionPolicyRequest updatePermissionPolicyRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(id, updatePermissionPolicyRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/permission-policy/reset-session}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> resetSession(final UUID id) {
            return resetSession(id, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/permission-policy/reset-session}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> resetSession(
                final UUID id, final RequestOptions requestOptions) {
            return sync.exchangeResetSession(id, requestOptions).sendRawAsync();
        }
    }
}
