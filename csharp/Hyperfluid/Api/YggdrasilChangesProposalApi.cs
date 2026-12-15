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

/// <summary>The <c>yggdrasil.changes.proposal</c> operations, as <see cref="IYggdrasilChangesApi.Proposal"/> exposes them; mock it in tests.</summary>
public interface IYggdrasilChangesProposalApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IYggdrasilChangesProposalApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// Drop proposed Spec edits, or the whole proposal with its instruction.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="changeId">The <c>change_id</c> path parameter.</param>
    /// <param name="dropProposalRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ChangeView> DropAsync(
        Guid organizationId,
        Guid harborId,
        Guid changeId,
        DropProposalRequest dropProposalRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Keep proposed Spec edits (as the Builder wrote them, or with the person's words), or "Keep and
    /// build": the kept edits are written to the branch as the caller, then the instruction becomes a
    /// Plan revision with a Task and a run.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="changeId">The <c>change_id</c> path parameter.</param>
    /// <param name="keepProposalRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<InstructionResult> KeepAsync(
        Guid organizationId,
        Guid harborId,
        Guid changeId,
        KeepProposalRequest keepProposalRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>yggdrasil.changes.proposal</c> operations, returning the status and headers of the response with its body.</summary>
public interface IYggdrasilChangesProposalApiWithRawResponse
{
    /// <summary><see cref="IYggdrasilChangesProposalApi.DropAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="changeId">The <c>change_id</c> path parameter.</param>
    /// <param name="dropProposalRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ChangeView>> DropAsync(
        Guid organizationId,
        Guid harborId,
        Guid changeId,
        DropProposalRequest dropProposalRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IYggdrasilChangesProposalApi.KeepAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="changeId">The <c>change_id</c> path parameter.</param>
    /// <param name="keepProposalRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<InstructionResult>> KeepAsync(
        Guid organizationId,
        Guid harborId,
        Guid changeId,
        KeepProposalRequest keepProposalRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>yggdrasil.changes.proposal</c> operations. Get it from <see cref="YggdrasilChangesApi.Proposal"/>.</summary>
public sealed partial class YggdrasilChangesProposalApi : IYggdrasilChangesProposalApi
{
    internal YggdrasilChangesProposalApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IYggdrasilChangesProposalApi.WithRawResponse"/>
    public YggdrasilChangesProposalApiWithRawResponse WithRawResponse { get; }

    IYggdrasilChangesProposalApiWithRawResponse IYggdrasilChangesProposalApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<ChangeView> DropAsync(
        Guid organizationId,
        Guid harborId,
        Guid changeId,
        DropProposalRequest dropProposalRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .DropAsync(organizationId, harborId, changeId, dropProposalRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<InstructionResult> KeepAsync(
        Guid organizationId,
        Guid harborId,
        Guid changeId,
        KeepProposalRequest keepProposalRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .KeepAsync(organizationId, harborId, changeId, keepProposalRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>yggdrasil.changes.proposal</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class YggdrasilChangesProposalApiWithRawResponse : IYggdrasilChangesProposalApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal YggdrasilChangesProposalApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ChangeView>> DropAsync(
        Guid organizationId,
        Guid harborId,
        Guid changeId,
        DropProposalRequest dropProposalRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(dropProposalRequest);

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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/changes/{changeIdSegment}/proposal/drop",
            "yggdrasil_changes_proposal.drop"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(dropProposalRequest, HyperfluidJsonContext.Default.DropProposalRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ChangeView,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<InstructionResult>> KeepAsync(
        Guid organizationId,
        Guid harborId,
        Guid changeId,
        KeepProposalRequest keepProposalRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(keepProposalRequest);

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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/changes/{changeIdSegment}/proposal/keep",
            "yggdrasil_changes_proposal.keep"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(keepProposalRequest, HyperfluidJsonContext.Default.KeepProposalRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.InstructionResult,
            requestOptions,
            cancellationToken
        );
    }
}
