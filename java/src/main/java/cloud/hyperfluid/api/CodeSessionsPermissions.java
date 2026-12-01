// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.PendingPermission;
import cloud.hyperfluid.models.PermissionReplyRequest;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code code.sessions.permissions} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class CodeSessionsPermissions {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public CodeSessionsPermissions(HyperfluidHttpClient client) {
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
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/permissions}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @return the response body
     */
    public List<PendingPermission> list(
            final UUID organizationId, final UUID harborId, final UUID sessionId) {
        return list(organizationId, harborId, sessionId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/permissions}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<PendingPermission> list(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        return exchangeList(organizationId, harborId, sessionId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<PendingPermission>> exchangeList(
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
                        .addPathSegments("permissions")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(new TypeReference<List<PendingPermission>>() {});
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/permissions/{rid}/reply}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param rid the {@code rid} path parameter
     * @param permissionReplyRequest the request body
     */
    public void reply(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final String rid,
            final PermissionReplyRequest permissionReplyRequest) {
        reply(
                organizationId,
                harborId,
                sessionId,
                rid,
                permissionReplyRequest,
                RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/permissions/{rid}/reply}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param rid the {@code rid} path parameter
     * @param permissionReplyRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void reply(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final String rid,
            final PermissionReplyRequest permissionReplyRequest,
            final RequestOptions requestOptions) {
        exchangeReply(
                        organizationId,
                        harborId,
                        sessionId,
                        rid,
                        permissionReplyRequest,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeReply(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final String rid,
            final PermissionReplyRequest permissionReplyRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(sessionId, "session_id");
        Objects.requireNonNull(rid, "rid");
        Objects.requireNonNull(permissionReplyRequest, "body");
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
                        .addPathSegments("permissions")
                        .addPathSegment(Utils.pathSegment("rid", rid))
                        .addPathSegments("reply")
                        .build();
        return client.call("POST", url)
                .json(permissionReplyRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/permissions}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<PendingPermission>> list(
                final UUID organizationId, final UUID harborId, final UUID sessionId) {
            return list(organizationId, harborId, sessionId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/permissions}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<PendingPermission>> list(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final RequestOptions requestOptions) {
            return CodeSessionsPermissions.this
                    .exchangeList(organizationId, harborId, sessionId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/permissions/{rid}/reply}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param rid the {@code rid} path parameter
         * @param permissionReplyRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> reply(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final String rid,
                final PermissionReplyRequest permissionReplyRequest) {
            return reply(
                    organizationId,
                    harborId,
                    sessionId,
                    rid,
                    permissionReplyRequest,
                    RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/permissions/{rid}/reply}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param rid the {@code rid} path parameter
         * @param permissionReplyRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> reply(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final String rid,
                final PermissionReplyRequest permissionReplyRequest,
                final RequestOptions requestOptions) {
            return CodeSessionsPermissions.this
                    .exchangeReply(
                            organizationId,
                            harborId,
                            sessionId,
                            rid,
                            permissionReplyRequest,
                            requestOptions)
                    .sendRaw();
        }
    }
}
