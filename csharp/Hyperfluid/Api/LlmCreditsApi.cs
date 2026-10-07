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

/// <summary>The <c>llm_credits</c> operations, as <see cref="IHyperfluidClient.LlmCredits"/> exposes them; mock it in tests.</summary>
public interface ILlmCreditsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    ILlmCreditsApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// What the organization holds.
    /// </summary>
    /// <remarks>
    /// An organization that has never been granted anything gets a zero balance
    /// rather than a 404: holding nothing is a state, not an absence.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<CreditBalance> ListOrganizationSapienceCreditsAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Every ceiling in force for this organization: its own, and its keys'.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<CreditBudgetsResponse> ListOrganizationSapienceCreditsBudgetsAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Set a ceiling on one API key.
    /// </summary>
    /// <remarks>
    /// Refused when it exceeds the organization's own ceiling for the same window:
    /// a key that could out-spend its organization would make the platform's
    /// ceiling a suggestion.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="setKeyBudgetBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<SpendBudget> UpdateOrganizationSapienceCreditsBudgetsAsync(
        Guid organizationId,
        SetKeyBudgetBody setKeyBudgetBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Remove a ceiling.
    /// </summary>
    /// <remarks>
    /// Only the organization's own rows: a platform-set ceiling bounds our
    /// exposure and is not the tenant's to delete.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="budgetId">The <c>budget_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteOrganizationSapienceCreditBudgetAsync(
        Guid organizationId,
        Guid budgetId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Where the credits went, by model.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<CreditSpendByModelResponse> RetrieveOrganizationSapienceCreditsByModelAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// The statement, newest first.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <returns>Awaited, the first <see cref="LlmCreditsRetrieveOrganizationSapienceCreditsLedgerPage"/>; enumerated with <c>await foreach</c>,
    /// every item of every page, each page fetched as the enumeration reaches it.</returns>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    AsyncPager<
        LlmCreditsRetrieveOrganizationSapienceCreditsLedgerPage,
        CreditLedgerLine
    > RetrieveOrganizationSapienceCreditsLedgerAsync(
        Guid organizationId,
        LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>llm_credits</c> operations, returning the status and headers of the response with its body.</summary>
public interface ILlmCreditsApiWithRawResponse
{
    /// <summary><see cref="ILlmCreditsApi.ListOrganizationSapienceCreditsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<CreditBalance>> ListOrganizationSapienceCreditsAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ILlmCreditsApi.ListOrganizationSapienceCreditsBudgetsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<CreditBudgetsResponse>> ListOrganizationSapienceCreditsBudgetsAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ILlmCreditsApi.UpdateOrganizationSapienceCreditsBudgetsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="setKeyBudgetBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<SpendBudget>> UpdateOrganizationSapienceCreditsBudgetsAsync(
        Guid organizationId,
        SetKeyBudgetBody setKeyBudgetBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ILlmCreditsApi.DeleteOrganizationSapienceCreditBudgetAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="budgetId">The <c>budget_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteOrganizationSapienceCreditBudgetAsync(
        Guid organizationId,
        Guid budgetId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ILlmCreditsApi.RetrieveOrganizationSapienceCreditsByModelAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<CreditSpendByModelResponse>> RetrieveOrganizationSapienceCreditsByModelAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>The single request of a page of <see cref="ILlmCreditsApi.RetrieveOrganizationSapienceCreditsLedgerAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<CreditLedgerResponse>> RetrieveOrganizationSapienceCreditsLedgerAsync(
        Guid organizationId,
        LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>llm_credits</c> operations. Get it from <see cref="HyperfluidClient.LlmCredits"/>.</summary>
public sealed partial class LlmCreditsApi : ILlmCreditsApi
{
    internal LlmCreditsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="ILlmCreditsApi.WithRawResponse"/>
    public LlmCreditsApiWithRawResponse WithRawResponse { get; }

    ILlmCreditsApiWithRawResponse ILlmCreditsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<CreditBalance> ListOrganizationSapienceCreditsAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListOrganizationSapienceCreditsAsync(organizationId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<CreditBudgetsResponse> ListOrganizationSapienceCreditsBudgetsAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListOrganizationSapienceCreditsBudgetsAsync(organizationId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<SpendBudget> UpdateOrganizationSapienceCreditsBudgetsAsync(
        Guid organizationId,
        SetKeyBudgetBody setKeyBudgetBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateOrganizationSapienceCreditsBudgetsAsync(
                organizationId,
                setKeyBudgetBody,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteOrganizationSapienceCreditBudgetAsync(
        Guid organizationId,
        Guid budgetId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) =>
        WithRawResponse.DeleteOrganizationSapienceCreditBudgetAsync(
            organizationId,
            budgetId,
            requestOptions,
            cancellationToken
        );

    /// <inheritdoc/>
    public async Task<CreditSpendByModelResponse> RetrieveOrganizationSapienceCreditsByModelAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveOrganizationSapienceCreditsByModelAsync(organizationId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public AsyncPager<
        LlmCreditsRetrieveOrganizationSapienceCreditsLedgerPage,
        CreditLedgerLine
    > RetrieveOrganizationSapienceCreditsLedgerAsync(
        Guid organizationId,
        LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        return Paging.Numbered<
            LlmCreditsRetrieveOrganizationSapienceCreditsLedgerPage,
            CreditLedgerResponse,
            CreditLedgerLine
        >(
            options?.Offset ?? 0,
            1,
            pages: false,
            (param, ct) =>
                WithRawResponse.RetrieveOrganizationSapienceCreditsLedgerAsync(
                    organizationId,
                    (options ?? new()) with
                    {
                        Offset = (long)param,
                    },
                    requestOptions,
                    ct
                ),
            (body, items, next) => new(body, items, next),
            body => body.Lines,
            null,
            body => (long?)body.Total,
            cancellationToken
        );
    }
}

/// <summary>The <c>llm_credits</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class LlmCreditsApiWithRawResponse : ILlmCreditsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal LlmCreditsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<CreditBalance>> ListOrganizationSapienceCreditsAsync(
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
            $"/api/v1/organizations/{organizationIdSegment}/sapience/credits",
            "llm_credits.list_organization_sapience_credits"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.CreditBalance,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<CreditBudgetsResponse>> ListOrganizationSapienceCreditsBudgetsAsync(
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
            $"/api/v1/organizations/{organizationIdSegment}/sapience/credits/budgets",
            "llm_credits.list_organization_sapience_credits_budgets"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.CreditBudgetsResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<SpendBudget>> UpdateOrganizationSapienceCreditsBudgetsAsync(
        Guid organizationId,
        SetKeyBudgetBody setKeyBudgetBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(setKeyBudgetBody);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Put,
            $"/api/v1/organizations/{organizationIdSegment}/sapience/credits/budgets",
            "llm_credits.update_organization_sapience_credits_budgets"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(setKeyBudgetBody, HyperfluidJsonContext.Default.SetKeyBudgetBody);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.SpendBudget,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteOrganizationSapienceCreditBudgetAsync(
        Guid organizationId,
        Guid budgetId,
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
        var budgetIdSegment = ApiRequest.EncodePathParam(
            "budget_id",
            budgetId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/organizations/{organizationIdSegment}/sapience/credits/budgets/{budgetIdSegment}",
            "llm_credits.delete_organization_sapience_credit_budget"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<CreditSpendByModelResponse>> RetrieveOrganizationSapienceCreditsByModelAsync(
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
            $"/api/v1/organizations/{organizationIdSegment}/sapience/credits/by-model",
            "llm_credits.retrieve_organization_sapience_credits_by_model"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.CreditSpendByModelResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<CreditLedgerResponse>> RetrieveOrganizationSapienceCreditsLedgerAsync(
        Guid organizationId,
        LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions? options = null,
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
            $"/api/v1/organizations/{organizationIdSegment}/sapience/credits/ledger",
            "llm_credits.retrieve_organization_sapience_credits_ledger"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("limit", options?.Limit);
        request.AddQuery("offset", options?.Offset);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.CreditLedgerResponse,
            requestOptions,
            cancellationToken
        );
    }
}

/// <summary>A page of <see cref="LlmCreditsApi.RetrieveOrganizationSapienceCreditsLedgerAsync"/>: its <see cref="CreditLedgerResponse"/> body,
/// whose properties it repeats, and the paging members.</summary>
public sealed class LlmCreditsRetrieveOrganizationSapienceCreditsLedgerPage
    : Page<LlmCreditsRetrieveOrganizationSapienceCreditsLedgerPage, CreditLedgerResponse, CreditLedgerLine>
{
    /// <summary>A page of <paramref name="items"/> from <paramref name="body"/>, for fakes of the operation in tests.</summary>
    /// <param name="body">The decoded response body.</param>
    /// <param name="items">The items of the page.</param>
    /// <param name="next">Fetches the next page; <c>null</c> on the last page.</param>
    public LlmCreditsRetrieveOrganizationSapienceCreditsLedgerPage(
        CreditLedgerResponse body,
        IReadOnlyList<CreditLedgerLine> items,
        Func<CancellationToken, Task<LlmCreditsRetrieveOrganizationSapienceCreditsLedgerPage>>? next = null
    )
        : base(body, items, next) { }

    /// <inheritdoc cref="CreditLedgerResponse.Lines"/>
    public IReadOnlyList<CreditLedgerLine> Lines => Body.Lines;

    /// <inheritdoc cref="CreditLedgerResponse.Total"/>
    public long Total => Body.Total;
}
