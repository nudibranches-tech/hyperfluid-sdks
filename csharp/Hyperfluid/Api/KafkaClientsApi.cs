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

/// <summary>The <c>kafka_clients</c> operations, as <see cref="IHyperfluidClient.KafkaClients"/> exposes them; mock it in tests.</summary>
public interface IKafkaClientsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IKafkaClientsApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>secret</c> operations.</summary>
    IKafkaClientsSecretApi Secret { get; }

    /// <summary>Calls <c>GET /api/v1/kafka-clients/{client_id}</c>.</summary>
    /// <param name="clientId">The <c>client_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<KafkaHfClientResponse> RetrieveAsync(
        Guid clientId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/v1/kafka-clients/{client_id}</c>.</summary>
    /// <param name="clientId">The <c>client_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteAsync(
        Guid clientId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>PATCH /api/v1/kafka-clients/{client_id}</c>.</summary>
    /// <param name="clientId">The <c>client_id</c> path parameter.</param>
    /// <param name="updateKafkaHfClientRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<KafkaHfClientResponse> UpdateAsync(
        Guid clientId,
        UpdateKafkaHfClientRequest updateKafkaHfClientRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/kafka-clients/{client_id}/connection-info</c>.</summary>
    /// <param name="clientId">The <c>client_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<KafkaClientConnectionInfo> RetrieveConnectionInfoAsync(
        Guid clientId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/kafka-services/{kafka_service_id}/clients</c>.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <returns>Awaited, the first <see cref="KafkaClientsListKafkaServiceClientsPage"/>; enumerated with <c>await foreach</c>,
    /// every item of every page, each page fetched as the enumeration reaches it.</returns>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    AsyncPager<KafkaClientsListKafkaServiceClientsPage, KafkaHfClientResponse> ListKafkaServiceClientsAsync(
        Guid kafkaServiceId,
        KafkaClientsListKafkaServiceClientsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/kafka-services/{kafka_service_id}/clients</c>.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="createKafkaHfClientRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<KafkaHfClientResponse> CreateKafkaServiceClientAsync(
        Guid kafkaServiceId,
        CreateKafkaHfClientRequest createKafkaHfClientRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>kafka_clients</c> operations, returning the status and headers of the response with its body.</summary>
public interface IKafkaClientsApiWithRawResponse
{
    /// <summary>The <c>secret</c> operations, returning the status and headers of the response with its body.</summary>
    IKafkaClientsSecretApiWithRawResponse Secret { get; }

    /// <summary><see cref="IKafkaClientsApi.RetrieveAsync"/>, with the status and headers of the response.</summary>
    /// <param name="clientId">The <c>client_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<KafkaHfClientResponse>> RetrieveAsync(
        Guid clientId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IKafkaClientsApi.DeleteAsync"/>, with the status and headers of the response.</summary>
    /// <param name="clientId">The <c>client_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteAsync(
        Guid clientId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IKafkaClientsApi.UpdateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="clientId">The <c>client_id</c> path parameter.</param>
    /// <param name="updateKafkaHfClientRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<KafkaHfClientResponse>> UpdateAsync(
        Guid clientId,
        UpdateKafkaHfClientRequest updateKafkaHfClientRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IKafkaClientsApi.RetrieveConnectionInfoAsync"/>, with the status and headers of the response.</summary>
    /// <param name="clientId">The <c>client_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<KafkaClientConnectionInfo>> RetrieveConnectionInfoAsync(
        Guid clientId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>The single request of a page of <see cref="IKafkaClientsApi.ListKafkaServiceClientsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<KafkaHfClientsPage>> ListKafkaServiceClientsAsync(
        Guid kafkaServiceId,
        KafkaClientsListKafkaServiceClientsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IKafkaClientsApi.CreateKafkaServiceClientAsync"/>, with the status and headers of the response.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="createKafkaHfClientRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<KafkaHfClientResponse>> CreateKafkaServiceClientAsync(
        Guid kafkaServiceId,
        CreateKafkaHfClientRequest createKafkaHfClientRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>kafka_clients</c> operations. Get it from <see cref="HyperfluidClient.KafkaClients"/>.</summary>
public sealed partial class KafkaClientsApi : IKafkaClientsApi
{
    internal KafkaClientsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        Secret = new(transport);
    }

    /// <inheritdoc cref="IKafkaClientsApi.WithRawResponse"/>
    public KafkaClientsApiWithRawResponse WithRawResponse { get; }

    IKafkaClientsApiWithRawResponse IKafkaClientsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="IKafkaClientsApi.Secret"/>
    public KafkaClientsSecretApi Secret { get; }

    IKafkaClientsSecretApi IKafkaClientsApi.Secret => Secret;

    /// <inheritdoc/>
    public async Task<KafkaHfClientResponse> RetrieveAsync(
        Guid clientId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveAsync(clientId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteAsync(
        Guid clientId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteAsync(clientId, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public async Task<KafkaHfClientResponse> UpdateAsync(
        Guid clientId,
        UpdateKafkaHfClientRequest updateKafkaHfClientRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateAsync(clientId, updateKafkaHfClientRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<KafkaClientConnectionInfo> RetrieveConnectionInfoAsync(
        Guid clientId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveConnectionInfoAsync(clientId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public AsyncPager<KafkaClientsListKafkaServiceClientsPage, KafkaHfClientResponse> ListKafkaServiceClientsAsync(
        Guid kafkaServiceId,
        KafkaClientsListKafkaServiceClientsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        return Paging.Numbered<KafkaClientsListKafkaServiceClientsPage, KafkaHfClientsPage, KafkaHfClientResponse>(
            options?.Page ?? 0,
            0,
            pages: true,
            (param, ct) =>
                WithRawResponse.ListKafkaServiceClientsAsync(
                    kafkaServiceId,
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
    public async Task<KafkaHfClientResponse> CreateKafkaServiceClientAsync(
        Guid kafkaServiceId,
        CreateKafkaHfClientRequest createKafkaHfClientRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateKafkaServiceClientAsync(
                kafkaServiceId,
                createKafkaHfClientRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>kafka_clients</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class KafkaClientsApiWithRawResponse : IKafkaClientsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal KafkaClientsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        Secret = new(transport);
    }

    /// <inheritdoc cref="IKafkaClientsApiWithRawResponse.Secret"/>
    public KafkaClientsSecretApiWithRawResponse Secret { get; }

    IKafkaClientsSecretApiWithRawResponse IKafkaClientsApiWithRawResponse.Secret => Secret;

    /// <inheritdoc/>
    public Task<ApiResponse<KafkaHfClientResponse>> RetrieveAsync(
        Guid clientId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var clientIdSegment = ApiRequest.EncodePathParam(
            "client_id",
            clientId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/kafka-clients/{clientIdSegment}",
            "kafka_clients.retrieve"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.KafkaHfClientResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteAsync(
        Guid clientId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var clientIdSegment = ApiRequest.EncodePathParam(
            "client_id",
            clientId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/kafka-clients/{clientIdSegment}",
            "kafka_clients.delete"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<KafkaHfClientResponse>> UpdateAsync(
        Guid clientId,
        UpdateKafkaHfClientRequest updateKafkaHfClientRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(updateKafkaHfClientRequest);

        var clientIdSegment = ApiRequest.EncodePathParam(
            "client_id",
            clientId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Patch,
            $"/api/v1/kafka-clients/{clientIdSegment}",
            "kafka_clients.update"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(updateKafkaHfClientRequest, HyperfluidJsonContext.Default.UpdateKafkaHfClientRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.KafkaHfClientResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<KafkaClientConnectionInfo>> RetrieveConnectionInfoAsync(
        Guid clientId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var clientIdSegment = ApiRequest.EncodePathParam(
            "client_id",
            clientId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/kafka-clients/{clientIdSegment}/connection-info",
            "kafka_clients.retrieve_connection_info"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.KafkaClientConnectionInfo,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<KafkaHfClientsPage>> ListKafkaServiceClientsAsync(
        Guid kafkaServiceId,
        KafkaClientsListKafkaServiceClientsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var kafkaServiceIdSegment = ApiRequest.EncodePathParam(
            "kafka_service_id",
            kafkaServiceId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/kafka-services/{kafkaServiceIdSegment}/clients",
            "kafka_clients.list_kafka_service_clients"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("page", options?.Page);
        request.AddQuery("limit", options?.Limit);
        request.AddQuery("search", options?.Search);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.KafkaHfClientsPage,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<KafkaHfClientResponse>> CreateKafkaServiceClientAsync(
        Guid kafkaServiceId,
        CreateKafkaHfClientRequest createKafkaHfClientRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createKafkaHfClientRequest);

        var kafkaServiceIdSegment = ApiRequest.EncodePathParam(
            "kafka_service_id",
            kafkaServiceId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/kafka-services/{kafkaServiceIdSegment}/clients",
            "kafka_clients.create_kafka_service_client"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(createKafkaHfClientRequest, HyperfluidJsonContext.Default.CreateKafkaHfClientRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.KafkaHfClientResponse,
            requestOptions,
            cancellationToken
        );
    }
}

/// <summary>A page of <see cref="KafkaClientsApi.ListKafkaServiceClientsAsync"/>: its <see cref="KafkaHfClientsPage"/> body,
/// whose properties it repeats, and the paging members.</summary>
public sealed class KafkaClientsListKafkaServiceClientsPage
    : Page<KafkaClientsListKafkaServiceClientsPage, KafkaHfClientsPage, KafkaHfClientResponse>
{
    /// <summary>A page of <paramref name="items"/> from <paramref name="body"/>, for fakes of the operation in tests.</summary>
    /// <param name="body">The decoded response body.</param>
    /// <param name="items">The items of the page.</param>
    /// <param name="next">Fetches the next page; <c>null</c> on the last page.</param>
    public KafkaClientsListKafkaServiceClientsPage(
        KafkaHfClientsPage body,
        IReadOnlyList<KafkaHfClientResponse> items,
        Func<CancellationToken, Task<KafkaClientsListKafkaServiceClientsPage>>? next = null
    )
        : base(body, items, next) { }

    /// <inheritdoc cref="KafkaHfClientsPage.Data"/>
    public IReadOnlyList<KafkaHfClientResponse> Data => Body.Data;

    /// <inheritdoc cref="KafkaHfClientsPage.Limit"/>
    public long Limit => Body.Limit;

    /// <inheritdoc cref="KafkaHfClientsPage.Page"/>
    public long Page => Body.Page;

    /// <inheritdoc cref="KafkaHfClientsPage.Total"/>
    public long Total => Body.Total;
}
