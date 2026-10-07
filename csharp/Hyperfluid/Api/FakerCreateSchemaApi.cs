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

/// <summary>The <c>faker_create_schema</c> operations, as <see cref="IHyperfluidClient.FakerCreateSchema"/> exposes them; mock it in tests.</summary>
public interface IFakerCreateSchemaApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IFakerCreateSchemaApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>POST /api/v1/data-containers/faker/{data_container_id}/schemas</c>.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="createFakerSchemaRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<FakerSchemaOverview> CreateDataContainerFakerSchemaAsync(
        Guid dataContainerId,
        CreateFakerSchemaRequest createFakerSchemaRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>faker_create_schema</c> operations, returning the status and headers of the response with its body.</summary>
public interface IFakerCreateSchemaApiWithRawResponse
{
    /// <summary><see cref="IFakerCreateSchemaApi.CreateDataContainerFakerSchemaAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataContainerId">The <c>data_container_id</c> path parameter.</param>
    /// <param name="createFakerSchemaRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<FakerSchemaOverview>> CreateDataContainerFakerSchemaAsync(
        Guid dataContainerId,
        CreateFakerSchemaRequest createFakerSchemaRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>faker_create_schema</c> operations. Get it from <see cref="HyperfluidClient.FakerCreateSchema"/>.</summary>
public sealed partial class FakerCreateSchemaApi : IFakerCreateSchemaApi
{
    internal FakerCreateSchemaApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IFakerCreateSchemaApi.WithRawResponse"/>
    public FakerCreateSchemaApiWithRawResponse WithRawResponse { get; }

    IFakerCreateSchemaApiWithRawResponse IFakerCreateSchemaApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<FakerSchemaOverview> CreateDataContainerFakerSchemaAsync(
        Guid dataContainerId,
        CreateFakerSchemaRequest createFakerSchemaRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateDataContainerFakerSchemaAsync(
                dataContainerId,
                createFakerSchemaRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>faker_create_schema</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class FakerCreateSchemaApiWithRawResponse : IFakerCreateSchemaApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal FakerCreateSchemaApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<FakerSchemaOverview>> CreateDataContainerFakerSchemaAsync(
        Guid dataContainerId,
        CreateFakerSchemaRequest createFakerSchemaRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createFakerSchemaRequest);

        var dataContainerIdSegment = ApiRequest.EncodePathParam(
            "data_container_id",
            dataContainerId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/data-containers/faker/{dataContainerIdSegment}/schemas",
            "faker_create_schema.create_data_container_faker_schema"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(createFakerSchemaRequest, HyperfluidJsonContext.Default.CreateFakerSchemaRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.FakerSchemaOverview,
            requestOptions,
            cancellationToken
        );
    }
}
