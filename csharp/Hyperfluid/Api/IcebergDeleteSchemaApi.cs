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

/// <summary>The <c>iceberg_delete_schema</c> operations, as <see cref="IHyperfluidClient.IcebergDeleteSchema"/> exposes them; mock it in tests.</summary>
public interface IIcebergDeleteSchemaApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IIcebergDeleteSchemaApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>DELETE /api/v1/data-containers/iceberg/{data_container_id}/schemas/{schema_name}</c>.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="schemaName">The <c>schema_name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteDataContainerIcebergSchemaAsync(
        Guid dataContainerId,
        string schemaName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>iceberg_delete_schema</c> operations, returning the status and headers of the response with its body.</summary>
public interface IIcebergDeleteSchemaApiWithRawResponse
{
    /// <summary><see cref="IIcebergDeleteSchemaApi.DeleteDataContainerIcebergSchemaAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="schemaName">The <c>schema_name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteDataContainerIcebergSchemaAsync(
        Guid dataContainerId,
        string schemaName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>iceberg_delete_schema</c> operations. Get it from <see cref="HyperfluidClient.IcebergDeleteSchema"/>.</summary>
public sealed partial class IcebergDeleteSchemaApi : IIcebergDeleteSchemaApi
{
    internal IcebergDeleteSchemaApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IIcebergDeleteSchemaApi.WithRawResponse"/>
    public IcebergDeleteSchemaApiWithRawResponse WithRawResponse { get; }

    IIcebergDeleteSchemaApiWithRawResponse IIcebergDeleteSchemaApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public Task DeleteDataContainerIcebergSchemaAsync(
        Guid dataContainerId,
        string schemaName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) =>
        WithRawResponse.DeleteDataContainerIcebergSchemaAsync(
            dataContainerId,
            schemaName,
            requestOptions,
            cancellationToken
        );
}

/// <summary>The <c>iceberg_delete_schema</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class IcebergDeleteSchemaApiWithRawResponse : IIcebergDeleteSchemaApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal IcebergDeleteSchemaApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteDataContainerIcebergSchemaAsync(
        Guid dataContainerId,
        string schemaName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(schemaName);

        var dataContainerIdSegment = ApiRequest.EncodePathParam(
            "data_container_id",
            dataContainerId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/data-containers/iceberg/{dataContainerIdSegment}/schemas/{Uri.EscapeDataString(schemaName)}",
            "iceberg_delete_schema.delete_data_container_iceberg_schema"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }
}
