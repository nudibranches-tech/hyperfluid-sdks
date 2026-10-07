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

/// <summary>The <c>managed_postgre_sq_ls</c> operations, as <see cref="IHyperfluidClient.ManagedPostgreSqLs"/> exposes them; mock it in tests.</summary>
public interface IManagedPostgreSqLsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IManagedPostgreSqLsApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<ManagedPostgresqlResponse>> ListOrganizationHarborManagedPostgresqlsAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls/crd</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="createManagedPostgresqlCrdRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ManagedPostgresqlResponse> CreateManagedPostgresqlCrdAsync(
        Guid organizationId,
        Guid harborId,
        CreateManagedPostgresqlCrdRequestBody createManagedPostgresqlCrdRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ManagedPostgresqlResponse> RetrieveOrganizationManagedPostgresqlAsync(
        Guid organizationId,
        Guid instanceId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ManagedPostgresqlCrdSpecResponse> RetrieveOrganizationManagedPostgresqlCrdAsync(
        Guid organizationId,
        Guid instanceId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteOrganizationManagedPostgresqlCrdAsync(
        Guid organizationId,
        Guid instanceId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>PATCH /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="patchManagedPostgresqlCrdRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task UpdateOrganizationManagedPostgresqlCrdAsync(
        Guid organizationId,
        Guid instanceId,
        PatchManagedPostgresqlCrdRequestBody patchManagedPostgresqlCrdRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/logs</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="UnauthorizedException">401: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<EventStream> ListOrganizationManagedPostgresqlLogsAsync(
        Guid organizationId,
        Guid instanceId,
        ManagedPostgreSqLsListOrganizationManagedPostgresqlLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>managed_postgre_sq_ls</c> operations, returning the status and headers of the response with its body.</summary>
public interface IManagedPostgreSqLsApiWithRawResponse
{
    /// <summary><see cref="IManagedPostgreSqLsApi.ListOrganizationHarborManagedPostgresqlsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<ManagedPostgresqlResponse>>> ListOrganizationHarborManagedPostgresqlsAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IManagedPostgreSqLsApi.CreateManagedPostgresqlCrdAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="createManagedPostgresqlCrdRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ManagedPostgresqlResponse>> CreateManagedPostgresqlCrdAsync(
        Guid organizationId,
        Guid harborId,
        CreateManagedPostgresqlCrdRequestBody createManagedPostgresqlCrdRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IManagedPostgreSqLsApi.RetrieveOrganizationManagedPostgresqlAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ManagedPostgresqlResponse>> RetrieveOrganizationManagedPostgresqlAsync(
        Guid organizationId,
        Guid instanceId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IManagedPostgreSqLsApi.RetrieveOrganizationManagedPostgresqlCrdAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ManagedPostgresqlCrdSpecResponse>> RetrieveOrganizationManagedPostgresqlCrdAsync(
        Guid organizationId,
        Guid instanceId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IManagedPostgreSqLsApi.DeleteOrganizationManagedPostgresqlCrdAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteOrganizationManagedPostgresqlCrdAsync(
        Guid organizationId,
        Guid instanceId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IManagedPostgreSqLsApi.UpdateOrganizationManagedPostgresqlCrdAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="patchManagedPostgresqlCrdRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> UpdateOrganizationManagedPostgresqlCrdAsync(
        Guid organizationId,
        Guid instanceId,
        PatchManagedPostgresqlCrdRequestBody patchManagedPostgresqlCrdRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IManagedPostgreSqLsApi.ListOrganizationManagedPostgresqlLogsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<EventStream>> ListOrganizationManagedPostgresqlLogsAsync(
        Guid organizationId,
        Guid instanceId,
        ManagedPostgreSqLsListOrganizationManagedPostgresqlLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>managed_postgre_sq_ls</c> operations. Get it from <see cref="HyperfluidClient.ManagedPostgreSqLs"/>.</summary>
public sealed partial class ManagedPostgreSqLsApi : IManagedPostgreSqLsApi
{
    internal ManagedPostgreSqLsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IManagedPostgreSqLsApi.WithRawResponse"/>
    public ManagedPostgreSqLsApiWithRawResponse WithRawResponse { get; }

    IManagedPostgreSqLsApiWithRawResponse IManagedPostgreSqLsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<List<ManagedPostgresqlResponse>> ListOrganizationHarborManagedPostgresqlsAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListOrganizationHarborManagedPostgresqlsAsync(organizationId, harborId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ManagedPostgresqlResponse> CreateManagedPostgresqlCrdAsync(
        Guid organizationId,
        Guid harborId,
        CreateManagedPostgresqlCrdRequestBody createManagedPostgresqlCrdRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateManagedPostgresqlCrdAsync(
                organizationId,
                harborId,
                createManagedPostgresqlCrdRequestBody,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ManagedPostgresqlResponse> RetrieveOrganizationManagedPostgresqlAsync(
        Guid organizationId,
        Guid instanceId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveOrganizationManagedPostgresqlAsync(organizationId, instanceId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ManagedPostgresqlCrdSpecResponse> RetrieveOrganizationManagedPostgresqlCrdAsync(
        Guid organizationId,
        Guid instanceId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveOrganizationManagedPostgresqlCrdAsync(
                organizationId,
                instanceId,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteOrganizationManagedPostgresqlCrdAsync(
        Guid organizationId,
        Guid instanceId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) =>
        WithRawResponse.DeleteOrganizationManagedPostgresqlCrdAsync(
            organizationId,
            instanceId,
            requestOptions,
            cancellationToken
        );

    /// <inheritdoc/>
    public Task UpdateOrganizationManagedPostgresqlCrdAsync(
        Guid organizationId,
        Guid instanceId,
        PatchManagedPostgresqlCrdRequestBody patchManagedPostgresqlCrdRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) =>
        WithRawResponse.UpdateOrganizationManagedPostgresqlCrdAsync(
            organizationId,
            instanceId,
            patchManagedPostgresqlCrdRequestBody,
            requestOptions,
            cancellationToken
        );

    /// <inheritdoc/>
    public async Task<EventStream> ListOrganizationManagedPostgresqlLogsAsync(
        Guid organizationId,
        Guid instanceId,
        ManagedPostgreSqLsListOrganizationManagedPostgresqlLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListOrganizationManagedPostgresqlLogsAsync(
                organizationId,
                instanceId,
                options,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>managed_postgre_sq_ls</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class ManagedPostgreSqLsApiWithRawResponse : IManagedPostgreSqLsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal ManagedPostgreSqLsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<ManagedPostgresqlResponse>>> ListOrganizationHarborManagedPostgresqlsAsync(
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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/managed-postgresqls",
            "managed_postgre_sq_ls.list_organization_harbor_managed_postgresqls"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListManagedPostgresqlResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ManagedPostgresqlResponse>> CreateManagedPostgresqlCrdAsync(
        Guid organizationId,
        Guid harborId,
        CreateManagedPostgresqlCrdRequestBody createManagedPostgresqlCrdRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createManagedPostgresqlCrdRequestBody);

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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/managed-postgresqls/crd",
            "managed_postgre_sq_ls.create_managed_postgresql_crd"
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
            createManagedPostgresqlCrdRequestBody,
            HyperfluidJsonContext.Default.CreateManagedPostgresqlCrdRequestBody
        );
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ManagedPostgresqlResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ManagedPostgresqlResponse>> RetrieveOrganizationManagedPostgresqlAsync(
        Guid organizationId,
        Guid instanceId,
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
        var instanceIdSegment = ApiRequest.EncodePathParam(
            "instance_id",
            instanceId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/managed-postgresqls/{instanceIdSegment}",
            "managed_postgre_sq_ls.retrieve_organization_managed_postgresql"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ManagedPostgresqlResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ManagedPostgresqlCrdSpecResponse>> RetrieveOrganizationManagedPostgresqlCrdAsync(
        Guid organizationId,
        Guid instanceId,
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
        var instanceIdSegment = ApiRequest.EncodePathParam(
            "instance_id",
            instanceId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/managed-postgresqls/{instanceIdSegment}/crd",
            "managed_postgre_sq_ls.retrieve_organization_managed_postgresql_crd"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ManagedPostgresqlCrdSpecResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteOrganizationManagedPostgresqlCrdAsync(
        Guid organizationId,
        Guid instanceId,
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
        var instanceIdSegment = ApiRequest.EncodePathParam(
            "instance_id",
            instanceId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/organizations/{organizationIdSegment}/managed-postgresqls/{instanceIdSegment}/crd",
            "managed_postgre_sq_ls.delete_organization_managed_postgresql_crd"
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
    public Task<ApiResponse> UpdateOrganizationManagedPostgresqlCrdAsync(
        Guid organizationId,
        Guid instanceId,
        PatchManagedPostgresqlCrdRequestBody patchManagedPostgresqlCrdRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(patchManagedPostgresqlCrdRequestBody);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var instanceIdSegment = ApiRequest.EncodePathParam(
            "instance_id",
            instanceId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Patch,
            $"/api/v1/organizations/{organizationIdSegment}/managed-postgresqls/{instanceIdSegment}/crd",
            "managed_postgre_sq_ls.update_organization_managed_postgresql_crd"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(
            patchManagedPostgresqlCrdRequestBody,
            HyperfluidJsonContext.Default.PatchManagedPostgresqlCrdRequestBody
        );
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<EventStream>> ListOrganizationManagedPostgresqlLogsAsync(
        Guid organizationId,
        Guid instanceId,
        ManagedPostgreSqLsListOrganizationManagedPostgresqlLogsOptions? options = null,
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
        var instanceIdSegment = ApiRequest.EncodePathParam(
            "instance_id",
            instanceId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/managed-postgresqls/{instanceIdSegment}/logs",
            "managed_postgre_sq_ls.list_organization_managed_postgresql_logs"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("401", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("tail_lines", options?.TailLines);
        request.AddQuery("follow", options?.Follow);
        return _transport.SendEventStreamAsync(request, requestOptions, cancellationToken);
    }
}
