// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.AgentMode;
import cloud.hyperfluid.models.CatalogItem;
import cloud.hyperfluid.models.ModelOption;
import cloud.hyperfluid.models.PendingPermission;
import cloud.hyperfluid.models.WorkstationFile;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code dev_workstations_agent_chat} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class DevWorkstationsAgentChat {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final DevWorkstationsAgentChatPermissionPolicy permissionPolicy;

    private final DevWorkstationsAgentChatQuestions questions;

    private final DevWorkstationsAgentChatSessions sessions;

    private final DevWorkstationsAgentChatWorkspaces workspaces;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public DevWorkstationsAgentChat(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.permissionPolicy = new DevWorkstationsAgentChatPermissionPolicy(client);

        this.questions = new DevWorkstationsAgentChatQuestions(client);

        this.sessions = new DevWorkstationsAgentChatSessions(client);

        this.workspaces = new DevWorkstationsAgentChatWorkspaces(client);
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
     * The {@code permission_policy} operations.
     *
     * @return the operations
     */
    public DevWorkstationsAgentChatPermissionPolicy permissionPolicy() {
        return permissionPolicy;
    }

    /**
     * The {@code questions} operations.
     *
     * @return the operations
     */
    public DevWorkstationsAgentChatQuestions questions() {
        return questions;
    }

    /**
     * The {@code sessions} operations.
     *
     * @return the operations
     */
    public DevWorkstationsAgentChatSessions sessions() {
        return sessions;
    }

    /**
     * The {@code workspaces} operations.
     *
     * @return the operations
     */
    public DevWorkstationsAgentChatWorkspaces workspaces() {
        return workspaces;
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/catalog}.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public List<CatalogItem> listDevWorkstationAgentCatalog(final UUID id) {
        return listDevWorkstationAgentCatalog(id, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/catalog}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<CatalogItem> listDevWorkstationAgentCatalog(
            final UUID id, final RequestOptions requestOptions) {
        return exchangeListDevWorkstationAgentCatalog(id, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<CatalogItem>> exchangeListDevWorkstationAgentCatalog(
            final UUID id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/catalog")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<CatalogItem>>() {});
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/files}.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public List<WorkstationFile> listDevWorkstationAgentFiles(final UUID id) {
        return listDevWorkstationAgentFiles(
                id,
                DevWorkstationsAgentChatListDevWorkstationAgentFilesOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/files}.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public List<WorkstationFile> listDevWorkstationAgentFiles(
            final UUID id,
            final DevWorkstationsAgentChatListDevWorkstationAgentFilesOptions options) {
        return listDevWorkstationAgentFiles(id, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/files}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<WorkstationFile> listDevWorkstationAgentFiles(
            final UUID id, final RequestOptions requestOptions) {
        return listDevWorkstationAgentFiles(
                id,
                DevWorkstationsAgentChatListDevWorkstationAgentFilesOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/files}.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<WorkstationFile> listDevWorkstationAgentFiles(
            final UUID id,
            final DevWorkstationsAgentChatListDevWorkstationAgentFilesOptions options,
            final RequestOptions requestOptions) {
        return exchangeListDevWorkstationAgentFiles(id, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<WorkstationFile>> exchangeListDevWorkstationAgentFiles(
            final UUID id,
            final DevWorkstationsAgentChatListDevWorkstationAgentFilesOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/files");
        String value1 = options.query().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("query", value1);
        }
        String value2 = options.repo().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("repo", value2);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "502")
                .options(requestOptions)
                .returning(new TypeReference<List<WorkstationFile>>() {});
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/models}.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public List<ModelOption> listDevWorkstationAgentModels(final UUID id) {
        return listDevWorkstationAgentModels(id, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/models}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<ModelOption> listDevWorkstationAgentModels(
            final UUID id, final RequestOptions requestOptions) {
        return exchangeListDevWorkstationAgentModels(id, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<ModelOption>> exchangeListDevWorkstationAgentModels(
            final UUID id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/models")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "502")
                .options(requestOptions)
                .returning(new TypeReference<List<ModelOption>>() {});
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/modes}.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public List<AgentMode> listDevWorkstationAgentModes(final UUID id) {
        return listDevWorkstationAgentModes(id, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/modes}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<AgentMode> listDevWorkstationAgentModes(
            final UUID id, final RequestOptions requestOptions) {
        return exchangeListDevWorkstationAgentModes(id, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<AgentMode>> exchangeListDevWorkstationAgentModes(
            final UUID id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/modes")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "502")
                .options(requestOptions)
                .returning(new TypeReference<List<AgentMode>>() {});
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/permissions}.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public List<PendingPermission> listDevWorkstationAgentPermissions(final UUID id) {
        return listDevWorkstationAgentPermissions(id, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/permissions}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<PendingPermission> listDevWorkstationAgentPermissions(
            final UUID id, final RequestOptions requestOptions) {
        return exchangeListDevWorkstationAgentPermissions(id, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<PendingPermission>>
            exchangeListDevWorkstationAgentPermissions(
                    final UUID id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/permissions")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "502")
                .options(requestOptions)
                .returning(new TypeReference<List<PendingPermission>>() {});
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code permission_policy} operations.
         *
         * @return the operations
         */
        public DevWorkstationsAgentChatPermissionPolicy.WithRawResponse permissionPolicy() {
            return DevWorkstationsAgentChat.this.permissionPolicy.withRawResponse();
        }

        /**
         * The {@code questions} operations.
         *
         * @return the operations
         */
        public DevWorkstationsAgentChatQuestions.WithRawResponse questions() {
            return DevWorkstationsAgentChat.this.questions.withRawResponse();
        }

        /**
         * The {@code sessions} operations.
         *
         * @return the operations
         */
        public DevWorkstationsAgentChatSessions.WithRawResponse sessions() {
            return DevWorkstationsAgentChat.this.sessions.withRawResponse();
        }

        /**
         * The {@code workspaces} operations.
         *
         * @return the operations
         */
        public DevWorkstationsAgentChatWorkspaces.WithRawResponse workspaces() {
            return DevWorkstationsAgentChat.this.workspaces.withRawResponse();
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/catalog}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<CatalogItem>> listDevWorkstationAgentCatalog(final UUID id) {
            return listDevWorkstationAgentCatalog(id, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/catalog}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<CatalogItem>> listDevWorkstationAgentCatalog(
                final UUID id, final RequestOptions requestOptions) {
            return DevWorkstationsAgentChat.this
                    .exchangeListDevWorkstationAgentCatalog(id, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/files}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<WorkstationFile>> listDevWorkstationAgentFiles(final UUID id) {
            return listDevWorkstationAgentFiles(
                    id,
                    DevWorkstationsAgentChatListDevWorkstationAgentFilesOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/files}.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<List<WorkstationFile>> listDevWorkstationAgentFiles(
                final UUID id,
                final DevWorkstationsAgentChatListDevWorkstationAgentFilesOptions options) {
            return listDevWorkstationAgentFiles(id, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/files}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<WorkstationFile>> listDevWorkstationAgentFiles(
                final UUID id, final RequestOptions requestOptions) {
            return listDevWorkstationAgentFiles(
                    id,
                    DevWorkstationsAgentChatListDevWorkstationAgentFilesOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/files}.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<WorkstationFile>> listDevWorkstationAgentFiles(
                final UUID id,
                final DevWorkstationsAgentChatListDevWorkstationAgentFilesOptions options,
                final RequestOptions requestOptions) {
            return DevWorkstationsAgentChat.this
                    .exchangeListDevWorkstationAgentFiles(id, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/models}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<ModelOption>> listDevWorkstationAgentModels(final UUID id) {
            return listDevWorkstationAgentModels(id, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/models}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<ModelOption>> listDevWorkstationAgentModels(
                final UUID id, final RequestOptions requestOptions) {
            return DevWorkstationsAgentChat.this
                    .exchangeListDevWorkstationAgentModels(id, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/modes}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<AgentMode>> listDevWorkstationAgentModes(final UUID id) {
            return listDevWorkstationAgentModes(id, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/modes}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<AgentMode>> listDevWorkstationAgentModes(
                final UUID id, final RequestOptions requestOptions) {
            return DevWorkstationsAgentChat.this
                    .exchangeListDevWorkstationAgentModes(id, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/permissions}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<PendingPermission>> listDevWorkstationAgentPermissions(
                final UUID id) {
            return listDevWorkstationAgentPermissions(id, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/permissions}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<PendingPermission>> listDevWorkstationAgentPermissions(
                final UUID id, final RequestOptions requestOptions) {
            return DevWorkstationsAgentChat.this
                    .exchangeListDevWorkstationAgentPermissions(id, requestOptions)
                    .sendRaw();
        }
    }
}
