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

/// <summary>The <c>flink_savepoints</c> operations, as <see cref="IHyperfluidClient.FlinkSavepoints"/> exposes them; mock it in tests.</summary>
public interface IFlinkSavepointsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IFlinkSavepointsApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>POST /api/v1/flink-deployments/{deployment_id}/restore</c>.</summary>
    /// <param name="deploymentId">The <c>deployment_id</c> path parameter.</param>
    /// <param name="restoreFlinkHfDeploymentRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<FlinkHfDeploymentResponse> RestoreFlinkDeploymentAsync(
        Guid deploymentId,
        RestoreFlinkHfDeploymentRequest restoreFlinkHfDeploymentRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/flink-deployments/{deployment_id}/savepoints</c>.</summary>
    /// <param name="deploymentId">The <c>deployment_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <returns>Awaited, the first <see cref="FlinkSavepointsListFlinkDeploymentSavepointsPage"/>; enumerated with <c>await foreach</c>,
    /// every item of every page, each page fetched as the enumeration reaches it.</returns>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    AsyncPager<
        FlinkSavepointsListFlinkDeploymentSavepointsPage,
        FlinkHfSavepointResponse
    > ListFlinkDeploymentSavepointsAsync(
        Guid deploymentId,
        FlinkSavepointsListFlinkDeploymentSavepointsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/flink-deployments/{deployment_id}/savepoints</c>.</summary>
    /// <param name="deploymentId">The <c>deployment_id</c> path parameter.</param>
    /// <param name="triggerFlinkHfSavepointRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<FlinkHfSavepointResponse> CreateFlinkDeploymentSavepointAsync(
        Guid deploymentId,
        TriggerFlinkHfSavepointRequest triggerFlinkHfSavepointRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/v1/flink-savepoints/{savepoint_id}</c>.</summary>
    /// <param name="savepointId">The <c>savepoint_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteAsync(
        Guid savepointId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>flink_savepoints</c> operations, returning the status and headers of the response with its body.</summary>
public interface IFlinkSavepointsApiWithRawResponse
{
    /// <summary><see cref="IFlinkSavepointsApi.RestoreFlinkDeploymentAsync"/>, with the status and headers of the response.</summary>
    /// <param name="deploymentId">The <c>deployment_id</c> path parameter.</param>
    /// <param name="restoreFlinkHfDeploymentRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<FlinkHfDeploymentResponse>> RestoreFlinkDeploymentAsync(
        Guid deploymentId,
        RestoreFlinkHfDeploymentRequest restoreFlinkHfDeploymentRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>The single request of a page of <see cref="IFlinkSavepointsApi.ListFlinkDeploymentSavepointsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="deploymentId">The <c>deployment_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<FlinkHfSavepointsPage>> ListFlinkDeploymentSavepointsAsync(
        Guid deploymentId,
        FlinkSavepointsListFlinkDeploymentSavepointsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IFlinkSavepointsApi.CreateFlinkDeploymentSavepointAsync"/>, with the status and headers of the response.</summary>
    /// <param name="deploymentId">The <c>deployment_id</c> path parameter.</param>
    /// <param name="triggerFlinkHfSavepointRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<FlinkHfSavepointResponse>> CreateFlinkDeploymentSavepointAsync(
        Guid deploymentId,
        TriggerFlinkHfSavepointRequest triggerFlinkHfSavepointRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IFlinkSavepointsApi.DeleteAsync"/>, with the status and headers of the response.</summary>
    /// <param name="savepointId">The <c>savepoint_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteAsync(
        Guid savepointId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>flink_savepoints</c> operations. Get it from <see cref="HyperfluidClient.FlinkSavepoints"/>.</summary>
public sealed partial class FlinkSavepointsApi : IFlinkSavepointsApi
{
    internal FlinkSavepointsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IFlinkSavepointsApi.WithRawResponse"/>
    public FlinkSavepointsApiWithRawResponse WithRawResponse { get; }

    IFlinkSavepointsApiWithRawResponse IFlinkSavepointsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<FlinkHfDeploymentResponse> RestoreFlinkDeploymentAsync(
        Guid deploymentId,
        RestoreFlinkHfDeploymentRequest restoreFlinkHfDeploymentRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RestoreFlinkDeploymentAsync(
                deploymentId,
                restoreFlinkHfDeploymentRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public AsyncPager<
        FlinkSavepointsListFlinkDeploymentSavepointsPage,
        FlinkHfSavepointResponse
    > ListFlinkDeploymentSavepointsAsync(
        Guid deploymentId,
        FlinkSavepointsListFlinkDeploymentSavepointsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        return Paging.Numbered<
            FlinkSavepointsListFlinkDeploymentSavepointsPage,
            FlinkHfSavepointsPage,
            FlinkHfSavepointResponse
        >(
            options?.Page ?? 0,
            0,
            pages: true,
            (param, ct) =>
                WithRawResponse.ListFlinkDeploymentSavepointsAsync(
                    deploymentId,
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
    public async Task<FlinkHfSavepointResponse> CreateFlinkDeploymentSavepointAsync(
        Guid deploymentId,
        TriggerFlinkHfSavepointRequest triggerFlinkHfSavepointRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateFlinkDeploymentSavepointAsync(
                deploymentId,
                triggerFlinkHfSavepointRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteAsync(
        Guid savepointId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteAsync(savepointId, requestOptions, cancellationToken);
}

/// <summary>The <c>flink_savepoints</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class FlinkSavepointsApiWithRawResponse : IFlinkSavepointsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal FlinkSavepointsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<FlinkHfDeploymentResponse>> RestoreFlinkDeploymentAsync(
        Guid deploymentId,
        RestoreFlinkHfDeploymentRequest restoreFlinkHfDeploymentRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(restoreFlinkHfDeploymentRequest);

        var deploymentIdSegment = ApiRequest.EncodePathParam(
            "deployment_id",
            deploymentId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/flink-deployments/{deploymentIdSegment}/restore",
            "flink_savepoints.restore_flink_deployment"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(
            restoreFlinkHfDeploymentRequest,
            HyperfluidJsonContext.Default.RestoreFlinkHfDeploymentRequest
        );
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.FlinkHfDeploymentResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<FlinkHfSavepointsPage>> ListFlinkDeploymentSavepointsAsync(
        Guid deploymentId,
        FlinkSavepointsListFlinkDeploymentSavepointsOptions? options = null,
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
            $"/api/v1/flink-deployments/{deploymentIdSegment}/savepoints",
            "flink_savepoints.list_flink_deployment_savepoints"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("page", options?.Page);
        request.AddQuery("limit", options?.Limit);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.FlinkHfSavepointsPage,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<FlinkHfSavepointResponse>> CreateFlinkDeploymentSavepointAsync(
        Guid deploymentId,
        TriggerFlinkHfSavepointRequest triggerFlinkHfSavepointRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(triggerFlinkHfSavepointRequest);

        var deploymentIdSegment = ApiRequest.EncodePathParam(
            "deployment_id",
            deploymentId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/flink-deployments/{deploymentIdSegment}/savepoints",
            "flink_savepoints.create_flink_deployment_savepoint"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(
            triggerFlinkHfSavepointRequest,
            HyperfluidJsonContext.Default.TriggerFlinkHfSavepointRequest
        );
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.FlinkHfSavepointResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteAsync(
        Guid savepointId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var savepointIdSegment = ApiRequest.EncodePathParam(
            "savepoint_id",
            savepointId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/flink-savepoints/{savepointIdSegment}",
            "flink_savepoints.delete"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }
}

/// <summary>A page of <see cref="FlinkSavepointsApi.ListFlinkDeploymentSavepointsAsync"/>: its <see cref="FlinkHfSavepointsPage"/> body,
/// whose properties it repeats, and the paging members.</summary>
public sealed class FlinkSavepointsListFlinkDeploymentSavepointsPage
    : Page<FlinkSavepointsListFlinkDeploymentSavepointsPage, FlinkHfSavepointsPage, FlinkHfSavepointResponse>
{
    /// <summary>A page of <paramref name="items"/> from <paramref name="body"/>, for fakes of the operation in tests.</summary>
    /// <param name="body">The decoded response body.</param>
    /// <param name="items">The items of the page.</param>
    /// <param name="next">Fetches the next page; <c>null</c> on the last page.</param>
    public FlinkSavepointsListFlinkDeploymentSavepointsPage(
        FlinkHfSavepointsPage body,
        IReadOnlyList<FlinkHfSavepointResponse> items,
        Func<CancellationToken, Task<FlinkSavepointsListFlinkDeploymentSavepointsPage>>? next = null
    )
        : base(body, items, next) { }

    /// <inheritdoc cref="FlinkHfSavepointsPage.Data"/>
    public IReadOnlyList<FlinkHfSavepointResponse> Data => Body.Data;

    /// <inheritdoc cref="FlinkHfSavepointsPage.Limit"/>
    public long Limit => Body.Limit;

    /// <inheritdoc cref="FlinkHfSavepointsPage.Page"/>
    public long Page => Body.Page;

    /// <inheritdoc cref="FlinkHfSavepointsPage.Total"/>
    public long Total => Body.Total;
}
