// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.PermissionPolicyView;
import cloud.hyperfluid.models.UpdatePermissionPolicyRequest;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code dev_workstations_agent_chat.permission_policy} operations, blocking. {@link
 * #withRawResponse()} has the same methods returning the status and headers along with the body.
 */
public final class DevWorkstationsAgentChatPermissionPolicy {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public DevWorkstationsAgentChatPermissionPolicy(HyperfluidHttpClient client) {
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
     * {@code GET /api/dev/workstations/{id}/agent/permission-policy}.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public PermissionPolicyView retrieve(final UUID id) {
        return retrieve(id, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/permission-policy}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public PermissionPolicyView retrieve(final UUID id, final RequestOptions requestOptions) {
        return exchangeRetrieve(id, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<PermissionPolicyView> exchangeRetrieve(
            final UUID id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/permission-policy")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "502")
                .options(requestOptions)
                .returning(PermissionPolicyView.class);
    }

    /**
     * {@code PUT /api/dev/workstations/{id}/agent/permission-policy}.
     *
     * @param id the {@code id} path parameter
     * @param updatePermissionPolicyRequest the request body
     * @return the response body
     */
    public PermissionPolicyView update(
            final UUID id, final UpdatePermissionPolicyRequest updatePermissionPolicyRequest) {
        return update(id, updatePermissionPolicyRequest, RequestOptions.none());
    }

    /**
     * {@code PUT /api/dev/workstations/{id}/agent/permission-policy}.
     *
     * @param id the {@code id} path parameter
     * @param updatePermissionPolicyRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public PermissionPolicyView update(
            final UUID id,
            final UpdatePermissionPolicyRequest updatePermissionPolicyRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdate(id, updatePermissionPolicyRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<PermissionPolicyView> exchangeUpdate(
            final UUID id,
            final UpdatePermissionPolicyRequest updatePermissionPolicyRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(updatePermissionPolicyRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/permission-policy")
                        .build();
        return client.call("PUT", url)
                .json(updatePermissionPolicyRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "502")
                .options(requestOptions)
                .returning(PermissionPolicyView.class);
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/permission-policy/reset-session}.
     *
     * @param id the {@code id} path parameter
     */
    public void resetSession(final UUID id) {
        resetSession(id, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/permission-policy/reset-session}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void resetSession(final UUID id, final RequestOptions requestOptions) {
        exchangeResetSession(id, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeResetSession(
            final UUID id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/permission-policy/reset-session")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "502")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/dev/workstations/{id}/agent/permission-policy}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<PermissionPolicyView> retrieve(final UUID id) {
            return retrieve(id, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/permission-policy}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<PermissionPolicyView> retrieve(
                final UUID id, final RequestOptions requestOptions) {
            return DevWorkstationsAgentChatPermissionPolicy.this
                    .exchangeRetrieve(id, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PUT /api/dev/workstations/{id}/agent/permission-policy}.
         *
         * @param id the {@code id} path parameter
         * @param updatePermissionPolicyRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<PermissionPolicyView> update(
                final UUID id, final UpdatePermissionPolicyRequest updatePermissionPolicyRequest) {
            return update(id, updatePermissionPolicyRequest, RequestOptions.none());
        }

        /**
         * {@code PUT /api/dev/workstations/{id}/agent/permission-policy}.
         *
         * @param id the {@code id} path parameter
         * @param updatePermissionPolicyRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<PermissionPolicyView> update(
                final UUID id,
                final UpdatePermissionPolicyRequest updatePermissionPolicyRequest,
                final RequestOptions requestOptions) {
            return DevWorkstationsAgentChatPermissionPolicy.this
                    .exchangeUpdate(id, updatePermissionPolicyRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/permission-policy/reset-session}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> resetSession(final UUID id) {
            return resetSession(id, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/permission-policy/reset-session}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> resetSession(final UUID id, final RequestOptions requestOptions) {
            return DevWorkstationsAgentChatPermissionPolicy.this
                    .exchangeResetSession(id, requestOptions)
                    .sendRaw();
        }
    }
}
