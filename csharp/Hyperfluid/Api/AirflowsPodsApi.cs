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

/// <summary>The <c>airflows.pods</c> operations, as <see cref="IAirflowsApi.Pods"/> exposes them; mock it in tests.</summary>
public interface IAirflowsPodsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IAirflowsPodsApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/pods</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<AirflowPodResponse>> ListAsync(
        Guid organizationId,
        Guid instanceId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/pods/{pod_name}/logs</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="podName">The <c>pod_name</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<EventStream> ListLogsAsync(
        Guid organizationId,
        Guid instanceId,
        string podName,
        AirflowsPodsListLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>airflows.pods</c> operations, returning the status and headers of the response with its body.</summary>
public interface IAirflowsPodsApiWithRawResponse
{
    /// <summary><see cref="IAirflowsPodsApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<AirflowPodResponse>>> ListAsync(
        Guid organizationId,
        Guid instanceId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAirflowsPodsApi.ListLogsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="podName">The <c>pod_name</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<EventStream>> ListLogsAsync(
        Guid organizationId,
        Guid instanceId,
        string podName,
        AirflowsPodsListLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>airflows.pods</c> operations. Get it from <see cref="AirflowsApi.Pods"/>.</summary>
public sealed partial class AirflowsPodsApi : IAirflowsPodsApi
{
    internal AirflowsPodsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IAirflowsPodsApi.WithRawResponse"/>
    public AirflowsPodsApiWithRawResponse WithRawResponse { get; }

    IAirflowsPodsApiWithRawResponse IAirflowsPodsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<List<AirflowPodResponse>> ListAsync(
        Guid organizationId,
        Guid instanceId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListAsync(organizationId, instanceId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<EventStream> ListLogsAsync(
        Guid organizationId,
        Guid instanceId,
        string podName,
        AirflowsPodsListLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListLogsAsync(organizationId, instanceId, podName, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>airflows.pods</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class AirflowsPodsApiWithRawResponse : IAirflowsPodsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal AirflowsPodsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<AirflowPodResponse>>> ListAsync(
        Guid organizationId,
        Guid instanceId,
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
        var instanceIdSegment = ApiRequest.EncodePathParam(
            "instance_id",
            instanceId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/airflows/{instanceIdSegment}/pods",
            "airflows_pods.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListAirflowPodResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<EventStream>> ListLogsAsync(
        Guid organizationId,
        Guid instanceId,
        string podName,
        AirflowsPodsListLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(podName);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var instanceIdSegment = ApiRequest.EncodePathParam(
            "instance_id",
            instanceId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/airflows/{instanceIdSegment}/pods/{Uri.EscapeDataString(podName)}/logs",
            "airflows_pods.list_logs"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("tail_lines", options?.TailLines);
        request.AddQuery("previous", options?.Previous);
        request.AddQuery("container", options?.Container);
        return _transport.SendEventStreamAsync(request, requestOptions, cancellationToken);
    }
}
