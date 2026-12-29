// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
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
import cloud.hyperfluid.models.CodeSessionScope;
import cloud.hyperfluid.models.CodeSessionSummary;
import cloud.hyperfluid.models.CodeSlashCommand;
import cloud.hyperfluid.models.CreateCodeSessionRequest;
import cloud.hyperfluid.models.ForkCodeSessionRequest;
import cloud.hyperfluid.models.PreviewPortsResponse;
import cloud.hyperfluid.models.UpdateCodeSessionRequest;
import cloud.hyperfluid.streaming.Upload;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code code.sessions} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class CodeSessions {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final CodeSessionsAccessAsks accessAsks;

    private final CodeSessionsBackground background;

    private final CodeSessionsByName byName;

    private final CodeSessionsFiles files;

    private final CodeSessionsMessages messages;

    private final CodeSessionsPermissions permissions;

    private final CodeSessionsQuestions questions;

    private final CodeSessionsQueue queue;

    private final CodeSessionsSubagents subagents;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public CodeSessions(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.accessAsks = new CodeSessionsAccessAsks(client);

        this.background = new CodeSessionsBackground(client);

        this.byName = new CodeSessionsByName(client);

        this.files = new CodeSessionsFiles(client);

        this.messages = new CodeSessionsMessages(client);

        this.permissions = new CodeSessionsPermissions(client);

        this.questions = new CodeSessionsQuestions(client);

        this.queue = new CodeSessionsQueue(client);

        this.subagents = new CodeSessionsSubagents(client);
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
    public CodeSessionsAccessAsks accessAsks() {
        return accessAsks;
    }

    /**
     * The {@code background} operations.
     *
     * @return the operations
     */
    public CodeSessionsBackground background() {
        return background;
    }

    /**
     * The {@code by_name} operations.
     *
     * @return the operations
     */
    public CodeSessionsByName byName() {
        return byName;
    }

    /**
     * The {@code files} operations.
     *
     * @return the operations
     */
    public CodeSessionsFiles files() {
        return files;
    }

    /**
     * The {@code messages} operations.
     *
     * @return the operations
     */
    public CodeSessionsMessages messages() {
        return messages;
    }

    /**
     * The {@code permissions} operations.
     *
     * @return the operations
     */
    public CodeSessionsPermissions permissions() {
        return permissions;
    }

    /**
     * The {@code questions} operations.
     *
     * @return the operations
     */
    public CodeSessionsQuestions questions() {
        return questions;
    }

    /**
     * The {@code queue} operations.
     *
     * @return the operations
     */
    public CodeSessionsQueue queue() {
        return queue;
    }

    /**
     * The {@code subagents} operations.
     *
     * @return the operations
     */
    public CodeSessionsSubagents subagents() {
        return subagents;
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/code/sessions}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public List<CodeSessionSummary> codeListOrganizationSessions(final UUID organizationId) {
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
     * @return the response body
     */
    public List<CodeSessionSummary> codeListOrganizationSessions(
            final UUID organizationId,
            final CodeSessionsCodeListOrganizationSessionsOptions options) {
        return codeListOrganizationSessions(organizationId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/code/sessions}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<CodeSessionSummary> codeListOrganizationSessions(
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
     * @return the response body
     */
    public List<CodeSessionSummary> codeListOrganizationSessions(
            final UUID organizationId,
            final CodeSessionsCodeListOrganizationSessionsOptions options,
            final RequestOptions requestOptions) {
        return exchangeCodeListOrganizationSessions(organizationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<CodeSessionSummary>> exchangeCodeListOrganizationSessions(
            final UUID organizationId,
            final CodeSessionsCodeListOrganizationSessionsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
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
                        .addPathSegments("code/sessions");
        CodeSessionScope value1 = options.scope().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("scope", Utils.serializeQueryParam(value1));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<CodeSessionSummary>>() {});
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<CodeSessionSummary> codeListSessions(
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
     * @return the response body
     */
    public List<CodeSessionSummary> codeListSessions(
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
     * @return the response body
     */
    public List<CodeSessionSummary> codeListSessions(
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
     * @return the response body
     */
    public List<CodeSessionSummary> codeListSessions(
            final UUID organizationId,
            final UUID harborId,
            final CodeSessionsCodeListSessionsOptions options,
            final RequestOptions requestOptions) {
        return exchangeCodeListSessions(organizationId, harborId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<CodeSessionSummary>> exchangeCodeListSessions(
            final UUID organizationId,
            final UUID harborId,
            final CodeSessionsCodeListSessionsOptions options,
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
                        .addPathSegments("code/sessions");
        CodeSessionScope value1 = options.scope().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("scope", Utils.serializeQueryParam(value1));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<CodeSessionSummary>>() {});
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createCodeSessionRequest the request body
     * @return the response body
     */
    public CodeSessionResponse create(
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
     * @return the response body
     */
    public CodeSessionResponse create(
            final UUID organizationId,
            final UUID harborId,
            final CreateCodeSessionRequest createCodeSessionRequest,
            final RequestOptions requestOptions) {
        return exchangeCreate(organizationId, harborId, createCodeSessionRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<CodeSessionResponse> exchangeCreate(
            final UUID organizationId,
            final UUID harborId,
            final CreateCodeSessionRequest createCodeSessionRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(createCodeSessionRequest, "body");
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
                        .addPathSegments("code/sessions")
                        .build();
        return client.call("POST", url)
                .json(createCodeSessionRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "409")
                .options(requestOptions)
                .returning(CodeSessionResponse.class);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @return the response body
     */
    public CodeSessionResponse retrieve(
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
     * @return the response body
     */
    public CodeSessionResponse retrieve(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, harborId, sessionId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<CodeSessionResponse> exchangeRetrieve(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(sessionId, "session_id");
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
                        .addPathSegments("code/sessions")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "session_id",
                                        Utils.encodePathParam(
                                                "session_id", sessionId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(CodeSessionResponse.class);
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     */
    public void delete(final UUID organizationId, final UUID harborId, final UUID sessionId) {
        delete(organizationId, harborId, sessionId, RequestOptions.none());
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        exchangeDelete(organizationId, harborId, sessionId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(sessionId, "session_id");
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
                        .addPathSegments("code/sessions")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "session_id",
                                        Utils.encodePathParam(
                                                "session_id", sessionId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code PATCH
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param updateCodeSessionRequest the request body
     * @return the response body
     */
    public CodeSessionResponse update(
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
     * @return the response body
     */
    public CodeSessionResponse update(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final UpdateCodeSessionRequest updateCodeSessionRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdate(
                        organizationId,
                        harborId,
                        sessionId,
                        updateCodeSessionRequest,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<CodeSessionResponse> exchangeUpdate(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final UpdateCodeSessionRequest updateCodeSessionRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(sessionId, "session_id");
        Objects.requireNonNull(updateCodeSessionRequest, "body");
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
                        .addPathSegments("code/sessions")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "session_id",
                                        Utils.encodePathParam(
                                                "session_id", sessionId, "simple", false)))
                        .build();
        return client.call("PATCH", url)
                .json(updateCodeSessionRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returning(CodeSessionResponse.class);
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/abort}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @return the response body
     */
    public CodeAbortResponse abort(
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
     * @return the response body
     */
    public CodeAbortResponse abort(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        return exchangeAbort(organizationId, harborId, sessionId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<CodeAbortResponse> exchangeAbort(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(sessionId, "session_id");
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
                        .addPathSegments("code/sessions")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "session_id",
                                        Utils.encodePathParam(
                                                "session_id", sessionId, "simple", false)))
                        .addPathSegments("abort")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(CodeAbortResponse.class);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/agents}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @return the response body
     */
    public List<AgentMode> listAgents(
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
     * @return the response body
     */
    public List<AgentMode> listAgents(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        return exchangeListAgents(organizationId, harborId, sessionId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<AgentMode>> exchangeListAgents(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(sessionId, "session_id");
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
                        .addPathSegments("code/sessions")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "session_id",
                                        Utils.encodePathParam(
                                                "session_id", sessionId, "simple", false)))
                        .addPathSegments("agents")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(new TypeReference<List<AgentMode>>() {});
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
     * @return the response body
     */
    public AttachmentRef createAttachment(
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
     * @return the response body
     */
    public AttachmentRef createAttachment(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final String name,
            final Upload body,
            final RequestOptions requestOptions) {
        return exchangeCreateAttachment(
                        organizationId, harborId, sessionId, name, body, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<AttachmentRef> exchangeCreateAttachment(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final String name,
            final Upload body,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(sessionId, "session_id");
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(body, "body");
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
                        .addPathSegments("code/sessions")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "session_id",
                                        Utils.encodePathParam(
                                                "session_id", sessionId, "simple", false)))
                        .addPathSegments("attachments");
        url.addQueryParameter("name", name);
        return client.call("POST", url.build())
                .body(body.toRequestBody("application/octet-stream"))
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "408",
                        "409",
                        "413",
                        "429",
                        "504")
                .options(requestOptions)
                .returning(AttachmentRef.class);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/changes}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @return the response body
     */
    public CodeChanges listChanges(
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
     * @return the response body
     */
    public CodeChanges listChanges(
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
     * @return the response body
     */
    public CodeChanges listChanges(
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
     * @return the response body
     */
    public CodeChanges listChanges(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final CodeSessionsListChangesOptions options,
            final RequestOptions requestOptions) {
        return exchangeListChanges(organizationId, harborId, sessionId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<CodeChanges> exchangeListChanges(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final CodeSessionsListChangesOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(sessionId, "session_id");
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
                        .addPathSegments("code/sessions")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "session_id",
                                        Utils.encodePathParam(
                                                "session_id", sessionId, "simple", false)))
                        .addPathSegments("changes");
        String value1 = options.repository().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("repository", value1);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(CodeChanges.class);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/commands}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @return the response body
     */
    public List<CodeSlashCommand> listCommands(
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
     * @return the response body
     */
    public List<CodeSlashCommand> listCommands(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        return exchangeListCommands(organizationId, harborId, sessionId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<CodeSlashCommand>> exchangeListCommands(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(sessionId, "session_id");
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
                        .addPathSegments("code/sessions")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "session_id",
                                        Utils.encodePathParam(
                                                "session_id", sessionId, "simple", false)))
                        .addPathSegments("commands")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(new TypeReference<List<CodeSlashCommand>>() {});
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/compact}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     */
    public void compact(final UUID organizationId, final UUID harborId, final UUID sessionId) {
        compact(organizationId, harborId, sessionId, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/compact}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void compact(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        exchangeCompact(organizationId, harborId, sessionId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeCompact(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(sessionId, "session_id");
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
                        .addPathSegments("code/sessions")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "session_id",
                                        Utils.encodePathParam(
                                                "session_id", sessionId, "simple", false)))
                        .addPathSegments("compact")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "502")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/context}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @return the response body
     */
    public CodeContextUsage retrieveContext(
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
     * @return the response body
     */
    public CodeContextUsage retrieveContext(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        return exchangeRetrieveContext(organizationId, harborId, sessionId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<CodeContextUsage> exchangeRetrieveContext(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(sessionId, "session_id");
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
                        .addPathSegments("code/sessions")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "session_id",
                                        Utils.encodePathParam(
                                                "session_id", sessionId, "simple", false)))
                        .addPathSegments("context")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(CodeContextUsage.class);
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/fork}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param forkCodeSessionRequest the request body
     * @return the response body
     */
    public CodeSessionResponse fork(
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
     * @return the response body
     */
    public CodeSessionResponse fork(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final ForkCodeSessionRequest forkCodeSessionRequest,
            final RequestOptions requestOptions) {
        return exchangeFork(
                        organizationId, harborId, sessionId, forkCodeSessionRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<CodeSessionResponse> exchangeFork(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final ForkCodeSessionRequest forkCodeSessionRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(sessionId, "session_id");
        Objects.requireNonNull(forkCodeSessionRequest, "body");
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
                        .addPathSegments("code/sessions")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "session_id",
                                        Utils.encodePathParam(
                                                "session_id", sessionId, "simple", false)))
                        .addPathSegments("fork")
                        .build();
        return client.call("POST", url)
                .json(forkCodeSessionRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returning(CodeSessionResponse.class);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/network}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @return the response body
     */
    public CodeSessionNetwork retrieveNetwork(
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
     * @return the response body
     */
    public CodeSessionNetwork retrieveNetwork(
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
     * @return the response body
     */
    public CodeSessionNetwork retrieveNetwork(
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
     * @return the response body
     */
    public CodeSessionNetwork retrieveNetwork(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final CodeSessionsRetrieveNetworkOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieveNetwork(organizationId, harborId, sessionId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<CodeSessionNetwork> exchangeRetrieveNetwork(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final CodeSessionsRetrieveNetworkOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(sessionId, "session_id");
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
                        .addPathSegments("code/sessions")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "session_id",
                                        Utils.encodePathParam(
                                                "session_id", sessionId, "simple", false)))
                        .addPathSegments("network");
        Long value1 = options.sinceSecs().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("since_secs", Utils.serializeQueryParam(value1));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(CodeSessionNetwork.class);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/ports}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @return the response body
     */
    public PreviewPortsResponse listPorts(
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
     * @return the response body
     */
    public PreviewPortsResponse listPorts(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        return exchangeListPorts(organizationId, harborId, sessionId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<PreviewPortsResponse> exchangeListPorts(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(sessionId, "session_id");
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
                        .addPathSegments("code/sessions")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "session_id",
                                        Utils.encodePathParam(
                                                "session_id", sessionId, "simple", false)))
                        .addPathSegments("ports")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(PreviewPortsResponse.class);
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/preview-authorize/{port}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param port the {@code port} path parameter
     * @return the response body
     */
    public AuthorizePreviewResponse updatePreviewAuthorize(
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
     * @return the response body
     */
    public AuthorizePreviewResponse updatePreviewAuthorize(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final Integer port,
            final RequestOptions requestOptions) {
        return exchangeUpdatePreviewAuthorize(
                        organizationId, harborId, sessionId, port, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<AuthorizePreviewResponse> exchangeUpdatePreviewAuthorize(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final Integer port,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(sessionId, "session_id");
        Objects.requireNonNull(port, "port");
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
                        .addPathSegments("code/sessions")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "session_id",
                                        Utils.encodePathParam(
                                                "session_id", sessionId, "simple", false)))
                        .addPathSegments("preview-authorize")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "port",
                                        Utils.encodePathParam("port", port, "simple", false)))
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returning(AuthorizePreviewResponse.class);
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/pull-request}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param codePullRequestRequest the request body
     * @return the response body
     */
    public CodePullRequestResponse pullRequest(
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
     * @return the response body
     */
    public CodePullRequestResponse pullRequest(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final CodePullRequestRequest codePullRequestRequest,
            final RequestOptions requestOptions) {
        return exchangePullRequest(
                        organizationId, harborId, sessionId, codePullRequestRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<CodePullRequestResponse> exchangePullRequest(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final CodePullRequestRequest codePullRequestRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(sessionId, "session_id");
        Objects.requireNonNull(codePullRequestRequest, "body");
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
                        .addPathSegments("code/sessions")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "session_id",
                                        Utils.encodePathParam(
                                                "session_id", sessionId, "simple", false)))
                        .addPathSegments("pull-request")
                        .build();
        return client.call("POST", url)
                .json(codePullRequestRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "500")
                .options(requestOptions)
                .returning(CodePullRequestResponse.class);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/resources}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @return the response body
     */
    public CodeSessionResources listResources(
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
     * @return the response body
     */
    public CodeSessionResources listResources(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        return exchangeListResources(organizationId, harborId, sessionId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<CodeSessionResources> exchangeListResources(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(sessionId, "session_id");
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
                        .addPathSegments("code/sessions")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "session_id",
                                        Utils.encodePathParam(
                                                "session_id", sessionId, "simple", false)))
                        .addPathSegments("resources")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(CodeSessionResources.class);
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/retry}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @return the response body
     */
    public CodeSessionResponse retry(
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
     * @return the response body
     */
    public CodeSessionResponse retry(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        return exchangeRetry(organizationId, harborId, sessionId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<CodeSessionResponse> exchangeRetry(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(sessionId, "session_id");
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
                        .addPathSegments("code/sessions")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "session_id",
                                        Utils.encodePathParam(
                                                "session_id", sessionId, "simple", false)))
                        .addPathSegments("retry")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(CodeSessionResponse.class);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/shell/{command_id}/output}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param commandId the {@code command_id} path parameter
     * @return the response body
     */
    public CodeCommandOutput retrieveShellOutput(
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
     * @return the response body
     */
    public CodeCommandOutput retrieveShellOutput(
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
     * @return the response body
     */
    public CodeCommandOutput retrieveShellOutput(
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
     * @return the response body
     */
    public CodeCommandOutput retrieveShellOutput(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final String commandId,
            final CodeSessionsRetrieveShellOutputOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieveShellOutput(
                        organizationId, harborId, sessionId, commandId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<CodeCommandOutput> exchangeRetrieveShellOutput(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final String commandId,
            final CodeSessionsRetrieveShellOutputOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(sessionId, "session_id");
        Objects.requireNonNull(commandId, "command_id");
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
                        .addPathSegments("code/sessions")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "session_id",
                                        Utils.encodePathParam(
                                                "session_id", sessionId, "simple", false)))
                        .addPathSegments("shell")
                        .addPathSegment(Utils.pathSegment("command_id", commandId))
                        .addPathSegments("output");
        Long value1 = options.cursor().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("cursor", Utils.serializeQueryParam(value1));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returning(CodeCommandOutput.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code access_asks} operations.
         *
         * @return the operations
         */
        public CodeSessionsAccessAsks.WithRawResponse accessAsks() {
            return CodeSessions.this.accessAsks.withRawResponse();
        }

        /**
         * The {@code background} operations.
         *
         * @return the operations
         */
        public CodeSessionsBackground.WithRawResponse background() {
            return CodeSessions.this.background.withRawResponse();
        }

        /**
         * The {@code by_name} operations.
         *
         * @return the operations
         */
        public CodeSessionsByName.WithRawResponse byName() {
            return CodeSessions.this.byName.withRawResponse();
        }

        /**
         * The {@code files} operations.
         *
         * @return the operations
         */
        public CodeSessionsFiles.WithRawResponse files() {
            return CodeSessions.this.files.withRawResponse();
        }

        /**
         * The {@code messages} operations.
         *
         * @return the operations
         */
        public CodeSessionsMessages.WithRawResponse messages() {
            return CodeSessions.this.messages.withRawResponse();
        }

        /**
         * The {@code permissions} operations.
         *
         * @return the operations
         */
        public CodeSessionsPermissions.WithRawResponse permissions() {
            return CodeSessions.this.permissions.withRawResponse();
        }

        /**
         * The {@code questions} operations.
         *
         * @return the operations
         */
        public CodeSessionsQuestions.WithRawResponse questions() {
            return CodeSessions.this.questions.withRawResponse();
        }

        /**
         * The {@code queue} operations.
         *
         * @return the operations
         */
        public CodeSessionsQueue.WithRawResponse queue() {
            return CodeSessions.this.queue.withRawResponse();
        }

        /**
         * The {@code subagents} operations.
         *
         * @return the operations
         */
        public CodeSessionsSubagents.WithRawResponse subagents() {
            return CodeSessions.this.subagents.withRawResponse();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/code/sessions}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<CodeSessionSummary>> codeListOrganizationSessions(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<CodeSessionSummary>> codeListOrganizationSessions(
                final UUID organizationId,
                final CodeSessionsCodeListOrganizationSessionsOptions options) {
            return codeListOrganizationSessions(organizationId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/code/sessions}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<CodeSessionSummary>> codeListOrganizationSessions(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<CodeSessionSummary>> codeListOrganizationSessions(
                final UUID organizationId,
                final CodeSessionsCodeListOrganizationSessionsOptions options,
                final RequestOptions requestOptions) {
            return CodeSessions.this
                    .exchangeCodeListOrganizationSessions(organizationId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<CodeSessionSummary>> codeListSessions(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<CodeSessionSummary>> codeListSessions(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<CodeSessionSummary>> codeListSessions(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<CodeSessionSummary>> codeListSessions(
                final UUID organizationId,
                final UUID harborId,
                final CodeSessionsCodeListSessionsOptions options,
                final RequestOptions requestOptions) {
            return CodeSessions.this
                    .exchangeCodeListSessions(organizationId, harborId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createCodeSessionRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<CodeSessionResponse> create(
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
         * @return the status, headers and body
         */
        public ApiResponse<CodeSessionResponse> create(
                final UUID organizationId,
                final UUID harborId,
                final CreateCodeSessionRequest createCodeSessionRequest,
                final RequestOptions requestOptions) {
            return CodeSessions.this
                    .exchangeCreate(
                            organizationId, harborId, createCodeSessionRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<CodeSessionResponse> retrieve(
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
         * @return the status, headers and body
         */
        public ApiResponse<CodeSessionResponse> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final RequestOptions requestOptions) {
            return CodeSessions.this
                    .exchangeRetrieve(organizationId, harborId, sessionId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final RequestOptions requestOptions) {
            return CodeSessions.this
                    .exchangeDelete(organizationId, harborId, sessionId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PATCH
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param updateCodeSessionRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<CodeSessionResponse> update(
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
         * @return the status, headers and body
         */
        public ApiResponse<CodeSessionResponse> update(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final UpdateCodeSessionRequest updateCodeSessionRequest,
                final RequestOptions requestOptions) {
            return CodeSessions.this
                    .exchangeUpdate(
                            organizationId,
                            harborId,
                            sessionId,
                            updateCodeSessionRequest,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/abort}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<CodeAbortResponse> abort(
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
         * @return the status, headers and body
         */
        public ApiResponse<CodeAbortResponse> abort(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final RequestOptions requestOptions) {
            return CodeSessions.this
                    .exchangeAbort(organizationId, harborId, sessionId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/agents}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<AgentMode>> listAgents(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<AgentMode>> listAgents(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final RequestOptions requestOptions) {
            return CodeSessions.this
                    .exchangeListAgents(organizationId, harborId, sessionId, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<AttachmentRef> createAttachment(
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
         * @return the status, headers and body
         */
        public ApiResponse<AttachmentRef> createAttachment(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final String name,
                final Upload body,
                final RequestOptions requestOptions) {
            return CodeSessions.this
                    .exchangeCreateAttachment(
                            organizationId, harborId, sessionId, name, body, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/changes}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<CodeChanges> listChanges(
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
         * @return the status, headers and body
         */
        public ApiResponse<CodeChanges> listChanges(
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
         * @return the status, headers and body
         */
        public ApiResponse<CodeChanges> listChanges(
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
         * @return the status, headers and body
         */
        public ApiResponse<CodeChanges> listChanges(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final CodeSessionsListChangesOptions options,
                final RequestOptions requestOptions) {
            return CodeSessions.this
                    .exchangeListChanges(
                            organizationId, harborId, sessionId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/commands}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<CodeSlashCommand>> listCommands(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<CodeSlashCommand>> listCommands(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final RequestOptions requestOptions) {
            return CodeSessions.this
                    .exchangeListCommands(organizationId, harborId, sessionId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/compact}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> compact(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> compact(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final RequestOptions requestOptions) {
            return CodeSessions.this
                    .exchangeCompact(organizationId, harborId, sessionId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/context}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<CodeContextUsage> retrieveContext(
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
         * @return the status, headers and body
         */
        public ApiResponse<CodeContextUsage> retrieveContext(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final RequestOptions requestOptions) {
            return CodeSessions.this
                    .exchangeRetrieveContext(organizationId, harborId, sessionId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/fork}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param forkCodeSessionRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<CodeSessionResponse> fork(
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
         * @return the status, headers and body
         */
        public ApiResponse<CodeSessionResponse> fork(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final ForkCodeSessionRequest forkCodeSessionRequest,
                final RequestOptions requestOptions) {
            return CodeSessions.this
                    .exchangeFork(
                            organizationId,
                            harborId,
                            sessionId,
                            forkCodeSessionRequest,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/network}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<CodeSessionNetwork> retrieveNetwork(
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
         * @return the status, headers and body
         */
        public ApiResponse<CodeSessionNetwork> retrieveNetwork(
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
         * @return the status, headers and body
         */
        public ApiResponse<CodeSessionNetwork> retrieveNetwork(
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
         * @return the status, headers and body
         */
        public ApiResponse<CodeSessionNetwork> retrieveNetwork(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final CodeSessionsRetrieveNetworkOptions options,
                final RequestOptions requestOptions) {
            return CodeSessions.this
                    .exchangeRetrieveNetwork(
                            organizationId, harborId, sessionId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/ports}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<PreviewPortsResponse> listPorts(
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
         * @return the status, headers and body
         */
        public ApiResponse<PreviewPortsResponse> listPorts(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final RequestOptions requestOptions) {
            return CodeSessions.this
                    .exchangeListPorts(organizationId, harborId, sessionId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/preview-authorize/{port}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param port the {@code port} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<AuthorizePreviewResponse> updatePreviewAuthorize(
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
         * @return the status, headers and body
         */
        public ApiResponse<AuthorizePreviewResponse> updatePreviewAuthorize(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final Integer port,
                final RequestOptions requestOptions) {
            return CodeSessions.this
                    .exchangeUpdatePreviewAuthorize(
                            organizationId, harborId, sessionId, port, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/pull-request}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param codePullRequestRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<CodePullRequestResponse> pullRequest(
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
         * @return the status, headers and body
         */
        public ApiResponse<CodePullRequestResponse> pullRequest(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final CodePullRequestRequest codePullRequestRequest,
                final RequestOptions requestOptions) {
            return CodeSessions.this
                    .exchangePullRequest(
                            organizationId,
                            harborId,
                            sessionId,
                            codePullRequestRequest,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/resources}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<CodeSessionResources> listResources(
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
         * @return the status, headers and body
         */
        public ApiResponse<CodeSessionResources> listResources(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final RequestOptions requestOptions) {
            return CodeSessions.this
                    .exchangeListResources(organizationId, harborId, sessionId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/retry}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<CodeSessionResponse> retry(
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
         * @return the status, headers and body
         */
        public ApiResponse<CodeSessionResponse> retry(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final RequestOptions requestOptions) {
            return CodeSessions.this
                    .exchangeRetry(organizationId, harborId, sessionId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/shell/{command_id}/output}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param commandId the {@code command_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<CodeCommandOutput> retrieveShellOutput(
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
         * @return the status, headers and body
         */
        public ApiResponse<CodeCommandOutput> retrieveShellOutput(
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
         * @return the status, headers and body
         */
        public ApiResponse<CodeCommandOutput> retrieveShellOutput(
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
         * @return the status, headers and body
         */
        public ApiResponse<CodeCommandOutput> retrieveShellOutput(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final String commandId,
                final CodeSessionsRetrieveShellOutputOptions options,
                final RequestOptions requestOptions) {
            return CodeSessions.this
                    .exchangeRetrieveShellOutput(
                            organizationId, harborId, sessionId, commandId, options, requestOptions)
                    .sendRaw();
        }
    }
}
