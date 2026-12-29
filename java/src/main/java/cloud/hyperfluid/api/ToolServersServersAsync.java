// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.EnableMcpServerBody;
import cloud.hyperfluid.models.McpServerCall;
import cloud.hyperfluid.models.McpServerCallsView;
import cloud.hyperfluid.models.McpServerDetail;
import cloud.hyperfluid.models.McpServersView;
import cloud.hyperfluid.models.SetMcpCredentialBody;
import cloud.hyperfluid.models.UpdateMcpServerBody;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code tool_servers.servers} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class ToolServersServersAsync {
    private final ToolServersServers sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public ToolServersServersAsync(ToolServersServers sync) {
        this.sync = sync;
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
     * @return the response body, once received
     */
    public CompletableFuture<McpServersView> list(final UUID organizationId) {
        return list(organizationId, RequestOptions.none());
    }

    /**
     * The tool servers offered to the organization, with their approved tools, and those it
     * enabled.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<McpServersView> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, requestOptions).sendAsync();
    }

    /**
     * Enables an offered server. No tool is enabled unless it is chosen. The name is in the
     * server's address and in key scopes: it never changes and is never used twice.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param enableMcpServerBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<McpServerDetail> enableMcp(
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
     * @return the response body, once received
     */
    public CompletableFuture<McpServerDetail> enableMcp(
            final UUID organizationId,
            final EnableMcpServerBody enableMcpServerBody,
            final RequestOptions requestOptions) {
        return sync.exchangeEnableMcp(organizationId, enableMcpServerBody, requestOptions)
                .sendAsync();
    }

    /**
     * One server: its state, tools, limits, credential state and address.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<McpServerDetail> retrieve(
            final UUID organizationId, final String name) {
        return retrieve(organizationId, name, RequestOptions.none());
    }

    /**
     * One server: its state, tools, limits, credential state and address.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<McpServerDetail> retrieve(
            final UUID organizationId, final String name, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, name, requestOptions).sendAsync();
    }

    /**
     * Replaces the chosen tools and limits.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param updateMcpServerBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<McpServerDetail> update(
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
     * @return the response body, once received
     */
    public CompletableFuture<McpServerDetail> update(
            final UUID organizationId,
            final String name,
            final UpdateMcpServerBody updateMcpServerBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(organizationId, name, updateMcpServerBody, requestOptions)
                .sendAsync();
    }

    /**
     * Removes a server: calls stop, then the credential is erased. The name stays taken.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(final UUID organizationId, final String name) {
        return delete(organizationId, name, RequestOptions.none());
    }

    /**
     * Removes a server: calls stop, then the credential is erased. The name stays taken.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId, final String name, final RequestOptions requestOptions) {
        return sync.exchangeDelete(organizationId, name, requestOptions).sendAsync();
    }

    /**
     * The recent calls of one server, newest first: who called which tool, how it ended, why and
     * for how long. What was sent and received is recorded nowhere.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @return the page, once received
     */
    public CompletableFuture<ToolServersServersListCallsAsyncPage> listCalls(
            final UUID organizationId, final String name) {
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
     * @return the page, once received
     */
    public CompletableFuture<ToolServersServersListCallsAsyncPage> listCalls(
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
     * @return the page, once received
     */
    public CompletableFuture<ToolServersServersListCallsAsyncPage> listCalls(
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
     * @return the page, once received
     */
    public CompletableFuture<ToolServersServersListCallsAsyncPage> listCalls(
            final UUID organizationId,
            final String name,
            final ToolServersServersListCallsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListCalls(organizationId, name, options, requestOptions)
                .sendAsync()
                .thenApply(
                        response ->
                                pageOfListCalls(
                                        response, organizationId, name, options, requestOptions));
    }

    private ToolServersServersListCallsAsyncPage pageOfListCalls(
            McpServerCallsView response,
            final UUID organizationId,
            final String name,
            final ToolServersServersListCallsOptions options,
            final RequestOptions requestOptions) {
        List<McpServerCall> items = ToolServersServers.itemsOfListCalls(response);
        String next =
                ToolServersServers.nextOfListCalls(response, items, options.cursor().orElse(null));
        return new ToolServersServersListCallsAsyncPage(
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

    /**
     * Stores the organization's credential, for the address on screen. Written and never answered
     * back.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param setMcpCredentialBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<McpServerDetail> updateCredential(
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
     * @return the response body, once received
     */
    public CompletableFuture<McpServerDetail> updateCredential(
            final UUID organizationId,
            final String name,
            final SetMcpCredentialBody setMcpCredentialBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateCredential(
                        organizationId, name, setMcpCredentialBody, requestOptions)
                .sendAsync();
    }

    /**
     * Erases the organization's credential.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<McpServerDetail> deleteCredential(
            final UUID organizationId, final String name) {
        return deleteCredential(organizationId, name, RequestOptions.none());
    }

    /**
     * Erases the organization's credential.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<McpServerDetail> deleteCredential(
            final UUID organizationId, final String name, final RequestOptions requestOptions) {
        return sync.exchangeDeleteCredential(organizationId, name, requestOptions).sendAsync();
    }

    /**
     * Lets the enabled tools be called again.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<McpServerDetail> resume(final UUID organizationId, final String name) {
        return resume(organizationId, name, RequestOptions.none());
    }

    /**
     * Lets the enabled tools be called again.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<McpServerDetail> resume(
            final UUID organizationId, final String name, final RequestOptions requestOptions) {
        return sync.exchangeResume(organizationId, name, requestOptions).sendAsync();
    }

    /**
     * Stops every call of the organization to this server.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<McpServerDetail> suspend(
            final UUID organizationId, final String name) {
        return suspend(organizationId, name, RequestOptions.none());
    }

    /**
     * Stops every call of the organization to this server.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<McpServerDetail> suspend(
            final UUID organizationId, final String name, final RequestOptions requestOptions) {
        return sync.exchangeSuspend(organizationId, name, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The tool servers offered to the organization, with their approved tools, and those it
         * enabled.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<McpServersView>> list(final UUID organizationId) {
            return list(organizationId, RequestOptions.none());
        }

        /**
         * The tool servers offered to the organization, with their approved tools, and those it
         * enabled.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<McpServersView>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, requestOptions).sendRawAsync();
        }

        /**
         * Enables an offered server. No tool is enabled unless it is chosen. The name is in the
         * server's address and in key scopes: it never changes and is never used twice.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param enableMcpServerBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<McpServerDetail>> enableMcp(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<McpServerDetail>> enableMcp(
                final UUID organizationId,
                final EnableMcpServerBody enableMcpServerBody,
                final RequestOptions requestOptions) {
            return sync.exchangeEnableMcp(organizationId, enableMcpServerBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * One server: its state, tools, limits, credential state and address.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<McpServerDetail>> retrieve(
                final UUID organizationId, final String name) {
            return retrieve(organizationId, name, RequestOptions.none());
        }

        /**
         * One server: its state, tools, limits, credential state and address.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<McpServerDetail>> retrieve(
                final UUID organizationId, final String name, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, name, requestOptions).sendRawAsync();
        }

        /**
         * Replaces the chosen tools and limits.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param updateMcpServerBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<McpServerDetail>> update(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<McpServerDetail>> update(
                final UUID organizationId,
                final String name,
                final UpdateMcpServerBody updateMcpServerBody,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(organizationId, name, updateMcpServerBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Removes a server: calls stop, then the credential is erased. The name stays taken.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId, final String name) {
            return delete(organizationId, name, RequestOptions.none());
        }

        /**
         * Removes a server: calls stop, then the credential is erased. The name stays taken.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId, final String name, final RequestOptions requestOptions) {
            return sync.exchangeDelete(organizationId, name, requestOptions).sendRawAsync();
        }

        /**
         * The recent calls of one server, newest first: who called which tool, how it ended, why
         * and for how long. What was sent and received is recorded nowhere.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<ToolServersServersListCallsAsyncPage>> listCalls(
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<ToolServersServersListCallsAsyncPage>> listCalls(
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<ToolServersServersListCallsAsyncPage>> listCalls(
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<ToolServersServersListCallsAsyncPage>> listCalls(
                final UUID organizationId,
                final String name,
                final ToolServersServersListCallsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListCalls(organizationId, name, options, requestOptions)
                    .sendRawAsync()
                    .thenApply(
                            response ->
                                    new ApiResponse<>(
                                            response.statusCode(),
                                            response.headers(),
                                            pageOfListCalls(
                                                    response.body(),
                                                    organizationId,
                                                    name,
                                                    options,
                                                    requestOptions)));
        }

        /**
         * Stores the organization's credential, for the address on screen. Written and never
         * answered back.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param setMcpCredentialBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<McpServerDetail>> updateCredential(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<McpServerDetail>> updateCredential(
                final UUID organizationId,
                final String name,
                final SetMcpCredentialBody setMcpCredentialBody,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateCredential(
                            organizationId, name, setMcpCredentialBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Erases the organization's credential.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<McpServerDetail>> deleteCredential(
                final UUID organizationId, final String name) {
            return deleteCredential(organizationId, name, RequestOptions.none());
        }

        /**
         * Erases the organization's credential.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<McpServerDetail>> deleteCredential(
                final UUID organizationId, final String name, final RequestOptions requestOptions) {
            return sync.exchangeDeleteCredential(organizationId, name, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Lets the enabled tools be called again.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<McpServerDetail>> resume(
                final UUID organizationId, final String name) {
            return resume(organizationId, name, RequestOptions.none());
        }

        /**
         * Lets the enabled tools be called again.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<McpServerDetail>> resume(
                final UUID organizationId, final String name, final RequestOptions requestOptions) {
            return sync.exchangeResume(organizationId, name, requestOptions).sendRawAsync();
        }

        /**
         * Stops every call of the organization to this server.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<McpServerDetail>> suspend(
                final UUID organizationId, final String name) {
            return suspend(organizationId, name, RequestOptions.none());
        }

        /**
         * Stops every call of the organization to this server.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<McpServerDetail>> suspend(
                final UUID organizationId, final String name, final RequestOptions requestOptions) {
            return sync.exchangeSuspend(organizationId, name, requestOptions).sendRawAsync();
        }
    }
}
