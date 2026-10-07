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

/// <summary>The <c>dev_workstations_egress_flows</c> operations, as <see cref="IHyperfluidClient.DevWorkstationsEgressFlows"/> exposes them; mock it in tests.</summary>
public interface IDevWorkstationsEgressFlowsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IDevWorkstationsEgressFlowsApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/dev/workstations/{id}/egress/flows</c>.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<DevWorkstationEgressFlowsResponse> ListDevWorkstationEgressFlowsAsync(
        Guid id,
        DevWorkstationsEgressFlowsListDevWorkstationEgressFlowsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>dev_workstations_egress_flows</c> operations, returning the status and headers of the response with its body.</summary>
public interface IDevWorkstationsEgressFlowsApiWithRawResponse
{
    /// <summary><see cref="IDevWorkstationsEgressFlowsApi.ListDevWorkstationEgressFlowsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<DevWorkstationEgressFlowsResponse>> ListDevWorkstationEgressFlowsAsync(
        Guid id,
        DevWorkstationsEgressFlowsListDevWorkstationEgressFlowsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>dev_workstations_egress_flows</c> operations. Get it from <see cref="HyperfluidClient.DevWorkstationsEgressFlows"/>.</summary>
public sealed partial class DevWorkstationsEgressFlowsApi : IDevWorkstationsEgressFlowsApi
{
    internal DevWorkstationsEgressFlowsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IDevWorkstationsEgressFlowsApi.WithRawResponse"/>
    public DevWorkstationsEgressFlowsApiWithRawResponse WithRawResponse { get; }

    IDevWorkstationsEgressFlowsApiWithRawResponse IDevWorkstationsEgressFlowsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<DevWorkstationEgressFlowsResponse> ListDevWorkstationEgressFlowsAsync(
        Guid id,
        DevWorkstationsEgressFlowsListDevWorkstationEgressFlowsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListDevWorkstationEgressFlowsAsync(id, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>dev_workstations_egress_flows</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class DevWorkstationsEgressFlowsApiWithRawResponse : IDevWorkstationsEgressFlowsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal DevWorkstationsEgressFlowsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<DevWorkstationEgressFlowsResponse>> ListDevWorkstationEgressFlowsAsync(
        Guid id,
        DevWorkstationsEgressFlowsListDevWorkstationEgressFlowsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/dev/workstations/{idSegment}/egress/flows",
            "dev_workstations_egress_flows.list_dev_workstation_egress_flows"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("since_secs", options?.SinceSecs);
        request.AddQuery("verdict", options?.Verdict);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.DevWorkstationEgressFlowsResponse,
            requestOptions,
            cancellationToken
        );
    }
}
