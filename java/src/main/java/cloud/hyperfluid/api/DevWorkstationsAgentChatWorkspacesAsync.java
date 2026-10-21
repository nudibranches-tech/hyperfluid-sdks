// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AgentWorkspaces;
import cloud.hyperfluid.models.SessionWorkspace;
import cloud.hyperfluid.models.SessionWorkspaceRequest;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code dev_workstations_agent_chat.workspaces} operations, without blocking: each method
 * returns a {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class DevWorkstationsAgentChatWorkspacesAsync {
    private final DevWorkstationsAgentChatWorkspaces sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public DevWorkstationsAgentChatWorkspacesAsync(DevWorkstationsAgentChatWorkspaces sync) {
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
     * {@code GET /api/dev/workstations/{id}/agent/workspaces}.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<AgentWorkspaces> list(final UUID id) {
        return list(
                id, DevWorkstationsAgentChatWorkspacesListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/workspaces}.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<AgentWorkspaces> list(
            final UUID id, final DevWorkstationsAgentChatWorkspacesListOptions options) {
        return list(id, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/workspaces}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AgentWorkspaces> list(
            final UUID id, final RequestOptions requestOptions) {
        return list(id, DevWorkstationsAgentChatWorkspacesListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/workspaces}.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AgentWorkspaces> list(
            final UUID id,
            final DevWorkstationsAgentChatWorkspacesListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(id, options, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/workspaces/prepare}.
     *
     * @param id the {@code id} path parameter
     * @param sessionWorkspaceRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<SessionWorkspace> prepare(
            final UUID id, final SessionWorkspaceRequest sessionWorkspaceRequest) {
        return prepare(id, sessionWorkspaceRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/workspaces/prepare}.
     *
     * @param id the {@code id} path parameter
     * @param sessionWorkspaceRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SessionWorkspace> prepare(
            final UUID id,
            final SessionWorkspaceRequest sessionWorkspaceRequest,
            final RequestOptions requestOptions) {
        return sync.exchangePrepare(id, sessionWorkspaceRequest, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/dev/workstations/{id}/agent/workspaces}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AgentWorkspaces>> list(final UUID id) {
            return list(
                    id,
                    DevWorkstationsAgentChatWorkspacesListOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/workspaces}.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AgentWorkspaces>> list(
                final UUID id, final DevWorkstationsAgentChatWorkspacesListOptions options) {
            return list(id, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/workspaces}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AgentWorkspaces>> list(
                final UUID id, final RequestOptions requestOptions) {
            return list(id, DevWorkstationsAgentChatWorkspacesListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/workspaces}.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AgentWorkspaces>> list(
                final UUID id,
                final DevWorkstationsAgentChatWorkspacesListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(id, options, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/workspaces/prepare}.
         *
         * @param id the {@code id} path parameter
         * @param sessionWorkspaceRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SessionWorkspace>> prepare(
                final UUID id, final SessionWorkspaceRequest sessionWorkspaceRequest) {
            return prepare(id, sessionWorkspaceRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/workspaces/prepare}.
         *
         * @param id the {@code id} path parameter
         * @param sessionWorkspaceRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SessionWorkspace>> prepare(
                final UUID id,
                final SessionWorkspaceRequest sessionWorkspaceRequest,
                final RequestOptions requestOptions) {
            return sync.exchangePrepare(id, sessionWorkspaceRequest, requestOptions).sendRawAsync();
        }
    }
}
