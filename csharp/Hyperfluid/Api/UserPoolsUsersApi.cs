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

/// <summary>The <c>user_pools.users</c> operations, as <see cref="IUserPoolsApi.Users"/> exposes them; mock it in tests.</summary>
public interface IUserPoolsUsersApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IUserPoolsUsersApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="poolName">The <c>pool_name</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<PagePoolUser> ListAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        UserPoolsUsersListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="poolName">The <c>pool_name</c> path parameter.</param>
    /// <param name="userInvite">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="RateLimitException">429: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<PoolUser> CreateAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        UserInvite userInvite,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="poolName">The <c>pool_name</c> path parameter.</param>
    /// <param name="userId">The <c>user_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string userId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>PATCH /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="poolName">The <c>pool_name</c> path parameter.</param>
    /// <param name="userId">The <c>user_id</c> path parameter.</param>
    /// <param name="userUpdate">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<PoolUser> UpdateAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string userId,
        UserUpdate userUpdate,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/users/{user_id}/password-reset</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="poolName">The <c>pool_name</c> path parameter.</param>
    /// <param name="userId">The <c>user_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task PasswordResetAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string userId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>user_pools.users</c> operations, returning the status and headers of the response with its body.</summary>
public interface IUserPoolsUsersApiWithRawResponse
{
    /// <summary><see cref="IUserPoolsUsersApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="poolName">The <c>pool_name</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<PagePoolUser>> ListAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        UserPoolsUsersListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IUserPoolsUsersApi.CreateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="poolName">The <c>pool_name</c> path parameter.</param>
    /// <param name="userInvite">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<PoolUser>> CreateAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        UserInvite userInvite,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IUserPoolsUsersApi.DeleteAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="poolName">The <c>pool_name</c> path parameter.</param>
    /// <param name="userId">The <c>user_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string userId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IUserPoolsUsersApi.UpdateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="poolName">The <c>pool_name</c> path parameter.</param>
    /// <param name="userId">The <c>user_id</c> path parameter.</param>
    /// <param name="userUpdate">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<PoolUser>> UpdateAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string userId,
        UserUpdate userUpdate,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IUserPoolsUsersApi.PasswordResetAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="poolName">The <c>pool_name</c> path parameter.</param>
    /// <param name="userId">The <c>user_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> PasswordResetAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string userId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>user_pools.users</c> operations. Get it from <see cref="UserPoolsApi.Users"/>.</summary>
public sealed partial class UserPoolsUsersApi : IUserPoolsUsersApi
{
    internal UserPoolsUsersApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IUserPoolsUsersApi.WithRawResponse"/>
    public UserPoolsUsersApiWithRawResponse WithRawResponse { get; }

    IUserPoolsUsersApiWithRawResponse IUserPoolsUsersApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<PagePoolUser> ListAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        UserPoolsUsersListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListAsync(organizationId, harborId, poolName, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<PoolUser> CreateAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        UserInvite userInvite,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateAsync(organizationId, harborId, poolName, userInvite, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string userId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteAsync(organizationId, harborId, poolName, userId, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public async Task<PoolUser> UpdateAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string userId,
        UserUpdate userUpdate,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateAsync(organizationId, harborId, poolName, userId, userUpdate, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task PasswordResetAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string userId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) =>
        WithRawResponse.PasswordResetAsync(
            organizationId,
            harborId,
            poolName,
            userId,
            requestOptions,
            cancellationToken
        );
}

/// <summary>The <c>user_pools.users</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class UserPoolsUsersApiWithRawResponse : IUserPoolsUsersApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal UserPoolsUsersApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<PagePoolUser>> ListAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        UserPoolsUsersListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(poolName);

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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/user-pools/{Uri.EscapeDataString(poolName)}/users",
            "user_pools_users.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("search", options?.Search);
        request.AddQuery("first", options?.First);
        request.AddQuery("max", options?.Max);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.PagePoolUser,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<PoolUser>> CreateAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        UserInvite userInvite,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(poolName);
        ArgumentNullException.ThrowIfNull(userInvite);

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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/user-pools/{Uri.EscapeDataString(poolName)}/users",
            "user_pools_users.create"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("429", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(userInvite, HyperfluidJsonContext.Default.UserInvite);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.PoolUser,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string userId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(poolName);
        ArgumentException.ThrowIfNullOrEmpty(userId);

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
            HttpMethod.Delete,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/user-pools/{Uri.EscapeDataString(poolName)}/users/{Uri.EscapeDataString(userId)}",
            "user_pools_users.delete"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<PoolUser>> UpdateAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string userId,
        UserUpdate userUpdate,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(poolName);
        ArgumentException.ThrowIfNullOrEmpty(userId);
        ArgumentNullException.ThrowIfNull(userUpdate);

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
            HttpMethod.Patch,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/user-pools/{Uri.EscapeDataString(poolName)}/users/{Uri.EscapeDataString(userId)}",
            "user_pools_users.update"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(userUpdate, HyperfluidJsonContext.Default.UserUpdate);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.PoolUser,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> PasswordResetAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string userId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(poolName);
        ArgumentException.ThrowIfNullOrEmpty(userId);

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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/user-pools/{Uri.EscapeDataString(poolName)}/users/{Uri.EscapeDataString(userId)}/password-reset",
            "user_pools_users.password_reset"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }
}
