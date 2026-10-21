// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateSessionRequest;
import cloud.hyperfluid.models.CreateSessionResponse;
import cloud.hyperfluid.models.PermissionReplyRequest;
import cloud.hyperfluid.models.SessionSummary;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code dev_workstations_agent_chat.sessions} operations, blocking. {@link #withRawResponse()}
 * has the same methods returning the status and headers along with the body.
 */
public final class DevWorkstationsAgentChatSessions {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final DevWorkstationsAgentChatSessionsMessages messages;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public DevWorkstationsAgentChatSessions(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.messages = new DevWorkstationsAgentChatSessionsMessages(client);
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
     * The {@code messages} operations.
     *
     * @return the operations
     */
    public DevWorkstationsAgentChatSessionsMessages messages() {
        return messages;
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/sessions}.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public List<SessionSummary> list(final UUID id) {
        return list(id, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/sessions}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<SessionSummary> list(final UUID id, final RequestOptions requestOptions) {
        return exchangeList(id, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<SessionSummary>> exchangeList(
            final UUID id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/sessions")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "502")
                .options(requestOptions)
                .returning(new TypeReference<List<SessionSummary>>() {});
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/sessions}.
     *
     * @param id the {@code id} path parameter
     * @param createSessionRequest the request body
     * @return the response body
     */
    public CreateSessionResponse create(
            final UUID id, final CreateSessionRequest createSessionRequest) {
        return create(id, createSessionRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/sessions}.
     *
     * @param id the {@code id} path parameter
     * @param createSessionRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CreateSessionResponse create(
            final UUID id,
            final CreateSessionRequest createSessionRequest,
            final RequestOptions requestOptions) {
        return exchangeCreate(id, createSessionRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<CreateSessionResponse> exchangeCreate(
            final UUID id,
            final CreateSessionRequest createSessionRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(createSessionRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/sessions")
                        .build();
        return client.call("POST", url)
                .json(createSessionRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "502")
                .options(requestOptions)
                .returning(CreateSessionResponse.class);
    }

    /**
     * {@code DELETE /api/dev/workstations/{id}/agent/sessions/{sid}}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     */
    public void delete(final UUID id, final String sid) {
        delete(id, sid, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/dev/workstations/{id}/agent/sessions/{sid}}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(final UUID id, final String sid, final RequestOptions requestOptions) {
        exchangeDelete(id, sid, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID id, final String sid, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(sid, "sid");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/sessions")
                        .addPathSegment(Utils.pathSegment("sid", sid))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "502")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/abort}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     */
    public void abort(final UUID id, final String sid) {
        abort(id, sid, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/abort}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void abort(final UUID id, final String sid, final RequestOptions requestOptions) {
        exchangeAbort(id, sid, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeAbort(
            final UUID id, final String sid, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(sid, "sid");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/sessions")
                        .addPathSegment(Utils.pathSegment("sid", sid))
                        .addPathSegments("abort")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "502")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/compact}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     */
    public void compact(final UUID id, final String sid) {
        compact(id, sid, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/compact}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void compact(final UUID id, final String sid, final RequestOptions requestOptions) {
        exchangeCompact(id, sid, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeCompact(
            final UUID id, final String sid, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(sid, "sid");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/sessions")
                        .addPathSegment(Utils.pathSegment("sid", sid))
                        .addPathSegments("compact")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "502")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/permissions/{rid}/reply}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     * @param rid the {@code rid} path parameter
     * @param permissionReplyRequest the request body
     */
    public void replyPermission(
            final UUID id,
            final String sid,
            final String rid,
            final PermissionReplyRequest permissionReplyRequest) {
        replyPermission(id, sid, rid, permissionReplyRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/permissions/{rid}/reply}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     * @param rid the {@code rid} path parameter
     * @param permissionReplyRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void replyPermission(
            final UUID id,
            final String sid,
            final String rid,
            final PermissionReplyRequest permissionReplyRequest,
            final RequestOptions requestOptions) {
        exchangeReplyPermission(id, sid, rid, permissionReplyRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeReplyPermission(
            final UUID id,
            final String sid,
            final String rid,
            final PermissionReplyRequest permissionReplyRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(sid, "sid");
        Objects.requireNonNull(rid, "rid");
        Objects.requireNonNull(permissionReplyRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/sessions")
                        .addPathSegment(Utils.pathSegment("sid", sid))
                        .addPathSegments("permissions")
                        .addPathSegment(Utils.pathSegment("rid", rid))
                        .addPathSegments("reply")
                        .build();
        return client.call("POST", url)
                .json(permissionReplyRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "502")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code messages} operations.
         *
         * @return the operations
         */
        public DevWorkstationsAgentChatSessionsMessages.WithRawResponse messages() {
            return DevWorkstationsAgentChatSessions.this.messages.withRawResponse();
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/sessions}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<SessionSummary>> list(final UUID id) {
            return list(id, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/sessions}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<SessionSummary>> list(
                final UUID id, final RequestOptions requestOptions) {
            return DevWorkstationsAgentChatSessions.this.exchangeList(id, requestOptions).sendRaw();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/sessions}.
         *
         * @param id the {@code id} path parameter
         * @param createSessionRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<CreateSessionResponse> create(
                final UUID id, final CreateSessionRequest createSessionRequest) {
            return create(id, createSessionRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/sessions}.
         *
         * @param id the {@code id} path parameter
         * @param createSessionRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CreateSessionResponse> create(
                final UUID id,
                final CreateSessionRequest createSessionRequest,
                final RequestOptions requestOptions) {
            return DevWorkstationsAgentChatSessions.this
                    .exchangeCreate(id, createSessionRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/dev/workstations/{id}/agent/sessions/{sid}}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(final UUID id, final String sid) {
            return delete(id, sid, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/dev/workstations/{id}/agent/sessions/{sid}}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID id, final String sid, final RequestOptions requestOptions) {
            return DevWorkstationsAgentChatSessions.this
                    .exchangeDelete(id, sid, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/abort}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> abort(final UUID id, final String sid) {
            return abort(id, sid, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/abort}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> abort(
                final UUID id, final String sid, final RequestOptions requestOptions) {
            return DevWorkstationsAgentChatSessions.this
                    .exchangeAbort(id, sid, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/compact}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> compact(final UUID id, final String sid) {
            return compact(id, sid, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/compact}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> compact(
                final UUID id, final String sid, final RequestOptions requestOptions) {
            return DevWorkstationsAgentChatSessions.this
                    .exchangeCompact(id, sid, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/permissions/{rid}/reply}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @param rid the {@code rid} path parameter
         * @param permissionReplyRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> replyPermission(
                final UUID id,
                final String sid,
                final String rid,
                final PermissionReplyRequest permissionReplyRequest) {
            return replyPermission(id, sid, rid, permissionReplyRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/permissions/{rid}/reply}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @param rid the {@code rid} path parameter
         * @param permissionReplyRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> replyPermission(
                final UUID id,
                final String sid,
                final String rid,
                final PermissionReplyRequest permissionReplyRequest,
                final RequestOptions requestOptions) {
            return DevWorkstationsAgentChatSessions.this
                    .exchangeReplyPermission(id, sid, rid, permissionReplyRequest, requestOptions)
                    .sendRaw();
        }
    }
}
