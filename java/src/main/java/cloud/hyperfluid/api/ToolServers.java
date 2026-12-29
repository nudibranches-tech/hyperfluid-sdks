// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CallOutcome;
import cloud.hyperfluid.models.McpUsageView;

import okhttp3.HttpUrl;

import java.time.OffsetDateTime;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code tool_servers} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class ToolServers {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final ToolServersServers servers;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public ToolServers(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.servers = new ToolServersServers(client);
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
    public ToolServersServers servers() {
        return servers;
    }

    /**
     * The tool calls of the organization over a period, by server, tool, caller and outcome. <code>
     * coverage</code> says which part of the period the numbers stand for: outside of it nothing is
     * known.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public McpUsageView retrieveOrganizationMcpGatewayUsage(final UUID organizationId) {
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
     * @return the response body
     */
    public McpUsageView retrieveOrganizationMcpGatewayUsage(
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
     * @return the response body
     */
    public McpUsageView retrieveOrganizationMcpGatewayUsage(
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
     * @return the response body
     */
    public McpUsageView retrieveOrganizationMcpGatewayUsage(
            final UUID organizationId,
            final ToolServersRetrieveOrganizationMcpGatewayUsageOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieveOrganizationMcpGatewayUsage(organizationId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<McpUsageView> exchangeRetrieveOrganizationMcpGatewayUsage(
            final UUID organizationId,
            final ToolServersRetrieveOrganizationMcpGatewayUsageOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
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
                        .addPathSegments("mcp-gateway/usage");
        OffsetDateTime value1 = options.from().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("from", Utils.serializeQueryParam(value1));
        }
        OffsetDateTime value2 = options.to().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("to", Utils.serializeQueryParam(value2));
        }
        String value3 = options.server().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("server", value3);
        }
        String value4 = options.tool().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("tool", value4);
        }
        UUID value5 = options.caller().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("caller", Utils.serializeQueryParam(value5));
        }
        CallOutcome value6 = options.outcome().orElse(null);
        if (value6 != null) {
            url.addQueryParameter("outcome", Utils.serializeQueryParam(value6));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "503")
                .options(requestOptions)
                .returning(McpUsageView.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code servers} operations.
         *
         * @return the operations
         */
        public ToolServersServers.WithRawResponse servers() {
            return ToolServers.this.servers.withRawResponse();
        }

        /**
         * The tool calls of the organization over a period, by server, tool, caller and outcome.
         * <code>coverage</code> says which part of the period the numbers stand for: outside of it
         * nothing is known.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<McpUsageView> retrieveOrganizationMcpGatewayUsage(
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
         * @return the status, headers and body
         */
        public ApiResponse<McpUsageView> retrieveOrganizationMcpGatewayUsage(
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
         * @return the status, headers and body
         */
        public ApiResponse<McpUsageView> retrieveOrganizationMcpGatewayUsage(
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
         * @return the status, headers and body
         */
        public ApiResponse<McpUsageView> retrieveOrganizationMcpGatewayUsage(
                final UUID organizationId,
                final ToolServersRetrieveOrganizationMcpGatewayUsageOptions options,
                final RequestOptions requestOptions) {
            return ToolServers.this
                    .exchangeRetrieveOrganizationMcpGatewayUsage(
                            organizationId, options, requestOptions)
                    .sendRaw();
        }
    }
}
