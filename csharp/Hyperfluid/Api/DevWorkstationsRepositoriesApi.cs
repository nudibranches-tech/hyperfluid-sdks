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

/// <summary>The <c>dev_workstations_repositories</c> operations, as <see cref="IHyperfluidClient.DevWorkstationsRepositories"/> exposes them; mock it in tests.</summary>
public interface IDevWorkstationsRepositoriesApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IDevWorkstationsRepositoriesApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/dev/workstations/{id}/repositories</c>.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<WorkstationRepositoryResponse>> ListDevWorkstationRepositoriesAsync(
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/dev/workstations/{id}/repositories</c>.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="workstationRepositoryInput">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AddWorkstationRepositoryResponse> CreateDevWorkstationRepositoryAsync(
        Guid id,
        WorkstationRepositoryInput workstationRepositoryInput,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/dev/workstations/{id}/repositories/{repo_id}</c>.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="repoId">The <c>repo_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteDevWorkstationRepositoryAsync(
        Guid id,
        Guid repoId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>dev_workstations_repositories</c> operations, returning the status and headers of the response with its body.</summary>
public interface IDevWorkstationsRepositoriesApiWithRawResponse
{
    /// <summary><see cref="IDevWorkstationsRepositoriesApi.ListDevWorkstationRepositoriesAsync"/>, with the status and headers of the response.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<WorkstationRepositoryResponse>>> ListDevWorkstationRepositoriesAsync(
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsRepositoriesApi.CreateDevWorkstationRepositoryAsync"/>, with the status and headers of the response.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="workstationRepositoryInput">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AddWorkstationRepositoryResponse>> CreateDevWorkstationRepositoryAsync(
        Guid id,
        WorkstationRepositoryInput workstationRepositoryInput,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsRepositoriesApi.DeleteDevWorkstationRepositoryAsync"/>, with the status and headers of the response.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="repoId">The <c>repo_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteDevWorkstationRepositoryAsync(
        Guid id,
        Guid repoId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>dev_workstations_repositories</c> operations. Get it from <see cref="HyperfluidClient.DevWorkstationsRepositories"/>.</summary>
public sealed partial class DevWorkstationsRepositoriesApi : IDevWorkstationsRepositoriesApi
{
    internal DevWorkstationsRepositoriesApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IDevWorkstationsRepositoriesApi.WithRawResponse"/>
    public DevWorkstationsRepositoriesApiWithRawResponse WithRawResponse { get; }

    IDevWorkstationsRepositoriesApiWithRawResponse IDevWorkstationsRepositoriesApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<List<WorkstationRepositoryResponse>> ListDevWorkstationRepositoriesAsync(
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListDevWorkstationRepositoriesAsync(id, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<AddWorkstationRepositoryResponse> CreateDevWorkstationRepositoryAsync(
        Guid id,
        WorkstationRepositoryInput workstationRepositoryInput,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateDevWorkstationRepositoryAsync(id, workstationRepositoryInput, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteDevWorkstationRepositoryAsync(
        Guid id,
        Guid repoId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteDevWorkstationRepositoryAsync(id, repoId, requestOptions, cancellationToken);
}

/// <summary>The <c>dev_workstations_repositories</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class DevWorkstationsRepositoriesApiWithRawResponse : IDevWorkstationsRepositoriesApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal DevWorkstationsRepositoriesApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<WorkstationRepositoryResponse>>> ListDevWorkstationRepositoriesAsync(
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/dev/workstations/{idSegment}/repositories",
            "dev_workstations_repositories.list_dev_workstation_repositories"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListWorkstationRepositoryResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AddWorkstationRepositoryResponse>> CreateDevWorkstationRepositoryAsync(
        Guid id,
        WorkstationRepositoryInput workstationRepositoryInput,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(workstationRepositoryInput);

        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/dev/workstations/{idSegment}/repositories",
            "dev_workstations_repositories.create_dev_workstation_repository"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(workstationRepositoryInput, HyperfluidJsonContext.Default.WorkstationRepositoryInput);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AddWorkstationRepositoryResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteDevWorkstationRepositoryAsync(
        Guid id,
        Guid repoId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var repoIdSegment = ApiRequest.EncodePathParam(
            "repo_id",
            repoId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/dev/workstations/{idSegment}/repositories/{repoIdSegment}",
            "dev_workstations_repositories.delete_dev_workstation_repository"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }
}
