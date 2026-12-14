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

/// <summary>The <c>yggdrasil.changes.plan</c> operations, as <see cref="IYggdrasilChangesApi.Plan"/> exposes them; mock it in tests.</summary>
public interface IYggdrasilChangesPlanApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IYggdrasilChangesPlanApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// Edit the Plan: the next revision, with a new hash, so no approval of the old one counts. What a
    /// machine derives (touched nodes, edges, data, approvals required) is put back as the Change says it.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="changeId">The <c>change_id</c> path parameter.</param>
    /// <param name="editPlanRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<PlanView> UpdateAsync(
        Guid organizationId,
        Guid harborId,
        Guid changeId,
        EditPlanRequest editPlanRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Have the Plan of the Change written as it goes: a <c>task</c> event per Task, then <c>done</c> with the
    /// stored Plan (derived parts, invariants), or <c>error</c>. A Plan that fails an invariant is stored and
    /// shows it.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="changeId">The <c>change_id</c> path parameter.</param>
    /// <param name="generatePlanRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="RateLimitException">429: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<EventStream<DraftEvent>> CreateAsync(
        Guid organizationId,
        Guid harborId,
        Guid changeId,
        GeneratePlanRequest generatePlanRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Keep the plan: a stale Plan is kept over the items that moved, as a person's revision.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="changeId">The <c>change_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<PlanView> KeepAsync(
        Guid organizationId,
        Guid harborId,
        Guid changeId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>yggdrasil.changes.plan</c> operations, returning the status and headers of the response with its body.</summary>
public interface IYggdrasilChangesPlanApiWithRawResponse
{
    /// <summary><see cref="IYggdrasilChangesPlanApi.UpdateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="changeId">The <c>change_id</c> path parameter.</param>
    /// <param name="editPlanRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<PlanView>> UpdateAsync(
        Guid organizationId,
        Guid harborId,
        Guid changeId,
        EditPlanRequest editPlanRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IYggdrasilChangesPlanApi.CreateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="changeId">The <c>change_id</c> path parameter.</param>
    /// <param name="generatePlanRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<EventStream<DraftEvent>>> CreateAsync(
        Guid organizationId,
        Guid harborId,
        Guid changeId,
        GeneratePlanRequest generatePlanRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IYggdrasilChangesPlanApi.KeepAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="changeId">The <c>change_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<PlanView>> KeepAsync(
        Guid organizationId,
        Guid harborId,
        Guid changeId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>yggdrasil.changes.plan</c> operations. Get it from <see cref="YggdrasilChangesApi.Plan"/>.</summary>
public sealed partial class YggdrasilChangesPlanApi : IYggdrasilChangesPlanApi
{
    internal YggdrasilChangesPlanApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IYggdrasilChangesPlanApi.WithRawResponse"/>
    public YggdrasilChangesPlanApiWithRawResponse WithRawResponse { get; }

    IYggdrasilChangesPlanApiWithRawResponse IYggdrasilChangesPlanApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<PlanView> UpdateAsync(
        Guid organizationId,
        Guid harborId,
        Guid changeId,
        EditPlanRequest editPlanRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateAsync(organizationId, harborId, changeId, editPlanRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<EventStream<DraftEvent>> CreateAsync(
        Guid organizationId,
        Guid harborId,
        Guid changeId,
        GeneratePlanRequest generatePlanRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateAsync(organizationId, harborId, changeId, generatePlanRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<PlanView> KeepAsync(
        Guid organizationId,
        Guid harborId,
        Guid changeId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .KeepAsync(organizationId, harborId, changeId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>yggdrasil.changes.plan</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class YggdrasilChangesPlanApiWithRawResponse : IYggdrasilChangesPlanApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal YggdrasilChangesPlanApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<PlanView>> UpdateAsync(
        Guid organizationId,
        Guid harborId,
        Guid changeId,
        EditPlanRequest editPlanRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(editPlanRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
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
        var changeIdSegment = ApiRequest.EncodePathParam(
            "change_id",
            changeId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Put,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/changes/{changeIdSegment}/plan",
            "yggdrasil_changes_plan.update"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
            new("502", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(editPlanRequest, HyperfluidJsonContext.Default.EditPlanRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.PlanView,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<EventStream<DraftEvent>>> CreateAsync(
        Guid organizationId,
        Guid harborId,
        Guid changeId,
        GeneratePlanRequest generatePlanRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(generatePlanRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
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
        var changeIdSegment = ApiRequest.EncodePathParam(
            "change_id",
            changeId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/changes/{changeIdSegment}/plan",
            "yggdrasil_changes_plan.create"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("429", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(generatePlanRequest, HyperfluidJsonContext.Default.GeneratePlanRequest);
        return _transport.SendEventStreamAsync(
            request,
            HyperfluidJsonContext.Default.DraftEvent,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<PlanView>> KeepAsync(
        Guid organizationId,
        Guid harborId,
        Guid changeId,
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
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var changeIdSegment = ApiRequest.EncodePathParam(
            "change_id",
            changeId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/changes/{changeIdSegment}/plan/keep",
            "yggdrasil_changes_plan.keep"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.PlanView,
            requestOptions,
            cancellationToken
        );
    }
}
