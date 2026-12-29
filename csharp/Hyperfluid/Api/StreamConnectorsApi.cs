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

/// <summary>The <c>stream_connectors</c> operations, as <see cref="IHyperfluidClient.StreamConnectors"/> exposes them; mock it in tests.</summary>
public interface IStreamConnectorsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IStreamConnectorsApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/stream-connectors</c>.</summary>
    /// <param name="orgId">The <c>org_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <returns>Awaited, the first <see cref="StreamConnectorsListPage"/>; enumerated with <c>await foreach</c>,
    /// every item of every page, each page fetched as the enumeration reaches it.</returns>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    AsyncPager<StreamConnectorsListPage, StreamConnectorResponse> ListAsync(
        Guid orgId,
        Guid harborId,
        StreamConnectorsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/stream-connectors</c>.</summary>
    /// <param name="orgId">The <c>org_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="createStreamConnectorRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<StreamConnectorResponse> CreateAsync(
        Guid orgId,
        Guid harborId,
        CreateStreamConnectorRequest createStreamConnectorRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{org_id}/stream-connectors/catalog</c>.</summary>
    /// <param name="orgId">The <c>org_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<StreamConnectorKindResponse>> ListCatalogAsync(
        Guid orgId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/stream-connectors/{connector_id}</c>.</summary>
    /// <param name="connectorId">The <c>connector_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<StreamConnectorResponse> RetrieveAsync(
        Guid connectorId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/v1/stream-connectors/{connector_id}</c>.</summary>
    /// <param name="connectorId">The <c>connector_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteAsync(
        Guid connectorId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>PATCH /api/v1/stream-connectors/{connector_id}</c>.</summary>
    /// <param name="connectorId">The <c>connector_id</c> path parameter.</param>
    /// <param name="updateStreamConnectorRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<StreamConnectorResponse> UpdateAsync(
        Guid connectorId,
        UpdateStreamConnectorRequest updateStreamConnectorRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/stream-connectors/{connector_id}/actions</c>.</summary>
    /// <param name="connectorId">The <c>connector_id</c> path parameter.</param>
    /// <param name="streamConnectorActionRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<StreamConnectorResponse> CreateActionAsync(
        Guid connectorId,
        StreamConnectorActionRequest streamConnectorActionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>stream_connectors</c> operations, returning the status and headers of the response with its body.</summary>
public interface IStreamConnectorsApiWithRawResponse
{
    /// <summary>The single request of a page of <see cref="IStreamConnectorsApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="orgId">The <c>org_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<StreamConnectorsPage>> ListAsync(
        Guid orgId,
        Guid harborId,
        StreamConnectorsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IStreamConnectorsApi.CreateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="orgId">The <c>org_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="createStreamConnectorRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<StreamConnectorResponse>> CreateAsync(
        Guid orgId,
        Guid harborId,
        CreateStreamConnectorRequest createStreamConnectorRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IStreamConnectorsApi.ListCatalogAsync"/>, with the status and headers of the response.</summary>
    /// <param name="orgId">The <c>org_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<StreamConnectorKindResponse>>> ListCatalogAsync(
        Guid orgId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IStreamConnectorsApi.RetrieveAsync"/>, with the status and headers of the response.</summary>
    /// <param name="connectorId">The <c>connector_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<StreamConnectorResponse>> RetrieveAsync(
        Guid connectorId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IStreamConnectorsApi.DeleteAsync"/>, with the status and headers of the response.</summary>
    /// <param name="connectorId">The <c>connector_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteAsync(
        Guid connectorId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IStreamConnectorsApi.UpdateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="connectorId">The <c>connector_id</c> path parameter.</param>
    /// <param name="updateStreamConnectorRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<StreamConnectorResponse>> UpdateAsync(
        Guid connectorId,
        UpdateStreamConnectorRequest updateStreamConnectorRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IStreamConnectorsApi.CreateActionAsync"/>, with the status and headers of the response.</summary>
    /// <param name="connectorId">The <c>connector_id</c> path parameter.</param>
    /// <param name="streamConnectorActionRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<StreamConnectorResponse>> CreateActionAsync(
        Guid connectorId,
        StreamConnectorActionRequest streamConnectorActionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>stream_connectors</c> operations. Get it from <see cref="HyperfluidClient.StreamConnectors"/>.</summary>
public sealed partial class StreamConnectorsApi : IStreamConnectorsApi
{
    internal StreamConnectorsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IStreamConnectorsApi.WithRawResponse"/>
    public StreamConnectorsApiWithRawResponse WithRawResponse { get; }

    IStreamConnectorsApiWithRawResponse IStreamConnectorsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public AsyncPager<StreamConnectorsListPage, StreamConnectorResponse> ListAsync(
        Guid orgId,
        Guid harborId,
        StreamConnectorsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        return Paging.Numbered<StreamConnectorsListPage, StreamConnectorsPage, StreamConnectorResponse>(
            options?.Page ?? 0,
            0,
            pages: true,
            (param, ct) =>
                WithRawResponse.ListAsync(
                    orgId,
                    harborId,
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
    public async Task<StreamConnectorResponse> CreateAsync(
        Guid orgId,
        Guid harborId,
        CreateStreamConnectorRequest createStreamConnectorRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateAsync(orgId, harborId, createStreamConnectorRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<List<StreamConnectorKindResponse>> ListCatalogAsync(
        Guid orgId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListCatalogAsync(orgId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<StreamConnectorResponse> RetrieveAsync(
        Guid connectorId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveAsync(connectorId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteAsync(
        Guid connectorId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteAsync(connectorId, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public async Task<StreamConnectorResponse> UpdateAsync(
        Guid connectorId,
        UpdateStreamConnectorRequest updateStreamConnectorRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateAsync(connectorId, updateStreamConnectorRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<StreamConnectorResponse> CreateActionAsync(
        Guid connectorId,
        StreamConnectorActionRequest streamConnectorActionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateActionAsync(connectorId, streamConnectorActionRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>stream_connectors</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class StreamConnectorsApiWithRawResponse : IStreamConnectorsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal StreamConnectorsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<StreamConnectorsPage>> ListAsync(
        Guid orgId,
        Guid harborId,
        StreamConnectorsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var orgIdSegment = ApiRequest.EncodePathParam(
            "org_id",
            orgId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{orgIdSegment}/harbors/{harborIdSegment}/stream-connectors",
            "stream_connectors.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("page", options?.Page);
        request.AddQuery("limit", options?.Limit);
        request.AddQuery("kafka_service_id", options?.KafkaServiceId);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.StreamConnectorsPage,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<StreamConnectorResponse>> CreateAsync(
        Guid orgId,
        Guid harborId,
        CreateStreamConnectorRequest createStreamConnectorRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createStreamConnectorRequest);

        var orgIdSegment = ApiRequest.EncodePathParam(
            "org_id",
            orgId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{orgIdSegment}/harbors/{harborIdSegment}/stream-connectors",
            "stream_connectors.create"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(createStreamConnectorRequest, HyperfluidJsonContext.Default.CreateStreamConnectorRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.StreamConnectorResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<StreamConnectorKindResponse>>> ListCatalogAsync(
        Guid orgId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var orgIdSegment = ApiRequest.EncodePathParam(
            "org_id",
            orgId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{orgIdSegment}/stream-connectors/catalog",
            "stream_connectors.list_catalog"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListStreamConnectorKindResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<StreamConnectorResponse>> RetrieveAsync(
        Guid connectorId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var connectorIdSegment = ApiRequest.EncodePathParam(
            "connector_id",
            connectorId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/stream-connectors/{connectorIdSegment}",
            "stream_connectors.retrieve"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.StreamConnectorResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteAsync(
        Guid connectorId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var connectorIdSegment = ApiRequest.EncodePathParam(
            "connector_id",
            connectorId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/stream-connectors/{connectorIdSegment}",
            "stream_connectors.delete"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<StreamConnectorResponse>> UpdateAsync(
        Guid connectorId,
        UpdateStreamConnectorRequest updateStreamConnectorRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(updateStreamConnectorRequest);

        var connectorIdSegment = ApiRequest.EncodePathParam(
            "connector_id",
            connectorId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Patch,
            $"/api/v1/stream-connectors/{connectorIdSegment}",
            "stream_connectors.update"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(updateStreamConnectorRequest, HyperfluidJsonContext.Default.UpdateStreamConnectorRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.StreamConnectorResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<StreamConnectorResponse>> CreateActionAsync(
        Guid connectorId,
        StreamConnectorActionRequest streamConnectorActionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(streamConnectorActionRequest);

        var connectorIdSegment = ApiRequest.EncodePathParam(
            "connector_id",
            connectorId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/stream-connectors/{connectorIdSegment}/actions",
            "stream_connectors.create_action"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(streamConnectorActionRequest, HyperfluidJsonContext.Default.StreamConnectorActionRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.StreamConnectorResponse,
            requestOptions,
            cancellationToken
        );
    }
}

/// <summary>A page of <see cref="StreamConnectorsApi.ListAsync"/>: its <see cref="StreamConnectorsPage"/> body,
/// whose properties it repeats, and the paging members.</summary>
public sealed class StreamConnectorsListPage
    : Page<StreamConnectorsListPage, StreamConnectorsPage, StreamConnectorResponse>
{
    /// <summary>A page of <paramref name="items"/> from <paramref name="body"/>, for fakes of the operation in tests.</summary>
    /// <param name="body">The decoded response body.</param>
    /// <param name="items">The items of the page.</param>
    /// <param name="next">Fetches the next page; <c>null</c> on the last page.</param>
    public StreamConnectorsListPage(
        StreamConnectorsPage body,
        IReadOnlyList<StreamConnectorResponse> items,
        Func<CancellationToken, Task<StreamConnectorsListPage>>? next = null
    )
        : base(body, items, next) { }

    /// <inheritdoc cref="StreamConnectorsPage.Data"/>
    public IReadOnlyList<StreamConnectorResponse> Data => Body.Data;

    /// <inheritdoc cref="StreamConnectorsPage.Limit"/>
    public long Limit => Body.Limit;

    /// <inheritdoc cref="StreamConnectorsPage.Page"/>
    public long Page => Body.Page;

    /// <inheritdoc cref="StreamConnectorsPage.Total"/>
    public long Total => Body.Total;
}
