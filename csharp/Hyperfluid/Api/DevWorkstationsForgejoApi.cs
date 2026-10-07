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

/// <summary>The <c>dev_workstations_forgejo</c> operations, as <see cref="IHyperfluidClient.DevWorkstationsForgejo"/> exposes them; mock it in tests.</summary>
public interface IDevWorkstationsForgejoApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IDevWorkstationsForgejoApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/dev/forgejo/{harbor_id}/repositories</c>.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<ForgejoRepoEntry>> ListDevForgejoRepositoriesAsync(
        Guid harborId,
        DevWorkstationsForgejoListDevForgejoRepositoriesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/dev/forgejo/{harbor_id}/repositories/{owner}/{name}/branches</c>.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="owner">The <c>owner</c> path parameter.</param>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<string>> ListDevForgejoRepositoryBranchesAsync(
        Guid harborId,
        string owner,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>dev_workstations_forgejo</c> operations, returning the status and headers of the response with its body.</summary>
public interface IDevWorkstationsForgejoApiWithRawResponse
{
    /// <summary><see cref="IDevWorkstationsForgejoApi.ListDevForgejoRepositoriesAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<ForgejoRepoEntry>>> ListDevForgejoRepositoriesAsync(
        Guid harborId,
        DevWorkstationsForgejoListDevForgejoRepositoriesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsForgejoApi.ListDevForgejoRepositoryBranchesAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="owner">The <c>owner</c> path parameter.</param>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<string>>> ListDevForgejoRepositoryBranchesAsync(
        Guid harborId,
        string owner,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>dev_workstations_forgejo</c> operations. Get it from <see cref="HyperfluidClient.DevWorkstationsForgejo"/>.</summary>
public sealed partial class DevWorkstationsForgejoApi : IDevWorkstationsForgejoApi
{
    internal DevWorkstationsForgejoApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IDevWorkstationsForgejoApi.WithRawResponse"/>
    public DevWorkstationsForgejoApiWithRawResponse WithRawResponse { get; }

    IDevWorkstationsForgejoApiWithRawResponse IDevWorkstationsForgejoApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<List<ForgejoRepoEntry>> ListDevForgejoRepositoriesAsync(
        Guid harborId,
        DevWorkstationsForgejoListDevForgejoRepositoriesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListDevForgejoRepositoriesAsync(harborId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<List<string>> ListDevForgejoRepositoryBranchesAsync(
        Guid harborId,
        string owner,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListDevForgejoRepositoryBranchesAsync(harborId, owner, name, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>dev_workstations_forgejo</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class DevWorkstationsForgejoApiWithRawResponse : IDevWorkstationsForgejoApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal DevWorkstationsForgejoApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<ForgejoRepoEntry>>> ListDevForgejoRepositoriesAsync(
        Guid harborId,
        DevWorkstationsForgejoListDevForgejoRepositoriesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/dev/forgejo/{harborIdSegment}/repositories",
            "dev_workstations_forgejo.list_dev_forgejo_repositories"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("q", options?.Q);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListForgejoRepoEntry,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<string>>> ListDevForgejoRepositoryBranchesAsync(
        Guid harborId,
        string owner,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(owner);
        ArgumentException.ThrowIfNullOrEmpty(name);

        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/dev/forgejo/{harborIdSegment}/repositories/{Uri.EscapeDataString(owner)}/{Uri.EscapeDataString(name)}/branches",
            "dev_workstations_forgejo.list_dev_forgejo_repository_branches"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListString,
            requestOptions,
            cancellationToken
        );
    }
}
