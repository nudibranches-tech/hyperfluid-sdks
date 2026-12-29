// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.McpUsageView;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code tool_servers} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class ToolServersAsync {
    private final ToolServers sync;
    private final WithRawResponse withRawResponse;

    private final ToolServersServersAsync servers;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public ToolServersAsync(ToolServers sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.servers = new ToolServersServersAsync(sync.servers());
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
     * The {@code servers} operations.
     *
     * @return the operations
     */
    public ToolServersServersAsync servers() {
        return servers;
    }

    /**
     * The tool calls of the organization over a period, by server, tool, caller and outcome. <code>
     * coverage</code> says which part of the period the numbers stand for: outside of it nothing is
     * known.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<McpUsageView> retrieveOrganizationMcpGatewayUsage(
            final UUID organizationId) {
        return retrieveOrganizationMcpGatewayUsage(
                organizationId,
                ToolServersRetrieveOrganizationMcpGatewayUsageOptions.none(),
                RequestOptions.none());
    }

    /**
     * The tool calls of the organization over a period, by server, tool, caller and outcome. <code>
     * coverage</code> says which part of the period the numbers stand for: outside of it nothing is
     * known.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<McpUsageView> retrieveOrganizationMcpGatewayUsage(
            final UUID organizationId,
            final ToolServersRetrieveOrganizationMcpGatewayUsageOptions options) {
        return retrieveOrganizationMcpGatewayUsage(organizationId, options, RequestOptions.none());
    }

    /**
     * The tool calls of the organization over a period, by server, tool, caller and outcome. <code>
     * coverage</code> says which part of the period the numbers stand for: outside of it nothing is
     * known.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<McpUsageView> retrieveOrganizationMcpGatewayUsage(
            final UUID organizationId, final RequestOptions requestOptions) {
        return retrieveOrganizationMcpGatewayUsage(
                organizationId,
                ToolServersRetrieveOrganizationMcpGatewayUsageOptions.none(),
                requestOptions);
    }

    /**
     * The tool calls of the organization over a period, by server, tool, caller and outcome. <code>
     * coverage</code> says which part of the period the numbers stand for: outside of it nothing is
     * known.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<McpUsageView> retrieveOrganizationMcpGatewayUsage(
            final UUID organizationId,
            final ToolServersRetrieveOrganizationMcpGatewayUsageOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveOrganizationMcpGatewayUsage(
                        organizationId, options, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code servers} operations.
         *
         * @return the operations
         */
        public ToolServersServersAsync.WithRawResponse servers() {
            return ToolServersAsync.this.servers.withRawResponse();
        }

        /**
         * The tool calls of the organization over a period, by server, tool, caller and outcome.
         * <code>coverage</code> says which part of the period the numbers stand for: outside of it
         * nothing is known.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<McpUsageView>> retrieveOrganizationMcpGatewayUsage(
                final UUID organizationId) {
            return retrieveOrganizationMcpGatewayUsage(
                    organizationId,
                    ToolServersRetrieveOrganizationMcpGatewayUsageOptions.none(),
                    RequestOptions.none());
        }

        /**
         * The tool calls of the organization over a period, by server, tool, caller and outcome.
         * <code>coverage</code> says which part of the period the numbers stand for: outside of it
         * nothing is known.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<McpUsageView>> retrieveOrganizationMcpGatewayUsage(
                final UUID organizationId,
                final ToolServersRetrieveOrganizationMcpGatewayUsageOptions options) {
            return retrieveOrganizationMcpGatewayUsage(
                    organizationId, options, RequestOptions.none());
        }

        /**
         * The tool calls of the organization over a period, by server, tool, caller and outcome.
         * <code>coverage</code> says which part of the period the numbers stand for: outside of it
         * nothing is known.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<McpUsageView>> retrieveOrganizationMcpGatewayUsage(
                final UUID organizationId, final RequestOptions requestOptions) {
            return retrieveOrganizationMcpGatewayUsage(
                    organizationId,
                    ToolServersRetrieveOrganizationMcpGatewayUsageOptions.none(),
                    requestOptions);
        }

        /**
         * The tool calls of the organization over a period, by server, tool, caller and outcome.
         * <code>coverage</code> says which part of the period the numbers stand for: outside of it
         * nothing is known.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<McpUsageView>> retrieveOrganizationMcpGatewayUsage(
                final UUID organizationId,
                final ToolServersRetrieveOrganizationMcpGatewayUsageOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveOrganizationMcpGatewayUsage(
                            organizationId, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
