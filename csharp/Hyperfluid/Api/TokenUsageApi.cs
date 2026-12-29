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
    /// The sites serving a shared model, with their certifications and whether
    /// they are the organization's own.
    /// </summary>
    /// <remarks>
    /// The implicit local site is listed when the model runs in the cluster and a
    /// local site name is configured. Each site says whether its engines keep the
    /// organization's prompt cache apart from other organizations'
    /// (<c>cache_isolated</c>, read from the gateway; <c>null</c> when it cannot tell).
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnauthorizedException">401: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ModelSitesResponse> ListOrganizationInferenceSitesAsync(
        Guid organizationId,
        TokenUsageListOrganizationInferenceSitesOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Tokens and requests of the organization per serving site and route reason.
    /// </summary>
    /// <remarks>
    /// Read from the hourly rollup, so it lags by up to an hour and covers up to
    /// the last 400 days. Usage the gateway did not attribute to a site comes back
    /// as a row with neither <c>site</c> nor <c>route_reason</c>.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnauthorizedException">401: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<UsageBySiteResponse> RetrieveOrganizationInferenceUsageBySiteAsync(
        Guid organizationId,
        TokenUsageRetrieveOrganizationInferenceUsageBySiteOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// The organization's AI usage over a window, one row per model or principal.
    /// </summary>
    /// <remarks>
    /// Sorted by total tokens, at most 500 rows.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnauthorizedException">401: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AiUsageBreakdownResponse> RetrieveOrganizationSapienceAiUsageBreakdownAsync(
        Guid organizationId,
        TokenUsageRetrieveOrganizationSapienceAiUsageBreakdownOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Totals of the organization's AI usage over a window.
    /// </summary>
    /// <remarks>
    /// Answered from the live metrics store when it holds the whole window, from the
    /// hourly rollup otherwise (<c>source</c>). On the rollup the error count and the
    /// latency figures are <c>null</c>. With <c>compare=true</c>, <c>previous</c> holds the same
    /// totals for the window of equal length that ends at <c>from</c>.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnauthorizedException">401: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AiUsageSummaryResponse> RetrieveOrganizationSapienceAiUsageSummaryAsync(
        Guid organizationId,
        TokenUsageRetrieveOrganizationSapienceAiUsageSummaryOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// The organization's AI usage over time, one series per model or principal.
    /// </summary>
    /// <remarks>
    /// The <c>limit</c> largest series by total tokens are returned, the rest summed into
    /// one <c>__other__</c> series. Every series has a point for every step, ascending,
    /// zero-filled. A point's <c>ts</c> is the start of its step.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnauthorizedException">401: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AiUsageTimeseriesResponse> ListOrganizationSapienceAiUsageTimeseriesAsync(
        Guid organizationId,
        TokenUsageListOrganizationSapienceAiUsageTimeseriesOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Token totals broken down by model.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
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
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnauthorizedException">401: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<PrincipalUsage>> ListByPrincipalAsync(
        Guid organizationId,
        TokenUsageListByPrincipalOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Org-wide token totals for the window.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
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

    /// <summary><see cref="ITokenUsageApi.ListOrganizationInferenceSitesAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ModelSitesResponse>> ListOrganizationInferenceSitesAsync(
        Guid organizationId,
        TokenUsageListOrganizationInferenceSitesOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ITokenUsageApi.RetrieveOrganizationInferenceUsageBySiteAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<UsageBySiteResponse>> RetrieveOrganizationInferenceUsageBySiteAsync(
        Guid organizationId,
        TokenUsageRetrieveOrganizationInferenceUsageBySiteOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ITokenUsageApi.RetrieveOrganizationSapienceAiUsageBreakdownAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AiUsageBreakdownResponse>> RetrieveOrganizationSapienceAiUsageBreakdownAsync(
        Guid organizationId,
        TokenUsageRetrieveOrganizationSapienceAiUsageBreakdownOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ITokenUsageApi.RetrieveOrganizationSapienceAiUsageSummaryAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AiUsageSummaryResponse>> RetrieveOrganizationSapienceAiUsageSummaryAsync(
        Guid organizationId,
        TokenUsageRetrieveOrganizationSapienceAiUsageSummaryOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ITokenUsageApi.ListOrganizationSapienceAiUsageTimeseriesAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AiUsageTimeseriesResponse>> ListOrganizationSapienceAiUsageTimeseriesAsync(
        Guid organizationId,
        TokenUsageListOrganizationSapienceAiUsageTimeseriesOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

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
    public async Task<ModelSitesResponse> ListOrganizationInferenceSitesAsync(
        Guid organizationId,
        TokenUsageListOrganizationInferenceSitesOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListOrganizationInferenceSitesAsync(organizationId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<UsageBySiteResponse> RetrieveOrganizationInferenceUsageBySiteAsync(
        Guid organizationId,
        TokenUsageRetrieveOrganizationInferenceUsageBySiteOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveOrganizationInferenceUsageBySiteAsync(organizationId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<AiUsageBreakdownResponse> RetrieveOrganizationSapienceAiUsageBreakdownAsync(
        Guid organizationId,
        TokenUsageRetrieveOrganizationSapienceAiUsageBreakdownOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveOrganizationSapienceAiUsageBreakdownAsync(
                organizationId,
                options,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<AiUsageSummaryResponse> RetrieveOrganizationSapienceAiUsageSummaryAsync(
        Guid organizationId,
        TokenUsageRetrieveOrganizationSapienceAiUsageSummaryOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveOrganizationSapienceAiUsageSummaryAsync(organizationId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<AiUsageTimeseriesResponse> ListOrganizationSapienceAiUsageTimeseriesAsync(
        Guid organizationId,
        TokenUsageListOrganizationSapienceAiUsageTimeseriesOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListOrganizationSapienceAiUsageTimeseriesAsync(organizationId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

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
    public Task<ApiResponse<ModelSitesResponse>> ListOrganizationInferenceSitesAsync(
        Guid organizationId,
        TokenUsageListOrganizationInferenceSitesOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(options);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/inference/sites",
            "token_usage.list_organization_inference_sites"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("401", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("model", options.Model);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ModelSitesResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<UsageBySiteResponse>> RetrieveOrganizationInferenceUsageBySiteAsync(
        Guid organizationId,
        TokenUsageRetrieveOrganizationInferenceUsageBySiteOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(options);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/inference/usage-by-site",
            "token_usage.retrieve_organization_inference_usage_by_site"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("401", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("from", options.From);
        request.AddQuery("to", options.To);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.UsageBySiteResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AiUsageBreakdownResponse>> RetrieveOrganizationSapienceAiUsageBreakdownAsync(
        Guid organizationId,
        TokenUsageRetrieveOrganizationSapienceAiUsageBreakdownOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(options);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/sapience/ai-usage/breakdown",
            "token_usage.retrieve_organization_sapience_ai_usage_breakdown"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("401", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("from", options.From);
        request.AddQuery("to", options.To);
        request.AddQuery("models", options.Models);
        request.AddQuery("principal_type", options.PrincipalType);
        request.AddQuery("principal_id", options.PrincipalId);
        request.AddQuery("group_by", options.GroupBy);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AiUsageBreakdownResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AiUsageSummaryResponse>> RetrieveOrganizationSapienceAiUsageSummaryAsync(
        Guid organizationId,
        TokenUsageRetrieveOrganizationSapienceAiUsageSummaryOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(options);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/sapience/ai-usage/summary",
            "token_usage.retrieve_organization_sapience_ai_usage_summary"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("401", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("from", options.From);
        request.AddQuery("to", options.To);
        request.AddQuery("models", options.Models);
        request.AddQuery("principal_type", options.PrincipalType);
        request.AddQuery("principal_id", options.PrincipalId);
        request.AddQuery("compare", options.Compare);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AiUsageSummaryResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AiUsageTimeseriesResponse>> ListOrganizationSapienceAiUsageTimeseriesAsync(
        Guid organizationId,
        TokenUsageListOrganizationSapienceAiUsageTimeseriesOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(options);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/sapience/ai-usage/timeseries",
            "token_usage.list_organization_sapience_ai_usage_timeseries"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("401", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("from", options.From);
        request.AddQuery("to", options.To);
        request.AddQuery("models", options.Models);
        request.AddQuery("principal_type", options.PrincipalType);
        request.AddQuery("principal_id", options.PrincipalId);
        request.AddQuery("group_by", options.GroupBy);
        request.AddQuery("limit", options.Limit);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AiUsageTimeseriesResponse,
            requestOptions,
            cancellationToken
        );
    }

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
            HyperfluidJsonContext.Default.JsonListPrincipalUsage,
            requestOptions,
            cancellationToken
        );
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
            HyperfluidJsonContext.Default.UsageSummary,
            requestOptions,
            cancellationToken
        );
    }
}
