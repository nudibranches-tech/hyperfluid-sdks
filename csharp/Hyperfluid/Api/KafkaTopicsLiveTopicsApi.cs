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

/// <summary>The <c>kafka_topics.live_topics</c> operations, as <see cref="IKafkaTopicsApi.LiveTopics"/> exposes them; mock it in tests.</summary>
public interface IKafkaTopicsLiveTopicsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IKafkaTopicsLiveTopicsApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// The topics on the broker merged with the console's records, with their drift. Reserved
    /// topics are listed only with <c>include_internal</c>. A broker that is stopped or sleeping gives
    /// the console's rows only, <c>drift: unknown</c>.
    /// </summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <returns>Awaited, the first <see cref="KafkaTopicsLiveTopicsListPage"/>; enumerated with <c>await foreach</c>,
    /// every item of every page, each page fetched as the enumeration reaches it.</returns>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    AsyncPager<KafkaTopicsLiveTopicsListPage, KafkaLiveTopic> ListAsync(
        Guid kafkaServiceId,
        KafkaTopicsLiveTopicsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Puts an unmanaged topic of the broker under management, with the partitions, replication
    /// factor and dynamic configs it has now. The topic is never reverted and never deleted with
    /// its record (<c>deletionPolicy: unmanage</c>).
    /// </summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="topicName">The <c>topic_name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<KafkaHfTopicResponse> AdoptAsync(
        Guid kafkaServiceId,
        string topicName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Every config of a live topic, defaults included. Sensitive values are never returned.
    /// </summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="topicName">The <c>topic_name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<KafkaTopicConfigsResponse> ListConfigsAsync(
        Guid kafkaServiceId,
        string topicName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>kafka_topics.live_topics</c> operations, returning the status and headers of the response with its body.</summary>
public interface IKafkaTopicsLiveTopicsApiWithRawResponse
{
    /// <summary>The single request of a page of <see cref="IKafkaTopicsLiveTopicsApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<KafkaLiveTopicsPage>> ListAsync(
        Guid kafkaServiceId,
        KafkaTopicsLiveTopicsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IKafkaTopicsLiveTopicsApi.AdoptAsync"/>, with the status and headers of the response.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="topicName">The <c>topic_name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<KafkaHfTopicResponse>> AdoptAsync(
        Guid kafkaServiceId,
        string topicName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IKafkaTopicsLiveTopicsApi.ListConfigsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="kafkaServiceId">The <c>kafka_service_id</c> path parameter.</param>
    /// <param name="topicName">The <c>topic_name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<KafkaTopicConfigsResponse>> ListConfigsAsync(
        Guid kafkaServiceId,
        string topicName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>kafka_topics.live_topics</c> operations. Get it from <see cref="KafkaTopicsApi.LiveTopics"/>.</summary>
public sealed partial class KafkaTopicsLiveTopicsApi : IKafkaTopicsLiveTopicsApi
{
    internal KafkaTopicsLiveTopicsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IKafkaTopicsLiveTopicsApi.WithRawResponse"/>
    public KafkaTopicsLiveTopicsApiWithRawResponse WithRawResponse { get; }

    IKafkaTopicsLiveTopicsApiWithRawResponse IKafkaTopicsLiveTopicsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public AsyncPager<KafkaTopicsLiveTopicsListPage, KafkaLiveTopic> ListAsync(
        Guid kafkaServiceId,
        KafkaTopicsLiveTopicsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        return Paging.Numbered<KafkaTopicsLiveTopicsListPage, KafkaLiveTopicsPage, KafkaLiveTopic>(
            options?.Page ?? 0,
            0,
            pages: true,
            (param, ct) =>
                WithRawResponse.ListAsync(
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
    public async Task<KafkaHfTopicResponse> AdoptAsync(
        Guid kafkaServiceId,
        string topicName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .AdoptAsync(kafkaServiceId, topicName, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<KafkaTopicConfigsResponse> ListConfigsAsync(
        Guid kafkaServiceId,
        string topicName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListConfigsAsync(kafkaServiceId, topicName, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>kafka_topics.live_topics</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class KafkaTopicsLiveTopicsApiWithRawResponse : IKafkaTopicsLiveTopicsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal KafkaTopicsLiveTopicsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<KafkaLiveTopicsPage>> ListAsync(
        Guid kafkaServiceId,
        KafkaTopicsLiveTopicsListOptions? options = null,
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
            $"/api/v1/kafka-services/{kafkaServiceIdSegment}/live-topics",
            "kafka_topics_live_topics.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("page", options?.Page);
        request.AddQuery("limit", options?.Limit);
        request.AddQuery("search", options?.Search);
        request.AddQuery("include_internal", options?.IncludeInternal);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.KafkaLiveTopicsPage,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<KafkaHfTopicResponse>> AdoptAsync(
        Guid kafkaServiceId,
        string topicName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(topicName);

        var kafkaServiceIdSegment = ApiRequest.EncodePathParam(
            "kafka_service_id",
            kafkaServiceId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/kafka-services/{kafkaServiceIdSegment}/live-topics/{Uri.EscapeDataString(topicName)}/adopt",
            "kafka_topics_live_topics.adopt"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.KafkaHfTopicResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<KafkaTopicConfigsResponse>> ListConfigsAsync(
        Guid kafkaServiceId,
        string topicName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(topicName);

        var kafkaServiceIdSegment = ApiRequest.EncodePathParam(
            "kafka_service_id",
            kafkaServiceId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/kafka-services/{kafkaServiceIdSegment}/live-topics/{Uri.EscapeDataString(topicName)}/configs",
            "kafka_topics_live_topics.list_configs"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.KafkaTopicConfigsResponse,
            requestOptions,
            cancellationToken
        );
    }
}

/// <summary>A page of <see cref="KafkaTopicsLiveTopicsApi.ListAsync"/>: its <see cref="KafkaLiveTopicsPage"/> body,
/// whose properties it repeats, and the paging members.</summary>
public sealed class KafkaTopicsLiveTopicsListPage
    : Page<KafkaTopicsLiveTopicsListPage, KafkaLiveTopicsPage, KafkaLiveTopic>
{
    /// <summary>A page of <paramref name="items"/> from <paramref name="body"/>, for fakes of the operation in tests.</summary>
    /// <param name="body">The decoded response body.</param>
    /// <param name="items">The items of the page.</param>
    /// <param name="next">Fetches the next page; <c>null</c> on the last page.</param>
    public KafkaTopicsLiveTopicsListPage(
        KafkaLiveTopicsPage body,
        IReadOnlyList<KafkaLiveTopic> items,
        Func<CancellationToken, Task<KafkaTopicsLiveTopicsListPage>>? next = null
    )
        : base(body, items, next) { }

    /// <inheritdoc cref="KafkaLiveTopicsPage.Data"/>
    public IReadOnlyList<KafkaLiveTopic> Data => Body.Data;

    /// <inheritdoc cref="KafkaLiveTopicsPage.Limit"/>
    public long Limit => Body.Limit;

    /// <inheritdoc cref="KafkaLiveTopicsPage.Page"/>
    public long Page => Body.Page;

    /// <inheritdoc cref="KafkaLiveTopicsPage.Reachability"/>
    public KafkaBrokerReachability Reachability => Body.Reachability;

    /// <inheritdoc cref="KafkaLiveTopicsPage.Total"/>
    public long Total => Body.Total;
}
