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

/// <summary>The <c>kafka_consumer_groups</c> operations, as <see cref="IHyperfluidClient.KafkaConsumerGroups"/> exposes them; mock it in tests.</summary>
public interface IKafkaConsumerGroupsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IKafkaConsumerGroupsApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/kafka-services/{kafka_service_id}/consumer-groups</c>.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <returns>Awaited, the first <see cref="KafkaConsumerGroupsListKafkaServiceConsumerGroupsPage"/>; enumerated with <c>await foreach</c>,
    /// every item of every page, each page fetched as the enumeration reaches it.</returns>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    AsyncPager<
        KafkaConsumerGroupsListKafkaServiceConsumerGroupsPage,
        KafkaConsumerGroupSummary
    > ListKafkaServiceConsumerGroupsAsync(
        Guid kafkaServiceId,
        KafkaConsumerGroupsListKafkaServiceConsumerGroupsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}</c>.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="groupId">The <c>group_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<KafkaConsumerGroupDetail> RetrieveKafkaServiceConsumerGroupAsync(
        Guid kafkaServiceId,
        string groupId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}</c>.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="groupId">The <c>group_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteKafkaServiceConsumerGroupAsync(
        Guid kafkaServiceId,
        string groupId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}/offsets/reset</c>.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="groupId">The <c>group_id</c> path parameter.</param>
    /// <param name="resetKafkaConsumerGroupOffsetsRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ResetKafkaConsumerGroupOffsetsResponse> OffsetsResetKafkaServiceConsumerGroupAsync(
        Guid kafkaServiceId,
        string groupId,
        ResetKafkaConsumerGroupOffsetsRequest resetKafkaConsumerGroupOffsetsRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>kafka_consumer_groups</c> operations, returning the status and headers of the response with its body.</summary>
public interface IKafkaConsumerGroupsApiWithRawResponse
{
    /// <summary>The single request of a page of <see cref="IKafkaConsumerGroupsApi.ListKafkaServiceConsumerGroupsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<KafkaConsumerGroupsPage>> ListKafkaServiceConsumerGroupsAsync(
        Guid kafkaServiceId,
        KafkaConsumerGroupsListKafkaServiceConsumerGroupsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IKafkaConsumerGroupsApi.RetrieveKafkaServiceConsumerGroupAsync"/>, with the status and headers of the response.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="groupId">The <c>group_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<KafkaConsumerGroupDetail>> RetrieveKafkaServiceConsumerGroupAsync(
        Guid kafkaServiceId,
        string groupId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IKafkaConsumerGroupsApi.DeleteKafkaServiceConsumerGroupAsync"/>, with the status and headers of the response.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="groupId">The <c>group_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteKafkaServiceConsumerGroupAsync(
        Guid kafkaServiceId,
        string groupId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IKafkaConsumerGroupsApi.OffsetsResetKafkaServiceConsumerGroupAsync"/>, with the status and headers of the response.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="groupId">The <c>group_id</c> path parameter.</param>
    /// <param name="resetKafkaConsumerGroupOffsetsRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ResetKafkaConsumerGroupOffsetsResponse>> OffsetsResetKafkaServiceConsumerGroupAsync(
        Guid kafkaServiceId,
        string groupId,
        ResetKafkaConsumerGroupOffsetsRequest resetKafkaConsumerGroupOffsetsRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>kafka_consumer_groups</c> operations. Get it from <see cref="HyperfluidClient.KafkaConsumerGroups"/>.</summary>
public sealed partial class KafkaConsumerGroupsApi : IKafkaConsumerGroupsApi
{
    internal KafkaConsumerGroupsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IKafkaConsumerGroupsApi.WithRawResponse"/>
    public KafkaConsumerGroupsApiWithRawResponse WithRawResponse { get; }

    IKafkaConsumerGroupsApiWithRawResponse IKafkaConsumerGroupsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public AsyncPager<
        KafkaConsumerGroupsListKafkaServiceConsumerGroupsPage,
        KafkaConsumerGroupSummary
    > ListKafkaServiceConsumerGroupsAsync(
        Guid kafkaServiceId,
        KafkaConsumerGroupsListKafkaServiceConsumerGroupsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        return Paging.Numbered<
            KafkaConsumerGroupsListKafkaServiceConsumerGroupsPage,
            KafkaConsumerGroupsPage,
            KafkaConsumerGroupSummary
        >(
            options?.Page ?? 0,
            0,
            pages: true,
            (param, ct) =>
                WithRawResponse.ListKafkaServiceConsumerGroupsAsync(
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
    public async Task<KafkaConsumerGroupDetail> RetrieveKafkaServiceConsumerGroupAsync(
        Guid kafkaServiceId,
        string groupId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveKafkaServiceConsumerGroupAsync(kafkaServiceId, groupId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteKafkaServiceConsumerGroupAsync(
        Guid kafkaServiceId,
        string groupId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) =>
        WithRawResponse.DeleteKafkaServiceConsumerGroupAsync(
            kafkaServiceId,
            groupId,
            requestOptions,
            cancellationToken
        );

    /// <inheritdoc/>
    public async Task<ResetKafkaConsumerGroupOffsetsResponse> OffsetsResetKafkaServiceConsumerGroupAsync(
        Guid kafkaServiceId,
        string groupId,
        ResetKafkaConsumerGroupOffsetsRequest resetKafkaConsumerGroupOffsetsRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .OffsetsResetKafkaServiceConsumerGroupAsync(
                kafkaServiceId,
                groupId,
                resetKafkaConsumerGroupOffsetsRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>kafka_consumer_groups</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class KafkaConsumerGroupsApiWithRawResponse : IKafkaConsumerGroupsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal KafkaConsumerGroupsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<KafkaConsumerGroupsPage>> ListKafkaServiceConsumerGroupsAsync(
        Guid kafkaServiceId,
        KafkaConsumerGroupsListKafkaServiceConsumerGroupsOptions? options = null,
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
            $"/api/v1/kafka-services/{kafkaServiceIdSegment}/consumer-groups",
            "kafka_consumer_groups.list_kafka_service_consumer_groups"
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
            HyperfluidJsonContext.Default.KafkaConsumerGroupsPage,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<KafkaConsumerGroupDetail>> RetrieveKafkaServiceConsumerGroupAsync(
        Guid kafkaServiceId,
        string groupId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(groupId);

        var kafkaServiceIdSegment = ApiRequest.EncodePathParam(
            "kafka_service_id",
            kafkaServiceId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/kafka-services/{kafkaServiceIdSegment}/consumer-groups/{Uri.EscapeDataString(groupId)}",
            "kafka_consumer_groups.retrieve_kafka_service_consumer_group"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.KafkaConsumerGroupDetail,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteKafkaServiceConsumerGroupAsync(
        Guid kafkaServiceId,
        string groupId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(groupId);

        var kafkaServiceIdSegment = ApiRequest.EncodePathParam(
            "kafka_service_id",
            kafkaServiceId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/kafka-services/{kafkaServiceIdSegment}/consumer-groups/{Uri.EscapeDataString(groupId)}",
            "kafka_consumer_groups.delete_kafka_service_consumer_group"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ResetKafkaConsumerGroupOffsetsResponse>> OffsetsResetKafkaServiceConsumerGroupAsync(
        Guid kafkaServiceId,
        string groupId,
        ResetKafkaConsumerGroupOffsetsRequest resetKafkaConsumerGroupOffsetsRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(groupId);
        ArgumentNullException.ThrowIfNull(resetKafkaConsumerGroupOffsetsRequest);

        var kafkaServiceIdSegment = ApiRequest.EncodePathParam(
            "kafka_service_id",
            kafkaServiceId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/kafka-services/{kafkaServiceIdSegment}/consumer-groups/{Uri.EscapeDataString(groupId)}/offsets/reset",
            "kafka_consumer_groups.offsets_reset_kafka_service_consumer_group"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(
            resetKafkaConsumerGroupOffsetsRequest,
            HyperfluidJsonContext.Default.ResetKafkaConsumerGroupOffsetsRequest
        );
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ResetKafkaConsumerGroupOffsetsResponse,
            requestOptions,
            cancellationToken
        );
    }
}

/// <summary>A page of <see cref="KafkaConsumerGroupsApi.ListKafkaServiceConsumerGroupsAsync"/>: its <see cref="KafkaConsumerGroupsPage"/> body,
/// whose properties it repeats, and the paging members.</summary>
public sealed class KafkaConsumerGroupsListKafkaServiceConsumerGroupsPage
    : Page<KafkaConsumerGroupsListKafkaServiceConsumerGroupsPage, KafkaConsumerGroupsPage, KafkaConsumerGroupSummary>
{
    /// <summary>A page of <paramref name="items"/> from <paramref name="body"/>, for fakes of the operation in tests.</summary>
    /// <param name="body">The decoded response body.</param>
    /// <param name="items">The items of the page.</param>
    /// <param name="next">Fetches the next page; <c>null</c> on the last page.</param>
    public KafkaConsumerGroupsListKafkaServiceConsumerGroupsPage(
        KafkaConsumerGroupsPage body,
        IReadOnlyList<KafkaConsumerGroupSummary> items,
        Func<CancellationToken, Task<KafkaConsumerGroupsListKafkaServiceConsumerGroupsPage>>? next = null
    )
        : base(body, items, next) { }

    /// <inheritdoc cref="KafkaConsumerGroupsPage.Data"/>
    public IReadOnlyList<KafkaConsumerGroupSummary> Data => Body.Data;

    /// <inheritdoc cref="KafkaConsumerGroupsPage.Limit"/>
    public long Limit => Body.Limit;

    /// <inheritdoc cref="KafkaConsumerGroupsPage.Page"/>
    public long Page => Body.Page;

    /// <inheritdoc cref="KafkaConsumerGroupsPage.Reachability"/>
    public KafkaGroupsReachability Reachability => Body.Reachability;

    /// <inheritdoc cref="KafkaConsumerGroupsPage.Total"/>
    public long Total => Body.Total;
}
