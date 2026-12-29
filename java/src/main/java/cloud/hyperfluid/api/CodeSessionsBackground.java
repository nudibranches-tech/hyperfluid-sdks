// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code code.sessions.background} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class CodeSessionsBackground {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public CodeSessionsBackground(HyperfluidHttpClient client) {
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
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/background}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     */
    public void create(final UUID organizationId, final UUID harborId, final UUID sessionId) {
        create(organizationId, harborId, sessionId, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/background}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void create(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        exchangeCreate(organizationId, harborId, sessionId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeCreate(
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
                        .addPathSegments("background")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/background/{command_id}/abort}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param commandId the {@code command_id} path parameter
     */
    public void abort(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final String commandId) {
        abort(organizationId, harborId, sessionId, commandId, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/background/{command_id}/abort}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param commandId the {@code command_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void abort(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final String commandId,
            final RequestOptions requestOptions) {
        exchangeAbort(organizationId, harborId, sessionId, commandId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeAbort(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final String commandId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(sessionId, "session_id");
        Objects.requireNonNull(commandId, "command_id");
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
                        .addPathSegments("background")
                        .addPathSegment(Utils.pathSegment("command_id", commandId))
                        .addPathSegments("abort")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/background}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> create(
                final UUID organizationId, final UUID harborId, final UUID sessionId) {
            return create(organizationId, harborId, sessionId, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/background}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> create(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final RequestOptions requestOptions) {
            return CodeSessionsBackground.this
                    .exchangeCreate(organizationId, harborId, sessionId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/background/{command_id}/abort}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param commandId the {@code command_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> abort(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final String commandId) {
            return abort(organizationId, harborId, sessionId, commandId, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/background/{command_id}/abort}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param commandId the {@code command_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> abort(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final String commandId,
                final RequestOptions requestOptions) {
            return CodeSessionsBackground.this
                    .exchangeAbort(organizationId, harborId, sessionId, commandId, requestOptions)
                    .sendRaw();
        }
    }
}
