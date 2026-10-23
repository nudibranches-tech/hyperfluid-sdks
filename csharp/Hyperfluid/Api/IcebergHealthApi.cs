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

/// <summary>The <c>iceberg_health</c> operations, as <see cref="IHyperfluidClient.IcebergHealth"/> exposes them; mock it in tests.</summary>
public interface IIcebergHealthApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IIcebergHealthApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>scan</c> operations.</summary>
    IIcebergHealthScanApi Scan { get; }

    /// <summary>
    /// Every measured table in the catalog, graded, worst first.
    /// </summary>
    /// <remarks>
    /// Returns an empty report rather than a 404 for a catalog nobody has scanned:
    /// "no table has been measured yet" is a state the UI has a screen for, and it
    /// is the state every catalog starts in.
    /// </remarks>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<IcebergHealthReport> CheckHealthAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// One table's layout and grade, for its detail page.
    /// </summary>
    /// <remarks>
    /// <c>null</c> for a table nobody has measured — which is a different answer from
    /// "this table is fine", and the page says so.
    /// </remarks>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="schemaName">The <c>schema_name</c> path parameter.</param>
    /// <param name="tableName">The <c>table_name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <returns>The response body, or <c>null</c> when the response has none.</returns>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<IcebergTableHealth?> RetrieveDataContainerHealthTableAsync(
        Guid dataContainerId,
        string schemaName,
        string tableName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>iceberg_health</c> operations, returning the status and headers of the response with its body.</summary>
public interface IIcebergHealthApiWithRawResponse
{
    /// <summary>The <c>scan</c> operations, returning the status and headers of the response with its body.</summary>
    IIcebergHealthScanApiWithRawResponse Scan { get; }

    /// <summary><see cref="IIcebergHealthApi.CheckHealthAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<IcebergHealthReport>> CheckHealthAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IIcebergHealthApi.RetrieveDataContainerHealthTableAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="schemaName">The <c>schema_name</c> path parameter.</param>
    /// <param name="tableName">The <c>table_name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<IcebergTableHealth?>> RetrieveDataContainerHealthTableAsync(
        Guid dataContainerId,
        string schemaName,
        string tableName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>iceberg_health</c> operations. Get it from <see cref="HyperfluidClient.IcebergHealth"/>.</summary>
public sealed partial class IcebergHealthApi : IIcebergHealthApi
{
    internal IcebergHealthApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        Scan = new(transport);
    }

    /// <inheritdoc cref="IIcebergHealthApi.WithRawResponse"/>
    public IcebergHealthApiWithRawResponse WithRawResponse { get; }

    IIcebergHealthApiWithRawResponse IIcebergHealthApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="IIcebergHealthApi.Scan"/>
    public IcebergHealthScanApi Scan { get; }

    IIcebergHealthScanApi IIcebergHealthApi.Scan => Scan;

    /// <inheritdoc/>
    public async Task<IcebergHealthReport> CheckHealthAsync(
        Guid dataContainerId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CheckHealthAsync(dataContainerId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<IcebergTableHealth?> RetrieveDataContainerHealthTableAsync(
        Guid dataContainerId,
        string schemaName,
        string tableName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveDataContainerHealthTableAsync(
                dataContainerId,
                schemaName,
                tableName,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>iceberg_health</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class IcebergHealthApiWithRawResponse : IIcebergHealthApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal IcebergHealthApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        Scan = new(transport);
    }

    /// <inheritdoc cref="IIcebergHealthApiWithRawResponse.Scan"/>
    public IcebergHealthScanApiWithRawResponse Scan { get; }

    IIcebergHealthScanApiWithRawResponse IIcebergHealthApiWithRawResponse.Scan => Scan;

    /// <inheritdoc/>
    public Task<ApiResponse<IcebergHealthReport>> CheckHealthAsync(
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
            $"/api/v1/data-containers/{dataContainerIdSegment}/health",
            "iceberg_health.check_health"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.IcebergHealthReport,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<IcebergTableHealth?>> RetrieveDataContainerHealthTableAsync(
        Guid dataContainerId,
        string schemaName,
        string tableName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(schemaName);
        ArgumentException.ThrowIfNullOrEmpty(tableName);

        var dataContainerIdSegment = ApiRequest.EncodePathParam(
            "data_container_id",
            dataContainerId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/data-containers/{dataContainerIdSegment}/health/tables/{Uri.EscapeDataString(schemaName)}/{Uri.EscapeDataString(tableName)}",
            "iceberg_health.retrieve_data_container_health_table"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonOrDefaultAsync<IcebergTableHealth, IcebergTableHealth?>(
            request,
            HyperfluidJsonContext.Default.IcebergTableHealth,
            requestOptions,
            cancellationToken
        );
    }
}
