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

/// <summary>The <c>token_usage</c> operations, as <see cref="IHyperfluidClient.TokenUsage"/> exposes them; mock it in tests.</summary>
public interface ITokenUsageApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    ITokenUsageApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>timeseries</c> operations.</summary>
    ITokenUsageTimeseriesApi Timeseries { get; }

    /// <summary>
    /// Token totals broken down by model.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="UnauthorizedException">401: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<ModelUsage>> ListByModelAsync(
        Guid organizationId,
        TokenUsageListByModelOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Token totals broken down by principal (api key / service account / user).
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="UnauthorizedException">401: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<PrincipalUsage>> ListByPrincipalAsync(
        Guid organizationId,
        TokenUsageListByPrincipalOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Accounting report as a downloadable PDF (totals + by-model + by-principal
    /// tables) for the range.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <returns>The response once its headers arrive, its body streaming in: dispose of it.</returns>
    /// <exception cref="UnauthorizedException">401: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<BinaryResponse> RetrieveReportAsync(
        Guid organizationId,
        TokenUsageRetrieveReportOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Org-wide token totals for the range.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="UnauthorizedException">401: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<UsageSummary> RetrieveSummaryAsync(
        Guid organizationId,
        TokenUsageRetrieveSummaryOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>token_usage</c> operations, returning the status and headers of the response with its body.</summary>
public interface ITokenUsageApiWithRawResponse
{
    /// <summary>The <c>timeseries</c> operations, returning the status and headers of the response with its body.</summary>
    ITokenUsageTimeseriesApiWithRawResponse Timeseries { get; }

    /// <summary><see cref="ITokenUsageApi.ListByModelAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<ModelUsage>>> ListByModelAsync(
        Guid organizationId,
        TokenUsageListByModelOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ITokenUsageApi.ListByPrincipalAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<PrincipalUsage>>> ListByPrincipalAsync(
        Guid organizationId,
        TokenUsageListByPrincipalOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ITokenUsageApi.RetrieveReportAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<BinaryResponse>> RetrieveReportAsync(
        Guid organizationId,
        TokenUsageRetrieveReportOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ITokenUsageApi.RetrieveSummaryAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<UsageSummary>> RetrieveSummaryAsync(
        Guid organizationId,
        TokenUsageRetrieveSummaryOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>token_usage</c> operations. Get it from <see cref="HyperfluidClient.TokenUsage"/>.</summary>
public sealed partial class TokenUsageApi : ITokenUsageApi
{
    internal TokenUsageApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        Timeseries = new(transport);
    }

    /// <inheritdoc cref="ITokenUsageApi.WithRawResponse"/>
    public TokenUsageApiWithRawResponse WithRawResponse { get; }

    ITokenUsageApiWithRawResponse ITokenUsageApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="ITokenUsageApi.Timeseries"/>
    public TokenUsageTimeseriesApi Timeseries { get; }

    ITokenUsageTimeseriesApi ITokenUsageApi.Timeseries => Timeseries;

    /// <inheritdoc/>
    public async Task<List<ModelUsage>> ListByModelAsync(
        Guid organizationId,
        TokenUsageListByModelOptions? options = null,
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
    public async Task<List<PrincipalUsage>> ListByPrincipalAsync(
        Guid organizationId,
        TokenUsageListByPrincipalOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListByPrincipalAsync(organizationId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<BinaryResponse> RetrieveReportAsync(
        Guid organizationId,
        TokenUsageRetrieveReportOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveReportAsync(organizationId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<UsageSummary> RetrieveSummaryAsync(
        Guid organizationId,
        TokenUsageRetrieveSummaryOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveSummaryAsync(organizationId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>token_usage</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class TokenUsageApiWithRawResponse : ITokenUsageApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal TokenUsageApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        Timeseries = new(transport);
    }

    /// <inheritdoc cref="ITokenUsageApiWithRawResponse.Timeseries"/>
    public TokenUsageTimeseriesApiWithRawResponse Timeseries { get; }

    ITokenUsageTimeseriesApiWithRawResponse ITokenUsageApiWithRawResponse.Timeseries => Timeseries;

    /// <inheritdoc/>
    public Task<ApiResponse<List<ModelUsage>>> ListByModelAsync(
        Guid organizationId,
        TokenUsageListByModelOptions? options = null,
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
            $"/api/v1/organizations/{organizationIdSegment}/sapience/token-usage/by-model",
            "token_usage.list_by_model"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("401", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("range", options?.Range);
        request.AddQuery("source", options?.Source);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListModelUsage,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<PrincipalUsage>>> ListByPrincipalAsync(
        Guid organizationId,
        TokenUsageListByPrincipalOptions? options = null,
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
            $"/api/v1/organizations/{organizationIdSegment}/sapience/token-usage/by-principal",
            "token_usage.list_by_principal"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("401", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("range", options?.Range);
        request.AddQuery("source", options?.Source);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListPrincipalUsage,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<BinaryResponse>> RetrieveReportAsync(
        Guid organizationId,
        TokenUsageRetrieveReportOptions? options = null,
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
            $"/api/v1/organizations/{organizationIdSegment}/sapience/token-usage/report.pdf",
            "token_usage.retrieve_report"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("401", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("range", options?.Range);
        return _transport.SendBinaryAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<UsageSummary>> RetrieveSummaryAsync(
        Guid organizationId,
        TokenUsageRetrieveSummaryOptions? options = null,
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
            $"/api/v1/organizations/{organizationIdSegment}/sapience/token-usage/summary",
            "token_usage.retrieve_summary"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("401", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("range", options?.Range);
        request.AddQuery("source", options?.Source);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.UsageSummary,
            requestOptions,
            cancellationToken
        );
    }
}
