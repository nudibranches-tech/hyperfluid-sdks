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

/// <summary>The <c>dev_workstations_scm</c> operations, as <see cref="IHyperfluidClient.DevWorkstationsScm"/> exposes them; mock it in tests.</summary>
public interface IDevWorkstationsScmApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IDevWorkstationsScmApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/dev/scm/{secret_id}/branches</c>.</summary>
    /// <param name="secretId">The <c>secret_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnauthorizedException">401: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="RateLimitException">429: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 502: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 502: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<ScmBranch>> ListDevScmBranchesAsync(
        Guid secretId,
        DevWorkstationsScmListDevScmBranchesOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/dev/scm/{secret_id}/repositories</c>.</summary>
    /// <param name="secretId">The <c>secret_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnauthorizedException">401: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="RateLimitException">429: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 502: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 502: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<ScmRepository>> ListDevScmRepositoriesAsync(
        Guid secretId,
        DevWorkstationsScmListDevScmRepositoriesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/scm/{secret_id}/branches</c>.</summary>
    /// <param name="secretId">The <c>secret_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnauthorizedException">401: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="RateLimitException">429: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 502: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 502: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<ScmBranch>> ListScmBranchesAsync(
        Guid secretId,
        DevWorkstationsScmListScmBranchesOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/scm/{secret_id}/repositories</c>.</summary>
    /// <param name="secretId">The <c>secret_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnauthorizedException">401: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="RateLimitException">429: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 502: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 502: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<ScmRepository>> ListScmRepositoriesAsync(
        Guid secretId,
        DevWorkstationsScmListScmRepositoriesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>dev_workstations_scm</c> operations, returning the status and headers of the response with its body.</summary>
public interface IDevWorkstationsScmApiWithRawResponse
{
    /// <summary><see cref="IDevWorkstationsScmApi.ListDevScmBranchesAsync"/>, with the status and headers of the response.</summary>
    /// <param name="secretId">The <c>secret_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<ScmBranch>>> ListDevScmBranchesAsync(
        Guid secretId,
        DevWorkstationsScmListDevScmBranchesOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsScmApi.ListDevScmRepositoriesAsync"/>, with the status and headers of the response.</summary>
    /// <param name="secretId">The <c>secret_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<ScmRepository>>> ListDevScmRepositoriesAsync(
        Guid secretId,
        DevWorkstationsScmListDevScmRepositoriesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsScmApi.ListScmBranchesAsync"/>, with the status and headers of the response.</summary>
    /// <param name="secretId">The <c>secret_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<ScmBranch>>> ListScmBranchesAsync(
        Guid secretId,
        DevWorkstationsScmListScmBranchesOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsScmApi.ListScmRepositoriesAsync"/>, with the status and headers of the response.</summary>
    /// <param name="secretId">The <c>secret_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<ScmRepository>>> ListScmRepositoriesAsync(
        Guid secretId,
        DevWorkstationsScmListScmRepositoriesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>dev_workstations_scm</c> operations. Get it from <see cref="HyperfluidClient.DevWorkstationsScm"/>.</summary>
public sealed partial class DevWorkstationsScmApi : IDevWorkstationsScmApi
{
    internal DevWorkstationsScmApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IDevWorkstationsScmApi.WithRawResponse"/>
    public DevWorkstationsScmApiWithRawResponse WithRawResponse { get; }

    IDevWorkstationsScmApiWithRawResponse IDevWorkstationsScmApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<List<ScmBranch>> ListDevScmBranchesAsync(
        Guid secretId,
        DevWorkstationsScmListDevScmBranchesOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListDevScmBranchesAsync(secretId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<List<ScmRepository>> ListDevScmRepositoriesAsync(
        Guid secretId,
        DevWorkstationsScmListDevScmRepositoriesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListDevScmRepositoriesAsync(secretId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<List<ScmBranch>> ListScmBranchesAsync(
        Guid secretId,
        DevWorkstationsScmListScmBranchesOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListScmBranchesAsync(secretId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<List<ScmRepository>> ListScmRepositoriesAsync(
        Guid secretId,
        DevWorkstationsScmListScmRepositoriesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListScmRepositoriesAsync(secretId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>dev_workstations_scm</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class DevWorkstationsScmApiWithRawResponse : IDevWorkstationsScmApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal DevWorkstationsScmApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<ScmBranch>>> ListDevScmBranchesAsync(
        Guid secretId,
        DevWorkstationsScmListDevScmBranchesOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(options);

        var secretIdSegment = ApiRequest.EncodePathParam(
            "secret_id",
            secretId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/dev/scm/{secretIdSegment}/branches",
            "dev_workstations_scm.list_dev_scm_branches"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("401", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("429", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
            new("502", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("repo", options.Repo);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListScmBranch,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<ScmRepository>>> ListDevScmRepositoriesAsync(
        Guid secretId,
        DevWorkstationsScmListDevScmRepositoriesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var secretIdSegment = ApiRequest.EncodePathParam(
            "secret_id",
            secretId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/dev/scm/{secretIdSegment}/repositories",
            "dev_workstations_scm.list_dev_scm_repositories"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("401", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("429", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
            new("502", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("q", options?.Q);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListScmRepository,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<ScmBranch>>> ListScmBranchesAsync(
        Guid secretId,
        DevWorkstationsScmListScmBranchesOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(options);

        var secretIdSegment = ApiRequest.EncodePathParam(
            "secret_id",
            secretId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/scm/{secretIdSegment}/branches",
            "dev_workstations_scm.list_scm_branches"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("401", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("429", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
            new("502", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("repo", options.Repo);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListScmBranch,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<ScmRepository>>> ListScmRepositoriesAsync(
        Guid secretId,
        DevWorkstationsScmListScmRepositoriesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var secretIdSegment = ApiRequest.EncodePathParam(
            "secret_id",
            secretId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/scm/{secretIdSegment}/repositories",
            "dev_workstations_scm.list_scm_repositories"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("401", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("429", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
            new("502", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("q", options?.Q);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListScmRepository,
            requestOptions,
            cancellationToken
        );
    }
}
