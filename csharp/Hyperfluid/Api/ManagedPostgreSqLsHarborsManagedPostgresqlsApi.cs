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

/// <summary>The <c>managed_postgre_sq_ls.harbors.managed_postgresqls</c> operations, as <see cref="IManagedPostgreSqLsHarborsApi.ManagedPostgresqls"/> exposes them; mock it in tests.</summary>
public interface IManagedPostgreSqLsHarborsManagedPostgresqlsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IManagedPostgreSqLsHarborsManagedPostgresqlsApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<ManagedPostgresqlResponse>> ListAsync(
        Guid organizationId,
        Guid harborId,
        ManagedPostgreSqLsHarborsManagedPostgresqlsListOptions? options = null,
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
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ManagedPostgresqlResponse> CreateCrdAsync(
        Guid organizationId,
        Guid harborId,
        CreateManagedPostgresqlCrdRequestBody createManagedPostgresqlCrdRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>managed_postgre_sq_ls.harbors.managed_postgresqls</c> operations, returning the status and headers of the response with its body.</summary>
public interface IManagedPostgreSqLsHarborsManagedPostgresqlsApiWithRawResponse
{
    /// <summary><see cref="IManagedPostgreSqLsHarborsManagedPostgresqlsApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<ManagedPostgresqlResponse>>> ListAsync(
        Guid organizationId,
        Guid harborId,
        ManagedPostgreSqLsHarborsManagedPostgresqlsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IManagedPostgreSqLsHarborsManagedPostgresqlsApi.CreateCrdAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="createManagedPostgresqlCrdRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ManagedPostgresqlResponse>> CreateCrdAsync(
        Guid organizationId,
        Guid harborId,
        CreateManagedPostgresqlCrdRequestBody createManagedPostgresqlCrdRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>managed_postgre_sq_ls.harbors.managed_postgresqls</c> operations. Get it from <see cref="ManagedPostgreSqLsHarborsApi.ManagedPostgresqls"/>.</summary>
public sealed partial class ManagedPostgreSqLsHarborsManagedPostgresqlsApi
    : IManagedPostgreSqLsHarborsManagedPostgresqlsApi
{
    internal ManagedPostgreSqLsHarborsManagedPostgresqlsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IManagedPostgreSqLsHarborsManagedPostgresqlsApi.WithRawResponse"/>
    public ManagedPostgreSqLsHarborsManagedPostgresqlsApiWithRawResponse WithRawResponse { get; }

    IManagedPostgreSqLsHarborsManagedPostgresqlsApiWithRawResponse IManagedPostgreSqLsHarborsManagedPostgresqlsApi.WithRawResponse =>
        WithRawResponse;

    /// <inheritdoc/>
    public async Task<List<ManagedPostgresqlResponse>> ListAsync(
        Guid organizationId,
        Guid harborId,
        ManagedPostgreSqLsHarborsManagedPostgresqlsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListAsync(organizationId, harborId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ManagedPostgresqlResponse> CreateCrdAsync(
        Guid organizationId,
        Guid harborId,
        CreateManagedPostgresqlCrdRequestBody createManagedPostgresqlCrdRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateCrdAsync(
                organizationId,
                harborId,
                createManagedPostgresqlCrdRequestBody,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>managed_postgre_sq_ls.harbors.managed_postgresqls</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class ManagedPostgreSqLsHarborsManagedPostgresqlsApiWithRawResponse
    : IManagedPostgreSqLsHarborsManagedPostgresqlsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal ManagedPostgreSqLsHarborsManagedPostgresqlsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<ManagedPostgresqlResponse>>> ListAsync(
        Guid organizationId,
        Guid harborId,
        ManagedPostgreSqLsHarborsManagedPostgresqlsListOptions? options = null,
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
            "managed_postgre_sq_ls_harbors_managed_postgresqls.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("slug", options?.Slug);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListManagedPostgresqlResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ManagedPostgresqlResponse>> CreateCrdAsync(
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
            "managed_postgre_sq_ls_harbors_managed_postgresqls.create_crd"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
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
}
