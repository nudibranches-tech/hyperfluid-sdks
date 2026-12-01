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

/// <summary>The <c>monitoring.harbors</c> operations, as <see cref="IMonitoringApi.Harbors"/> exposes them; mock it in tests.</summary>
public interface IMonitoringHarborsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IMonitoringHarborsApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>github_runners</c> operations.</summary>
    IMonitoringHarborsGithubRunnersApi GithubRunners { get; }

    /// <summary>
    /// Resource usage of every container app of an environment.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="UnauthorizedException">401: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ContainerAppsUsageResponse> RetrieveContainerAppsUsageAsync(
        Guid organizationId,
        Guid harborId,
        MonitoringHarborsRetrieveContainerAppsUsageOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// CPU and memory of every virtual machine of an environment.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="UnauthorizedException">401: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<VirtualMachinesUsageResponse> RetrieveVirtualMachinesUsageAsync(
        Guid organizationId,
        Guid harborId,
        MonitoringHarborsRetrieveVirtualMachinesUsageOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Current fill of every volume of an environment.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="UnauthorizedException">401: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<VolumesUsageResponse> RetrieveVolumesUsageAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>monitoring.harbors</c> operations, returning the status and headers of the response with its body.</summary>
public interface IMonitoringHarborsApiWithRawResponse
{
    /// <summary>The <c>github_runners</c> operations, returning the status and headers of the response with its body.</summary>
    IMonitoringHarborsGithubRunnersApiWithRawResponse GithubRunners { get; }

    /// <summary><see cref="IMonitoringHarborsApi.RetrieveContainerAppsUsageAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ContainerAppsUsageResponse>> RetrieveContainerAppsUsageAsync(
        Guid organizationId,
        Guid harborId,
        MonitoringHarborsRetrieveContainerAppsUsageOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IMonitoringHarborsApi.RetrieveVirtualMachinesUsageAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<VirtualMachinesUsageResponse>> RetrieveVirtualMachinesUsageAsync(
        Guid organizationId,
        Guid harborId,
        MonitoringHarborsRetrieveVirtualMachinesUsageOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IMonitoringHarborsApi.RetrieveVolumesUsageAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<VolumesUsageResponse>> RetrieveVolumesUsageAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>monitoring.harbors</c> operations. Get it from <see cref="MonitoringApi.Harbors"/>.</summary>
public sealed partial class MonitoringHarborsApi : IMonitoringHarborsApi
{
    internal MonitoringHarborsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        GithubRunners = new(transport);
    }

    /// <inheritdoc cref="IMonitoringHarborsApi.WithRawResponse"/>
    public MonitoringHarborsApiWithRawResponse WithRawResponse { get; }

    IMonitoringHarborsApiWithRawResponse IMonitoringHarborsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="IMonitoringHarborsApi.GithubRunners"/>
    public MonitoringHarborsGithubRunnersApi GithubRunners { get; }

    IMonitoringHarborsGithubRunnersApi IMonitoringHarborsApi.GithubRunners => GithubRunners;

    /// <inheritdoc/>
    public async Task<ContainerAppsUsageResponse> RetrieveContainerAppsUsageAsync(
        Guid organizationId,
        Guid harborId,
        MonitoringHarborsRetrieveContainerAppsUsageOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveContainerAppsUsageAsync(organizationId, harborId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<VirtualMachinesUsageResponse> RetrieveVirtualMachinesUsageAsync(
        Guid organizationId,
        Guid harborId,
        MonitoringHarborsRetrieveVirtualMachinesUsageOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveVirtualMachinesUsageAsync(organizationId, harborId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<VolumesUsageResponse> RetrieveVolumesUsageAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveVolumesUsageAsync(organizationId, harborId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>monitoring.harbors</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class MonitoringHarborsApiWithRawResponse : IMonitoringHarborsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal MonitoringHarborsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        GithubRunners = new(transport);
    }

    /// <inheritdoc cref="IMonitoringHarborsApiWithRawResponse.GithubRunners"/>
    public MonitoringHarborsGithubRunnersApiWithRawResponse GithubRunners { get; }

    IMonitoringHarborsGithubRunnersApiWithRawResponse IMonitoringHarborsApiWithRawResponse.GithubRunners =>
        GithubRunners;

    /// <inheritdoc/>
    public Task<ApiResponse<ContainerAppsUsageResponse>> RetrieveContainerAppsUsageAsync(
        Guid organizationId,
        Guid harborId,
        MonitoringHarborsRetrieveContainerAppsUsageOptions? options = null,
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
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/monitoring/harbors/{harborIdSegment}/container-apps/usage",
            "monitoring_harbors.retrieve_container_apps_usage"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("401", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("range", options?.Range);
        request.AddQuery("from", options?.From);
        request.AddQuery("to", options?.To);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ContainerAppsUsageResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<VirtualMachinesUsageResponse>> RetrieveVirtualMachinesUsageAsync(
        Guid organizationId,
        Guid harborId,
        MonitoringHarborsRetrieveVirtualMachinesUsageOptions? options = null,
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
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/monitoring/harbors/{harborIdSegment}/virtual-machines/usage",
            "monitoring_harbors.retrieve_virtual_machines_usage"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("401", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("range", options?.Range);
        request.AddQuery("from", options?.From);
        request.AddQuery("to", options?.To);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.VirtualMachinesUsageResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<VolumesUsageResponse>> RetrieveVolumesUsageAsync(
        Guid organizationId,
        Guid harborId,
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
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/monitoring/harbors/{harborIdSegment}/volumes/usage",
            "monitoring_harbors.retrieve_volumes_usage"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("401", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.VolumesUsageResponse,
            requestOptions,
            cancellationToken
        );
    }
}
