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

/// <summary>The <c>kafka_accesses</c> operations, as <see cref="IHyperfluidClient.KafkaAccesses"/> exposes them; mock it in tests.</summary>
public interface IKafkaAccessesApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IKafkaAccessesApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/kafka-accesses/{access_id}</c>.</summary>
    /// <param name="accessId">The <c>access_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<KafkaHfAccessResponse> RetrieveAsync(
        Guid accessId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/v1/kafka-accesses/{access_id}</c>.</summary>
    /// <param name="accessId">The <c>access_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteAsync(
        Guid accessId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>PATCH /api/v1/kafka-accesses/{access_id}</c>.</summary>
    /// <param name="accessId">The <c>access_id</c> path parameter.</param>
    /// <param name="updateKafkaHfAccessRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<KafkaHfAccessResponse> UpdateAsync(
        Guid accessId,
        UpdateKafkaHfAccessRequest updateKafkaHfAccessRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/kafka-services/{kafka_service_id}/accesses</c>.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <returns>Awaited, the first <see cref="KafkaAccessesListKafkaServiceAccessesPage"/>; enumerated with <c>await foreach</c>,
    /// every item of every page, each page fetched as the enumeration reaches it.</returns>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    AsyncPager<KafkaAccessesListKafkaServiceAccessesPage, KafkaHfAccessResponse> ListKafkaServiceAccessesAsync(
        Guid kafkaServiceId,
        KafkaAccessesListKafkaServiceAccessesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/kafka-services/{kafka_service_id}/accesses</c>.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="createKafkaHfAccessRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<KafkaHfAccessResponse> CreateKafkaServiceAccessAsync(
        Guid kafkaServiceId,
        CreateKafkaHfAccessRequest createKafkaHfAccessRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>kafka_accesses</c> operations, returning the status and headers of the response with its body.</summary>
public interface IKafkaAccessesApiWithRawResponse
{
    /// <summary><see cref="IKafkaAccessesApi.RetrieveAsync"/>, with the status and headers of the response.</summary>
    /// <param name="accessId">The <c>access_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<KafkaHfAccessResponse>> RetrieveAsync(
        Guid accessId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IKafkaAccessesApi.DeleteAsync"/>, with the status and headers of the response.</summary>
    /// <param name="accessId">The <c>access_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteAsync(
        Guid accessId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IKafkaAccessesApi.UpdateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="accessId">The <c>access_id</c> path parameter.</param>
    /// <param name="updateKafkaHfAccessRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<KafkaHfAccessResponse>> UpdateAsync(
        Guid accessId,
        UpdateKafkaHfAccessRequest updateKafkaHfAccessRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>The single request of a page of <see cref="IKafkaAccessesApi.ListKafkaServiceAccessesAsync"/>, with the status and headers of the response.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<KafkaHfAccessesPage>> ListKafkaServiceAccessesAsync(
        Guid kafkaServiceId,
        KafkaAccessesListKafkaServiceAccessesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IKafkaAccessesApi.CreateKafkaServiceAccessAsync"/>, with the status and headers of the response.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="createKafkaHfAccessRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<KafkaHfAccessResponse>> CreateKafkaServiceAccessAsync(
        Guid kafkaServiceId,
        CreateKafkaHfAccessRequest createKafkaHfAccessRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>kafka_accesses</c> operations. Get it from <see cref="HyperfluidClient.KafkaAccesses"/>.</summary>
public sealed partial class KafkaAccessesApi : IKafkaAccessesApi
{
    internal KafkaAccessesApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IKafkaAccessesApi.WithRawResponse"/>
    public KafkaAccessesApiWithRawResponse WithRawResponse { get; }

    IKafkaAccessesApiWithRawResponse IKafkaAccessesApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<KafkaHfAccessResponse> RetrieveAsync(
        Guid accessId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveAsync(accessId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteAsync(
        Guid accessId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteAsync(accessId, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public async Task<KafkaHfAccessResponse> UpdateAsync(
        Guid accessId,
        UpdateKafkaHfAccessRequest updateKafkaHfAccessRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateAsync(accessId, updateKafkaHfAccessRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public AsyncPager<KafkaAccessesListKafkaServiceAccessesPage, KafkaHfAccessResponse> ListKafkaServiceAccessesAsync(
        Guid kafkaServiceId,
        KafkaAccessesListKafkaServiceAccessesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        return Paging.Numbered<KafkaAccessesListKafkaServiceAccessesPage, KafkaHfAccessesPage, KafkaHfAccessResponse>(
            options?.Page ?? 0,
            0,
            pages: true,
            (param, ct) =>
                WithRawResponse.ListKafkaServiceAccessesAsync(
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
    public async Task<KafkaHfAccessResponse> CreateKafkaServiceAccessAsync(
        Guid kafkaServiceId,
        CreateKafkaHfAccessRequest createKafkaHfAccessRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateKafkaServiceAccessAsync(
                kafkaServiceId,
                createKafkaHfAccessRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>kafka_accesses</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class KafkaAccessesApiWithRawResponse : IKafkaAccessesApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal KafkaAccessesApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<KafkaHfAccessResponse>> RetrieveAsync(
        Guid accessId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var accessIdSegment = ApiRequest.EncodePathParam(
            "access_id",
            accessId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/kafka-accesses/{accessIdSegment}",
            "kafka_accesses.retrieve"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.KafkaHfAccessResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteAsync(
        Guid accessId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var accessIdSegment = ApiRequest.EncodePathParam(
            "access_id",
            accessId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/kafka-accesses/{accessIdSegment}",
            "kafka_accesses.delete"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<KafkaHfAccessResponse>> UpdateAsync(
        Guid accessId,
        UpdateKafkaHfAccessRequest updateKafkaHfAccessRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(updateKafkaHfAccessRequest);

        var accessIdSegment = ApiRequest.EncodePathParam(
            "access_id",
            accessId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Patch,
            $"/api/v1/kafka-accesses/{accessIdSegment}",
            "kafka_accesses.update"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(updateKafkaHfAccessRequest, HyperfluidJsonContext.Default.UpdateKafkaHfAccessRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.KafkaHfAccessResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<KafkaHfAccessesPage>> ListKafkaServiceAccessesAsync(
        Guid kafkaServiceId,
        KafkaAccessesListKafkaServiceAccessesOptions? options = null,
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
            $"/api/v1/kafka-services/{kafkaServiceIdSegment}/accesses",
            "kafka_accesses.list_kafka_service_accesses"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("page", options?.Page);
        request.AddQuery("limit", options?.Limit);
        request.AddQuery("search", options?.Search);
        request.AddQuery("client_id", options?.ClientId);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.KafkaHfAccessesPage,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<KafkaHfAccessResponse>> CreateKafkaServiceAccessAsync(
        Guid kafkaServiceId,
        CreateKafkaHfAccessRequest createKafkaHfAccessRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createKafkaHfAccessRequest);

        var kafkaServiceIdSegment = ApiRequest.EncodePathParam(
            "kafka_service_id",
            kafkaServiceId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/kafka-services/{kafkaServiceIdSegment}/accesses",
            "kafka_accesses.create_kafka_service_access"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(createKafkaHfAccessRequest, HyperfluidJsonContext.Default.CreateKafkaHfAccessRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.KafkaHfAccessResponse,
            requestOptions,
            cancellationToken
        );
    }
}

/// <summary>A page of <see cref="KafkaAccessesApi.ListKafkaServiceAccessesAsync"/>: its <see cref="KafkaHfAccessesPage"/> body,
/// whose properties it repeats, and the paging members.</summary>
public sealed class KafkaAccessesListKafkaServiceAccessesPage
    : Page<KafkaAccessesListKafkaServiceAccessesPage, KafkaHfAccessesPage, KafkaHfAccessResponse>
{
    /// <summary>A page of <paramref name="items"/> from <paramref name="body"/>, for fakes of the operation in tests.</summary>
    /// <param name="body">The decoded response body.</param>
    /// <param name="items">The items of the page.</param>
    /// <param name="next">Fetches the next page; <c>null</c> on the last page.</param>
    public KafkaAccessesListKafkaServiceAccessesPage(
        KafkaHfAccessesPage body,
        IReadOnlyList<KafkaHfAccessResponse> items,
        Func<CancellationToken, Task<KafkaAccessesListKafkaServiceAccessesPage>>? next = null
    )
        : base(body, items, next) { }

    /// <inheritdoc cref="KafkaHfAccessesPage.Data"/>
    public IReadOnlyList<KafkaHfAccessResponse> Data => Body.Data;

    /// <inheritdoc cref="KafkaHfAccessesPage.Limit"/>
    public long Limit => Body.Limit;

    /// <inheritdoc cref="KafkaHfAccessesPage.Page"/>
    public long Page => Body.Page;

    /// <inheritdoc cref="KafkaHfAccessesPage.Total"/>
    public long Total => Body.Total;
}
