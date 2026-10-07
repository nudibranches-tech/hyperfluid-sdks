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

/// <summary>The <c>dev_workstations_metrics</c> operations, as <see cref="IHyperfluidClient.DevWorkstationsMetrics"/> exposes them; mock it in tests.</summary>
public interface IDevWorkstationsMetricsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IDevWorkstationsMetricsApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/dev/workstations/{id}/metrics</c>.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<DevWorkstationMetrics> ListDevWorkstationMetricsAsync(
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>dev_workstations_metrics</c> operations, returning the status and headers of the response with its body.</summary>
public interface IDevWorkstationsMetricsApiWithRawResponse
{
    /// <summary><see cref="IDevWorkstationsMetricsApi.ListDevWorkstationMetricsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<DevWorkstationMetrics>> ListDevWorkstationMetricsAsync(
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>dev_workstations_metrics</c> operations. Get it from <see cref="HyperfluidClient.DevWorkstationsMetrics"/>.</summary>
public sealed partial class DevWorkstationsMetricsApi : IDevWorkstationsMetricsApi
{
    internal DevWorkstationsMetricsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IDevWorkstationsMetricsApi.WithRawResponse"/>
    public DevWorkstationsMetricsApiWithRawResponse WithRawResponse { get; }

    IDevWorkstationsMetricsApiWithRawResponse IDevWorkstationsMetricsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<DevWorkstationMetrics> ListDevWorkstationMetricsAsync(
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListDevWorkstationMetricsAsync(id, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>dev_workstations_metrics</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class DevWorkstationsMetricsApiWithRawResponse : IDevWorkstationsMetricsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal DevWorkstationsMetricsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<DevWorkstationMetrics>> ListDevWorkstationMetricsAsync(
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/dev/workstations/{idSegment}/metrics",
            "dev_workstations_metrics.list_dev_workstation_metrics"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.DevWorkstationMetrics,
            requestOptions,
            cancellationToken
        );
    }
}
