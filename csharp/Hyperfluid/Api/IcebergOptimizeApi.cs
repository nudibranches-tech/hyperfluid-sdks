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

/// <summary>The <c>iceberg_optimize</c> operations, as <see cref="IHyperfluidClient.IcebergOptimize"/> exposes them; mock it in tests.</summary>
public interface IIcebergOptimizeApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IIcebergOptimizeApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>runs</c> operations.</summary>
    IIcebergOptimizeRunsApi Runs { get; }

    /// <summary>Calls <c>GET /api/v1/data-containers/{data_container_id}/optimize</c>.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<IcebergOptimizeConfig> RetrieveDataContainerOptimizeAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>PUT /api/v1/data-containers/{data_container_id}/optimize</c>.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="upsertOptimizeConfigRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<IcebergOptimizeConfig> UpdateDataContainerOptimizeAsync(
        Guid dataContainerId,
        UpsertOptimizeConfigRequest upsertOptimizeConfigRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/v1/data-containers/{data_container_id}/optimize</c>.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteDataContainerOptimizeAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/data-containers/{data_container_id}/optimize/history</c>.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <returns>Awaited, the first <see cref="IcebergOptimizeListDataContainerOptimizeHistoryPage"/>; enumerated with <c>await foreach</c>,
    /// every item of every page, each page fetched as the enumeration reaches it.</returns>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    AsyncPager<
        IcebergOptimizeListDataContainerOptimizeHistoryPage,
        IcebergOptimizeRun
    > ListDataContainerOptimizeHistoryAsync(
        Guid dataContainerId,
        IcebergOptimizeListDataContainerOptimizeHistoryOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Rolling outcome of this catalog's maintenance.
    /// </summary>
    /// <remarks>
    /// Read from the runs the console recorded, not from the metrics store: the
    /// runner is a batch pod that is gone by the time anyone looks, so what it did
    /// is reported to us and kept rather than scraped.
    /// </remarks>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<IcebergOptimizeSummary> RetrieveDataContainerOptimizeSummaryAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/data-containers/{data_container_id}/optimize/trigger</c>.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<IcebergOptimizeRun> OptimizeTriggerDataContainerAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>iceberg_optimize</c> operations, returning the status and headers of the response with its body.</summary>
public interface IIcebergOptimizeApiWithRawResponse
{
    /// <summary>The <c>runs</c> operations, returning the status and headers of the response with its body.</summary>
    IIcebergOptimizeRunsApiWithRawResponse Runs { get; }

    /// <summary><see cref="IIcebergOptimizeApi.RetrieveDataContainerOptimizeAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<IcebergOptimizeConfig>> RetrieveDataContainerOptimizeAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IIcebergOptimizeApi.UpdateDataContainerOptimizeAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="upsertOptimizeConfigRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<IcebergOptimizeConfig>> UpdateDataContainerOptimizeAsync(
        Guid dataContainerId,
        UpsertOptimizeConfigRequest upsertOptimizeConfigRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IIcebergOptimizeApi.DeleteDataContainerOptimizeAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteDataContainerOptimizeAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>The single request of a page of <see cref="IIcebergOptimizeApi.ListDataContainerOptimizeHistoryAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<IcebergOptimizeRunsPage>> ListDataContainerOptimizeHistoryAsync(
        Guid dataContainerId,
        IcebergOptimizeListDataContainerOptimizeHistoryOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IIcebergOptimizeApi.RetrieveDataContainerOptimizeSummaryAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<IcebergOptimizeSummary>> RetrieveDataContainerOptimizeSummaryAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IIcebergOptimizeApi.OptimizeTriggerDataContainerAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<IcebergOptimizeRun>> OptimizeTriggerDataContainerAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>iceberg_optimize</c> operations. Get it from <see cref="HyperfluidClient.IcebergOptimize"/>.</summary>
public sealed partial class IcebergOptimizeApi : IIcebergOptimizeApi
{
    internal IcebergOptimizeApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        Runs = new(transport);
    }

    /// <inheritdoc cref="IIcebergOptimizeApi.WithRawResponse"/>
    public IcebergOptimizeApiWithRawResponse WithRawResponse { get; }

    IIcebergOptimizeApiWithRawResponse IIcebergOptimizeApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="IIcebergOptimizeApi.Runs"/>
    public IcebergOptimizeRunsApi Runs { get; }

    IIcebergOptimizeRunsApi IIcebergOptimizeApi.Runs => Runs;

    /// <inheritdoc/>
    public async Task<IcebergOptimizeConfig> RetrieveDataContainerOptimizeAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveDataContainerOptimizeAsync(dataContainerId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<IcebergOptimizeConfig> UpdateDataContainerOptimizeAsync(
        Guid dataContainerId,
        UpsertOptimizeConfigRequest upsertOptimizeConfigRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateDataContainerOptimizeAsync(
                dataContainerId,
                upsertOptimizeConfigRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteDataContainerOptimizeAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteDataContainerOptimizeAsync(dataContainerId, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public AsyncPager<
        IcebergOptimizeListDataContainerOptimizeHistoryPage,
        IcebergOptimizeRun
    > ListDataContainerOptimizeHistoryAsync(
        Guid dataContainerId,
        IcebergOptimizeListDataContainerOptimizeHistoryOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        return Paging.Numbered<
            IcebergOptimizeListDataContainerOptimizeHistoryPage,
            IcebergOptimizeRunsPage,
            IcebergOptimizeRun
        >(
            options?.Page ?? 0,
            0,
            pages: true,
            (param, ct) =>
                WithRawResponse.ListDataContainerOptimizeHistoryAsync(
                    dataContainerId,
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
    public async Task<IcebergOptimizeSummary> RetrieveDataContainerOptimizeSummaryAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveDataContainerOptimizeSummaryAsync(dataContainerId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<IcebergOptimizeRun> OptimizeTriggerDataContainerAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .OptimizeTriggerDataContainerAsync(dataContainerId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>iceberg_optimize</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class IcebergOptimizeApiWithRawResponse : IIcebergOptimizeApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal IcebergOptimizeApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        Runs = new(transport);
    }

    /// <inheritdoc cref="IIcebergOptimizeApiWithRawResponse.Runs"/>
    public IcebergOptimizeRunsApiWithRawResponse Runs { get; }

    IIcebergOptimizeRunsApiWithRawResponse IIcebergOptimizeApiWithRawResponse.Runs => Runs;

    /// <inheritdoc/>
    public Task<ApiResponse<IcebergOptimizeConfig>> RetrieveDataContainerOptimizeAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var dataContainerIdSegment = ApiRequest.EncodePathParam(
            "data_container_id",
            dataContainerId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/data-containers/{dataContainerIdSegment}/optimize",
            "iceberg_optimize.retrieve_data_container_optimize"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.IcebergOptimizeConfig,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<IcebergOptimizeConfig>> UpdateDataContainerOptimizeAsync(
        Guid dataContainerId,
        UpsertOptimizeConfigRequest upsertOptimizeConfigRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(upsertOptimizeConfigRequest);

        var dataContainerIdSegment = ApiRequest.EncodePathParam(
            "data_container_id",
            dataContainerId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Put,
            $"/api/v1/data-containers/{dataContainerIdSegment}/optimize",
            "iceberg_optimize.update_data_container_optimize"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(upsertOptimizeConfigRequest, HyperfluidJsonContext.Default.UpsertOptimizeConfigRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.IcebergOptimizeConfig,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteDataContainerOptimizeAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var dataContainerIdSegment = ApiRequest.EncodePathParam(
            "data_container_id",
            dataContainerId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/data-containers/{dataContainerIdSegment}/optimize",
            "iceberg_optimize.delete_data_container_optimize"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<IcebergOptimizeRunsPage>> ListDataContainerOptimizeHistoryAsync(
        Guid dataContainerId,
        IcebergOptimizeListDataContainerOptimizeHistoryOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var dataContainerIdSegment = ApiRequest.EncodePathParam(
            "data_container_id",
            dataContainerId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/data-containers/{dataContainerIdSegment}/optimize/history",
            "iceberg_optimize.list_data_container_optimize_history"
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
            HyperfluidJsonContext.Default.IcebergOptimizeRunsPage,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<IcebergOptimizeSummary>> RetrieveDataContainerOptimizeSummaryAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var dataContainerIdSegment = ApiRequest.EncodePathParam(
            "data_container_id",
            dataContainerId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/data-containers/{dataContainerIdSegment}/optimize/summary",
            "iceberg_optimize.retrieve_data_container_optimize_summary"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.IcebergOptimizeSummary,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<IcebergOptimizeRun>> OptimizeTriggerDataContainerAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var dataContainerIdSegment = ApiRequest.EncodePathParam(
            "data_container_id",
            dataContainerId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/data-containers/{dataContainerIdSegment}/optimize/trigger",
            "iceberg_optimize.optimize_trigger_data_container"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.IcebergOptimizeRun,
            requestOptions,
            cancellationToken
        );
    }
}

/// <summary>A page of <see cref="IcebergOptimizeApi.ListDataContainerOptimizeHistoryAsync"/>: its <see cref="IcebergOptimizeRunsPage"/> body,
/// whose properties it repeats, and the paging members.</summary>
public sealed class IcebergOptimizeListDataContainerOptimizeHistoryPage
    : Page<IcebergOptimizeListDataContainerOptimizeHistoryPage, IcebergOptimizeRunsPage, IcebergOptimizeRun>
{
    /// <summary>A page of <paramref name="items"/> from <paramref name="body"/>, for fakes of the operation in tests.</summary>
    /// <param name="body">The decoded response body.</param>
    /// <param name="items">The items of the page.</param>
    /// <param name="next">Fetches the next page; <c>null</c> on the last page.</param>
    public IcebergOptimizeListDataContainerOptimizeHistoryPage(
        IcebergOptimizeRunsPage body,
        IReadOnlyList<IcebergOptimizeRun> items,
        Func<CancellationToken, Task<IcebergOptimizeListDataContainerOptimizeHistoryPage>>? next = null
    )
        : base(body, items, next) { }

    /// <inheritdoc cref="IcebergOptimizeRunsPage.Data"/>
    public IReadOnlyList<IcebergOptimizeRun> Data => Body.Data;

    /// <inheritdoc cref="IcebergOptimizeRunsPage.Limit"/>
    public long Limit => Body.Limit;

    /// <inheritdoc cref="IcebergOptimizeRunsPage.Page"/>
    public long Page => Body.Page;

    /// <inheritdoc cref="IcebergOptimizeRunsPage.Total"/>
    public long Total => Body.Total;
}
