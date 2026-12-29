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

/// <summary>The <c>kafka_replication</c> operations, as <see cref="IHyperfluidClient.KafkaReplication"/> exposes them; mock it in tests.</summary>
public interface IKafkaReplicationApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IKafkaReplicationApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/kafka-replications/{replication_id}</c>.</summary>
    /// <param name="replicationId">The <c>replication_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<KafkaHfReplicationResponse> RetrieveAsync(
        Guid replicationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/v1/kafka-replications/{replication_id}</c>.</summary>
    /// <param name="replicationId">The <c>replication_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteAsync(
        Guid replicationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>PATCH /api/v1/kafka-replications/{replication_id}</c>.</summary>
    /// <param name="replicationId">The <c>replication_id</c> path parameter.</param>
    /// <param name="updateKafkaHfReplicationRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<KafkaHfReplicationResponse> UpdateAsync(
        Guid replicationId,
        UpdateKafkaHfReplicationRequest updateKafkaHfReplicationRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-replications</c>.</summary>
    /// <param name="orgId">The <c>org_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <returns>Awaited, the first <see cref="KafkaReplicationListPage"/>; enumerated with <c>await foreach</c>,
    /// every item of every page, each page fetched as the enumeration reaches it.</returns>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    AsyncPager<KafkaReplicationListPage, KafkaHfReplicationResponse> ListAsync(
        Guid orgId,
        Guid harborId,
        KafkaReplicationListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-replications</c>.</summary>
    /// <param name="orgId">The <c>org_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="createKafkaHfReplicationRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<KafkaHfReplicationResponse> CreateAsync(
        Guid orgId,
        Guid harborId,
        CreateKafkaHfReplicationRequest createKafkaHfReplicationRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>kafka_replication</c> operations, returning the status and headers of the response with its body.</summary>
public interface IKafkaReplicationApiWithRawResponse
{
    /// <summary><see cref="IKafkaReplicationApi.RetrieveAsync"/>, with the status and headers of the response.</summary>
    /// <param name="replicationId">The <c>replication_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<KafkaHfReplicationResponse>> RetrieveAsync(
        Guid replicationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IKafkaReplicationApi.DeleteAsync"/>, with the status and headers of the response.</summary>
    /// <param name="replicationId">The <c>replication_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteAsync(
        Guid replicationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IKafkaReplicationApi.UpdateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="replicationId">The <c>replication_id</c> path parameter.</param>
    /// <param name="updateKafkaHfReplicationRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<KafkaHfReplicationResponse>> UpdateAsync(
        Guid replicationId,
        UpdateKafkaHfReplicationRequest updateKafkaHfReplicationRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>The single request of a page of <see cref="IKafkaReplicationApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="orgId">The <c>org_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<KafkaHfReplicationsPage>> ListAsync(
        Guid orgId,
        Guid harborId,
        KafkaReplicationListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IKafkaReplicationApi.CreateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="orgId">The <c>org_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="createKafkaHfReplicationRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<KafkaHfReplicationResponse>> CreateAsync(
        Guid orgId,
        Guid harborId,
        CreateKafkaHfReplicationRequest createKafkaHfReplicationRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>kafka_replication</c> operations. Get it from <see cref="HyperfluidClient.KafkaReplication"/>.</summary>
public sealed partial class KafkaReplicationApi : IKafkaReplicationApi
{
    internal KafkaReplicationApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IKafkaReplicationApi.WithRawResponse"/>
    public KafkaReplicationApiWithRawResponse WithRawResponse { get; }

    IKafkaReplicationApiWithRawResponse IKafkaReplicationApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<KafkaHfReplicationResponse> RetrieveAsync(
        Guid replicationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveAsync(replicationId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteAsync(
        Guid replicationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteAsync(replicationId, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public async Task<KafkaHfReplicationResponse> UpdateAsync(
        Guid replicationId,
        UpdateKafkaHfReplicationRequest updateKafkaHfReplicationRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateAsync(replicationId, updateKafkaHfReplicationRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public AsyncPager<KafkaReplicationListPage, KafkaHfReplicationResponse> ListAsync(
        Guid orgId,
        Guid harborId,
        KafkaReplicationListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        return Paging.Numbered<KafkaReplicationListPage, KafkaHfReplicationsPage, KafkaHfReplicationResponse>(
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
    public async Task<KafkaHfReplicationResponse> CreateAsync(
        Guid orgId,
        Guid harborId,
        CreateKafkaHfReplicationRequest createKafkaHfReplicationRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateAsync(orgId, harborId, createKafkaHfReplicationRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>kafka_replication</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class KafkaReplicationApiWithRawResponse : IKafkaReplicationApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal KafkaReplicationApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<KafkaHfReplicationResponse>> RetrieveAsync(
        Guid replicationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var replicationIdSegment = ApiRequest.EncodePathParam(
            "replication_id",
            replicationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/kafka-replications/{replicationIdSegment}",
            "kafka_replication.retrieve"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.KafkaHfReplicationResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteAsync(
        Guid replicationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var replicationIdSegment = ApiRequest.EncodePathParam(
            "replication_id",
            replicationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/kafka-replications/{replicationIdSegment}",
            "kafka_replication.delete"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<KafkaHfReplicationResponse>> UpdateAsync(
        Guid replicationId,
        UpdateKafkaHfReplicationRequest updateKafkaHfReplicationRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(updateKafkaHfReplicationRequest);

        var replicationIdSegment = ApiRequest.EncodePathParam(
            "replication_id",
            replicationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Patch,
            $"/api/v1/kafka-replications/{replicationIdSegment}",
            "kafka_replication.update"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(
            updateKafkaHfReplicationRequest,
            HyperfluidJsonContext.Default.UpdateKafkaHfReplicationRequest
        );
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.KafkaHfReplicationResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<KafkaHfReplicationsPage>> ListAsync(
        Guid orgId,
        Guid harborId,
        KafkaReplicationListOptions? options = null,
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
            $"/api/v1/organizations/{orgIdSegment}/harbors/{harborIdSegment}/kafka-replications",
            "kafka_replication.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("page", options?.Page);
        request.AddQuery("limit", options?.Limit);
        request.AddQuery("search", options?.Search);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.KafkaHfReplicationsPage,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<KafkaHfReplicationResponse>> CreateAsync(
        Guid orgId,
        Guid harborId,
        CreateKafkaHfReplicationRequest createKafkaHfReplicationRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createKafkaHfReplicationRequest);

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
            $"/api/v1/organizations/{orgIdSegment}/harbors/{harborIdSegment}/kafka-replications",
            "kafka_replication.create"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(
            createKafkaHfReplicationRequest,
            HyperfluidJsonContext.Default.CreateKafkaHfReplicationRequest
        );
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.KafkaHfReplicationResponse,
            requestOptions,
            cancellationToken
        );
    }
}

/// <summary>A page of <see cref="KafkaReplicationApi.ListAsync"/>: its <see cref="KafkaHfReplicationsPage"/> body,
/// whose properties it repeats, and the paging members.</summary>
public sealed class KafkaReplicationListPage
    : Page<KafkaReplicationListPage, KafkaHfReplicationsPage, KafkaHfReplicationResponse>
{
    /// <summary>A page of <paramref name="items"/> from <paramref name="body"/>, for fakes of the operation in tests.</summary>
    /// <param name="body">The decoded response body.</param>
    /// <param name="items">The items of the page.</param>
    /// <param name="next">Fetches the next page; <c>null</c> on the last page.</param>
    public KafkaReplicationListPage(
        KafkaHfReplicationsPage body,
        IReadOnlyList<KafkaHfReplicationResponse> items,
        Func<CancellationToken, Task<KafkaReplicationListPage>>? next = null
    )
        : base(body, items, next) { }

    /// <inheritdoc cref="KafkaHfReplicationsPage.Data"/>
    public IReadOnlyList<KafkaHfReplicationResponse> Data => Body.Data;

    /// <inheritdoc cref="KafkaHfReplicationsPage.Limit"/>
    public long Limit => Body.Limit;

    /// <inheritdoc cref="KafkaHfReplicationsPage.Page"/>
    public long Page => Body.Page;

    /// <inheritdoc cref="KafkaHfReplicationsPage.Total"/>
    public long Total => Body.Total;
}
