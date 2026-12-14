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

/// <summary>The <c>yggdrasil.changes.instructions</c> operations, as <see cref="IYggdrasilChangesApi.Instructions"/> exposes them; mock it in tests.</summary>
public interface IYggdrasilChangesInstructionsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IYggdrasilChangesInstructionsApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// The instructions given to the Builder on a Change, the oldest first: each with the Spec edits
    /// proposed and kept, the run it started, the files that run changed and the tests of the Build of
    /// what it pushed.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="changeId">The <c>change_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<InstructionEntry>> ListAsync(
        Guid organizationId,
        Guid harborId,
        Guid changeId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Tell the Builder what to change (UX revision 9.9 F1). Answered at once (202) with the
    /// instruction kept in <c>reading</c>; the AI then reads it against the Change's Spec in the
    /// background: code-only, it becomes a Plan revision with a Task for it, then a run (<c>building</c>);
    /// a change of behaviour comes back as Spec edits proposed in the Change (<c>proposed</c>), which the
    /// person keeps, edits or drops before anything runs; edits reaching a feature the Change does not
    /// touch wait for <c>scope</c> (<c>needs_choice</c>); a question is answered (<c>answered</c>), even while a
    /// proposal waits or building is blocked; a refusal is kept on the row (<c>failed</c>, <c>error</c>:
    /// <c>proposal_pending</c> for an instruction while a proposal waits). <c>GET …/instructions</c> follows it.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="changeId">The <c>change_id</c> path parameter.</param>
    /// <param name="instructRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<InstructionView> CreateAsync(
        Guid organizationId,
        Guid harborId,
        Guid changeId,
        InstructRequest instructRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Pick a choice of the Builder's question (slice S6). Recorded on the question, once. A choice
    /// that changes something is sent as an instruction of its own, pointing where the question
    /// pointed, and answered like <c>POST …/instructions</c> (202, the new instruction being read); a
    /// "not now" changes nothing and the question comes back (200).
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="changeId">The <c>change_id</c> path parameter.</param>
    /// <param name="instructionId">The <c>instruction_id</c> path parameter.</param>
    /// <param name="chooseRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<InstructionView> ChooseAsync(
        Guid organizationId,
        Guid harborId,
        Guid changeId,
        Guid instructionId,
        ChooseRequest chooseRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>yggdrasil.changes.instructions</c> operations, returning the status and headers of the response with its body.</summary>
public interface IYggdrasilChangesInstructionsApiWithRawResponse
{
    /// <summary><see cref="IYggdrasilChangesInstructionsApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="changeId">The <c>change_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<InstructionEntry>>> ListAsync(
        Guid organizationId,
        Guid harborId,
        Guid changeId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IYggdrasilChangesInstructionsApi.CreateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="changeId">The <c>change_id</c> path parameter.</param>
    /// <param name="instructRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<InstructionView>> CreateAsync(
        Guid organizationId,
        Guid harborId,
        Guid changeId,
        InstructRequest instructRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IYggdrasilChangesInstructionsApi.ChooseAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="changeId">The <c>change_id</c> path parameter.</param>
    /// <param name="instructionId">The <c>instruction_id</c> path parameter.</param>
    /// <param name="chooseRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<InstructionView>> ChooseAsync(
        Guid organizationId,
        Guid harborId,
        Guid changeId,
        Guid instructionId,
        ChooseRequest chooseRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>yggdrasil.changes.instructions</c> operations. Get it from <see cref="YggdrasilChangesApi.Instructions"/>.</summary>
public sealed partial class YggdrasilChangesInstructionsApi : IYggdrasilChangesInstructionsApi
{
    internal YggdrasilChangesInstructionsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IYggdrasilChangesInstructionsApi.WithRawResponse"/>
    public YggdrasilChangesInstructionsApiWithRawResponse WithRawResponse { get; }

    IYggdrasilChangesInstructionsApiWithRawResponse IYggdrasilChangesInstructionsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<List<InstructionEntry>> ListAsync(
        Guid organizationId,
        Guid harborId,
        Guid changeId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListAsync(organizationId, harborId, changeId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<InstructionView> CreateAsync(
        Guid organizationId,
        Guid harborId,
        Guid changeId,
        InstructRequest instructRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateAsync(organizationId, harborId, changeId, instructRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<InstructionView> ChooseAsync(
        Guid organizationId,
        Guid harborId,
        Guid changeId,
        Guid instructionId,
        ChooseRequest chooseRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ChooseAsync(
                organizationId,
                harborId,
                changeId,
                instructionId,
                chooseRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>yggdrasil.changes.instructions</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class YggdrasilChangesInstructionsApiWithRawResponse : IYggdrasilChangesInstructionsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal YggdrasilChangesInstructionsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<InstructionEntry>>> ListAsync(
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
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/changes/{changeIdSegment}/instructions",
            "yggdrasil_changes_instructions.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListInstructionEntry,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<InstructionView>> CreateAsync(
        Guid organizationId,
        Guid harborId,
        Guid changeId,
        InstructRequest instructRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(instructRequest);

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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/changes/{changeIdSegment}/instructions",
            "yggdrasil_changes_instructions.create"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(instructRequest, HyperfluidJsonContext.Default.InstructRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.InstructionView,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<InstructionView>> ChooseAsync(
        Guid organizationId,
        Guid harborId,
        Guid changeId,
        Guid instructionId,
        ChooseRequest chooseRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(chooseRequest);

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
        var instructionIdSegment = ApiRequest.EncodePathParam(
            "instruction_id",
            instructionId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/changes/{changeIdSegment}/instructions/{instructionIdSegment}/choose",
            "yggdrasil_changes_instructions.choose"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(chooseRequest, HyperfluidJsonContext.Default.ChooseRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.InstructionView,
            requestOptions,
            cancellationToken
        );
    }
}
