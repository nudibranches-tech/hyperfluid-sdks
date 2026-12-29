// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CodeMessage;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code code.sessions.subagents} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class CodeSessionsSubagents {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public CodeSessionsSubagents(HyperfluidHttpClient client) {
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
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/subagents/{subagent_id}/abort}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param subagentId the {@code subagent_id} path parameter
     */
    public void abort(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final String subagentId) {
        abort(organizationId, harborId, sessionId, subagentId, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/subagents/{subagent_id}/abort}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param subagentId the {@code subagent_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void abort(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final String subagentId,
            final RequestOptions requestOptions) {
        exchangeAbort(organizationId, harborId, sessionId, subagentId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeAbort(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final String subagentId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(sessionId, "session_id");
        Objects.requireNonNull(subagentId, "subagent_id");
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
                        .addPathSegments("subagents")
                        .addPathSegment(Utils.pathSegment("subagent_id", subagentId))
                        .addPathSegments("abort")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/subagents/{subagent_id}/messages}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param subagentId the {@code subagent_id} path parameter
     * @return the response body
     */
    public List<CodeMessage> listMessages(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final String subagentId) {
        return listMessages(organizationId, harborId, sessionId, subagentId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/subagents/{subagent_id}/messages}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param subagentId the {@code subagent_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<CodeMessage> listMessages(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final String subagentId,
            final RequestOptions requestOptions) {
        return exchangeListMessages(organizationId, harborId, sessionId, subagentId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<List<CodeMessage>> exchangeListMessages(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final String subagentId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(sessionId, "session_id");
        Objects.requireNonNull(subagentId, "subagent_id");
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
                        .addPathSegments("subagents")
                        .addPathSegment(Utils.pathSegment("subagent_id", subagentId))
                        .addPathSegments("messages")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returning(new TypeReference<List<CodeMessage>>() {});
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/subagents/{subagent_id}/abort}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param subagentId the {@code subagent_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> abort(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final String subagentId) {
            return abort(organizationId, harborId, sessionId, subagentId, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/subagents/{subagent_id}/abort}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param subagentId the {@code subagent_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> abort(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final String subagentId,
                final RequestOptions requestOptions) {
            return CodeSessionsSubagents.this
                    .exchangeAbort(organizationId, harborId, sessionId, subagentId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/subagents/{subagent_id}/messages}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param subagentId the {@code subagent_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<CodeMessage>> listMessages(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final String subagentId) {
            return listMessages(
                    organizationId, harborId, sessionId, subagentId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/subagents/{subagent_id}/messages}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param subagentId the {@code subagent_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<CodeMessage>> listMessages(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final String subagentId,
                final RequestOptions requestOptions) {
            return CodeSessionsSubagents.this
                    .exchangeListMessages(
                            organizationId, harborId, sessionId, subagentId, requestOptions)
                    .sendRaw();
        }
    }
}
