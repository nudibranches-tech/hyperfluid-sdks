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

/// <summary>The <c>red_team.repositories</c> operations, as <see cref="IRedTeamApi.Repositories"/> exposes them; mock it in tests.</summary>
public interface IRedTeamRepositoriesApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IRedTeamRepositoriesApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<RedTeamRepositoryResponse>> ListAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="registerRedTeamRepositoryRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<RedTeamRepositoryResponse> CreateAsync(
        Guid organizationId,
        Guid harborId,
        RegisterRedTeamRepositoryRequest registerRedTeamRepositoryRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories/{repository_id}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="repositoryId">The <c>repository_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteAsync(
        Guid organizationId,
        Guid harborId,
        Guid repositoryId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories/{repository_id}/trend</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="repositoryId">The <c>repository_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<RedTeamRepositoryTrendResponse> RetrieveTrendAsync(
        Guid organizationId,
        Guid harborId,
        Guid repositoryId,
        RedTeamRepositoriesRetrieveTrendOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>red_team.repositories</c> operations, returning the status and headers of the response with its body.</summary>
public interface IRedTeamRepositoriesApiWithRawResponse
{
    /// <summary><see cref="IRedTeamRepositoriesApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<RedTeamRepositoryResponse>>> ListAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IRedTeamRepositoriesApi.CreateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="registerRedTeamRepositoryRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<RedTeamRepositoryResponse>> CreateAsync(
        Guid organizationId,
        Guid harborId,
        RegisterRedTeamRepositoryRequest registerRedTeamRepositoryRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IRedTeamRepositoriesApi.DeleteAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="repositoryId">The <c>repository_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteAsync(
        Guid organizationId,
        Guid harborId,
        Guid repositoryId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IRedTeamRepositoriesApi.RetrieveTrendAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="repositoryId">The <c>repository_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<RedTeamRepositoryTrendResponse>> RetrieveTrendAsync(
        Guid organizationId,
        Guid harborId,
        Guid repositoryId,
        RedTeamRepositoriesRetrieveTrendOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>red_team.repositories</c> operations. Get it from <see cref="RedTeamApi.Repositories"/>.</summary>
public sealed partial class RedTeamRepositoriesApi : IRedTeamRepositoriesApi
{
    internal RedTeamRepositoriesApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IRedTeamRepositoriesApi.WithRawResponse"/>
    public RedTeamRepositoriesApiWithRawResponse WithRawResponse { get; }

    IRedTeamRepositoriesApiWithRawResponse IRedTeamRepositoriesApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<List<RedTeamRepositoryResponse>> ListAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListAsync(organizationId, harborId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<RedTeamRepositoryResponse> CreateAsync(
        Guid organizationId,
        Guid harborId,
        RegisterRedTeamRepositoryRequest registerRedTeamRepositoryRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateAsync(organizationId, harborId, registerRedTeamRepositoryRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteAsync(
        Guid organizationId,
        Guid harborId,
        Guid repositoryId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteAsync(organizationId, harborId, repositoryId, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public async Task<RedTeamRepositoryTrendResponse> RetrieveTrendAsync(
        Guid organizationId,
        Guid harborId,
        Guid repositoryId,
        RedTeamRepositoriesRetrieveTrendOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveTrendAsync(organizationId, harborId, repositoryId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>red_team.repositories</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class RedTeamRepositoriesApiWithRawResponse : IRedTeamRepositoriesApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal RedTeamRepositoriesApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<RedTeamRepositoryResponse>>> ListAsync(
        Guid organizationId,
        Guid harborId,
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
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/red-team/repositories",
            "red_team_repositories.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListRedTeamRepositoryResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<RedTeamRepositoryResponse>> CreateAsync(
        Guid organizationId,
        Guid harborId,
        RegisterRedTeamRepositoryRequest registerRedTeamRepositoryRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(registerRedTeamRepositoryRequest);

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
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/red-team/repositories",
            "red_team_repositories.create"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(
            registerRedTeamRepositoryRequest,
            HyperfluidJsonContext.Default.RegisterRedTeamRepositoryRequest
        );
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.RedTeamRepositoryResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteAsync(
        Guid organizationId,
        Guid harborId,
        Guid repositoryId,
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
        var repositoryIdSegment = ApiRequest.EncodePathParam(
            "repository_id",
            repositoryId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/red-team/repositories/{repositoryIdSegment}",
            "red_team_repositories.delete"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<RedTeamRepositoryTrendResponse>> RetrieveTrendAsync(
        Guid organizationId,
        Guid harborId,
        Guid repositoryId,
        RedTeamRepositoriesRetrieveTrendOptions? options = null,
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
        var repositoryIdSegment = ApiRequest.EncodePathParam(
            "repository_id",
            repositoryId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/red-team/repositories/{repositoryIdSegment}/trend",
            "red_team_repositories.retrieve_trend"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("limit", options?.Limit);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.RedTeamRepositoryTrendResponse,
            requestOptions,
            cancellationToken
        );
    }
}
