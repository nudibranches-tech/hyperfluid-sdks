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

/// <summary>The <c>iceberg_health.scan</c> operations, as <see cref="IIcebergHealthApi.Scan"/> exposes them; mock it in tests.</summary>
public interface IIcebergHealthScanApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IIcebergHealthScanApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// Measure every table in the catalog, now.
    /// </summary>
    /// <remarks>
    /// <para>
    /// Returns as soon as the scan row exists rather than when the walk finishes,
    /// because a catalog of a few thousand tables takes minutes and a request that
    /// blocks for minutes reads as a hung page. Poll <c>GET …/health/scan</c> for
    /// progress.
    /// </para>
    /// <para>
    /// The sweep runs with the DATA DOCK's introspection service account, not the
    /// caller's token. Who may ask for a sweep is settled by the route guard above;
    /// what a sweep may then read is a separate question, and the caller's bearer is
    /// the wrong answer to it — it expires in minutes while a sweep is budgeted for
    /// twenty, so a sweep of any catalog slow enough to matter would lose its
    /// credentials halfway and report the remainder as unmeasurable. It is also the
    /// identity the maintenance runner already writes health rows with, so the two
    /// now describe one catalog instead of two overlapping subsets of it.
    /// </para>
    /// </remarks>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<StartHealthScanResponse> CreateAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// The catalog's most recent sweep, running or finished.
    /// </summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <returns>The response body, or <c>null</c> when the response has none.</returns>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<IcebergHealthScan?> RetrieveLatestAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>iceberg_health.scan</c> operations, returning the status and headers of the response with its body.</summary>
public interface IIcebergHealthScanApiWithRawResponse
{
    /// <summary><see cref="IIcebergHealthScanApi.CreateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<StartHealthScanResponse>> CreateAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IIcebergHealthScanApi.RetrieveLatestAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<IcebergHealthScan?>> RetrieveLatestAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>iceberg_health.scan</c> operations. Get it from <see cref="IcebergHealthApi.Scan"/>.</summary>
public sealed partial class IcebergHealthScanApi : IIcebergHealthScanApi
{
    internal IcebergHealthScanApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IIcebergHealthScanApi.WithRawResponse"/>
    public IcebergHealthScanApiWithRawResponse WithRawResponse { get; }

    IIcebergHealthScanApiWithRawResponse IIcebergHealthScanApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<StartHealthScanResponse> CreateAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateAsync(dataContainerId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<IcebergHealthScan?> RetrieveLatestAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveLatestAsync(dataContainerId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>iceberg_health.scan</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class IcebergHealthScanApiWithRawResponse : IIcebergHealthScanApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal IcebergHealthScanApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<StartHealthScanResponse>> CreateAsync(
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
            $"/api/v1/data-containers/{dataContainerIdSegment}/health/scan",
            "iceberg_health_scan_api.create"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.StartHealthScanResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<IcebergHealthScan?>> RetrieveLatestAsync(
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
            $"/api/v1/data-containers/{dataContainerIdSegment}/health/scan/latest",
            "iceberg_health_scan_api.retrieve_latest"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonOrDefaultAsync<IcebergHealthScan, IcebergHealthScan?>(
            request,
            HyperfluidJsonContext.Default.IcebergHealthScan,
            requestOptions,
            cancellationToken
        );
    }
}
