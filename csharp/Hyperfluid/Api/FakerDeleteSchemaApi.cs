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

/// <summary>The <c>faker_delete_schema</c> operations, as <see cref="IHyperfluidClient.FakerDeleteSchema"/> exposes them; mock it in tests.</summary>
public interface IFakerDeleteSchemaApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IFakerDeleteSchemaApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>DELETE /api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}</c>.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="schemaId">The <c>schema_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteDataContainerFakerSchemaAsync(
        Guid dataContainerId,
        Guid schemaId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>faker_delete_schema</c> operations, returning the status and headers of the response with its body.</summary>
public interface IFakerDeleteSchemaApiWithRawResponse
{
    /// <summary><see cref="IFakerDeleteSchemaApi.DeleteDataContainerFakerSchemaAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="schemaId">The <c>schema_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteDataContainerFakerSchemaAsync(
        Guid dataContainerId,
        Guid schemaId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>faker_delete_schema</c> operations. Get it from <see cref="HyperfluidClient.FakerDeleteSchema"/>.</summary>
public sealed partial class FakerDeleteSchemaApi : IFakerDeleteSchemaApi
{
    internal FakerDeleteSchemaApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IFakerDeleteSchemaApi.WithRawResponse"/>
    public FakerDeleteSchemaApiWithRawResponse WithRawResponse { get; }

    IFakerDeleteSchemaApiWithRawResponse IFakerDeleteSchemaApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public Task DeleteDataContainerFakerSchemaAsync(
        Guid dataContainerId,
        Guid schemaId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) =>
        WithRawResponse.DeleteDataContainerFakerSchemaAsync(
            dataContainerId,
            schemaId,
            requestOptions,
            cancellationToken
        );
}

/// <summary>The <c>faker_delete_schema</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class FakerDeleteSchemaApiWithRawResponse : IFakerDeleteSchemaApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal FakerDeleteSchemaApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteDataContainerFakerSchemaAsync(
        Guid dataContainerId,
        Guid schemaId,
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
        var schemaIdSegment = ApiRequest.EncodePathParam(
            "schema_id",
            schemaId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/data-containers/faker/{dataContainerIdSegment}/schemas/{schemaIdSegment}",
            "faker_delete_schema.delete_data_container_faker_schema"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }
}
