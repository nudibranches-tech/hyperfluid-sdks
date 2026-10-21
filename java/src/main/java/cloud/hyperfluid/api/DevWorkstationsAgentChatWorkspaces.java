// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.AgentWorkspaces;
import cloud.hyperfluid.models.SessionWorkspace;
import cloud.hyperfluid.models.SessionWorkspaceRequest;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code dev_workstations_agent_chat.workspaces} operations, blocking. {@link
 * #withRawResponse()} has the same methods returning the status and headers along with the body.
 */
public final class DevWorkstationsAgentChatWorkspaces {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public DevWorkstationsAgentChatWorkspaces(HyperfluidHttpClient client) {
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
     * {@code GET /api/dev/workstations/{id}/agent/workspaces}.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public AgentWorkspaces list(final UUID id) {
        return list(
                id, DevWorkstationsAgentChatWorkspacesListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/workspaces}.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public AgentWorkspaces list(
            final UUID id, final DevWorkstationsAgentChatWorkspacesListOptions options) {
        return list(id, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/workspaces}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AgentWorkspaces list(final UUID id, final RequestOptions requestOptions) {
        return list(id, DevWorkstationsAgentChatWorkspacesListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/workspaces}.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AgentWorkspaces list(
            final UUID id,
            final DevWorkstationsAgentChatWorkspacesListOptions options,
            final RequestOptions requestOptions) {
        return exchangeList(id, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<AgentWorkspaces> exchangeList(
            final UUID id,
            final DevWorkstationsAgentChatWorkspacesListOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/workspaces");
        String value1 = options.repo().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("repo", value1);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(AgentWorkspaces.class);
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/workspaces/prepare}.
     *
     * @param id the {@code id} path parameter
     * @param sessionWorkspaceRequest the request body
     * @return the response body
     */
    public SessionWorkspace prepare(
            final UUID id, final SessionWorkspaceRequest sessionWorkspaceRequest) {
        return prepare(id, sessionWorkspaceRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/workspaces/prepare}.
     *
     * @param id the {@code id} path parameter
     * @param sessionWorkspaceRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SessionWorkspace prepare(
            final UUID id,
            final SessionWorkspaceRequest sessionWorkspaceRequest,
            final RequestOptions requestOptions) {
        return exchangePrepare(id, sessionWorkspaceRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<SessionWorkspace> exchangePrepare(
            final UUID id,
            final SessionWorkspaceRequest sessionWorkspaceRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(sessionWorkspaceRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/workspaces/prepare")
                        .build();
        return client.call("POST", url)
                .json(sessionWorkspaceRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(SessionWorkspace.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/dev/workstations/{id}/agent/workspaces}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<AgentWorkspaces> list(final UUID id) {
            return list(
                    id,
                    DevWorkstationsAgentChatWorkspacesListOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/workspaces}.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<AgentWorkspaces> list(
                final UUID id, final DevWorkstationsAgentChatWorkspacesListOptions options) {
            return list(id, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/workspaces}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AgentWorkspaces> list(
                final UUID id, final RequestOptions requestOptions) {
            return list(id, DevWorkstationsAgentChatWorkspacesListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/workspaces}.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AgentWorkspaces> list(
                final UUID id,
                final DevWorkstationsAgentChatWorkspacesListOptions options,
                final RequestOptions requestOptions) {
            return DevWorkstationsAgentChatWorkspaces.this
                    .exchangeList(id, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/workspaces/prepare}.
         *
         * @param id the {@code id} path parameter
         * @param sessionWorkspaceRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<SessionWorkspace> prepare(
                final UUID id, final SessionWorkspaceRequest sessionWorkspaceRequest) {
            return prepare(id, sessionWorkspaceRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/workspaces/prepare}.
         *
         * @param id the {@code id} path parameter
         * @param sessionWorkspaceRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SessionWorkspace> prepare(
                final UUID id,
                final SessionWorkspaceRequest sessionWorkspaceRequest,
                final RequestOptions requestOptions) {
            return DevWorkstationsAgentChatWorkspaces.this
                    .exchangePrepare(id, sessionWorkspaceRequest, requestOptions)
                    .sendRaw();
        }
    }
}
