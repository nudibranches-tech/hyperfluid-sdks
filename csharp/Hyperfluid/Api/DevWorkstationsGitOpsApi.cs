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

/// <summary>The <c>dev_workstations_git_ops</c> operations, as <see cref="IHyperfluidClient.DevWorkstationsGitOps"/> exposes them; mock it in tests.</summary>
public interface IDevWorkstationsGitOpsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IDevWorkstationsGitOpsApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/dev/workstations/{id}/agent/git/branches</c>.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<BranchList> ListDevWorkstationAgentGitBranchesAsync(
        Guid id,
        DevWorkstationsGitOpsListDevWorkstationAgentGitBranchesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/dev/workstations/{id}/agent/git/checkout</c>.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="checkoutRequest">The request body.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<BranchList> AgentGitCheckoutDevWorkstationAsync(
        Guid id,
        CheckoutRequest checkoutRequest,
        DevWorkstationsGitOpsAgentGitCheckoutDevWorkstationOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/dev/workstations/{id}/agent/git/commit</c>.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="commitRequest">The request body.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<CommitResponse> AgentGitCommitDevWorkstationAsync(
        Guid id,
        CommitRequest commitRequest,
        DevWorkstationsGitOpsAgentGitCommitDevWorkstationOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/dev/workstations/{id}/agent/git/diff</c>.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<GitDiff> RetrieveDevWorkstationAgentGitDiffAsync(
        Guid id,
        DevWorkstationsGitOpsRetrieveDevWorkstationAgentGitDiffOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/dev/workstations/{id}/agent/git/discard</c>.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="discardRequest">The request body.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task AgentGitDiscardDevWorkstationAsync(
        Guid id,
        DiscardRequest discardRequest,
        DevWorkstationsGitOpsAgentGitDiscardDevWorkstationOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/dev/workstations/{id}/agent/git/pr</c>.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="prRequest">The request body.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<PrResponse> AgentGitDevWorkstationAsync(
        Guid id,
        PrRequest prRequest,
        DevWorkstationsGitOpsAgentGitDevWorkstationOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/dev/workstations/{id}/agent/git/prs</c>.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<PrSummary>> ListDevWorkstationAgentGitPrsAsync(
        Guid id,
        DevWorkstationsGitOpsListDevWorkstationAgentGitPrsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/dev/workstations/{id}/agent/git/repos</c>.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<GitRepoStatus>> ListDevWorkstationAgentGitReposAsync(
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>dev_workstations_git_ops</c> operations, returning the status and headers of the response with its body.</summary>
public interface IDevWorkstationsGitOpsApiWithRawResponse
{
    /// <summary><see cref="IDevWorkstationsGitOpsApi.ListDevWorkstationAgentGitBranchesAsync"/>, with the status and headers of the response.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<BranchList>> ListDevWorkstationAgentGitBranchesAsync(
        Guid id,
        DevWorkstationsGitOpsListDevWorkstationAgentGitBranchesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsGitOpsApi.AgentGitCheckoutDevWorkstationAsync"/>, with the status and headers of the response.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="checkoutRequest">The request body.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<BranchList>> AgentGitCheckoutDevWorkstationAsync(
        Guid id,
        CheckoutRequest checkoutRequest,
        DevWorkstationsGitOpsAgentGitCheckoutDevWorkstationOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsGitOpsApi.AgentGitCommitDevWorkstationAsync"/>, with the status and headers of the response.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="commitRequest">The request body.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<CommitResponse>> AgentGitCommitDevWorkstationAsync(
        Guid id,
        CommitRequest commitRequest,
        DevWorkstationsGitOpsAgentGitCommitDevWorkstationOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsGitOpsApi.RetrieveDevWorkstationAgentGitDiffAsync"/>, with the status and headers of the response.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<GitDiff>> RetrieveDevWorkstationAgentGitDiffAsync(
        Guid id,
        DevWorkstationsGitOpsRetrieveDevWorkstationAgentGitDiffOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsGitOpsApi.AgentGitDiscardDevWorkstationAsync"/>, with the status and headers of the response.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="discardRequest">The request body.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> AgentGitDiscardDevWorkstationAsync(
        Guid id,
        DiscardRequest discardRequest,
        DevWorkstationsGitOpsAgentGitDiscardDevWorkstationOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsGitOpsApi.AgentGitDevWorkstationAsync"/>, with the status and headers of the response.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="prRequest">The request body.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<PrResponse>> AgentGitDevWorkstationAsync(
        Guid id,
        PrRequest prRequest,
        DevWorkstationsGitOpsAgentGitDevWorkstationOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsGitOpsApi.ListDevWorkstationAgentGitPrsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<PrSummary>>> ListDevWorkstationAgentGitPrsAsync(
        Guid id,
        DevWorkstationsGitOpsListDevWorkstationAgentGitPrsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsGitOpsApi.ListDevWorkstationAgentGitReposAsync"/>, with the status and headers of the response.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<GitRepoStatus>>> ListDevWorkstationAgentGitReposAsync(
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>dev_workstations_git_ops</c> operations. Get it from <see cref="HyperfluidClient.DevWorkstationsGitOps"/>.</summary>
public sealed partial class DevWorkstationsGitOpsApi : IDevWorkstationsGitOpsApi
{
    internal DevWorkstationsGitOpsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IDevWorkstationsGitOpsApi.WithRawResponse"/>
    public DevWorkstationsGitOpsApiWithRawResponse WithRawResponse { get; }

    IDevWorkstationsGitOpsApiWithRawResponse IDevWorkstationsGitOpsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<BranchList> ListDevWorkstationAgentGitBranchesAsync(
        Guid id,
        DevWorkstationsGitOpsListDevWorkstationAgentGitBranchesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListDevWorkstationAgentGitBranchesAsync(id, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<BranchList> AgentGitCheckoutDevWorkstationAsync(
        Guid id,
        CheckoutRequest checkoutRequest,
        DevWorkstationsGitOpsAgentGitCheckoutDevWorkstationOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .AgentGitCheckoutDevWorkstationAsync(id, checkoutRequest, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<CommitResponse> AgentGitCommitDevWorkstationAsync(
        Guid id,
        CommitRequest commitRequest,
        DevWorkstationsGitOpsAgentGitCommitDevWorkstationOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .AgentGitCommitDevWorkstationAsync(id, commitRequest, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<GitDiff> RetrieveDevWorkstationAgentGitDiffAsync(
        Guid id,
        DevWorkstationsGitOpsRetrieveDevWorkstationAgentGitDiffOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveDevWorkstationAgentGitDiffAsync(id, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task AgentGitDiscardDevWorkstationAsync(
        Guid id,
        DiscardRequest discardRequest,
        DevWorkstationsGitOpsAgentGitDiscardDevWorkstationOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) =>
        WithRawResponse.AgentGitDiscardDevWorkstationAsync(
            id,
            discardRequest,
            options,
            requestOptions,
            cancellationToken
        );

    /// <inheritdoc/>
    public async Task<PrResponse> AgentGitDevWorkstationAsync(
        Guid id,
        PrRequest prRequest,
        DevWorkstationsGitOpsAgentGitDevWorkstationOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .AgentGitDevWorkstationAsync(id, prRequest, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<List<PrSummary>> ListDevWorkstationAgentGitPrsAsync(
        Guid id,
        DevWorkstationsGitOpsListDevWorkstationAgentGitPrsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListDevWorkstationAgentGitPrsAsync(id, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<List<GitRepoStatus>> ListDevWorkstationAgentGitReposAsync(
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListDevWorkstationAgentGitReposAsync(id, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>dev_workstations_git_ops</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class DevWorkstationsGitOpsApiWithRawResponse : IDevWorkstationsGitOpsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal DevWorkstationsGitOpsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<BranchList>> ListDevWorkstationAgentGitBranchesAsync(
        Guid id,
        DevWorkstationsGitOpsListDevWorkstationAgentGitBranchesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/dev/workstations/{idSegment}/agent/git/branches",
            "dev_workstations_git_ops.list_dev_workstation_agent_git_branches"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("repo", options?.Repo);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.BranchList,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<BranchList>> AgentGitCheckoutDevWorkstationAsync(
        Guid id,
        CheckoutRequest checkoutRequest,
        DevWorkstationsGitOpsAgentGitCheckoutDevWorkstationOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(checkoutRequest);

        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/dev/workstations/{idSegment}/agent/git/checkout",
            "dev_workstations_git_ops.agent_git_checkout_dev_workstation"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("repo", options?.Repo);
        request.SetJsonBody(checkoutRequest, HyperfluidJsonContext.Default.CheckoutRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.BranchList,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<CommitResponse>> AgentGitCommitDevWorkstationAsync(
        Guid id,
        CommitRequest commitRequest,
        DevWorkstationsGitOpsAgentGitCommitDevWorkstationOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(commitRequest);

        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/dev/workstations/{idSegment}/agent/git/commit",
            "dev_workstations_git_ops.agent_git_commit_dev_workstation"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("repo", options?.Repo);
        request.SetJsonBody(commitRequest, HyperfluidJsonContext.Default.CommitRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.CommitResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<GitDiff>> RetrieveDevWorkstationAgentGitDiffAsync(
        Guid id,
        DevWorkstationsGitOpsRetrieveDevWorkstationAgentGitDiffOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/dev/workstations/{idSegment}/agent/git/diff",
            "dev_workstations_git_ops.retrieve_dev_workstation_agent_git_diff"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("repo", options?.Repo);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.GitDiff,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> AgentGitDiscardDevWorkstationAsync(
        Guid id,
        DiscardRequest discardRequest,
        DevWorkstationsGitOpsAgentGitDiscardDevWorkstationOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(discardRequest);

        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/dev/workstations/{idSegment}/agent/git/discard",
            "dev_workstations_git_ops.agent_git_discard_dev_workstation"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("repo", options?.Repo);
        request.SetJsonBody(discardRequest, HyperfluidJsonContext.Default.DiscardRequest);
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<PrResponse>> AgentGitDevWorkstationAsync(
        Guid id,
        PrRequest prRequest,
        DevWorkstationsGitOpsAgentGitDevWorkstationOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(prRequest);

        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/dev/workstations/{idSegment}/agent/git/pr",
            "dev_workstations_git_ops.agent_git_dev_workstation"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("repo", options?.Repo);
        request.SetJsonBody(prRequest, HyperfluidJsonContext.Default.PrRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.PrResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<PrSummary>>> ListDevWorkstationAgentGitPrsAsync(
        Guid id,
        DevWorkstationsGitOpsListDevWorkstationAgentGitPrsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/dev/workstations/{idSegment}/agent/git/prs",
            "dev_workstations_git_ops.list_dev_workstation_agent_git_prs"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("repo", options?.Repo);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListPrSummary,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<GitRepoStatus>>> ListDevWorkstationAgentGitReposAsync(
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/dev/workstations/{idSegment}/agent/git/repos",
            "dev_workstations_git_ops.list_dev_workstation_agent_git_repos"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListGitRepoStatus,
            requestOptions,
            cancellationToken
        );
    }
}
