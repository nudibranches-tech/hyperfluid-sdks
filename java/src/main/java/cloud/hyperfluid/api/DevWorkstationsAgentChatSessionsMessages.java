// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.NormalizedMessage;
import cloud.hyperfluid.models.PostMessageRequest;
import cloud.hyperfluid.streaming.BinaryResponse;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code dev_workstations_agent_chat.sessions.messages} operations, blocking. {@link
 * #withRawResponse()} has the same methods returning the status and headers along with the body.
 */
public final class DevWorkstationsAgentChatSessionsMessages {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public DevWorkstationsAgentChatSessionsMessages(HyperfluidHttpClient client) {
        this.client = client;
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
     * {@code GET /api/dev/workstations/{id}/agent/sessions/{sid}/messages}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     * @return the response body
     */
    public List<NormalizedMessage> list(final UUID id, final String sid) {
        return list(id, sid, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/sessions/{sid}/messages}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<NormalizedMessage> list(
            final UUID id, final String sid, final RequestOptions requestOptions) {
        return exchangeList(id, sid, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<NormalizedMessage>> exchangeList(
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
                        .addPathSegments("messages")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "502")
                .options(requestOptions)
                .returning(new TypeReference<List<NormalizedMessage>>() {});
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/messages}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     * @param postMessageRequest the request body
     */
    public void create(
            final UUID id, final String sid, final PostMessageRequest postMessageRequest) {
        create(id, sid, postMessageRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/messages}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     * @param postMessageRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void create(
            final UUID id,
            final String sid,
            final PostMessageRequest postMessageRequest,
            final RequestOptions requestOptions) {
        exchangeCreate(id, sid, postMessageRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeCreate(
            final UUID id,
            final String sid,
            final PostMessageRequest postMessageRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(sid, "sid");
        Objects.requireNonNull(postMessageRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/sessions")
                        .addPathSegment(Utils.pathSegment("sid", sid))
                        .addPathSegments("messages")
                        .build();
        return client.call("POST", url)
                .json(postMessageRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code GET
     * /api/dev/workstations/{id}/agent/sessions/{sid}/messages/{mid}/parts/{pid}/content}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     * @param mid the {@code mid} path parameter
     * @param pid the {@code pid} path parameter
     * @return the response body, streamed as it arrives: close it
     */
    public BinaryResponse retrievePartContent(
            final UUID id, final String sid, final String mid, final String pid) {
        return retrievePartContent(id, sid, mid, pid, RequestOptions.none());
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
     * @return the response body, streamed as it arrives: close it
     */
    public BinaryResponse retrievePartContent(
            final UUID id,
            final String sid,
            final String mid,
            final String pid,
            final RequestOptions requestOptions) {
        return exchangeRetrievePartContent(id, sid, mid, pid, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<BinaryResponse> exchangeRetrievePartContent(
            final UUID id,
            final String sid,
            final String mid,
            final String pid,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(sid, "sid");
        Objects.requireNonNull(mid, "mid");
        Objects.requireNonNull(pid, "pid");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/sessions")
                        .addPathSegment(Utils.pathSegment("sid", sid))
                        .addPathSegments("messages")
                        .addPathSegment(Utils.pathSegment("mid", mid))
                        .addPathSegments("parts")
                        .addPathSegment(Utils.pathSegment("pid", pid))
                        .addPathSegments("content")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "502")
                .options(requestOptions)
                .returningBinary();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/dev/workstations/{id}/agent/sessions/{sid}/messages}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<NormalizedMessage>> list(final UUID id, final String sid) {
            return list(id, sid, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/sessions/{sid}/messages}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<NormalizedMessage>> list(
                final UUID id, final String sid, final RequestOptions requestOptions) {
            return DevWorkstationsAgentChatSessionsMessages.this
                    .exchangeList(id, sid, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/messages}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @param postMessageRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> create(
                final UUID id, final String sid, final PostMessageRequest postMessageRequest) {
            return create(id, sid, postMessageRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/messages}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @param postMessageRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> create(
                final UUID id,
                final String sid,
                final PostMessageRequest postMessageRequest,
                final RequestOptions requestOptions) {
            return DevWorkstationsAgentChatSessionsMessages.this
                    .exchangeCreate(id, sid, postMessageRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/dev/workstations/{id}/agent/sessions/{sid}/messages/{mid}/parts/{pid}/content}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @param mid the {@code mid} path parameter
         * @param pid the {@code pid} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<BinaryResponse> retrievePartContent(
                final UUID id, final String sid, final String mid, final String pid) {
            return retrievePartContent(id, sid, mid, pid, RequestOptions.none());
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
         * @return the status, headers and body
         */
        public ApiResponse<BinaryResponse> retrievePartContent(
                final UUID id,
                final String sid,
                final String mid,
                final String pid,
                final RequestOptions requestOptions) {
            return DevWorkstationsAgentChatSessionsMessages.this
                    .exchangeRetrievePartContent(id, sid, mid, pid, requestOptions)
                    .sendRaw();
        }
    }
}
