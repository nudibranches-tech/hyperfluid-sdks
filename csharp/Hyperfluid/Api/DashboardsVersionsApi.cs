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

/// <summary>The <c>dashboards.versions</c> operations, as <see cref="IDashboardsApi.Versions"/> exposes them; mock it in tests.</summary>
public interface IDashboardsVersionsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IDashboardsVersionsApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions</c>.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="dashboardId">The <c>dashboard_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<DashboardVersionSummary>> ListAsync(
        Guid harborId,
        Guid dashboardId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions/{version_no}/restore</c>.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="dashboardId">The <c>dashboard_id</c> path parameter.</param>
    /// <param name="versionNo">The <c>version_no</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<Dashboard> RestoreAsync(
        Guid harborId,
        Guid dashboardId,
        int versionNo,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>dashboards.versions</c> operations, returning the status and headers of the response with its body.</summary>
public interface IDashboardsVersionsApiWithRawResponse
{
    /// <summary><see cref="IDashboardsVersionsApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="dashboardId">The <c>dashboard_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<DashboardVersionSummary>>> ListAsync(
        Guid harborId,
        Guid dashboardId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDashboardsVersionsApi.RestoreAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="dashboardId">The <c>dashboard_id</c> path parameter.</param>
    /// <param name="versionNo">The <c>version_no</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<Dashboard>> RestoreAsync(
        Guid harborId,
        Guid dashboardId,
        int versionNo,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>dashboards.versions</c> operations. Get it from <see cref="DashboardsApi.Versions"/>.</summary>
public sealed partial class DashboardsVersionsApi : IDashboardsVersionsApi
{
    internal DashboardsVersionsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IDashboardsVersionsApi.WithRawResponse"/>
    public DashboardsVersionsApiWithRawResponse WithRawResponse { get; }

    IDashboardsVersionsApiWithRawResponse IDashboardsVersionsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<List<DashboardVersionSummary>> ListAsync(
        Guid harborId,
        Guid dashboardId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListAsync(harborId, dashboardId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<Dashboard> RestoreAsync(
        Guid harborId,
        Guid dashboardId,
        int versionNo,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RestoreAsync(harborId, dashboardId, versionNo, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>dashboards.versions</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class DashboardsVersionsApiWithRawResponse : IDashboardsVersionsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal DashboardsVersionsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<DashboardVersionSummary>>> ListAsync(
        Guid harborId,
        Guid dashboardId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var dashboardIdSegment = ApiRequest.EncodePathParam(
            "dashboard_id",
            dashboardId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/harbors/{harborIdSegment}/dashboards/{dashboardIdSegment}/versions",
            "dashboards_versions.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListDashboardVersionSummary,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<Dashboard>> RestoreAsync(
        Guid harborId,
        Guid dashboardId,
        int versionNo,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var dashboardIdSegment = ApiRequest.EncodePathParam(
            "dashboard_id",
            dashboardId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var versionNoSegment = ApiRequest.EncodePathParam(
            "version_no",
            versionNo,
            HyperfluidJsonContext.Default.Int32,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/harbors/{harborIdSegment}/dashboards/{dashboardIdSegment}/versions/{versionNoSegment}/restore",
            "dashboards_versions.restore"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.Dashboard,
            requestOptions,
            cancellationToken
        );
    }
}
