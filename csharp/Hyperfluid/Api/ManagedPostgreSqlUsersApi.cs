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

/// <summary>The <c>managed_postgre_sql_users</c> operations, as <see cref="IHyperfluidClient.ManagedPostgreSqlUsers"/> exposes them; mock it in tests.</summary>
public interface IManagedPostgreSqlUsersApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IManagedPostgreSqlUsersApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="clusterId">The <c>cluster_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<ManagedPostgresqlUserResponse>> ListOrganizationManagedPostgresqlUsersAsync(
        Guid organizationId,
        Guid clusterId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/crd</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="clusterId">The <c>cluster_id</c> path parameter.</param>
    /// <param name="createManagedPostgresqlUserCrdRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ManagedPostgresqlUserResponse> CreateCrdAsync(
        Guid organizationId,
        Guid clusterId,
        CreateManagedPostgresqlUserCrdRequestBody createManagedPostgresqlUserCrdRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="clusterId">The <c>cluster_id</c> path parameter.</param>
    /// <param name="userId">The <c>user_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ManagedPostgresqlUserResponse> RetrieveOrganizationManagedPostgresqlUserAsync(
        Guid organizationId,
        Guid clusterId,
        Guid userId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}/crd</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="clusterId">The <c>cluster_id</c> path parameter.</param>
    /// <param name="userId">The <c>user_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ManagedPostgresqlUserCrdSpecResponse> RetrieveOrganizationManagedPostgresqlUserCrdAsync(
        Guid organizationId,
        Guid clusterId,
        Guid userId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}/crd</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="clusterId">The <c>cluster_id</c> path parameter.</param>
    /// <param name="userId">The <c>user_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteOrganizationManagedPostgresqlUserCrdAsync(
        Guid organizationId,
        Guid clusterId,
        Guid userId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>PATCH /api/v1/organizations/{organization_id}/managed-postgresqls/{cluster_id}/users/{user_id}/crd</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="clusterId">The <c>cluster_id</c> path parameter.</param>
    /// <param name="userId">The <c>user_id</c> path parameter.</param>
    /// <param name="patchManagedPostgresqlUserCrdRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task UpdateOrganizationManagedPostgresqlUserCrdAsync(
        Guid organizationId,
        Guid clusterId,
        Guid userId,
        PatchManagedPostgresqlUserCrdRequestBody patchManagedPostgresqlUserCrdRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>managed_postgre_sql_users</c> operations, returning the status and headers of the response with its body.</summary>
public interface IManagedPostgreSqlUsersApiWithRawResponse
{
    /// <summary><see cref="IManagedPostgreSqlUsersApi.ListOrganizationManagedPostgresqlUsersAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="clusterId">The <c>cluster_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<ManagedPostgresqlUserResponse>>> ListOrganizationManagedPostgresqlUsersAsync(
        Guid organizationId,
        Guid clusterId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IManagedPostgreSqlUsersApi.CreateCrdAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="clusterId">The <c>cluster_id</c> path parameter.</param>
    /// <param name="createManagedPostgresqlUserCrdRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ManagedPostgresqlUserResponse>> CreateCrdAsync(
        Guid organizationId,
        Guid clusterId,
        CreateManagedPostgresqlUserCrdRequestBody createManagedPostgresqlUserCrdRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IManagedPostgreSqlUsersApi.RetrieveOrganizationManagedPostgresqlUserAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="clusterId">The <c>cluster_id</c> path parameter.</param>
    /// <param name="userId">The <c>user_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ManagedPostgresqlUserResponse>> RetrieveOrganizationManagedPostgresqlUserAsync(
        Guid organizationId,
        Guid clusterId,
        Guid userId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IManagedPostgreSqlUsersApi.RetrieveOrganizationManagedPostgresqlUserCrdAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="clusterId">The <c>cluster_id</c> path parameter.</param>
    /// <param name="userId">The <c>user_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ManagedPostgresqlUserCrdSpecResponse>> RetrieveOrganizationManagedPostgresqlUserCrdAsync(
        Guid organizationId,
        Guid clusterId,
        Guid userId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IManagedPostgreSqlUsersApi.DeleteOrganizationManagedPostgresqlUserCrdAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="clusterId">The <c>cluster_id</c> path parameter.</param>
    /// <param name="userId">The <c>user_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteOrganizationManagedPostgresqlUserCrdAsync(
        Guid organizationId,
        Guid clusterId,
        Guid userId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IManagedPostgreSqlUsersApi.UpdateOrganizationManagedPostgresqlUserCrdAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="clusterId">The <c>cluster_id</c> path parameter.</param>
    /// <param name="userId">The <c>user_id</c> path parameter.</param>
    /// <param name="patchManagedPostgresqlUserCrdRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> UpdateOrganizationManagedPostgresqlUserCrdAsync(
        Guid organizationId,
        Guid clusterId,
        Guid userId,
        PatchManagedPostgresqlUserCrdRequestBody patchManagedPostgresqlUserCrdRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>managed_postgre_sql_users</c> operations. Get it from <see cref="HyperfluidClient.ManagedPostgreSqlUsers"/>.</summary>
public sealed partial class ManagedPostgreSqlUsersApi : IManagedPostgreSqlUsersApi
{
    internal ManagedPostgreSqlUsersApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IManagedPostgreSqlUsersApi.WithRawResponse"/>
    public ManagedPostgreSqlUsersApiWithRawResponse WithRawResponse { get; }

    IManagedPostgreSqlUsersApiWithRawResponse IManagedPostgreSqlUsersApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<List<ManagedPostgresqlUserResponse>> ListOrganizationManagedPostgresqlUsersAsync(
        Guid organizationId,
        Guid clusterId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListOrganizationManagedPostgresqlUsersAsync(organizationId, clusterId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ManagedPostgresqlUserResponse> CreateCrdAsync(
        Guid organizationId,
        Guid clusterId,
        CreateManagedPostgresqlUserCrdRequestBody createManagedPostgresqlUserCrdRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateCrdAsync(
                organizationId,
                clusterId,
                createManagedPostgresqlUserCrdRequestBody,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ManagedPostgresqlUserResponse> RetrieveOrganizationManagedPostgresqlUserAsync(
        Guid organizationId,
        Guid clusterId,
        Guid userId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveOrganizationManagedPostgresqlUserAsync(
                organizationId,
                clusterId,
                userId,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ManagedPostgresqlUserCrdSpecResponse> RetrieveOrganizationManagedPostgresqlUserCrdAsync(
        Guid organizationId,
        Guid clusterId,
        Guid userId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveOrganizationManagedPostgresqlUserCrdAsync(
                organizationId,
                clusterId,
                userId,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteOrganizationManagedPostgresqlUserCrdAsync(
        Guid organizationId,
        Guid clusterId,
        Guid userId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) =>
        WithRawResponse.DeleteOrganizationManagedPostgresqlUserCrdAsync(
            organizationId,
            clusterId,
            userId,
            requestOptions,
            cancellationToken
        );

    /// <inheritdoc/>
    public Task UpdateOrganizationManagedPostgresqlUserCrdAsync(
        Guid organizationId,
        Guid clusterId,
        Guid userId,
        PatchManagedPostgresqlUserCrdRequestBody patchManagedPostgresqlUserCrdRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) =>
        WithRawResponse.UpdateOrganizationManagedPostgresqlUserCrdAsync(
            organizationId,
            clusterId,
            userId,
            patchManagedPostgresqlUserCrdRequestBody,
            requestOptions,
            cancellationToken
        );
}

/// <summary>The <c>managed_postgre_sql_users</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class ManagedPostgreSqlUsersApiWithRawResponse : IManagedPostgreSqlUsersApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal ManagedPostgreSqlUsersApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<ManagedPostgresqlUserResponse>>> ListOrganizationManagedPostgresqlUsersAsync(
        Guid organizationId,
        Guid clusterId,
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
        var clusterIdSegment = ApiRequest.EncodePathParam(
            "cluster_id",
            clusterId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/managed-postgresqls/{clusterIdSegment}/users",
            "managed_postgre_sql_users.list_organization_managed_postgresql_users"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListManagedPostgresqlUserResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ManagedPostgresqlUserResponse>> CreateCrdAsync(
        Guid organizationId,
        Guid clusterId,
        CreateManagedPostgresqlUserCrdRequestBody createManagedPostgresqlUserCrdRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createManagedPostgresqlUserCrdRequestBody);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var clusterIdSegment = ApiRequest.EncodePathParam(
            "cluster_id",
            clusterId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/managed-postgresqls/{clusterIdSegment}/users/crd",
            "managed_postgre_sql_users.create_crd"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(
            createManagedPostgresqlUserCrdRequestBody,
            HyperfluidJsonContext.Default.CreateManagedPostgresqlUserCrdRequestBody
        );
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ManagedPostgresqlUserResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ManagedPostgresqlUserResponse>> RetrieveOrganizationManagedPostgresqlUserAsync(
        Guid organizationId,
        Guid clusterId,
        Guid userId,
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
        var clusterIdSegment = ApiRequest.EncodePathParam(
            "cluster_id",
            clusterId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var userIdSegment = ApiRequest.EncodePathParam(
            "user_id",
            userId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/managed-postgresqls/{clusterIdSegment}/users/{userIdSegment}",
            "managed_postgre_sql_users.retrieve_organization_managed_postgresql_user"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ManagedPostgresqlUserResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ManagedPostgresqlUserCrdSpecResponse>> RetrieveOrganizationManagedPostgresqlUserCrdAsync(
        Guid organizationId,
        Guid clusterId,
        Guid userId,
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
        var clusterIdSegment = ApiRequest.EncodePathParam(
            "cluster_id",
            clusterId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var userIdSegment = ApiRequest.EncodePathParam(
            "user_id",
            userId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/managed-postgresqls/{clusterIdSegment}/users/{userIdSegment}/crd",
            "managed_postgre_sql_users.retrieve_organization_managed_postgresql_user_crd"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ManagedPostgresqlUserCrdSpecResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteOrganizationManagedPostgresqlUserCrdAsync(
        Guid organizationId,
        Guid clusterId,
        Guid userId,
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
        var clusterIdSegment = ApiRequest.EncodePathParam(
            "cluster_id",
            clusterId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var userIdSegment = ApiRequest.EncodePathParam(
            "user_id",
            userId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/organizations/{organizationIdSegment}/managed-postgresqls/{clusterIdSegment}/users/{userIdSegment}/crd",
            "managed_postgre_sql_users.delete_organization_managed_postgresql_user_crd"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse> UpdateOrganizationManagedPostgresqlUserCrdAsync(
        Guid organizationId,
        Guid clusterId,
        Guid userId,
        PatchManagedPostgresqlUserCrdRequestBody patchManagedPostgresqlUserCrdRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(patchManagedPostgresqlUserCrdRequestBody);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var clusterIdSegment = ApiRequest.EncodePathParam(
            "cluster_id",
            clusterId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var userIdSegment = ApiRequest.EncodePathParam(
            "user_id",
            userId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Patch,
            $"/api/v1/organizations/{organizationIdSegment}/managed-postgresqls/{clusterIdSegment}/users/{userIdSegment}/crd",
            "managed_postgre_sql_users.update_organization_managed_postgresql_user_crd"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(
            patchManagedPostgresqlUserCrdRequestBody,
            HyperfluidJsonContext.Default.PatchManagedPostgresqlUserCrdRequestBody
        );
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }
}
