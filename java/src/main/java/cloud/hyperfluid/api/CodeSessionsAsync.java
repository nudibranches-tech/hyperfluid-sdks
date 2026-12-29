// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AgentMode;
import cloud.hyperfluid.models.AttachmentRef;
import cloud.hyperfluid.models.AuthorizePreviewResponse;
import cloud.hyperfluid.models.CodeAbortResponse;
import cloud.hyperfluid.models.CodeChanges;
import cloud.hyperfluid.models.CodeCommandOutput;
import cloud.hyperfluid.models.CodeContextUsage;
import cloud.hyperfluid.models.CodePullRequestRequest;
import cloud.hyperfluid.models.CodePullRequestResponse;
import cloud.hyperfluid.models.CodeSessionNetwork;
import cloud.hyperfluid.models.CodeSessionResources;
import cloud.hyperfluid.models.CodeSessionResponse;
import cloud.hyperfluid.models.CodeSessionSummary;
import cloud.hyperfluid.models.CodeSlashCommand;
import cloud.hyperfluid.models.CreateCodeSessionRequest;
import cloud.hyperfluid.models.ForkCodeSessionRequest;
import cloud.hyperfluid.models.PreviewPortsResponse;
import cloud.hyperfluid.models.UpdateCodeSessionRequest;
import cloud.hyperfluid.streaming.Upload;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code code.sessions} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class CodeSessionsAsync {
    private final CodeSessions sync;
    private final WithRawResponse withRawResponse;

    private final CodeSessionsAccessAsksAsync accessAsks;

    private final CodeSessionsBackgroundAsync background;

    private final CodeSessionsByNameAsync byName;

    private final CodeSessionsFilesAsync files;

    private final CodeSessionsMessagesAsync messages;

    private final CodeSessionsPermissionsAsync permissions;

    private final CodeSessionsQuestionsAsync questions;

    private final CodeSessionsQueueAsync queue;

    private final CodeSessionsSubagentsAsync subagents;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public CodeSessionsAsync(CodeSessions sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.accessAsks = new CodeSessionsAccessAsksAsync(sync.accessAsks());

        this.background = new CodeSessionsBackgroundAsync(sync.background());

        this.byName = new CodeSessionsByNameAsync(sync.byName());

        this.files = new CodeSessionsFilesAsync(sync.files());

        this.messages = new CodeSessionsMessagesAsync(sync.messages());

        this.permissions = new CodeSessionsPermissionsAsync(sync.permissions());

        this.questions = new CodeSessionsQuestionsAsync(sync.questions());

        this.queue = new CodeSessionsQueueAsync(sync.queue());

        this.subagents = new CodeSessionsSubagentsAsync(sync.subagents());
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
     * The {@code access_asks} operations.
     *
     * @return the operations
     */
    public CodeSessionsAccessAsksAsync accessAsks() {
        return accessAsks;
    }

    /**
     * The {@code background} operations.
     *
     * @return the operations
     */
    public CodeSessionsBackgroundAsync background() {
        return background;
    }

    /**
     * The {@code by_name} operations.
     *
     * @return the operations
     */
    public CodeSessionsByNameAsync byName() {
        return byName;
    }

    /**
     * The {@code files} operations.
     *
     * @return the operations
     */
    public CodeSessionsFilesAsync files() {
        return files;
    }

    /**
     * The {@code messages} operations.
     *
     * @return the operations
     */
    public CodeSessionsMessagesAsync messages() {
        return messages;
    }

    /**
     * The {@code permissions} operations.
     *
     * @return the operations
     */
    public CodeSessionsPermissionsAsync permissions() {
        return permissions;
    }

    /**
     * The {@code questions} operations.
     *
     * @return the operations
     */
    public CodeSessionsQuestionsAsync questions() {
        return questions;
    }

    /**
     * The {@code queue} operations.
     *
     * @return the operations
     */
    public CodeSessionsQueueAsync queue() {
        return queue;
    }

    /**
     * The {@code subagents} operations.
     *
     * @return the operations
     */
    public CodeSessionsSubagentsAsync subagents() {
        return subagents;
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/code/sessions}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<CodeSessionSummary>> codeListOrganizationSessions(
            final UUID organizationId) {
        return codeListOrganizationSessions(
                organizationId,
                CodeSessionsCodeListOrganizationSessionsOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/code/sessions}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<CodeSessionSummary>> codeListOrganizationSessions(
            final UUID organizationId,
            final CodeSessionsCodeListOrganizationSessionsOptions options) {
        return codeListOrganizationSessions(organizationId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/code/sessions}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<CodeSessionSummary>> codeListOrganizationSessions(
            final UUID organizationId, final RequestOptions requestOptions) {
        return codeListOrganizationSessions(
                organizationId,
                CodeSessionsCodeListOrganizationSessionsOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/code/sessions}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<CodeSessionSummary>> codeListOrganizationSessions(
            final UUID organizationId,
            final CodeSessionsCodeListOrganizationSessionsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeCodeListOrganizationSessions(organizationId, options, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<CodeSessionSummary>> codeListSessions(
            final UUID organizationId, final UUID harborId) {
        return codeListSessions(
                organizationId,
                harborId,
                CodeSessionsCodeListSessionsOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<CodeSessionSummary>> codeListSessions(
            final UUID organizationId,
            final UUID harborId,
            final CodeSessionsCodeListSessionsOptions options) {
        return codeListSessions(organizationId, harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<CodeSessionSummary>> codeListSessions(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return codeListSessions(
                organizationId,
                harborId,
                CodeSessionsCodeListSessionsOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<CodeSessionSummary>> codeListSessions(
            final UUID organizationId,
            final UUID harborId,
            final CodeSessionsCodeListSessionsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeCodeListSessions(organizationId, harborId, options, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createCodeSessionRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<CodeSessionResponse> create(
            final UUID organizationId,
            final UUID harborId,
            final CreateCodeSessionRequest createCodeSessionRequest) {
        return create(organizationId, harborId, createCodeSessionRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createCodeSessionRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CodeSessionResponse> create(
            final UUID organizationId,
            final UUID harborId,
            final CreateCodeSessionRequest createCodeSessionRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(
                        organizationId, harborId, createCodeSessionRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<CodeSessionResponse> retrieve(
            final UUID organizationId, final UUID harborId, final UUID sessionId) {
        return retrieve(organizationId, harborId, sessionId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CodeSessionResponse> retrieve(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, harborId, sessionId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId, final UUID harborId, final UUID sessionId) {
        return delete(organizationId, harborId, sessionId, RequestOptions.none());
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        return sync.exchangeDelete(organizationId, harborId, sessionId, requestOptions).sendAsync();
    }

    /**
     * {@code PATCH
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param updateCodeSessionRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<CodeSessionResponse> update(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final UpdateCodeSessionRequest updateCodeSessionRequest) {
        return update(
                organizationId,
                harborId,
                sessionId,
                updateCodeSessionRequest,
                RequestOptions.none());
    }

    /**
     * {@code PATCH
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param updateCodeSessionRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CodeSessionResponse> update(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final UpdateCodeSessionRequest updateCodeSessionRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(
                        organizationId,
                        harborId,
                        sessionId,
                        updateCodeSessionRequest,
                        requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/abort}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<CodeAbortResponse> abort(
            final UUID organizationId, final UUID harborId, final UUID sessionId) {
        return abort(organizationId, harborId, sessionId, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/abort}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CodeAbortResponse> abort(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        return sync.exchangeAbort(organizationId, harborId, sessionId, requestOptions).sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/agents}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<AgentMode>> listAgents(
            final UUID organizationId, final UUID harborId, final UUID sessionId) {
        return listAgents(organizationId, harborId, sessionId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/agents}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<AgentMode>> listAgents(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        return sync.exchangeListAgents(organizationId, harborId, sessionId, requestOptions)
                .sendAsync();
    }

    /**
     * Upload one file into the session's sandbox, to refer to it in a prompt.
     *
     * <p>The request wakes a sleeping sandbox and waits up to two minutes for it to accept prompts;
     * a sandbox still not ready is a 409 <code>SESSION_NOT_READY</code>, answered before the body
     * is read, and the browser sends the file again.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param name the {@code name} required parameter
     * @param body the request body
     * @return the response body, once received
     */
    public CompletableFuture<AttachmentRef> createAttachment(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final String name,
            final Upload body) {
        return createAttachment(
                organizationId, harborId, sessionId, name, body, RequestOptions.none());
    }

    /**
     * Upload one file into the session's sandbox, to refer to it in a prompt.
     *
     * <p>The request wakes a sleeping sandbox and waits up to two minutes for it to accept prompts;
     * a sandbox still not ready is a 409 <code>SESSION_NOT_READY</code>, answered before the body
     * is read, and the browser sends the file again.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param name the {@code name} required parameter
     * @param body the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AttachmentRef> createAttachment(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final String name,
            final Upload body,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateAttachment(
                        organizationId, harborId, sessionId, name, body, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/changes}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<CodeChanges> listChanges(
            final UUID organizationId, final UUID harborId, final UUID sessionId) {
        return listChanges(
                organizationId,
                harborId,
                sessionId,
                CodeSessionsListChangesOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/changes}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<CodeChanges> listChanges(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final CodeSessionsListChangesOptions options) {
        return listChanges(organizationId, harborId, sessionId, options, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/changes}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CodeChanges> listChanges(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        return listChanges(
                organizationId,
                harborId,
                sessionId,
                CodeSessionsListChangesOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/changes}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CodeChanges> listChanges(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final CodeSessionsListChangesOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListChanges(
                        organizationId, harborId, sessionId, options, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/commands}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<CodeSlashCommand>> listCommands(
            final UUID organizationId, final UUID harborId, final UUID sessionId) {
        return listCommands(organizationId, harborId, sessionId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/commands}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<CodeSlashCommand>> listCommands(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        return sync.exchangeListCommands(organizationId, harborId, sessionId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/compact}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> compact(
            final UUID organizationId, final UUID harborId, final UUID sessionId) {
        return compact(organizationId, harborId, sessionId, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/compact}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> compact(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        return sync.exchangeCompact(organizationId, harborId, sessionId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/context}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<CodeContextUsage> retrieveContext(
            final UUID organizationId, final UUID harborId, final UUID sessionId) {
        return retrieveContext(organizationId, harborId, sessionId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/context}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CodeContextUsage> retrieveContext(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveContext(organizationId, harborId, sessionId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/fork}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param forkCodeSessionRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<CodeSessionResponse> fork(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final ForkCodeSessionRequest forkCodeSessionRequest) {
        return fork(
                organizationId, harborId, sessionId, forkCodeSessionRequest, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/fork}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param forkCodeSessionRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CodeSessionResponse> fork(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final ForkCodeSessionRequest forkCodeSessionRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeFork(
                        organizationId, harborId, sessionId, forkCodeSessionRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/network}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<CodeSessionNetwork> retrieveNetwork(
            final UUID organizationId, final UUID harborId, final UUID sessionId) {
        return retrieveNetwork(
                organizationId,
                harborId,
                sessionId,
                CodeSessionsRetrieveNetworkOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/network}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<CodeSessionNetwork> retrieveNetwork(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final CodeSessionsRetrieveNetworkOptions options) {
        return retrieveNetwork(organizationId, harborId, sessionId, options, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/network}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CodeSessionNetwork> retrieveNetwork(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        return retrieveNetwork(
                organizationId,
                harborId,
                sessionId,
                CodeSessionsRetrieveNetworkOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/network}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CodeSessionNetwork> retrieveNetwork(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final CodeSessionsRetrieveNetworkOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveNetwork(
                        organizationId, harborId, sessionId, options, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/ports}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<PreviewPortsResponse> listPorts(
            final UUID organizationId, final UUID harborId, final UUID sessionId) {
        return listPorts(organizationId, harborId, sessionId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/ports}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PreviewPortsResponse> listPorts(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        return sync.exchangeListPorts(organizationId, harborId, sessionId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/preview-authorize/{port}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param port the {@code port} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<AuthorizePreviewResponse> updatePreviewAuthorize(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final Integer port) {
        return updatePreviewAuthorize(
                organizationId, harborId, sessionId, port, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/preview-authorize/{port}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param port the {@code port} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AuthorizePreviewResponse> updatePreviewAuthorize(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final Integer port,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdatePreviewAuthorize(
                        organizationId, harborId, sessionId, port, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/pull-request}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param codePullRequestRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<CodePullRequestResponse> pullRequest(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final CodePullRequestRequest codePullRequestRequest) {
        return pullRequest(
                organizationId, harborId, sessionId, codePullRequestRequest, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/pull-request}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param codePullRequestRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CodePullRequestResponse> pullRequest(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final CodePullRequestRequest codePullRequestRequest,
            final RequestOptions requestOptions) {
        return sync.exchangePullRequest(
                        organizationId, harborId, sessionId, codePullRequestRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/resources}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<CodeSessionResources> listResources(
            final UUID organizationId, final UUID harborId, final UUID sessionId) {
        return listResources(organizationId, harborId, sessionId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/resources}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CodeSessionResources> listResources(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        return sync.exchangeListResources(organizationId, harborId, sessionId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/retry}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<CodeSessionResponse> retry(
            final UUID organizationId, final UUID harborId, final UUID sessionId) {
        return retry(organizationId, harborId, sessionId, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/retry}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CodeSessionResponse> retry(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        return sync.exchangeRetry(organizationId, harborId, sessionId, requestOptions).sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/shell/{command_id}/output}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param commandId the {@code command_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<CodeCommandOutput> retrieveShellOutput(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final String commandId) {
        return retrieveShellOutput(
                organizationId,
                harborId,
                sessionId,
                commandId,
                CodeSessionsRetrieveShellOutputOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/shell/{command_id}/output}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param commandId the {@code command_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<CodeCommandOutput> retrieveShellOutput(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final String commandId,
            final CodeSessionsRetrieveShellOutputOptions options) {
        return retrieveShellOutput(
                organizationId, harborId, sessionId, commandId, options, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/shell/{command_id}/output}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param commandId the {@code command_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CodeCommandOutput> retrieveShellOutput(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final String commandId,
            final RequestOptions requestOptions) {
        return retrieveShellOutput(
                organizationId,
                harborId,
                sessionId,
                commandId,
                CodeSessionsRetrieveShellOutputOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/shell/{command_id}/output}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param commandId the {@code command_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CodeCommandOutput> retrieveShellOutput(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final String commandId,
            final CodeSessionsRetrieveShellOutputOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveShellOutput(
                        organizationId, harborId, sessionId, commandId, options, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code access_asks} operations.
         *
         * @return the operations
         */
        public CodeSessionsAccessAsksAsync.WithRawResponse accessAsks() {
            return CodeSessionsAsync.this.accessAsks.withRawResponse();
        }

        /**
         * The {@code background} operations.
         *
         * @return the operations
         */
        public CodeSessionsBackgroundAsync.WithRawResponse background() {
            return CodeSessionsAsync.this.background.withRawResponse();
        }

        /**
         * The {@code by_name} operations.
         *
         * @return the operations
         */
        public CodeSessionsByNameAsync.WithRawResponse byName() {
            return CodeSessionsAsync.this.byName.withRawResponse();
        }

        /**
         * The {@code files} operations.
         *
         * @return the operations
         */
        public CodeSessionsFilesAsync.WithRawResponse files() {
            return CodeSessionsAsync.this.files.withRawResponse();
        }

        /**
         * The {@code messages} operations.
         *
         * @return the operations
         */
        public CodeSessionsMessagesAsync.WithRawResponse messages() {
            return CodeSessionsAsync.this.messages.withRawResponse();
        }

        /**
         * The {@code permissions} operations.
         *
         * @return the operations
         */
        public CodeSessionsPermissionsAsync.WithRawResponse permissions() {
            return CodeSessionsAsync.this.permissions.withRawResponse();
        }

        /**
         * The {@code questions} operations.
         *
         * @return the operations
         */
        public CodeSessionsQuestionsAsync.WithRawResponse questions() {
            return CodeSessionsAsync.this.questions.withRawResponse();
        }

        /**
         * The {@code queue} operations.
         *
         * @return the operations
         */
        public CodeSessionsQueueAsync.WithRawResponse queue() {
            return CodeSessionsAsync.this.queue.withRawResponse();
        }

        /**
         * The {@code subagents} operations.
         *
         * @return the operations
         */
        public CodeSessionsSubagentsAsync.WithRawResponse subagents() {
            return CodeSessionsAsync.this.subagents.withRawResponse();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/code/sessions}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<CodeSessionSummary>>>
                codeListOrganizationSessions(final UUID organizationId) {
            return codeListOrganizationSessions(
                    organizationId,
                    CodeSessionsCodeListOrganizationSessionsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/code/sessions}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<CodeSessionSummary>>>
                codeListOrganizationSessions(
                        final UUID organizationId,
                        final CodeSessionsCodeListOrganizationSessionsOptions options) {
            return codeListOrganizationSessions(organizationId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/code/sessions}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<CodeSessionSummary>>>
                codeListOrganizationSessions(
                        final UUID organizationId, final RequestOptions requestOptions) {
            return codeListOrganizationSessions(
                    organizationId,
                    CodeSessionsCodeListOrganizationSessionsOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/code/sessions}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<CodeSessionSummary>>>
                codeListOrganizationSessions(
                        final UUID organizationId,
                        final CodeSessionsCodeListOrganizationSessionsOptions options,
                        final RequestOptions requestOptions) {
            return sync.exchangeCodeListOrganizationSessions(
                            organizationId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<CodeSessionSummary>>> codeListSessions(
                final UUID organizationId, final UUID harborId) {
            return codeListSessions(
                    organizationId,
                    harborId,
                    CodeSessionsCodeListSessionsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<CodeSessionSummary>>> codeListSessions(
                final UUID organizationId,
                final UUID harborId,
                final CodeSessionsCodeListSessionsOptions options) {
            return codeListSessions(organizationId, harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<CodeSessionSummary>>> codeListSessions(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return codeListSessions(
                    organizationId,
                    harborId,
                    CodeSessionsCodeListSessionsOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<CodeSessionSummary>>> codeListSessions(
                final UUID organizationId,
                final UUID harborId,
                final CodeSessionsCodeListSessionsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeCodeListSessions(organizationId, harborId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createCodeSessionRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeSessionResponse>> create(
                final UUID organizationId,
                final UUID harborId,
                final CreateCodeSessionRequest createCodeSessionRequest) {
            return create(
                    organizationId, harborId, createCodeSessionRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createCodeSessionRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeSessionResponse>> create(
                final UUID organizationId,
                final UUID harborId,
                final CreateCodeSessionRequest createCodeSessionRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(
                            organizationId, harborId, createCodeSessionRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeSessionResponse>> retrieve(
                final UUID organizationId, final UUID harborId, final UUID sessionId) {
            return retrieve(organizationId, harborId, sessionId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeSessionResponse>> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, harborId, sessionId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId, final UUID harborId, final UUID sessionId) {
            return delete(organizationId, harborId, sessionId, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final RequestOptions requestOptions) {
            return sync.exchangeDelete(organizationId, harborId, sessionId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PATCH
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param updateCodeSessionRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeSessionResponse>> update(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final UpdateCodeSessionRequest updateCodeSessionRequest) {
            return update(
                    organizationId,
                    harborId,
                    sessionId,
                    updateCodeSessionRequest,
                    RequestOptions.none());
        }

        /**
         * {@code PATCH
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param updateCodeSessionRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeSessionResponse>> update(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final UpdateCodeSessionRequest updateCodeSessionRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(
                            organizationId,
                            harborId,
                            sessionId,
                            updateCodeSessionRequest,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/abort}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeAbortResponse>> abort(
                final UUID organizationId, final UUID harborId, final UUID sessionId) {
            return abort(organizationId, harborId, sessionId, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/abort}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeAbortResponse>> abort(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final RequestOptions requestOptions) {
            return sync.exchangeAbort(organizationId, harborId, sessionId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/agents}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<AgentMode>>> listAgents(
                final UUID organizationId, final UUID harborId, final UUID sessionId) {
            return listAgents(organizationId, harborId, sessionId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/agents}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<AgentMode>>> listAgents(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final RequestOptions requestOptions) {
            return sync.exchangeListAgents(organizationId, harborId, sessionId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Upload one file into the session's sandbox, to refer to it in a prompt.
         *
         * <p>The request wakes a sleeping sandbox and waits up to two minutes for it to accept
         * prompts; a sandbox still not ready is a 409 <code>SESSION_NOT_READY</code>, answered
         * before the body is read, and the browser sends the file again.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param name the {@code name} required parameter
         * @param body the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AttachmentRef>> createAttachment(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final String name,
                final Upload body) {
            return createAttachment(
                    organizationId, harborId, sessionId, name, body, RequestOptions.none());
        }

        /**
         * Upload one file into the session's sandbox, to refer to it in a prompt.
         *
         * <p>The request wakes a sleeping sandbox and waits up to two minutes for it to accept
         * prompts; a sandbox still not ready is a 409 <code>SESSION_NOT_READY</code>, answered
         * before the body is read, and the browser sends the file again.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param name the {@code name} required parameter
         * @param body the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AttachmentRef>> createAttachment(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final String name,
                final Upload body,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateAttachment(
                            organizationId, harborId, sessionId, name, body, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/changes}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeChanges>> listChanges(
                final UUID organizationId, final UUID harborId, final UUID sessionId) {
            return listChanges(
                    organizationId,
                    harborId,
                    sessionId,
                    CodeSessionsListChangesOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/changes}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeChanges>> listChanges(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final CodeSessionsListChangesOptions options) {
            return listChanges(organizationId, harborId, sessionId, options, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/changes}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeChanges>> listChanges(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final RequestOptions requestOptions) {
            return listChanges(
                    organizationId,
                    harborId,
                    sessionId,
                    CodeSessionsListChangesOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/changes}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeChanges>> listChanges(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final CodeSessionsListChangesOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListChanges(
                            organizationId, harborId, sessionId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/commands}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<CodeSlashCommand>>> listCommands(
                final UUID organizationId, final UUID harborId, final UUID sessionId) {
            return listCommands(organizationId, harborId, sessionId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/commands}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<CodeSlashCommand>>> listCommands(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final RequestOptions requestOptions) {
            return sync.exchangeListCommands(organizationId, harborId, sessionId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/compact}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> compact(
                final UUID organizationId, final UUID harborId, final UUID sessionId) {
            return compact(organizationId, harborId, sessionId, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/compact}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> compact(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final RequestOptions requestOptions) {
            return sync.exchangeCompact(organizationId, harborId, sessionId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/context}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeContextUsage>> retrieveContext(
                final UUID organizationId, final UUID harborId, final UUID sessionId) {
            return retrieveContext(organizationId, harborId, sessionId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/context}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeContextUsage>> retrieveContext(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveContext(organizationId, harborId, sessionId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/fork}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param forkCodeSessionRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeSessionResponse>> fork(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final ForkCodeSessionRequest forkCodeSessionRequest) {
            return fork(
                    organizationId,
                    harborId,
                    sessionId,
                    forkCodeSessionRequest,
                    RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/fork}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param forkCodeSessionRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeSessionResponse>> fork(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final ForkCodeSessionRequest forkCodeSessionRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeFork(
                            organizationId,
                            harborId,
                            sessionId,
                            forkCodeSessionRequest,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/network}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeSessionNetwork>> retrieveNetwork(
                final UUID organizationId, final UUID harborId, final UUID sessionId) {
            return retrieveNetwork(
                    organizationId,
                    harborId,
                    sessionId,
                    CodeSessionsRetrieveNetworkOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/network}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeSessionNetwork>> retrieveNetwork(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final CodeSessionsRetrieveNetworkOptions options) {
            return retrieveNetwork(
                    organizationId, harborId, sessionId, options, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/network}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeSessionNetwork>> retrieveNetwork(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final RequestOptions requestOptions) {
            return retrieveNetwork(
                    organizationId,
                    harborId,
                    sessionId,
                    CodeSessionsRetrieveNetworkOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/network}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeSessionNetwork>> retrieveNetwork(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final CodeSessionsRetrieveNetworkOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveNetwork(
                            organizationId, harborId, sessionId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/ports}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PreviewPortsResponse>> listPorts(
                final UUID organizationId, final UUID harborId, final UUID sessionId) {
            return listPorts(organizationId, harborId, sessionId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/ports}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PreviewPortsResponse>> listPorts(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final RequestOptions requestOptions) {
            return sync.exchangeListPorts(organizationId, harborId, sessionId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/preview-authorize/{port}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param port the {@code port} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AuthorizePreviewResponse>> updatePreviewAuthorize(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final Integer port) {
            return updatePreviewAuthorize(
                    organizationId, harborId, sessionId, port, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/preview-authorize/{port}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param port the {@code port} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AuthorizePreviewResponse>> updatePreviewAuthorize(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final Integer port,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdatePreviewAuthorize(
                            organizationId, harborId, sessionId, port, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/pull-request}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param codePullRequestRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodePullRequestResponse>> pullRequest(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final CodePullRequestRequest codePullRequestRequest) {
            return pullRequest(
                    organizationId,
                    harborId,
                    sessionId,
                    codePullRequestRequest,
                    RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/pull-request}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param codePullRequestRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodePullRequestResponse>> pullRequest(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final CodePullRequestRequest codePullRequestRequest,
                final RequestOptions requestOptions) {
            return sync.exchangePullRequest(
                            organizationId,
                            harborId,
                            sessionId,
                            codePullRequestRequest,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/resources}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeSessionResources>> listResources(
                final UUID organizationId, final UUID harborId, final UUID sessionId) {
            return listResources(organizationId, harborId, sessionId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/resources}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeSessionResources>> listResources(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final RequestOptions requestOptions) {
            return sync.exchangeListResources(organizationId, harborId, sessionId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/retry}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeSessionResponse>> retry(
                final UUID organizationId, final UUID harborId, final UUID sessionId) {
            return retry(organizationId, harborId, sessionId, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/retry}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeSessionResponse>> retry(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetry(organizationId, harborId, sessionId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/shell/{command_id}/output}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param commandId the {@code command_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeCommandOutput>> retrieveShellOutput(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final String commandId) {
            return retrieveShellOutput(
                    organizationId,
                    harborId,
                    sessionId,
                    commandId,
                    CodeSessionsRetrieveShellOutputOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/shell/{command_id}/output}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param commandId the {@code command_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeCommandOutput>> retrieveShellOutput(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final String commandId,
                final CodeSessionsRetrieveShellOutputOptions options) {
            return retrieveShellOutput(
                    organizationId, harborId, sessionId, commandId, options, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/shell/{command_id}/output}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param commandId the {@code command_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeCommandOutput>> retrieveShellOutput(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final String commandId,
                final RequestOptions requestOptions) {
            return retrieveShellOutput(
                    organizationId,
                    harborId,
                    sessionId,
                    commandId,
                    CodeSessionsRetrieveShellOutputOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/shell/{command_id}/output}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param commandId the {@code command_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeCommandOutput>> retrieveShellOutput(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final String commandId,
                final CodeSessionsRetrieveShellOutputOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveShellOutput(
                            organizationId, harborId, sessionId, commandId, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
