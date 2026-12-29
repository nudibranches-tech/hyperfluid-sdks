// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.EnableMcpServerBody;
import cloud.hyperfluid.models.McpServerCall;
import cloud.hyperfluid.models.McpServerCallsView;
import cloud.hyperfluid.models.McpServerDetail;
import cloud.hyperfluid.models.McpServersView;
import cloud.hyperfluid.models.SetMcpCredentialBody;
import cloud.hyperfluid.models.UpdateMcpServerBody;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code tool_servers.servers} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class ToolServersServers {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public ToolServersServers(HyperfluidHttpClient client) {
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
     * The tool servers offered to the organization, with their approved tools, and those it
     * enabled.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public McpServersView list(final UUID organizationId) {
        return list(organizationId, RequestOptions.none());
    }

    /**
     * The tool servers offered to the organization, with their approved tools, and those it
     * enabled.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public McpServersView list(final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeList(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<McpServersView> exchangeList(
            final UUID organizationId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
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
                        .addPathSegments("mcp-gateway/servers")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(McpServersView.class);
    }

    /**
     * Enables an offered server. No tool is enabled unless it is chosen. The name is in the
     * server's address and in key scopes: it never changes and is never used twice.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param enableMcpServerBody the request body
     * @return the response body
     */
    public McpServerDetail enableMcp(
            final UUID organizationId, final EnableMcpServerBody enableMcpServerBody) {
        return enableMcp(organizationId, enableMcpServerBody, RequestOptions.none());
    }

    /**
     * Enables an offered server. No tool is enabled unless it is chosen. The name is in the
     * server's address and in key scopes: it never changes and is never used twice.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param enableMcpServerBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public McpServerDetail enableMcp(
            final UUID organizationId,
            final EnableMcpServerBody enableMcpServerBody,
            final RequestOptions requestOptions) {
        return exchangeEnableMcp(organizationId, enableMcpServerBody, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<McpServerDetail> exchangeEnableMcp(
            final UUID organizationId,
            final EnableMcpServerBody enableMcpServerBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(enableMcpServerBody, "body");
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
                        .addPathSegments("mcp-gateway/servers")
                        .build();
        return client.call("POST", url)
                .json(enableMcpServerBody)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "503")
                .options(requestOptions)
                .returning(McpServerDetail.class);
    }

    /**
     * One server: its state, tools, limits, credential state and address.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @return the response body
     */
    public McpServerDetail retrieve(final UUID organizationId, final String name) {
        return retrieve(organizationId, name, RequestOptions.none());
    }

    /**
     * One server: its state, tools, limits, credential state and address.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public McpServerDetail retrieve(
            final UUID organizationId, final String name, final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, name, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<McpServerDetail> exchangeRetrieve(
            final UUID organizationId, final String name, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(name, "name");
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
                        .addPathSegments("mcp-gateway/servers")
                        .addPathSegment(Utils.pathSegment("name", name))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(McpServerDetail.class);
    }

    /**
     * Replaces the chosen tools and limits.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param updateMcpServerBody the request body
     * @return the response body
     */
    public McpServerDetail update(
            final UUID organizationId,
            final String name,
            final UpdateMcpServerBody updateMcpServerBody) {
        return update(organizationId, name, updateMcpServerBody, RequestOptions.none());
    }

    /**
     * Replaces the chosen tools and limits.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param updateMcpServerBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public McpServerDetail update(
            final UUID organizationId,
            final String name,
            final UpdateMcpServerBody updateMcpServerBody,
            final RequestOptions requestOptions) {
        return exchangeUpdate(organizationId, name, updateMcpServerBody, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<McpServerDetail> exchangeUpdate(
            final UUID organizationId,
            final String name,
            final UpdateMcpServerBody updateMcpServerBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(updateMcpServerBody, "body");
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
                        .addPathSegments("mcp-gateway/servers")
                        .addPathSegment(Utils.pathSegment("name", name))
                        .build();
        return client.call("PUT", url)
                .json(updateMcpServerBody)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "503")
                .options(requestOptions)
                .returning(McpServerDetail.class);
    }

    /**
     * Removes a server: calls stop, then the credential is erased. The name stays taken.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     */
    public void delete(final UUID organizationId, final String name) {
        delete(organizationId, name, RequestOptions.none());
    }

    /**
     * Removes a server: calls stop, then the credential is erased. The name stays taken.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(
            final UUID organizationId, final String name, final RequestOptions requestOptions) {
        exchangeDelete(organizationId, name, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID organizationId, final String name, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(name, "name");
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
                        .addPathSegments("mcp-gateway/servers")
                        .addPathSegment(Utils.pathSegment("name", name))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "503")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * The recent calls of one server, newest first: who called which tool, how it ended, why and
     * for how long. What was sent and received is recorded nowhere.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @return the page: the response body, its items and the way to the next pages
     */
    public ToolServersServersListCallsPage listCalls(final UUID organizationId, final String name) {
        return listCalls(
                organizationId,
                name,
                ToolServersServersListCallsOptions.none(),
                RequestOptions.none());
    }

    /**
     * The recent calls of one server, newest first: who called which tool, how it ended, why and
     * for how long. What was sent and received is recorded nowhere.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public ToolServersServersListCallsPage listCalls(
            final UUID organizationId,
            final String name,
            final ToolServersServersListCallsOptions options) {
        return listCalls(organizationId, name, options, RequestOptions.none());
    }

    /**
     * The recent calls of one server, newest first: who called which tool, how it ended, why and
     * for how long. What was sent and received is recorded nowhere.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public ToolServersServersListCallsPage listCalls(
            final UUID organizationId, final String name, final RequestOptions requestOptions) {
        return listCalls(
                organizationId, name, ToolServersServersListCallsOptions.none(), requestOptions);
    }

    /**
     * The recent calls of one server, newest first: who called which tool, how it ended, why and
     * for how long. What was sent and received is recorded nowhere.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public ToolServersServersListCallsPage listCalls(
            final UUID organizationId,
            final String name,
            final ToolServersServersListCallsOptions options,
            final RequestOptions requestOptions) {
        return pageOfListCalls(
                exchangeListCalls(organizationId, name, options, requestOptions).send(),
                organizationId,
                name,
                options,
                requestOptions);
    }

    HyperfluidHttpClient.Exchange<McpServerCallsView> exchangeListCalls(
            final UUID organizationId,
            final String name,
            final ToolServersServersListCallsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(name, "name");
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
                        .addPathSegments("mcp-gateway/servers")
                        .addPathSegment(Utils.pathSegment("name", name))
                        .addPathSegments("calls");
        Integer value1 = options.hours().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("hours", Utils.serializeQueryParam(value1));
        }
        Integer value2 = options.limit().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value2));
        }
        String value3 = options.cursor().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("cursor", value3);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "503")
                .options(requestOptions)
                .returning(McpServerCallsView.class);
    }

    private ToolServersServersListCallsPage pageOfListCalls(
            McpServerCallsView response,
            final UUID organizationId,
            final String name,
            final ToolServersServersListCallsOptions options,
            final RequestOptions requestOptions) {
        List<McpServerCall> items = itemsOfListCalls(response);
        String next = nextOfListCalls(response, items, options.cursor().orElse(null));
        return new ToolServersServersListCallsPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                listCalls(
                                        organizationId,
                                        name,
                                        options.toBuilder().cursor(next).build(),
                                        requestOptions));
    }

    static List<McpServerCall> itemsOfListCalls(McpServerCallsView response) {
        return Utils.optional(response.calls()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfListCalls(
            McpServerCallsView response, List<McpServerCall> items, String current) {
        if (items.isEmpty()) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
    }

    /**
     * Stores the organization's credential, for the address on screen. Written and never answered
     * back.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param setMcpCredentialBody the request body
     * @return the response body
     */
    public McpServerDetail updateCredential(
            final UUID organizationId,
            final String name,
            final SetMcpCredentialBody setMcpCredentialBody) {
        return updateCredential(organizationId, name, setMcpCredentialBody, RequestOptions.none());
    }

    /**
     * Stores the organization's credential, for the address on screen. Written and never answered
     * back.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param setMcpCredentialBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public McpServerDetail updateCredential(
            final UUID organizationId,
            final String name,
            final SetMcpCredentialBody setMcpCredentialBody,
            final RequestOptions requestOptions) {
        return exchangeUpdateCredential(organizationId, name, setMcpCredentialBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<McpServerDetail> exchangeUpdateCredential(
            final UUID organizationId,
            final String name,
            final SetMcpCredentialBody setMcpCredentialBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(setMcpCredentialBody, "body");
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
                        .addPathSegments("mcp-gateway/servers")
                        .addPathSegment(Utils.pathSegment("name", name))
                        .addPathSegments("credential")
                        .build();
        return client.call("PUT", url)
                .json(setMcpCredentialBody)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "503")
                .options(requestOptions)
                .returning(McpServerDetail.class);
    }

    /**
     * Erases the organization's credential.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @return the response body
     */
    public McpServerDetail deleteCredential(final UUID organizationId, final String name) {
        return deleteCredential(organizationId, name, RequestOptions.none());
    }

    /**
     * Erases the organization's credential.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public McpServerDetail deleteCredential(
            final UUID organizationId, final String name, final RequestOptions requestOptions) {
        return exchangeDeleteCredential(organizationId, name, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<McpServerDetail> exchangeDeleteCredential(
            final UUID organizationId, final String name, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(name, "name");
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
                        .addPathSegments("mcp-gateway/servers")
                        .addPathSegment(Utils.pathSegment("name", name))
                        .addPathSegments("credential")
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(McpServerDetail.class);
    }

    /**
     * Lets the enabled tools be called again.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @return the response body
     */
    public McpServerDetail resume(final UUID organizationId, final String name) {
        return resume(organizationId, name, RequestOptions.none());
    }

    /**
     * Lets the enabled tools be called again.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public McpServerDetail resume(
            final UUID organizationId, final String name, final RequestOptions requestOptions) {
        return exchangeResume(organizationId, name, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<McpServerDetail> exchangeResume(
            final UUID organizationId, final String name, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(name, "name");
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
                        .addPathSegments("mcp-gateway/servers")
                        .addPathSegment(Utils.pathSegment("name", name))
                        .addPathSegments("resume")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "503")
                .options(requestOptions)
                .returning(McpServerDetail.class);
    }

    /**
     * Stops every call of the organization to this server.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @return the response body
     */
    public McpServerDetail suspend(final UUID organizationId, final String name) {
        return suspend(organizationId, name, RequestOptions.none());
    }

    /**
     * Stops every call of the organization to this server.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public McpServerDetail suspend(
            final UUID organizationId, final String name, final RequestOptions requestOptions) {
        return exchangeSuspend(organizationId, name, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<McpServerDetail> exchangeSuspend(
            final UUID organizationId, final String name, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(name, "name");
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
                        .addPathSegments("mcp-gateway/servers")
                        .addPathSegment(Utils.pathSegment("name", name))
                        .addPathSegments("suspend")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(McpServerDetail.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The tool servers offered to the organization, with their approved tools, and those it
         * enabled.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<McpServersView> list(final UUID organizationId) {
            return list(organizationId, RequestOptions.none());
        }

        /**
         * The tool servers offered to the organization, with their approved tools, and those it
         * enabled.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<McpServersView> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return ToolServersServers.this.exchangeList(organizationId, requestOptions).sendRaw();
        }

        /**
         * Enables an offered server. No tool is enabled unless it is chosen. The name is in the
         * server's address and in key scopes: it never changes and is never used twice.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param enableMcpServerBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<McpServerDetail> enableMcp(
                final UUID organizationId, final EnableMcpServerBody enableMcpServerBody) {
            return enableMcp(organizationId, enableMcpServerBody, RequestOptions.none());
        }

        /**
         * Enables an offered server. No tool is enabled unless it is chosen. The name is in the
         * server's address and in key scopes: it never changes and is never used twice.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param enableMcpServerBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<McpServerDetail> enableMcp(
                final UUID organizationId,
                final EnableMcpServerBody enableMcpServerBody,
                final RequestOptions requestOptions) {
            return ToolServersServers.this
                    .exchangeEnableMcp(organizationId, enableMcpServerBody, requestOptions)
                    .sendRaw();
        }

        /**
         * One server: its state, tools, limits, credential state and address.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<McpServerDetail> retrieve(final UUID organizationId, final String name) {
            return retrieve(organizationId, name, RequestOptions.none());
        }

        /**
         * One server: its state, tools, limits, credential state and address.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<McpServerDetail> retrieve(
                final UUID organizationId, final String name, final RequestOptions requestOptions) {
            return ToolServersServers.this
                    .exchangeRetrieve(organizationId, name, requestOptions)
                    .sendRaw();
        }

        /**
         * Replaces the chosen tools and limits.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param updateMcpServerBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<McpServerDetail> update(
                final UUID organizationId,
                final String name,
                final UpdateMcpServerBody updateMcpServerBody) {
            return update(organizationId, name, updateMcpServerBody, RequestOptions.none());
        }

        /**
         * Replaces the chosen tools and limits.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param updateMcpServerBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<McpServerDetail> update(
                final UUID organizationId,
                final String name,
                final UpdateMcpServerBody updateMcpServerBody,
                final RequestOptions requestOptions) {
            return ToolServersServers.this
                    .exchangeUpdate(organizationId, name, updateMcpServerBody, requestOptions)
                    .sendRaw();
        }

        /**
         * Removes a server: calls stop, then the credential is erased. The name stays taken.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(final UUID organizationId, final String name) {
            return delete(organizationId, name, RequestOptions.none());
        }

        /**
         * Removes a server: calls stop, then the credential is erased. The name stays taken.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId, final String name, final RequestOptions requestOptions) {
            return ToolServersServers.this
                    .exchangeDelete(organizationId, name, requestOptions)
                    .sendRaw();
        }

        /**
         * The recent calls of one server, newest first: who called which tool, how it ended, why
         * and for how long. What was sent and received is recorded nowhere.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and page
         */
        public ApiResponse<ToolServersServersListCallsPage> listCalls(
                final UUID organizationId, final String name) {
            return listCalls(
                    organizationId,
                    name,
                    ToolServersServersListCallsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * The recent calls of one server, newest first: who called which tool, how it ended, why
         * and for how long. What was sent and received is recorded nowhere.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param options the optional parameters
         * @return the status, headers and page
         */
        public ApiResponse<ToolServersServersListCallsPage> listCalls(
                final UUID organizationId,
                final String name,
                final ToolServersServersListCallsOptions options) {
            return listCalls(organizationId, name, options, RequestOptions.none());
        }

        /**
         * The recent calls of one server, newest first: who called which tool, how it ended, why
         * and for how long. What was sent and received is recorded nowhere.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<ToolServersServersListCallsPage> listCalls(
                final UUID organizationId, final String name, final RequestOptions requestOptions) {
            return listCalls(
                    organizationId,
                    name,
                    ToolServersServersListCallsOptions.none(),
                    requestOptions);
        }

        /**
         * The recent calls of one server, newest first: who called which tool, how it ended, why
         * and for how long. What was sent and received is recorded nowhere.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<ToolServersServersListCallsPage> listCalls(
                final UUID organizationId,
                final String name,
                final ToolServersServersListCallsOptions options,
                final RequestOptions requestOptions) {
            ApiResponse<McpServerCallsView> response =
                    exchangeListCalls(organizationId, name, options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfListCalls(
                            response.body(), organizationId, name, options, requestOptions));
        }

        /**
         * Stores the organization's credential, for the address on screen. Written and never
         * answered back.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param setMcpCredentialBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<McpServerDetail> updateCredential(
                final UUID organizationId,
                final String name,
                final SetMcpCredentialBody setMcpCredentialBody) {
            return updateCredential(
                    organizationId, name, setMcpCredentialBody, RequestOptions.none());
        }

        /**
         * Stores the organization's credential, for the address on screen. Written and never
         * answered back.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param setMcpCredentialBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<McpServerDetail> updateCredential(
                final UUID organizationId,
                final String name,
                final SetMcpCredentialBody setMcpCredentialBody,
                final RequestOptions requestOptions) {
            return ToolServersServers.this
                    .exchangeUpdateCredential(
                            organizationId, name, setMcpCredentialBody, requestOptions)
                    .sendRaw();
        }

        /**
         * Erases the organization's credential.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<McpServerDetail> deleteCredential(
                final UUID organizationId, final String name) {
            return deleteCredential(organizationId, name, RequestOptions.none());
        }

        /**
         * Erases the organization's credential.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<McpServerDetail> deleteCredential(
                final UUID organizationId, final String name, final RequestOptions requestOptions) {
            return ToolServersServers.this
                    .exchangeDeleteCredential(organizationId, name, requestOptions)
                    .sendRaw();
        }

        /**
         * Lets the enabled tools be called again.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<McpServerDetail> resume(final UUID organizationId, final String name) {
            return resume(organizationId, name, RequestOptions.none());
        }

        /**
         * Lets the enabled tools be called again.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<McpServerDetail> resume(
                final UUID organizationId, final String name, final RequestOptions requestOptions) {
            return ToolServersServers.this
                    .exchangeResume(organizationId, name, requestOptions)
                    .sendRaw();
        }

        /**
         * Stops every call of the organization to this server.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<McpServerDetail> suspend(final UUID organizationId, final String name) {
            return suspend(organizationId, name, RequestOptions.none());
        }

        /**
         * Stops every call of the organization to this server.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<McpServerDetail> suspend(
                final UUID organizationId, final String name, final RequestOptions requestOptions) {
            return ToolServersServers.this
                    .exchangeSuspend(organizationId, name, requestOptions)
                    .sendRaw();
        }
    }
}
