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

/// <summary>The <c>flink_deployments</c> operations, as <see cref="IHyperfluidClient.FlinkDeployments"/> exposes them; mock it in tests.</summary>
public interface IFlinkDeploymentsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IFlinkDeploymentsApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/flink-deployments/{deployment_id}</c>.</summary>
    /// <param name="deploymentId">The <c>deployment_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<FlinkHfDeploymentResponse> RetrieveAsync(
        Guid deploymentId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/v1/flink-deployments/{deployment_id}</c>.</summary>
    /// <param name="deploymentId">The <c>deployment_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteAsync(
        Guid deploymentId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>PATCH /api/v1/flink-deployments/{deployment_id}</c>.</summary>
    /// <param name="deploymentId">The <c>deployment_id</c> path parameter.</param>
    /// <param name="updateFlinkHfDeploymentRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<FlinkHfDeploymentResponse> UpdateAsync(
        Guid deploymentId,
        UpdateFlinkHfDeploymentRequest updateFlinkHfDeploymentRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/flink-deployments/{deployment_id}/actions</c>.</summary>
    /// <param name="deploymentId">The <c>deployment_id</c> path parameter.</param>
    /// <param name="flinkDeploymentActionRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<FlinkHfDeploymentResponse> CreateActionAsync(
        Guid deploymentId,
        FlinkDeploymentActionRequest flinkDeploymentActionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-deployments</c>.</summary>
    /// <param name="orgId">The <c>org_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <returns>Awaited, the first <see cref="FlinkDeploymentsListPage"/>; enumerated with <c>await foreach</c>,
    /// every item of every page, each page fetched as the enumeration reaches it.</returns>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    AsyncPager<FlinkDeploymentsListPage, FlinkHfDeploymentResponse> ListAsync(
        Guid orgId,
        Guid harborId,
        FlinkDeploymentsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-deployments</c>.</summary>
    /// <param name="orgId">The <c>org_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="createFlinkHfDeploymentRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<FlinkHfDeploymentResponse> CreateAsync(
        Guid orgId,
        Guid harborId,
        CreateFlinkHfDeploymentRequest createFlinkHfDeploymentRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>flink_deployments</c> operations, returning the status and headers of the response with its body.</summary>
public interface IFlinkDeploymentsApiWithRawResponse
{
    /// <summary><see cref="IFlinkDeploymentsApi.RetrieveAsync"/>, with the status and headers of the response.</summary>
    /// <param name="deploymentId">The <c>deployment_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<FlinkHfDeploymentResponse>> RetrieveAsync(
        Guid deploymentId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IFlinkDeploymentsApi.DeleteAsync"/>, with the status and headers of the response.</summary>
    /// <param name="deploymentId">The <c>deployment_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteAsync(
        Guid deploymentId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IFlinkDeploymentsApi.UpdateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="deploymentId">The <c>deployment_id</c> path parameter.</param>
    /// <param name="updateFlinkHfDeploymentRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<FlinkHfDeploymentResponse>> UpdateAsync(
        Guid deploymentId,
        UpdateFlinkHfDeploymentRequest updateFlinkHfDeploymentRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IFlinkDeploymentsApi.CreateActionAsync"/>, with the status and headers of the response.</summary>
    /// <param name="deploymentId">The <c>deployment_id</c> path parameter.</param>
    /// <param name="flinkDeploymentActionRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<FlinkHfDeploymentResponse>> CreateActionAsync(
        Guid deploymentId,
        FlinkDeploymentActionRequest flinkDeploymentActionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>The single request of a page of <see cref="IFlinkDeploymentsApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="orgId">The <c>org_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<FlinkHfDeploymentsPage>> ListAsync(
        Guid orgId,
        Guid harborId,
        FlinkDeploymentsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IFlinkDeploymentsApi.CreateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="orgId">The <c>org_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="createFlinkHfDeploymentRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<FlinkHfDeploymentResponse>> CreateAsync(
        Guid orgId,
        Guid harborId,
        CreateFlinkHfDeploymentRequest createFlinkHfDeploymentRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>flink_deployments</c> operations. Get it from <see cref="HyperfluidClient.FlinkDeployments"/>.</summary>
public sealed partial class FlinkDeploymentsApi : IFlinkDeploymentsApi
{
    internal FlinkDeploymentsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IFlinkDeploymentsApi.WithRawResponse"/>
    public FlinkDeploymentsApiWithRawResponse WithRawResponse { get; }

    IFlinkDeploymentsApiWithRawResponse IFlinkDeploymentsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<FlinkHfDeploymentResponse> RetrieveAsync(
        Guid deploymentId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveAsync(deploymentId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteAsync(
        Guid deploymentId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteAsync(deploymentId, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public async Task<FlinkHfDeploymentResponse> UpdateAsync(
        Guid deploymentId,
        UpdateFlinkHfDeploymentRequest updateFlinkHfDeploymentRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateAsync(deploymentId, updateFlinkHfDeploymentRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<FlinkHfDeploymentResponse> CreateActionAsync(
        Guid deploymentId,
        FlinkDeploymentActionRequest flinkDeploymentActionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateActionAsync(deploymentId, flinkDeploymentActionRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public AsyncPager<FlinkDeploymentsListPage, FlinkHfDeploymentResponse> ListAsync(
        Guid orgId,
        Guid harborId,
        FlinkDeploymentsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        return Paging.Numbered<FlinkDeploymentsListPage, FlinkHfDeploymentsPage, FlinkHfDeploymentResponse>(
            options?.Page ?? 0,
            0,
            pages: true,
            (param, ct) =>
                WithRawResponse.ListAsync(
                    orgId,
                    harborId,
                    (options ?? new()) with
                    {
                        Page = (long)param,
                    },
                    requestOptions,
                    ct
                ),
            (body, items, next) => new(body, items, next),
            body => body.Data,
            null,
            null,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public async Task<FlinkHfDeploymentResponse> CreateAsync(
        Guid orgId,
        Guid harborId,
        CreateFlinkHfDeploymentRequest createFlinkHfDeploymentRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateAsync(orgId, harborId, createFlinkHfDeploymentRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>flink_deployments</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class FlinkDeploymentsApiWithRawResponse : IFlinkDeploymentsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal FlinkDeploymentsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<FlinkHfDeploymentResponse>> RetrieveAsync(
        Guid deploymentId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var deploymentIdSegment = ApiRequest.EncodePathParam(
            "deployment_id",
            deploymentId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/flink-deployments/{deploymentIdSegment}",
            "flink_deployments.retrieve"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.FlinkHfDeploymentResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteAsync(
        Guid deploymentId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var deploymentIdSegment = ApiRequest.EncodePathParam(
            "deployment_id",
            deploymentId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/flink-deployments/{deploymentIdSegment}",
            "flink_deployments.delete"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<FlinkHfDeploymentResponse>> UpdateAsync(
        Guid deploymentId,
        UpdateFlinkHfDeploymentRequest updateFlinkHfDeploymentRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(updateFlinkHfDeploymentRequest);

        var deploymentIdSegment = ApiRequest.EncodePathParam(
            "deployment_id",
            deploymentId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Patch,
            $"/api/v1/flink-deployments/{deploymentIdSegment}",
            "flink_deployments.update"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(
            updateFlinkHfDeploymentRequest,
            HyperfluidJsonContext.Default.UpdateFlinkHfDeploymentRequest
        );
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.FlinkHfDeploymentResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<FlinkHfDeploymentResponse>> CreateActionAsync(
        Guid deploymentId,
        FlinkDeploymentActionRequest flinkDeploymentActionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(flinkDeploymentActionRequest);

        var deploymentIdSegment = ApiRequest.EncodePathParam(
            "deployment_id",
            deploymentId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/flink-deployments/{deploymentIdSegment}/actions",
            "flink_deployments.create_action"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(flinkDeploymentActionRequest, HyperfluidJsonContext.Default.FlinkDeploymentActionRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.FlinkHfDeploymentResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<FlinkHfDeploymentsPage>> ListAsync(
        Guid orgId,
        Guid harborId,
        FlinkDeploymentsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var orgIdSegment = ApiRequest.EncodePathParam(
            "org_id",
            orgId,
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
            $"/api/v1/organizations/{orgIdSegment}/harbors/{harborIdSegment}/flink-deployments",
            "flink_deployments.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("page", options?.Page);
        request.AddQuery("limit", options?.Limit);
        request.AddQuery("search", options?.Search);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.FlinkHfDeploymentsPage,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<FlinkHfDeploymentResponse>> CreateAsync(
        Guid orgId,
        Guid harborId,
        CreateFlinkHfDeploymentRequest createFlinkHfDeploymentRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createFlinkHfDeploymentRequest);

        var orgIdSegment = ApiRequest.EncodePathParam(
            "org_id",
            orgId,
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
            HttpMethod.Post,
            $"/api/v1/organizations/{orgIdSegment}/harbors/{harborIdSegment}/flink-deployments",
            "flink_deployments.create"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(
            createFlinkHfDeploymentRequest,
            HyperfluidJsonContext.Default.CreateFlinkHfDeploymentRequest
        );
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.FlinkHfDeploymentResponse,
            requestOptions,
            cancellationToken
        );
    }
}

/// <summary>A page of <see cref="FlinkDeploymentsApi.ListAsync"/>: its <see cref="FlinkHfDeploymentsPage"/> body,
/// whose properties it repeats, and the paging members.</summary>
public sealed class FlinkDeploymentsListPage
    : Page<FlinkDeploymentsListPage, FlinkHfDeploymentsPage, FlinkHfDeploymentResponse>
{
    /// <summary>A page of <paramref name="items"/> from <paramref name="body"/>, for fakes of the operation in tests.</summary>
    /// <param name="body">The decoded response body.</param>
    /// <param name="items">The items of the page.</param>
    /// <param name="next">Fetches the next page; <c>null</c> on the last page.</param>
    public FlinkDeploymentsListPage(
        FlinkHfDeploymentsPage body,
        IReadOnlyList<FlinkHfDeploymentResponse> items,
        Func<CancellationToken, Task<FlinkDeploymentsListPage>>? next = null
    )
        : base(body, items, next) { }

    /// <inheritdoc cref="FlinkHfDeploymentsPage.Data"/>
    public IReadOnlyList<FlinkHfDeploymentResponse> Data => Body.Data;

    /// <inheritdoc cref="FlinkHfDeploymentsPage.Limit"/>
    public long Limit => Body.Limit;

    /// <inheritdoc cref="FlinkHfDeploymentsPage.Page"/>
    public long Page => Body.Page;

    /// <inheritdoc cref="FlinkHfDeploymentsPage.Total"/>
    public long Total => Body.Total;
}
