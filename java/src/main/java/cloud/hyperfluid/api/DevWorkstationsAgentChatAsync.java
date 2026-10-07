// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AgentMode;
import cloud.hyperfluid.models.AgentWorkspaces;
import cloud.hyperfluid.models.CatalogItem;
import cloud.hyperfluid.models.CreateSessionRequest;
import cloud.hyperfluid.models.CreateSessionResponse;
import cloud.hyperfluid.models.ModelOption;
import cloud.hyperfluid.models.NormalizedMessage;
import cloud.hyperfluid.models.PendingPermission;
import cloud.hyperfluid.models.PendingQuestion;
import cloud.hyperfluid.models.PermissionPolicyView;
import cloud.hyperfluid.models.PermissionReplyRequest;
import cloud.hyperfluid.models.PostMessageRequest;
import cloud.hyperfluid.models.QuestionReplyRequest;
import cloud.hyperfluid.models.SessionSummary;
import cloud.hyperfluid.models.SessionWorkspace;
import cloud.hyperfluid.models.SessionWorkspaceRequest;
import cloud.hyperfluid.models.UpdatePermissionPolicyRequest;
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

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public DevWorkstationsAgentChatAsync(DevWorkstationsAgentChat sync) {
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
     * {@code GET /api/dev/workstations/{id}/agent/permission-policy}.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<PermissionPolicyView> retrieveDevWorkstationAgentPermissionPolicy(
            final UUID id) {
        return retrieveDevWorkstationAgentPermissionPolicy(id, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/permission-policy}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PermissionPolicyView> retrieveDevWorkstationAgentPermissionPolicy(
            final UUID id, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveDevWorkstationAgentPermissionPolicy(id, requestOptions)
                .sendAsync();
    }

    /**
     * {@code PUT /api/dev/workstations/{id}/agent/permission-policy}.
     *
     * @param id the {@code id} path parameter
     * @param updatePermissionPolicyRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<PermissionPolicyView> updateDevWorkstationAgentPermissionPolicy(
            final UUID id, final UpdatePermissionPolicyRequest updatePermissionPolicyRequest) {
        return updateDevWorkstationAgentPermissionPolicy(
                id, updatePermissionPolicyRequest, RequestOptions.none());
    }

    /**
     * {@code PUT /api/dev/workstations/{id}/agent/permission-policy}.
     *
     * @param id the {@code id} path parameter
     * @param updatePermissionPolicyRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PermissionPolicyView> updateDevWorkstationAgentPermissionPolicy(
            final UUID id,
            final UpdatePermissionPolicyRequest updatePermissionPolicyRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateDevWorkstationAgentPermissionPolicy(
                        id, updatePermissionPolicyRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/permission-policy/reset-session}.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> agentPermissionPolicyResetSessionDevWorkstation(final UUID id) {
        return agentPermissionPolicyResetSessionDevWorkstation(id, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/permission-policy/reset-session}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> agentPermissionPolicyResetSessionDevWorkstation(
            final UUID id, final RequestOptions requestOptions) {
        return sync.exchangeAgentPermissionPolicyResetSessionDevWorkstation(id, requestOptions)
                .sendAsync();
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

    /**
     * {@code GET /api/dev/workstations/{id}/agent/questions}.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<PendingQuestion>> listDevWorkstationAgentQuestions(
            final UUID id) {
        return listDevWorkstationAgentQuestions(id, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/questions}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<PendingQuestion>> listDevWorkstationAgentQuestions(
            final UUID id, final RequestOptions requestOptions) {
        return sync.exchangeListDevWorkstationAgentQuestions(id, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/questions/{rid}/reject}.
     *
     * @param id the {@code id} path parameter
     * @param rid the {@code rid} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> rejectDevWorkstationAgentQuestion(
            final UUID id, final String rid) {
        return rejectDevWorkstationAgentQuestion(id, rid, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/questions/{rid}/reject}.
     *
     * @param id the {@code id} path parameter
     * @param rid the {@code rid} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> rejectDevWorkstationAgentQuestion(
            final UUID id, final String rid, final RequestOptions requestOptions) {
        return sync.exchangeRejectDevWorkstationAgentQuestion(id, rid, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/questions/{rid}/reply}.
     *
     * @param id the {@code id} path parameter
     * @param rid the {@code rid} path parameter
     * @param questionReplyRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> replyDevWorkstationAgentQuestion(
            final UUID id, final String rid, final QuestionReplyRequest questionReplyRequest) {
        return replyDevWorkstationAgentQuestion(
                id, rid, questionReplyRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/questions/{rid}/reply}.
     *
     * @param id the {@code id} path parameter
     * @param rid the {@code rid} path parameter
     * @param questionReplyRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> replyDevWorkstationAgentQuestion(
            final UUID id,
            final String rid,
            final QuestionReplyRequest questionReplyRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeReplyDevWorkstationAgentQuestion(
                        id, rid, questionReplyRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/sessions}.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<SessionSummary>> listDevWorkstationAgentSessions(final UUID id) {
        return listDevWorkstationAgentSessions(id, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/sessions}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<SessionSummary>> listDevWorkstationAgentSessions(
            final UUID id, final RequestOptions requestOptions) {
        return sync.exchangeListDevWorkstationAgentSessions(id, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/sessions}.
     *
     * @param id the {@code id} path parameter
     * @param createSessionRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<CreateSessionResponse> createDevWorkstationAgentSession(
            final UUID id, final CreateSessionRequest createSessionRequest) {
        return createDevWorkstationAgentSession(id, createSessionRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/sessions}.
     *
     * @param id the {@code id} path parameter
     * @param createSessionRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CreateSessionResponse> createDevWorkstationAgentSession(
            final UUID id,
            final CreateSessionRequest createSessionRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateDevWorkstationAgentSession(
                        id, createSessionRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE /api/dev/workstations/{id}/agent/sessions/{sid}}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteDevWorkstationAgentSession(
            final UUID id, final String sid) {
        return deleteDevWorkstationAgentSession(id, sid, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/dev/workstations/{id}/agent/sessions/{sid}}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteDevWorkstationAgentSession(
            final UUID id, final String sid, final RequestOptions requestOptions) {
        return sync.exchangeDeleteDevWorkstationAgentSession(id, sid, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/abort}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> abortDevWorkstationAgentSession(
            final UUID id, final String sid) {
        return abortDevWorkstationAgentSession(id, sid, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/abort}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> abortDevWorkstationAgentSession(
            final UUID id, final String sid, final RequestOptions requestOptions) {
        return sync.exchangeAbortDevWorkstationAgentSession(id, sid, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/compact}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> compactDevWorkstationAgentSession(
            final UUID id, final String sid) {
        return compactDevWorkstationAgentSession(id, sid, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/compact}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> compactDevWorkstationAgentSession(
            final UUID id, final String sid, final RequestOptions requestOptions) {
        return sync.exchangeCompactDevWorkstationAgentSession(id, sid, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/sessions/{sid}/messages}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<NormalizedMessage>> listDevWorkstationAgentSessionMessages(
            final UUID id, final String sid) {
        return listDevWorkstationAgentSessionMessages(id, sid, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/sessions/{sid}/messages}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<NormalizedMessage>> listDevWorkstationAgentSessionMessages(
            final UUID id, final String sid, final RequestOptions requestOptions) {
        return sync.exchangeListDevWorkstationAgentSessionMessages(id, sid, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/messages}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     * @param postMessageRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> createDevWorkstationAgentSessionMessage(
            final UUID id, final String sid, final PostMessageRequest postMessageRequest) {
        return createDevWorkstationAgentSessionMessage(
                id, sid, postMessageRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/messages}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     * @param postMessageRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> createDevWorkstationAgentSessionMessage(
            final UUID id,
            final String sid,
            final PostMessageRequest postMessageRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateDevWorkstationAgentSessionMessage(
                        id, sid, postMessageRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET
     * /api/dev/workstations/{id}/agent/sessions/{sid}/messages/{mid}/parts/{pid}/content}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     * @param mid the {@code mid} path parameter
     * @param pid the {@code pid} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<byte[]> retrieveDevWorkstationAgentSessionMessagePartContent(
            final UUID id, final String sid, final String mid, final String pid) {
        return retrieveDevWorkstationAgentSessionMessagePartContent(
                id, sid, mid, pid, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/dev/workstations/{id}/agent/sessions/{sid}/messages/{mid}/parts/{pid}/content}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     * @param mid the {@code mid} path parameter
     * @param pid the {@code pid} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<byte[]> retrieveDevWorkstationAgentSessionMessagePartContent(
            final UUID id,
            final String sid,
            final String mid,
            final String pid,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveDevWorkstationAgentSessionMessagePartContent(
                        id, sid, mid, pid, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/permissions/{rid}/reply}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     * @param rid the {@code rid} path parameter
     * @param permissionReplyRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> replyDevWorkstationAgentSessionPermission(
            final UUID id,
            final String sid,
            final String rid,
            final PermissionReplyRequest permissionReplyRequest) {
        return replyDevWorkstationAgentSessionPermission(
                id, sid, rid, permissionReplyRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/permissions/{rid}/reply}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     * @param rid the {@code rid} path parameter
     * @param permissionReplyRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> replyDevWorkstationAgentSessionPermission(
            final UUID id,
            final String sid,
            final String rid,
            final PermissionReplyRequest permissionReplyRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeReplyDevWorkstationAgentSessionPermission(
                        id, sid, rid, permissionReplyRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/workspaces}.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<AgentWorkspaces> listDevWorkstationAgentWorkspaces(final UUID id) {
        return listDevWorkstationAgentWorkspaces(
                id,
                DevWorkstationsAgentChatListDevWorkstationAgentWorkspacesOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/workspaces}.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<AgentWorkspaces> listDevWorkstationAgentWorkspaces(
            final UUID id,
            final DevWorkstationsAgentChatListDevWorkstationAgentWorkspacesOptions options) {
        return listDevWorkstationAgentWorkspaces(id, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/workspaces}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AgentWorkspaces> listDevWorkstationAgentWorkspaces(
            final UUID id, final RequestOptions requestOptions) {
        return listDevWorkstationAgentWorkspaces(
                id,
                DevWorkstationsAgentChatListDevWorkstationAgentWorkspacesOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/workspaces}.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AgentWorkspaces> listDevWorkstationAgentWorkspaces(
            final UUID id,
            final DevWorkstationsAgentChatListDevWorkstationAgentWorkspacesOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListDevWorkstationAgentWorkspaces(id, options, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/workspaces/prepare}.
     *
     * @param id the {@code id} path parameter
     * @param sessionWorkspaceRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<SessionWorkspace> agentWorkspacesPrepareDevWorkstation(
            final UUID id, final SessionWorkspaceRequest sessionWorkspaceRequest) {
        return agentWorkspacesPrepareDevWorkstation(
                id, sessionWorkspaceRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/workspaces/prepare}.
     *
     * @param id the {@code id} path parameter
     * @param sessionWorkspaceRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SessionWorkspace> agentWorkspacesPrepareDevWorkstation(
            final UUID id,
            final SessionWorkspaceRequest sessionWorkspaceRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeAgentWorkspacesPrepareDevWorkstation(
                        id, sessionWorkspaceRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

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
         * {@code GET /api/dev/workstations/{id}/agent/permission-policy}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PermissionPolicyView>>
                retrieveDevWorkstationAgentPermissionPolicy(final UUID id) {
            return retrieveDevWorkstationAgentPermissionPolicy(id, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/permission-policy}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PermissionPolicyView>>
                retrieveDevWorkstationAgentPermissionPolicy(
                        final UUID id, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveDevWorkstationAgentPermissionPolicy(id, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PUT /api/dev/workstations/{id}/agent/permission-policy}.
         *
         * @param id the {@code id} path parameter
         * @param updatePermissionPolicyRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PermissionPolicyView>>
                updateDevWorkstationAgentPermissionPolicy(
                        final UUID id,
                        final UpdatePermissionPolicyRequest updatePermissionPolicyRequest) {
            return updateDevWorkstationAgentPermissionPolicy(
                    id, updatePermissionPolicyRequest, RequestOptions.none());
        }

        /**
         * {@code PUT /api/dev/workstations/{id}/agent/permission-policy}.
         *
         * @param id the {@code id} path parameter
         * @param updatePermissionPolicyRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PermissionPolicyView>>
                updateDevWorkstationAgentPermissionPolicy(
                        final UUID id,
                        final UpdatePermissionPolicyRequest updatePermissionPolicyRequest,
                        final RequestOptions requestOptions) {
            return sync.exchangeUpdateDevWorkstationAgentPermissionPolicy(
                            id, updatePermissionPolicyRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/permission-policy/reset-session}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> agentPermissionPolicyResetSessionDevWorkstation(
                final UUID id) {
            return agentPermissionPolicyResetSessionDevWorkstation(id, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/permission-policy/reset-session}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> agentPermissionPolicyResetSessionDevWorkstation(
                final UUID id, final RequestOptions requestOptions) {
            return sync.exchangeAgentPermissionPolicyResetSessionDevWorkstation(id, requestOptions)
                    .sendRawAsync();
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

        /**
         * {@code GET /api/dev/workstations/{id}/agent/questions}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<PendingQuestion>>>
                listDevWorkstationAgentQuestions(final UUID id) {
            return listDevWorkstationAgentQuestions(id, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/questions}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<PendingQuestion>>>
                listDevWorkstationAgentQuestions(
                        final UUID id, final RequestOptions requestOptions) {
            return sync.exchangeListDevWorkstationAgentQuestions(id, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/questions/{rid}/reject}.
         *
         * @param id the {@code id} path parameter
         * @param rid the {@code rid} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> rejectDevWorkstationAgentQuestion(
                final UUID id, final String rid) {
            return rejectDevWorkstationAgentQuestion(id, rid, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/questions/{rid}/reject}.
         *
         * @param id the {@code id} path parameter
         * @param rid the {@code rid} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> rejectDevWorkstationAgentQuestion(
                final UUID id, final String rid, final RequestOptions requestOptions) {
            return sync.exchangeRejectDevWorkstationAgentQuestion(id, rid, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/questions/{rid}/reply}.
         *
         * @param id the {@code id} path parameter
         * @param rid the {@code rid} path parameter
         * @param questionReplyRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> replyDevWorkstationAgentQuestion(
                final UUID id, final String rid, final QuestionReplyRequest questionReplyRequest) {
            return replyDevWorkstationAgentQuestion(
                    id, rid, questionReplyRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/questions/{rid}/reply}.
         *
         * @param id the {@code id} path parameter
         * @param rid the {@code rid} path parameter
         * @param questionReplyRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> replyDevWorkstationAgentQuestion(
                final UUID id,
                final String rid,
                final QuestionReplyRequest questionReplyRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeReplyDevWorkstationAgentQuestion(
                            id, rid, questionReplyRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/sessions}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<SessionSummary>>> listDevWorkstationAgentSessions(
                final UUID id) {
            return listDevWorkstationAgentSessions(id, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/sessions}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<SessionSummary>>> listDevWorkstationAgentSessions(
                final UUID id, final RequestOptions requestOptions) {
            return sync.exchangeListDevWorkstationAgentSessions(id, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/sessions}.
         *
         * @param id the {@code id} path parameter
         * @param createSessionRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreateSessionResponse>>
                createDevWorkstationAgentSession(
                        final UUID id, final CreateSessionRequest createSessionRequest) {
            return createDevWorkstationAgentSession(
                    id, createSessionRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/sessions}.
         *
         * @param id the {@code id} path parameter
         * @param createSessionRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreateSessionResponse>>
                createDevWorkstationAgentSession(
                        final UUID id,
                        final CreateSessionRequest createSessionRequest,
                        final RequestOptions requestOptions) {
            return sync.exchangeCreateDevWorkstationAgentSession(
                            id, createSessionRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/dev/workstations/{id}/agent/sessions/{sid}}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteDevWorkstationAgentSession(
                final UUID id, final String sid) {
            return deleteDevWorkstationAgentSession(id, sid, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/dev/workstations/{id}/agent/sessions/{sid}}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteDevWorkstationAgentSession(
                final UUID id, final String sid, final RequestOptions requestOptions) {
            return sync.exchangeDeleteDevWorkstationAgentSession(id, sid, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/abort}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> abortDevWorkstationAgentSession(
                final UUID id, final String sid) {
            return abortDevWorkstationAgentSession(id, sid, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/abort}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> abortDevWorkstationAgentSession(
                final UUID id, final String sid, final RequestOptions requestOptions) {
            return sync.exchangeAbortDevWorkstationAgentSession(id, sid, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/compact}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> compactDevWorkstationAgentSession(
                final UUID id, final String sid) {
            return compactDevWorkstationAgentSession(id, sid, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/compact}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> compactDevWorkstationAgentSession(
                final UUID id, final String sid, final RequestOptions requestOptions) {
            return sync.exchangeCompactDevWorkstationAgentSession(id, sid, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/sessions/{sid}/messages}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<NormalizedMessage>>>
                listDevWorkstationAgentSessionMessages(final UUID id, final String sid) {
            return listDevWorkstationAgentSessionMessages(id, sid, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/sessions/{sid}/messages}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<NormalizedMessage>>>
                listDevWorkstationAgentSessionMessages(
                        final UUID id, final String sid, final RequestOptions requestOptions) {
            return sync.exchangeListDevWorkstationAgentSessionMessages(id, sid, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/messages}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @param postMessageRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> createDevWorkstationAgentSessionMessage(
                final UUID id, final String sid, final PostMessageRequest postMessageRequest) {
            return createDevWorkstationAgentSessionMessage(
                    id, sid, postMessageRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/messages}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @param postMessageRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> createDevWorkstationAgentSessionMessage(
                final UUID id,
                final String sid,
                final PostMessageRequest postMessageRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateDevWorkstationAgentSessionMessage(
                            id, sid, postMessageRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/dev/workstations/{id}/agent/sessions/{sid}/messages/{mid}/parts/{pid}/content}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @param mid the {@code mid} path parameter
         * @param pid the {@code pid} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<byte[]>>
                retrieveDevWorkstationAgentSessionMessagePartContent(
                        final UUID id, final String sid, final String mid, final String pid) {
            return retrieveDevWorkstationAgentSessionMessagePartContent(
                    id, sid, mid, pid, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/dev/workstations/{id}/agent/sessions/{sid}/messages/{mid}/parts/{pid}/content}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @param mid the {@code mid} path parameter
         * @param pid the {@code pid} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<byte[]>>
                retrieveDevWorkstationAgentSessionMessagePartContent(
                        final UUID id,
                        final String sid,
                        final String mid,
                        final String pid,
                        final RequestOptions requestOptions) {
            return sync.exchangeRetrieveDevWorkstationAgentSessionMessagePartContent(
                            id, sid, mid, pid, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/permissions/{rid}/reply}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @param rid the {@code rid} path parameter
         * @param permissionReplyRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> replyDevWorkstationAgentSessionPermission(
                final UUID id,
                final String sid,
                final String rid,
                final PermissionReplyRequest permissionReplyRequest) {
            return replyDevWorkstationAgentSessionPermission(
                    id, sid, rid, permissionReplyRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/permissions/{rid}/reply}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @param rid the {@code rid} path parameter
         * @param permissionReplyRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> replyDevWorkstationAgentSessionPermission(
                final UUID id,
                final String sid,
                final String rid,
                final PermissionReplyRequest permissionReplyRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeReplyDevWorkstationAgentSessionPermission(
                            id, sid, rid, permissionReplyRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/workspaces}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AgentWorkspaces>> listDevWorkstationAgentWorkspaces(
                final UUID id) {
            return listDevWorkstationAgentWorkspaces(
                    id,
                    DevWorkstationsAgentChatListDevWorkstationAgentWorkspacesOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/workspaces}.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AgentWorkspaces>> listDevWorkstationAgentWorkspaces(
                final UUID id,
                final DevWorkstationsAgentChatListDevWorkstationAgentWorkspacesOptions options) {
            return listDevWorkstationAgentWorkspaces(id, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/workspaces}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AgentWorkspaces>> listDevWorkstationAgentWorkspaces(
                final UUID id, final RequestOptions requestOptions) {
            return listDevWorkstationAgentWorkspaces(
                    id,
                    DevWorkstationsAgentChatListDevWorkstationAgentWorkspacesOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/workspaces}.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AgentWorkspaces>> listDevWorkstationAgentWorkspaces(
                final UUID id,
                final DevWorkstationsAgentChatListDevWorkstationAgentWorkspacesOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListDevWorkstationAgentWorkspaces(id, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/workspaces/prepare}.
         *
         * @param id the {@code id} path parameter
         * @param sessionWorkspaceRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SessionWorkspace>>
                agentWorkspacesPrepareDevWorkstation(
                        final UUID id, final SessionWorkspaceRequest sessionWorkspaceRequest) {
            return agentWorkspacesPrepareDevWorkstation(
                    id, sessionWorkspaceRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/workspaces/prepare}.
         *
         * @param id the {@code id} path parameter
         * @param sessionWorkspaceRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SessionWorkspace>>
                agentWorkspacesPrepareDevWorkstation(
                        final UUID id,
                        final SessionWorkspaceRequest sessionWorkspaceRequest,
                        final RequestOptions requestOptions) {
            return sync.exchangeAgentWorkspacesPrepareDevWorkstation(
                            id, sessionWorkspaceRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
