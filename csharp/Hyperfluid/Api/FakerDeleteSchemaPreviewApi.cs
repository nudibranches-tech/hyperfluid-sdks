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

/// <summary>The <c>faker_delete_schema_preview</c> operations, as <see cref="IHyperfluidClient.FakerDeleteSchemaPreview"/> exposes them; mock it in tests.</summary>
public interface IFakerDeleteSchemaPreviewApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IFakerDeleteSchemaPreviewApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}/delete-preview</c>.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="schemaId">The <c>schema_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<DeletePreviewResponse> DeletePreviewDataContainerFakerSchemaAsync(
        Guid dataContainerId,
        Guid schemaId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>faker_delete_schema_preview</c> operations, returning the status and headers of the response with its body.</summary>
public interface IFakerDeleteSchemaPreviewApiWithRawResponse
{
    /// <summary><see cref="IFakerDeleteSchemaPreviewApi.DeletePreviewDataContainerFakerSchemaAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="schemaId">The <c>schema_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<DeletePreviewResponse>> DeletePreviewDataContainerFakerSchemaAsync(
        Guid dataContainerId,
        Guid schemaId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>faker_delete_schema_preview</c> operations. Get it from <see cref="HyperfluidClient.FakerDeleteSchemaPreview"/>.</summary>
public sealed partial class FakerDeleteSchemaPreviewApi : IFakerDeleteSchemaPreviewApi
{
    internal FakerDeleteSchemaPreviewApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IFakerDeleteSchemaPreviewApi.WithRawResponse"/>
    public FakerDeleteSchemaPreviewApiWithRawResponse WithRawResponse { get; }

    IFakerDeleteSchemaPreviewApiWithRawResponse IFakerDeleteSchemaPreviewApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<DeletePreviewResponse> DeletePreviewDataContainerFakerSchemaAsync(
        Guid dataContainerId,
        Guid schemaId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .DeletePreviewDataContainerFakerSchemaAsync(dataContainerId, schemaId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>faker_delete_schema_preview</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class FakerDeleteSchemaPreviewApiWithRawResponse : IFakerDeleteSchemaPreviewApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal FakerDeleteSchemaPreviewApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<DeletePreviewResponse>> DeletePreviewDataContainerFakerSchemaAsync(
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
            HttpMethod.Get,
            $"/api/v1/data-containers/faker/{dataContainerIdSegment}/schemas/{schemaIdSegment}/delete-preview",
            "faker_delete_schema_preview.delete_preview_data_container_faker_schema"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.DeletePreviewResponse,
            requestOptions,
            cancellationToken
        );
    }
}
