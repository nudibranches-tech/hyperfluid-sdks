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

/// <summary>The <c>user_pools.clients</c> operations, as <see cref="IUserPoolsApi.Clients"/> exposes them; mock it in tests.</summary>
public interface IUserPoolsClientsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IUserPoolsClientsApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="poolName">The <c>pool_name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<UserPoolClientView>> ListAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="poolName">The <c>pool_name</c> path parameter.</param>
    /// <param name="createUserPoolClientRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<UserPoolClientView> CreateAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        CreateUserPoolClientRequest createUserPoolClientRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="poolName">The <c>pool_name</c> path parameter.</param>
    /// <param name="clientName">The <c>client_name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string clientName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>PATCH /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="poolName">The <c>pool_name</c> path parameter.</param>
    /// <param name="clientName">The <c>client_name</c> path parameter.</param>
    /// <param name="updateUserPoolClientRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<UserPoolClientView> UpdateAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string clientName,
        UpdateUserPoolClientRequest updateUserPoolClientRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}/credentials</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="poolName">The <c>pool_name</c> path parameter.</param>
    /// <param name="clientName">The <c>client_name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<UserPoolClientCredentials> ListCredentialsAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string clientName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/user-pools/{pool_name}/clients/{client_name}/rotate-secret</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="poolName">The <c>pool_name</c> path parameter.</param>
    /// <param name="clientName">The <c>client_name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task RotateSecretAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string clientName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>user_pools.clients</c> operations, returning the status and headers of the response with its body.</summary>
public interface IUserPoolsClientsApiWithRawResponse
{
    /// <summary><see cref="IUserPoolsClientsApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="poolName">The <c>pool_name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<UserPoolClientView>>> ListAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IUserPoolsClientsApi.CreateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="poolName">The <c>pool_name</c> path parameter.</param>
    /// <param name="createUserPoolClientRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<UserPoolClientView>> CreateAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        CreateUserPoolClientRequest createUserPoolClientRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IUserPoolsClientsApi.DeleteAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="poolName">The <c>pool_name</c> path parameter.</param>
    /// <param name="clientName">The <c>client_name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string clientName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IUserPoolsClientsApi.UpdateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="poolName">The <c>pool_name</c> path parameter.</param>
    /// <param name="clientName">The <c>client_name</c> path parameter.</param>
    /// <param name="updateUserPoolClientRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<UserPoolClientView>> UpdateAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string clientName,
        UpdateUserPoolClientRequest updateUserPoolClientRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IUserPoolsClientsApi.ListCredentialsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="poolName">The <c>pool_name</c> path parameter.</param>
    /// <param name="clientName">The <c>client_name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<UserPoolClientCredentials>> ListCredentialsAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string clientName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IUserPoolsClientsApi.RotateSecretAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="poolName">The <c>pool_name</c> path parameter.</param>
    /// <param name="clientName">The <c>client_name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> RotateSecretAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string clientName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>user_pools.clients</c> operations. Get it from <see cref="UserPoolsApi.Clients"/>.</summary>
public sealed partial class UserPoolsClientsApi : IUserPoolsClientsApi
{
    internal UserPoolsClientsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IUserPoolsClientsApi.WithRawResponse"/>
    public UserPoolsClientsApiWithRawResponse WithRawResponse { get; }

    IUserPoolsClientsApiWithRawResponse IUserPoolsClientsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<List<UserPoolClientView>> ListAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListAsync(organizationId, harborId, poolName, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<UserPoolClientView> CreateAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        CreateUserPoolClientRequest createUserPoolClientRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateAsync(
                organizationId,
                harborId,
                poolName,
                createUserPoolClientRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string clientName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteAsync(organizationId, harborId, poolName, clientName, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public async Task<UserPoolClientView> UpdateAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string clientName,
        UpdateUserPoolClientRequest updateUserPoolClientRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateAsync(
                organizationId,
                harborId,
                poolName,
                clientName,
                updateUserPoolClientRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<UserPoolClientCredentials> ListCredentialsAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string clientName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListCredentialsAsync(organizationId, harborId, poolName, clientName, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task RotateSecretAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string clientName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) =>
        WithRawResponse.RotateSecretAsync(
            organizationId,
            harborId,
            poolName,
            clientName,
            requestOptions,
            cancellationToken
        );
}

/// <summary>The <c>user_pools.clients</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class UserPoolsClientsApiWithRawResponse : IUserPoolsClientsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal UserPoolsClientsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<UserPoolClientView>>> ListAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/user-pools/{Uri.EscapeDataString(poolName)}/clients",
            "user_pools_clients.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListUserPoolClientView,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<UserPoolClientView>> CreateAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        CreateUserPoolClientRequest createUserPoolClientRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(poolName);
        ArgumentNullException.ThrowIfNull(createUserPoolClientRequest);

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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/user-pools/{Uri.EscapeDataString(poolName)}/clients",
            "user_pools_clients.create"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(createUserPoolClientRequest, HyperfluidJsonContext.Default.CreateUserPoolClientRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.UserPoolClientView,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string clientName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(poolName);
        ArgumentException.ThrowIfNullOrEmpty(clientName);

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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/user-pools/{Uri.EscapeDataString(poolName)}/clients/{Uri.EscapeDataString(clientName)}",
            "user_pools_clients.delete"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<UserPoolClientView>> UpdateAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string clientName,
        UpdateUserPoolClientRequest updateUserPoolClientRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(poolName);
        ArgumentException.ThrowIfNullOrEmpty(clientName);
        ArgumentNullException.ThrowIfNull(updateUserPoolClientRequest);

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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/user-pools/{Uri.EscapeDataString(poolName)}/clients/{Uri.EscapeDataString(clientName)}",
            "user_pools_clients.update"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(updateUserPoolClientRequest, HyperfluidJsonContext.Default.UpdateUserPoolClientRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.UserPoolClientView,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<UserPoolClientCredentials>> ListCredentialsAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string clientName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(poolName);
        ArgumentException.ThrowIfNullOrEmpty(clientName);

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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/user-pools/{Uri.EscapeDataString(poolName)}/clients/{Uri.EscapeDataString(clientName)}/credentials",
            "user_pools_clients.list_credentials"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.UserPoolClientCredentials,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> RotateSecretAsync(
        Guid organizationId,
        Guid harborId,
        string poolName,
        string clientName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(poolName);
        ArgumentException.ThrowIfNullOrEmpty(clientName);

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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/user-pools/{Uri.EscapeDataString(poolName)}/clients/{Uri.EscapeDataString(clientName)}/rotate-secret",
            "user_pools_clients.rotate_secret"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }
}
