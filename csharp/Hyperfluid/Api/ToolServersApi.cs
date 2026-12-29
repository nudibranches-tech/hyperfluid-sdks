// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Net.Http;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization.Metadata;
using System.Threading;
using System.Threading.Tasks;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>The <c>tool_servers</c> operations, as <see cref="IHyperfluidClient.ToolServers"/> exposes them; mock it in tests.</summary>
public interface IToolServersApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IToolServersApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>servers</c> operations.</summary>
    IToolServersServersApi Servers { get; }

    /// <summary>
    /// The tool calls of the organization over a period, by server, tool, caller and outcome.
    /// <c>coverage</c> says which part of the period the numbers stand for: outside of it nothing is
    /// known.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<McpUsageView> RetrieveOrganizationMcpGatewayUsageAsync(
        Guid organizationId,
        ToolServersRetrieveOrganizationMcpGatewayUsageOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>tool_servers</c> operations, returning the status and headers of the response with its body.</summary>
public interface IToolServersApiWithRawResponse
{
    /// <summary>The <c>servers</c> operations, returning the status and headers of the response with its body.</summary>
    IToolServersServersApiWithRawResponse Servers { get; }

    /// <summary><see cref="IToolServersApi.RetrieveOrganizationMcpGatewayUsageAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<McpUsageView>> RetrieveOrganizationMcpGatewayUsageAsync(
        Guid organizationId,
        ToolServersRetrieveOrganizationMcpGatewayUsageOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>tool_servers</c> operations. Get it from <see cref="HyperfluidClient.ToolServers"/>.</summary>
public sealed partial class ToolServersApi : IToolServersApi
{
    internal ToolServersApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        Servers = new(transport);
    }

    /// <inheritdoc cref="IToolServersApi.WithRawResponse"/>
    public ToolServersApiWithRawResponse WithRawResponse { get; }

    IToolServersApiWithRawResponse IToolServersApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="IToolServersApi.Servers"/>
    public ToolServersServersApi Servers { get; }

    IToolServersServersApi IToolServersApi.Servers => Servers;

    /// <inheritdoc/>
    public async Task<McpUsageView> RetrieveOrganizationMcpGatewayUsageAsync(
        Guid organizationId,
        ToolServersRetrieveOrganizationMcpGatewayUsageOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveOrganizationMcpGatewayUsageAsync(organizationId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>tool_servers</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class ToolServersApiWithRawResponse : IToolServersApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal ToolServersApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        Servers = new(transport);
    }

    /// <inheritdoc cref="IToolServersApiWithRawResponse.Servers"/>
    public ToolServersServersApiWithRawResponse Servers { get; }

    IToolServersServersApiWithRawResponse IToolServersApiWithRawResponse.Servers => Servers;

    /// <inheritdoc/>
    public Task<ApiResponse<McpUsageView>> RetrieveOrganizationMcpGatewayUsageAsync(
        Guid organizationId,
        ToolServersRetrieveOrganizationMcpGatewayUsageOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/mcp-gateway/usage",
            "tool_servers.retrieve_organization_mcp_gateway_usage"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("from", options?.From);
        request.AddQuery("to", options?.To);
        request.AddQuery("server", options?.Server);
        request.AddQuery("tool", options?.Tool);
        request.AddQuery("caller", options?.Caller);
        request.AddQuery("outcome", options?.Outcome);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.McpUsageView,
            requestOptions,
            cancellationToken
        );
    }
}
