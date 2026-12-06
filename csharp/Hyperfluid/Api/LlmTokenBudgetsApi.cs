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

/// <summary>The <c>llm_token_budgets</c> operations, as <see cref="IHyperfluidClient.LlmTokenBudgets"/> exposes them; mock it in tests.</summary>
public interface ILlmTokenBudgetsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    ILlmTokenBudgetsApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>budgets</c> operations.</summary>
    ILlmTokenBudgetsBudgetsApi Budgets { get; }

    /// <summary>
    /// Typical load of a model per hour of the week, off-peak windows, own use.
    /// </summary>
    /// <remarks>
    /// The load is in-flight over capacity of the gateway, over 28 days, with no
    /// trace of any organization. A model with no bounded capacity answers
    /// <c>state: no_capacity_data</c> and no chart. A model that is not a shared model
    /// or one of the organization's own servings is a 404.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<Availability> RetrieveOrganizationSapienceAvailabilityAsync(
        Guid organizationId,
        LlmTokenBudgetsRetrieveOrganizationSapienceAvailabilityOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>llm_token_budgets</c> operations, returning the status and headers of the response with its body.</summary>
public interface ILlmTokenBudgetsApiWithRawResponse
{
    /// <summary>The <c>budgets</c> operations, returning the status and headers of the response with its body.</summary>
    ILlmTokenBudgetsBudgetsApiWithRawResponse Budgets { get; }

    /// <summary><see cref="ILlmTokenBudgetsApi.RetrieveOrganizationSapienceAvailabilityAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<Availability>> RetrieveOrganizationSapienceAvailabilityAsync(
        Guid organizationId,
        LlmTokenBudgetsRetrieveOrganizationSapienceAvailabilityOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>llm_token_budgets</c> operations. Get it from <see cref="HyperfluidClient.LlmTokenBudgets"/>.</summary>
public sealed partial class LlmTokenBudgetsApi : ILlmTokenBudgetsApi
{
    internal LlmTokenBudgetsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        Budgets = new(transport);
    }

    /// <inheritdoc cref="ILlmTokenBudgetsApi.WithRawResponse"/>
    public LlmTokenBudgetsApiWithRawResponse WithRawResponse { get; }

    ILlmTokenBudgetsApiWithRawResponse ILlmTokenBudgetsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="ILlmTokenBudgetsApi.Budgets"/>
    public LlmTokenBudgetsBudgetsApi Budgets { get; }

    ILlmTokenBudgetsBudgetsApi ILlmTokenBudgetsApi.Budgets => Budgets;

    /// <inheritdoc/>
    public async Task<Availability> RetrieveOrganizationSapienceAvailabilityAsync(
        Guid organizationId,
        LlmTokenBudgetsRetrieveOrganizationSapienceAvailabilityOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveOrganizationSapienceAvailabilityAsync(organizationId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>llm_token_budgets</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class LlmTokenBudgetsApiWithRawResponse : ILlmTokenBudgetsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal LlmTokenBudgetsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        Budgets = new(transport);
    }

    /// <inheritdoc cref="ILlmTokenBudgetsApiWithRawResponse.Budgets"/>
    public LlmTokenBudgetsBudgetsApiWithRawResponse Budgets { get; }

    ILlmTokenBudgetsBudgetsApiWithRawResponse ILlmTokenBudgetsApiWithRawResponse.Budgets => Budgets;

    /// <inheritdoc/>
    public Task<ApiResponse<Availability>> RetrieveOrganizationSapienceAvailabilityAsync(
        Guid organizationId,
        LlmTokenBudgetsRetrieveOrganizationSapienceAvailabilityOptions options,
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
            $"/api/v1/organizations/{organizationIdSegment}/sapience/availability",
            "llm_token_budgets.retrieve_organization_sapience_availability"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("model", options.Model);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.Availability,
            requestOptions,
            cancellationToken
        );
    }
}
