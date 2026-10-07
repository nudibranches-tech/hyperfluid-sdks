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

/// <summary>The <c>faker_get_field_types</c> operations, as <see cref="IHyperfluidClient.FakerGetFieldTypes"/> exposes them; mock it in tests.</summary>
public interface IFakerGetFieldTypesApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IFakerGetFieldTypesApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/data-containers/faker/field-types</c>.</summary>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<GetFakerFieldTypesResponse> ListDataContainersFakerFieldTypesAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>faker_get_field_types</c> operations, returning the status and headers of the response with its body.</summary>
public interface IFakerGetFieldTypesApiWithRawResponse
{
    /// <summary><see cref="IFakerGetFieldTypesApi.ListDataContainersFakerFieldTypesAsync"/>, with the status and headers of the response.</summary>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<GetFakerFieldTypesResponse>> ListDataContainersFakerFieldTypesAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>faker_get_field_types</c> operations. Get it from <see cref="HyperfluidClient.FakerGetFieldTypes"/>.</summary>
public sealed partial class FakerGetFieldTypesApi : IFakerGetFieldTypesApi
{
    internal FakerGetFieldTypesApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IFakerGetFieldTypesApi.WithRawResponse"/>
    public FakerGetFieldTypesApiWithRawResponse WithRawResponse { get; }

    IFakerGetFieldTypesApiWithRawResponse IFakerGetFieldTypesApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<GetFakerFieldTypesResponse> ListDataContainersFakerFieldTypesAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListDataContainersFakerFieldTypesAsync(requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>faker_get_field_types</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class FakerGetFieldTypesApiWithRawResponse : IFakerGetFieldTypesApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal FakerGetFieldTypesApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<GetFakerFieldTypesResponse>> ListDataContainersFakerFieldTypesAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var request = new ApiRequest(
            HttpMethod.Get,
            "/api/v1/data-containers/faker/field-types",
            "faker_get_field_types.list_data_containers_faker_field_types"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.GetFakerFieldTypesResponse,
            requestOptions,
            cancellationToken
        );
    }
}
