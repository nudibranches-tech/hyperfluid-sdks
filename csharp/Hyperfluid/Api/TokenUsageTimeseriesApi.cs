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

/// <summary>The <c>token_usage.timeseries</c> operations, as <see cref="ITokenUsageApi.Timeseries"/> exposes them; mock it in tests.</summary>
public interface ITokenUsageTimeseriesApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    ITokenUsageTimeseriesApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// Token consumption over the window, one point per (bucket, model) — the
    /// trend chart draws a series per model.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnauthorizedException">401: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<ModelUsageTimePoint>> ListByModelAsync(
        Guid organizationId,
        TokenUsageTimeseriesListByModelOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Token consumption over the window, one point per (bucket, principal) — the
    /// trend chart draws a series per api key / service account / user.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnauthorizedException">401: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<PrincipalUsageTimePoint>> ListByPrincipalAsync(
        Guid organizationId,
        TokenUsageTimeseriesListByPrincipalOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>token_usage.timeseries</c> operations, returning the status and headers of the response with its body.</summary>
public interface ITokenUsageTimeseriesApiWithRawResponse
{
    /// <summary><see cref="ITokenUsageTimeseriesApi.ListByModelAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<ModelUsageTimePoint>>> ListByModelAsync(
        Guid organizationId,
        TokenUsageTimeseriesListByModelOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ITokenUsageTimeseriesApi.ListByPrincipalAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<PrincipalUsageTimePoint>>> ListByPrincipalAsync(
        Guid organizationId,
        TokenUsageTimeseriesListByPrincipalOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>token_usage.timeseries</c> operations. Get it from <see cref="TokenUsageApi.Timeseries"/>.</summary>
public sealed partial class TokenUsageTimeseriesApi : ITokenUsageTimeseriesApi
{
    internal TokenUsageTimeseriesApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="ITokenUsageTimeseriesApi.WithRawResponse"/>
    public TokenUsageTimeseriesApiWithRawResponse WithRawResponse { get; }

    ITokenUsageTimeseriesApiWithRawResponse ITokenUsageTimeseriesApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<List<ModelUsageTimePoint>> ListByModelAsync(
        Guid organizationId,
        TokenUsageTimeseriesListByModelOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListByModelAsync(organizationId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<List<PrincipalUsageTimePoint>> ListByPrincipalAsync(
        Guid organizationId,
        TokenUsageTimeseriesListByPrincipalOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListByPrincipalAsync(organizationId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>token_usage.timeseries</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class TokenUsageTimeseriesApiWithRawResponse : ITokenUsageTimeseriesApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal TokenUsageTimeseriesApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<ModelUsageTimePoint>>> ListByModelAsync(
        Guid organizationId,
        TokenUsageTimeseriesListByModelOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/sapience/token-usage/timeseries/by-model",
            "token_usage_timeseries.list_by_model"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("401", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("range", options?.Range);
        request.AddQuery("from", options?.From);
        request.AddQuery("to", options?.To);
        request.AddQuery("source", options?.Source);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListModelUsageTimePoint,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<PrincipalUsageTimePoint>>> ListByPrincipalAsync(
        Guid organizationId,
        TokenUsageTimeseriesListByPrincipalOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/sapience/token-usage/timeseries/by-principal",
            "token_usage_timeseries.list_by_principal"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("401", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("range", options?.Range);
        request.AddQuery("from", options?.From);
        request.AddQuery("to", options?.To);
        request.AddQuery("source", options?.Source);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListPrincipalUsageTimePoint,
            requestOptions,
            cancellationToken
        );
    }
}
