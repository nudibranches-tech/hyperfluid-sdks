// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AgentMode;
import cloud.hyperfluid.models.CatalogItem;
import cloud.hyperfluid.models.ModelOption;
import cloud.hyperfluid.models.PendingPermission;
import cloud.hyperfluid.models.WorkstationFile;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code dev_workstations_agent_chat} operations, without blocking: each method returns a
 * {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class DevWorkstationsAgentChatAsync {
    private final DevWorkstationsAgentChat sync;
    private final WithRawResponse withRawResponse;

    private final DevWorkstationsAgentChatPermissionPolicyAsync permissionPolicy;

    private final DevWorkstationsAgentChatQuestionsAsync questions;

    private final DevWorkstationsAgentChatSessionsAsync sessions;

    private final DevWorkstationsAgentChatWorkspacesAsync workspaces;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public DevWorkstationsAgentChatAsync(DevWorkstationsAgentChat sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.permissionPolicy =
                new DevWorkstationsAgentChatPermissionPolicyAsync(sync.permissionPolicy());

        this.questions = new DevWorkstationsAgentChatQuestionsAsync(sync.questions());

        this.sessions = new DevWorkstationsAgentChatSessionsAsync(sync.sessions());

        this.workspaces = new DevWorkstationsAgentChatWorkspacesAsync(sync.workspaces());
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
     * The {@code permission_policy} operations.
     *
     * @return the operations
     */
    public DevWorkstationsAgentChatPermissionPolicyAsync permissionPolicy() {
        return permissionPolicy;
    }

    /**
     * The {@code questions} operations.
     *
     * @return the operations
     */
    public DevWorkstationsAgentChatQuestionsAsync questions() {
        return questions;
    }

    /**
     * The {@code sessions} operations.
     *
     * @return the operations
     */
    public DevWorkstationsAgentChatSessionsAsync sessions() {
        return sessions;
    }

    /**
     * The {@code workspaces} operations.
     *
     * @return the operations
     */
    public DevWorkstationsAgentChatWorkspacesAsync workspaces() {
        return workspaces;
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/catalog}.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<CatalogItem>> listDevWorkstationAgentCatalog(final UUID id) {
        return listDevWorkstationAgentCatalog(id, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/catalog}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<CatalogItem>> listDevWorkstationAgentCatalog(
            final UUID id, final RequestOptions requestOptions) {
        return sync.exchangeListDevWorkstationAgentCatalog(id, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/files}.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<WorkstationFile>> listDevWorkstationAgentFiles(final UUID id) {
        return listDevWorkstationAgentFiles(
                id,
                DevWorkstationsAgentChatListDevWorkstationAgentFilesOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/files}.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<WorkstationFile>> listDevWorkstationAgentFiles(
            final UUID id,
            final DevWorkstationsAgentChatListDevWorkstationAgentFilesOptions options) {
        return listDevWorkstationAgentFiles(id, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/files}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<WorkstationFile>> listDevWorkstationAgentFiles(
            final UUID id, final RequestOptions requestOptions) {
        return listDevWorkstationAgentFiles(
                id,
                DevWorkstationsAgentChatListDevWorkstationAgentFilesOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/files}.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<WorkstationFile>> listDevWorkstationAgentFiles(
            final UUID id,
            final DevWorkstationsAgentChatListDevWorkstationAgentFilesOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListDevWorkstationAgentFiles(id, options, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/models}.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<ModelOption>> listDevWorkstationAgentModels(final UUID id) {
        return listDevWorkstationAgentModels(id, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/models}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<ModelOption>> listDevWorkstationAgentModels(
            final UUID id, final RequestOptions requestOptions) {
        return sync.exchangeListDevWorkstationAgentModels(id, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/modes}.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<AgentMode>> listDevWorkstationAgentModes(final UUID id) {
        return listDevWorkstationAgentModes(id, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/modes}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<AgentMode>> listDevWorkstationAgentModes(
            final UUID id, final RequestOptions requestOptions) {
        return sync.exchangeListDevWorkstationAgentModes(id, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/permissions}.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<PendingPermission>> listDevWorkstationAgentPermissions(
            final UUID id) {
        return listDevWorkstationAgentPermissions(id, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/permissions}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<PendingPermission>> listDevWorkstationAgentPermissions(
            final UUID id, final RequestOptions requestOptions) {
        return sync.exchangeListDevWorkstationAgentPermissions(id, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code permission_policy} operations.
         *
         * @return the operations
         */
        public DevWorkstationsAgentChatPermissionPolicyAsync.WithRawResponse permissionPolicy() {
            return DevWorkstationsAgentChatAsync.this.permissionPolicy.withRawResponse();
        }

        /**
         * The {@code questions} operations.
         *
         * @return the operations
         */
        public DevWorkstationsAgentChatQuestionsAsync.WithRawResponse questions() {
            return DevWorkstationsAgentChatAsync.this.questions.withRawResponse();
        }

        /**
         * The {@code sessions} operations.
         *
         * @return the operations
         */
        public DevWorkstationsAgentChatSessionsAsync.WithRawResponse sessions() {
            return DevWorkstationsAgentChatAsync.this.sessions.withRawResponse();
        }

        /**
         * The {@code workspaces} operations.
         *
         * @return the operations
         */
        public DevWorkstationsAgentChatWorkspacesAsync.WithRawResponse workspaces() {
            return DevWorkstationsAgentChatAsync.this.workspaces.withRawResponse();
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/catalog}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<CatalogItem>>> listDevWorkstationAgentCatalog(
                final UUID id) {
            return listDevWorkstationAgentCatalog(id, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/catalog}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<CatalogItem>>> listDevWorkstationAgentCatalog(
                final UUID id, final RequestOptions requestOptions) {
            return sync.exchangeListDevWorkstationAgentCatalog(id, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/files}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<WorkstationFile>>> listDevWorkstationAgentFiles(
                final UUID id) {
            return listDevWorkstationAgentFiles(
                    id,
                    DevWorkstationsAgentChatListDevWorkstationAgentFilesOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/files}.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<WorkstationFile>>> listDevWorkstationAgentFiles(
                final UUID id,
                final DevWorkstationsAgentChatListDevWorkstationAgentFilesOptions options) {
            return listDevWorkstationAgentFiles(id, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/files}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<WorkstationFile>>> listDevWorkstationAgentFiles(
                final UUID id, final RequestOptions requestOptions) {
            return listDevWorkstationAgentFiles(
                    id,
                    DevWorkstationsAgentChatListDevWorkstationAgentFilesOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/files}.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<WorkstationFile>>> listDevWorkstationAgentFiles(
                final UUID id,
                final DevWorkstationsAgentChatListDevWorkstationAgentFilesOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListDevWorkstationAgentFiles(id, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/models}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ModelOption>>> listDevWorkstationAgentModels(
                final UUID id) {
            return listDevWorkstationAgentModels(id, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/models}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ModelOption>>> listDevWorkstationAgentModels(
                final UUID id, final RequestOptions requestOptions) {
            return sync.exchangeListDevWorkstationAgentModels(id, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/modes}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<AgentMode>>> listDevWorkstationAgentModes(
                final UUID id) {
            return listDevWorkstationAgentModes(id, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/modes}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<AgentMode>>> listDevWorkstationAgentModes(
                final UUID id, final RequestOptions requestOptions) {
            return sync.exchangeListDevWorkstationAgentModes(id, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/permissions}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<PendingPermission>>>
                listDevWorkstationAgentPermissions(final UUID id) {
            return listDevWorkstationAgentPermissions(id, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/permissions}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<PendingPermission>>>
                listDevWorkstationAgentPermissions(
                        final UUID id, final RequestOptions requestOptions) {
            return sync.exchangeListDevWorkstationAgentPermissions(id, requestOptions)
                    .sendRawAsync();
        }
    }
}
