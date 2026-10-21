// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.PendingQuestion;
import cloud.hyperfluid.models.QuestionReplyRequest;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code dev_workstations_agent_chat.questions} operations, blocking. {@link
 * #withRawResponse()} has the same methods returning the status and headers along with the body.
 */
public final class DevWorkstationsAgentChatQuestions {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public DevWorkstationsAgentChatQuestions(HyperfluidHttpClient client) {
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
     * {@code GET /api/dev/workstations/{id}/agent/questions}.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public List<PendingQuestion> list(final UUID id) {
        return list(id, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/questions}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<PendingQuestion> list(final UUID id, final RequestOptions requestOptions) {
        return exchangeList(id, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<PendingQuestion>> exchangeList(
            final UUID id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/questions")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "502")
                .options(requestOptions)
                .returning(new TypeReference<List<PendingQuestion>>() {});
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/questions/{rid}/reject}.
     *
     * @param id the {@code id} path parameter
     * @param rid the {@code rid} path parameter
     */
    public void reject(final UUID id, final String rid) {
        reject(id, rid, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/questions/{rid}/reject}.
     *
     * @param id the {@code id} path parameter
     * @param rid the {@code rid} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void reject(final UUID id, final String rid, final RequestOptions requestOptions) {
        exchangeReject(id, rid, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeReject(
            final UUID id, final String rid, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(rid, "rid");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/questions")
                        .addPathSegment(Utils.pathSegment("rid", rid))
                        .addPathSegments("reject")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "502")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/questions/{rid}/reply}.
     *
     * @param id the {@code id} path parameter
     * @param rid the {@code rid} path parameter
     * @param questionReplyRequest the request body
     */
    public void reply(
            final UUID id, final String rid, final QuestionReplyRequest questionReplyRequest) {
        reply(id, rid, questionReplyRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/questions/{rid}/reply}.
     *
     * @param id the {@code id} path parameter
     * @param rid the {@code rid} path parameter
     * @param questionReplyRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void reply(
            final UUID id,
            final String rid,
            final QuestionReplyRequest questionReplyRequest,
            final RequestOptions requestOptions) {
        exchangeReply(id, rid, questionReplyRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeReply(
            final UUID id,
            final String rid,
            final QuestionReplyRequest questionReplyRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(rid, "rid");
        Objects.requireNonNull(questionReplyRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/questions")
                        .addPathSegment(Utils.pathSegment("rid", rid))
                        .addPathSegments("reply")
                        .build();
        return client.call("POST", url)
                .json(questionReplyRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "502")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/dev/workstations/{id}/agent/questions}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<PendingQuestion>> list(final UUID id) {
            return list(id, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/questions}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<PendingQuestion>> list(
                final UUID id, final RequestOptions requestOptions) {
            return DevWorkstationsAgentChatQuestions.this
                    .exchangeList(id, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/questions/{rid}/reject}.
         *
         * @param id the {@code id} path parameter
         * @param rid the {@code rid} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> reject(final UUID id, final String rid) {
            return reject(id, rid, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/questions/{rid}/reject}.
         *
         * @param id the {@code id} path parameter
         * @param rid the {@code rid} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> reject(
                final UUID id, final String rid, final RequestOptions requestOptions) {
            return DevWorkstationsAgentChatQuestions.this
                    .exchangeReject(id, rid, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/questions/{rid}/reply}.
         *
         * @param id the {@code id} path parameter
         * @param rid the {@code rid} path parameter
         * @param questionReplyRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> reply(
                final UUID id, final String rid, final QuestionReplyRequest questionReplyRequest) {
            return reply(id, rid, questionReplyRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/questions/{rid}/reply}.
         *
         * @param id the {@code id} path parameter
         * @param rid the {@code rid} path parameter
         * @param questionReplyRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> reply(
                final UUID id,
                final String rid,
                final QuestionReplyRequest questionReplyRequest,
                final RequestOptions requestOptions) {
            return DevWorkstationsAgentChatQuestions.this
                    .exchangeReply(id, rid, questionReplyRequest, requestOptions)
                    .sendRaw();
        }
    }
}
