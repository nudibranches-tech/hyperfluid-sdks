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

/// <summary>The <c>llm_token_budgets.budgets</c> operations, as <see cref="ILlmTokenBudgetsApi.Budgets"/> exposes them; mock it in tests.</summary>
public interface ILlmTokenBudgetsBudgetsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    ILlmTokenBudgetsBudgetsApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>limits</c> operations.</summary>
    ILlmTokenBudgetsBudgetsLimitsApi Limits { get; }

    /// <summary>
    /// Limits, live counters, class per model and off-peak state.
    /// </summary>
    /// <remarks>
    /// One entry per budget that carries a limit (the plan's contract numbers, the
    /// platform's caps, the organization's own), plus the organization's headline
    /// slot and month. <c>limit_source</c> says who set the effective limit.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<BudgetsOverview> RetrieveAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Counted and consumed tokens per 2h slot, for the heatmap.
    /// </summary>
    /// <remarks>
    /// Oldest first, at most 31 days per read and 20 000 rows (<c>truncated</c> says
    /// when the answer was cut; narrow it with <c>scope</c>).
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<SlotHistory> ListSlotsAsync(
        Guid organizationId,
        LlmTokenBudgetsBudgetsListSlotsOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>llm_token_budgets.budgets</c> operations, returning the status and headers of the response with its body.</summary>
public interface ILlmTokenBudgetsBudgetsApiWithRawResponse
{
    /// <summary>The <c>limits</c> operations, returning the status and headers of the response with its body.</summary>
    ILlmTokenBudgetsBudgetsLimitsApiWithRawResponse Limits { get; }

    /// <summary><see cref="ILlmTokenBudgetsBudgetsApi.RetrieveAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<BudgetsOverview>> RetrieveAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ILlmTokenBudgetsBudgetsApi.ListSlotsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<SlotHistory>> ListSlotsAsync(
        Guid organizationId,
        LlmTokenBudgetsBudgetsListSlotsOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>llm_token_budgets.budgets</c> operations. Get it from <see cref="LlmTokenBudgetsApi.Budgets"/>.</summary>
public sealed partial class LlmTokenBudgetsBudgetsApi : ILlmTokenBudgetsBudgetsApi
{
    internal LlmTokenBudgetsBudgetsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        Limits = new(transport);
    }

    /// <inheritdoc cref="ILlmTokenBudgetsBudgetsApi.WithRawResponse"/>
    public LlmTokenBudgetsBudgetsApiWithRawResponse WithRawResponse { get; }

    ILlmTokenBudgetsBudgetsApiWithRawResponse ILlmTokenBudgetsBudgetsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="ILlmTokenBudgetsBudgetsApi.Limits"/>
    public LlmTokenBudgetsBudgetsLimitsApi Limits { get; }

    ILlmTokenBudgetsBudgetsLimitsApi ILlmTokenBudgetsBudgetsApi.Limits => Limits;

    /// <inheritdoc/>
    public async Task<BudgetsOverview> RetrieveAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveAsync(organizationId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<SlotHistory> ListSlotsAsync(
        Guid organizationId,
        LlmTokenBudgetsBudgetsListSlotsOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListSlotsAsync(organizationId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>llm_token_budgets.budgets</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class LlmTokenBudgetsBudgetsApiWithRawResponse : ILlmTokenBudgetsBudgetsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal LlmTokenBudgetsBudgetsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        Limits = new(transport);
    }

    /// <inheritdoc cref="ILlmTokenBudgetsBudgetsApiWithRawResponse.Limits"/>
    public LlmTokenBudgetsBudgetsLimitsApiWithRawResponse Limits { get; }

    ILlmTokenBudgetsBudgetsLimitsApiWithRawResponse ILlmTokenBudgetsBudgetsApiWithRawResponse.Limits => Limits;

    /// <inheritdoc/>
    public Task<ApiResponse<BudgetsOverview>> RetrieveAsync(
        Guid organizationId,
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
            $"/api/v1/organizations/{organizationIdSegment}/sapience/budgets",
            "llm_token_budgets_budgets.retrieve"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.BudgetsOverview,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<SlotHistory>> ListSlotsAsync(
        Guid organizationId,
        LlmTokenBudgetsBudgetsListSlotsOptions options,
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
            $"/api/v1/organizations/{organizationIdSegment}/sapience/budgets/slots",
            "llm_token_budgets_budgets.list_slots"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("from", options.From);
        request.AddQuery("to", options.To);
        request.AddQuery("scope", options.Scope);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.SlotHistory,
            requestOptions,
            cancellationToken
        );
    }
}
