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

/// <summary>The <c>iceberg_create_schema</c> operations, as <see cref="IHyperfluidClient.IcebergCreateSchema"/> exposes them; mock it in tests.</summary>
public interface IIcebergCreateSchemaApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IIcebergCreateSchemaApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>POST /api/v1/data-containers/iceberg/{data_container_id}/schemas</c>.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="createMedallionSchemaRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<IcebergSchemaMetadata> CreateDataContainerIcebergSchemaAsync(
        Guid dataContainerId,
        CreateMedallionSchemaRequest createMedallionSchemaRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>iceberg_create_schema</c> operations, returning the status and headers of the response with its body.</summary>
public interface IIcebergCreateSchemaApiWithRawResponse
{
    /// <summary><see cref="IIcebergCreateSchemaApi.CreateDataContainerIcebergSchemaAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="createMedallionSchemaRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<IcebergSchemaMetadata>> CreateDataContainerIcebergSchemaAsync(
        Guid dataContainerId,
        CreateMedallionSchemaRequest createMedallionSchemaRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>iceberg_create_schema</c> operations. Get it from <see cref="HyperfluidClient.IcebergCreateSchema"/>.</summary>
public sealed partial class IcebergCreateSchemaApi : IIcebergCreateSchemaApi
{
    internal IcebergCreateSchemaApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IIcebergCreateSchemaApi.WithRawResponse"/>
    public IcebergCreateSchemaApiWithRawResponse WithRawResponse { get; }

    IIcebergCreateSchemaApiWithRawResponse IIcebergCreateSchemaApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<IcebergSchemaMetadata> CreateDataContainerIcebergSchemaAsync(
        Guid dataContainerId,
        CreateMedallionSchemaRequest createMedallionSchemaRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateDataContainerIcebergSchemaAsync(
                dataContainerId,
                createMedallionSchemaRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>iceberg_create_schema</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class IcebergCreateSchemaApiWithRawResponse : IIcebergCreateSchemaApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal IcebergCreateSchemaApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<IcebergSchemaMetadata>> CreateDataContainerIcebergSchemaAsync(
        Guid dataContainerId,
        CreateMedallionSchemaRequest createMedallionSchemaRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createMedallionSchemaRequest);

        var dataContainerIdSegment = ApiRequest.EncodePathParam(
            "data_container_id",
            dataContainerId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/data-containers/iceberg/{dataContainerIdSegment}/schemas",
            "iceberg_create_schema.create_data_container_iceberg_schema"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(createMedallionSchemaRequest, HyperfluidJsonContext.Default.CreateMedallionSchemaRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.IcebergSchemaMetadata,
            requestOptions,
            cancellationToken
        );
    }
}
