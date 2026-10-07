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

/// <summary>The <c>faker_delete_table_preview</c> operations, as <see cref="IHyperfluidClient.FakerDeleteTablePreview"/> exposes them; mock it in tests.</summary>
public interface IFakerDeleteTablePreviewApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IFakerDeleteTablePreviewApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/data-containers/faker/{data_container_id}/tables/{table_id}/delete-preview</c>.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="tableId">The <c>table_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<DeletePreviewResponse> DeletePreviewDataContainerFakerTableAsync(
        Guid dataContainerId,
        Guid tableId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>faker_delete_table_preview</c> operations, returning the status and headers of the response with its body.</summary>
public interface IFakerDeleteTablePreviewApiWithRawResponse
{
    /// <summary><see cref="IFakerDeleteTablePreviewApi.DeletePreviewDataContainerFakerTableAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="tableId">The <c>table_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<DeletePreviewResponse>> DeletePreviewDataContainerFakerTableAsync(
        Guid dataContainerId,
        Guid tableId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>faker_delete_table_preview</c> operations. Get it from <see cref="HyperfluidClient.FakerDeleteTablePreview"/>.</summary>
public sealed partial class FakerDeleteTablePreviewApi : IFakerDeleteTablePreviewApi
{
    internal FakerDeleteTablePreviewApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IFakerDeleteTablePreviewApi.WithRawResponse"/>
    public FakerDeleteTablePreviewApiWithRawResponse WithRawResponse { get; }

    IFakerDeleteTablePreviewApiWithRawResponse IFakerDeleteTablePreviewApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<DeletePreviewResponse> DeletePreviewDataContainerFakerTableAsync(
        Guid dataContainerId,
        Guid tableId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .DeletePreviewDataContainerFakerTableAsync(dataContainerId, tableId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>faker_delete_table_preview</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class FakerDeleteTablePreviewApiWithRawResponse : IFakerDeleteTablePreviewApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal FakerDeleteTablePreviewApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<DeletePreviewResponse>> DeletePreviewDataContainerFakerTableAsync(
        Guid dataContainerId,
        Guid tableId,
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
        var tableIdSegment = ApiRequest.EncodePathParam(
            "table_id",
            tableId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/data-containers/faker/{dataContainerIdSegment}/tables/{tableIdSegment}/delete-preview",
            "faker_delete_table_preview.delete_preview_data_container_faker_table"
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
