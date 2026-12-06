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

/// <summary>The <c>llm_token_budgets.budgets.limits</c> operations, as <see cref="ILlmTokenBudgetsBudgetsApi.Limits"/> exposes them; mock it in tests.</summary>
public interface ILlmTokenBudgetsBudgetsLimitsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    ILlmTokenBudgetsBudgetsLimitsApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// The limits the organization set on itself.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<SelfLimits> RetrieveAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Replace the limits the organization set on itself.
    /// </summary>
    /// <remarks>
    /// The body is the WHOLE list: a row absent from it is lifted, and sending the
    /// same list twice changes nothing. A limit can only tighten what the contract
    /// gives: above the contract's value for the same target, or zero, it is
    /// refused with 422. The platform's own rows are never touched. Requires
    /// <c>organization:update</c>. <c>api_key</c> rows are refused with 422 and never
    /// deleted by this write: a key's budget is set on
    /// <c>PUT .../api-keys/{key_id}/rate-limits</c>.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="setSelfLimitsRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<SelfLimits> UpdateAsync(
        Guid organizationId,
        SetSelfLimitsRequest setSelfLimitsRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>llm_token_budgets.budgets.limits</c> operations, returning the status and headers of the response with its body.</summary>
public interface ILlmTokenBudgetsBudgetsLimitsApiWithRawResponse
{
    /// <summary><see cref="ILlmTokenBudgetsBudgetsLimitsApi.RetrieveAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<SelfLimits>> RetrieveAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ILlmTokenBudgetsBudgetsLimitsApi.UpdateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="setSelfLimitsRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<SelfLimits>> UpdateAsync(
        Guid organizationId,
        SetSelfLimitsRequest setSelfLimitsRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>llm_token_budgets.budgets.limits</c> operations. Get it from <see cref="LlmTokenBudgetsBudgetsApi.Limits"/>.</summary>
public sealed partial class LlmTokenBudgetsBudgetsLimitsApi : ILlmTokenBudgetsBudgetsLimitsApi
{
    internal LlmTokenBudgetsBudgetsLimitsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="ILlmTokenBudgetsBudgetsLimitsApi.WithRawResponse"/>
    public LlmTokenBudgetsBudgetsLimitsApiWithRawResponse WithRawResponse { get; }

    ILlmTokenBudgetsBudgetsLimitsApiWithRawResponse ILlmTokenBudgetsBudgetsLimitsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<SelfLimits> RetrieveAsync(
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
    public async Task<SelfLimits> UpdateAsync(
        Guid organizationId,
        SetSelfLimitsRequest setSelfLimitsRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateAsync(organizationId, setSelfLimitsRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>llm_token_budgets.budgets.limits</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class LlmTokenBudgetsBudgetsLimitsApiWithRawResponse : ILlmTokenBudgetsBudgetsLimitsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal LlmTokenBudgetsBudgetsLimitsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<SelfLimits>> RetrieveAsync(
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
            $"/api/v1/organizations/{organizationIdSegment}/sapience/budgets/limits",
            "llm_token_budgets_budgets_limits.retrieve"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.SelfLimits,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<SelfLimits>> UpdateAsync(
        Guid organizationId,
        SetSelfLimitsRequest setSelfLimitsRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(setSelfLimitsRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Put,
            $"/api/v1/organizations/{organizationIdSegment}/sapience/budgets/limits",
            "llm_token_budgets_budgets_limits.update"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(setSelfLimitsRequest, HyperfluidJsonContext.Default.SetSelfLimitsRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.SelfLimits,
            requestOptions,
            cancellationToken
        );
    }
}
