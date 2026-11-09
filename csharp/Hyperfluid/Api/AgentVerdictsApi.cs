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

/// <summary>The <c>agent_verdicts</c> operations, as <see cref="IHyperfluidClient.AgentVerdicts"/> exposes them; mock it in tests.</summary>
public interface IAgentVerdictsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IAgentVerdictsApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/agent-verdicts</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<AgentVerdictDto>> ListAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/agent-verdicts/{verdict_id}/lift</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="verdictId">The <c>verdict_id</c> path parameter.</param>
    /// <param name="liftAgentVerdictBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AgentVerdictDto> LiftAsync(
        Guid organizationId,
        Guid verdictId,
        LiftAgentVerdictBody liftAgentVerdictBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>agent_verdicts</c> operations, returning the status and headers of the response with its body.</summary>
public interface IAgentVerdictsApiWithRawResponse
{
    /// <summary><see cref="IAgentVerdictsApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<AgentVerdictDto>>> ListAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAgentVerdictsApi.LiftAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="verdictId">The <c>verdict_id</c> path parameter.</param>
    /// <param name="liftAgentVerdictBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AgentVerdictDto>> LiftAsync(
        Guid organizationId,
        Guid verdictId,
        LiftAgentVerdictBody liftAgentVerdictBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>agent_verdicts</c> operations. Get it from <see cref="HyperfluidClient.AgentVerdicts"/>.</summary>
public sealed partial class AgentVerdictsApi : IAgentVerdictsApi
{
    internal AgentVerdictsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IAgentVerdictsApi.WithRawResponse"/>
    public AgentVerdictsApiWithRawResponse WithRawResponse { get; }

    IAgentVerdictsApiWithRawResponse IAgentVerdictsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<List<AgentVerdictDto>> ListAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListAsync(organizationId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<AgentVerdictDto> LiftAsync(
        Guid organizationId,
        Guid verdictId,
        LiftAgentVerdictBody liftAgentVerdictBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .LiftAsync(organizationId, verdictId, liftAgentVerdictBody, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>agent_verdicts</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class AgentVerdictsApiWithRawResponse : IAgentVerdictsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal AgentVerdictsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<AgentVerdictDto>>> ListAsync(
        Guid organizationId,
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
            $"/api/v1/organizations/{organizationIdSegment}/agent-verdicts",
            "agent_verdicts.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListAgentVerdictDto,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AgentVerdictDto>> LiftAsync(
        Guid organizationId,
        Guid verdictId,
        LiftAgentVerdictBody liftAgentVerdictBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(liftAgentVerdictBody);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var verdictIdSegment = ApiRequest.EncodePathParam(
            "verdict_id",
            verdictId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/agent-verdicts/{verdictIdSegment}/lift",
            "agent_verdicts.lift"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(liftAgentVerdictBody, HyperfluidJsonContext.Default.LiftAgentVerdictBody);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AgentVerdictDto,
            requestOptions,
            cancellationToken
        );
    }
}
