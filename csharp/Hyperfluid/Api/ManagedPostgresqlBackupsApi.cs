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

/// <summary>The <c>managed_postgresql_backups</c> operations, as <see cref="IHyperfluidClient.ManagedPostgresqlBackups"/> exposes them; mock it in tests.</summary>
public interface IManagedPostgresqlBackupsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IManagedPostgresqlBackupsApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/managed-postgresql-backups/{backup_id}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="backupId">The <c>backup_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ManagedPostgresqlBackupResponse> RetrieveAsync(
        Guid organizationId,
        Guid backupId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/managed-postgresql-backups/{backup_id}/crd</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="backupId">The <c>backup_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ManagedPostgresqlBackupCrdResponse> RetrieveCrdAsync(
        Guid organizationId,
        Guid backupId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/v1/organizations/{organization_id}/managed-postgresql-backups/{backup_id}/crd</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="backupId">The <c>backup_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteCrdAsync(
        Guid organizationId,
        Guid backupId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/backups</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="managedPostgresqlId">The <c>managed_postgresql_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <returns>Awaited, the first <see cref="ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsPage"/>; enumerated with <c>await foreach</c>,
    /// every item of every page, each page fetched as the enumeration reaches it.</returns>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    AsyncPager<
        ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsPage,
        ManagedPostgresqlBackupResponse
    > ListOrganizationManagedPostgresqlBackupsAsync(
        Guid organizationId,
        Guid managedPostgresqlId,
        ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/backups/crd</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="managedPostgresqlId">The <c>managed_postgresql_id</c> path parameter.</param>
    /// <param name="createManagedPostgresqlBackupCrdRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ManagedPostgresqlBackupResponse> CreateCrdAsync(
        Guid organizationId,
        Guid managedPostgresqlId,
        CreateManagedPostgresqlBackupCrdRequestBody createManagedPostgresqlBackupCrdRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>managed_postgresql_backups</c> operations, returning the status and headers of the response with its body.</summary>
public interface IManagedPostgresqlBackupsApiWithRawResponse
{
    /// <summary><see cref="IManagedPostgresqlBackupsApi.RetrieveAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="backupId">The <c>backup_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ManagedPostgresqlBackupResponse>> RetrieveAsync(
        Guid organizationId,
        Guid backupId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IManagedPostgresqlBackupsApi.RetrieveCrdAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="backupId">The <c>backup_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ManagedPostgresqlBackupCrdResponse>> RetrieveCrdAsync(
        Guid organizationId,
        Guid backupId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IManagedPostgresqlBackupsApi.DeleteCrdAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="backupId">The <c>backup_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteCrdAsync(
        Guid organizationId,
        Guid backupId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>The single request of a page of <see cref="IManagedPostgresqlBackupsApi.ListOrganizationManagedPostgresqlBackupsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="managedPostgresqlId">The <c>managed_postgresql_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ManagedPostgresqlBackupsPage>> ListOrganizationManagedPostgresqlBackupsAsync(
        Guid organizationId,
        Guid managedPostgresqlId,
        ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IManagedPostgresqlBackupsApi.CreateCrdAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="managedPostgresqlId">The <c>managed_postgresql_id</c> path parameter.</param>
    /// <param name="createManagedPostgresqlBackupCrdRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ManagedPostgresqlBackupResponse>> CreateCrdAsync(
        Guid organizationId,
        Guid managedPostgresqlId,
        CreateManagedPostgresqlBackupCrdRequestBody createManagedPostgresqlBackupCrdRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>managed_postgresql_backups</c> operations. Get it from <see cref="HyperfluidClient.ManagedPostgresqlBackups"/>.</summary>
public sealed partial class ManagedPostgresqlBackupsApi : IManagedPostgresqlBackupsApi
{
    internal ManagedPostgresqlBackupsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IManagedPostgresqlBackupsApi.WithRawResponse"/>
    public ManagedPostgresqlBackupsApiWithRawResponse WithRawResponse { get; }

    IManagedPostgresqlBackupsApiWithRawResponse IManagedPostgresqlBackupsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<ManagedPostgresqlBackupResponse> RetrieveAsync(
        Guid organizationId,
        Guid backupId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveAsync(organizationId, backupId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ManagedPostgresqlBackupCrdResponse> RetrieveCrdAsync(
        Guid organizationId,
        Guid backupId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveCrdAsync(organizationId, backupId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteCrdAsync(
        Guid organizationId,
        Guid backupId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteCrdAsync(organizationId, backupId, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public AsyncPager<
        ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsPage,
        ManagedPostgresqlBackupResponse
    > ListOrganizationManagedPostgresqlBackupsAsync(
        Guid organizationId,
        Guid managedPostgresqlId,
        ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        return Paging.Numbered<
            ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsPage,
            ManagedPostgresqlBackupsPage,
            ManagedPostgresqlBackupResponse
        >(
            options?.Page ?? 0,
            0,
            pages: true,
            (param, ct) =>
                WithRawResponse.ListOrganizationManagedPostgresqlBackupsAsync(
                    organizationId,
                    managedPostgresqlId,
                    (options ?? new()) with
                    {
                        Page = (long)param,
                    },
                    requestOptions,
                    ct
                ),
            (body, items, next) => new(body, items, next),
            body => body.Data,
            null,
            null,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public async Task<ManagedPostgresqlBackupResponse> CreateCrdAsync(
        Guid organizationId,
        Guid managedPostgresqlId,
        CreateManagedPostgresqlBackupCrdRequestBody createManagedPostgresqlBackupCrdRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateCrdAsync(
                organizationId,
                managedPostgresqlId,
                createManagedPostgresqlBackupCrdRequestBody,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>managed_postgresql_backups</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class ManagedPostgresqlBackupsApiWithRawResponse : IManagedPostgresqlBackupsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal ManagedPostgresqlBackupsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ManagedPostgresqlBackupResponse>> RetrieveAsync(
        Guid organizationId,
        Guid backupId,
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
        var backupIdSegment = ApiRequest.EncodePathParam(
            "backup_id",
            backupId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/managed-postgresql-backups/{backupIdSegment}",
            "managed_postgresql_backups.retrieve"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ManagedPostgresqlBackupResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ManagedPostgresqlBackupCrdResponse>> RetrieveCrdAsync(
        Guid organizationId,
        Guid backupId,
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
        var backupIdSegment = ApiRequest.EncodePathParam(
            "backup_id",
            backupId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/managed-postgresql-backups/{backupIdSegment}/crd",
            "managed_postgresql_backups.retrieve_crd"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ManagedPostgresqlBackupCrdResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteCrdAsync(
        Guid organizationId,
        Guid backupId,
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
        var backupIdSegment = ApiRequest.EncodePathParam(
            "backup_id",
            backupId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/organizations/{organizationIdSegment}/managed-postgresql-backups/{backupIdSegment}/crd",
            "managed_postgresql_backups.delete_crd"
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
    public Task<ApiResponse<ManagedPostgresqlBackupsPage>> ListOrganizationManagedPostgresqlBackupsAsync(
        Guid organizationId,
        Guid managedPostgresqlId,
        ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsOptions? options = null,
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
        var managedPostgresqlIdSegment = ApiRequest.EncodePathParam(
            "managed_postgresql_id",
            managedPostgresqlId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/managed-postgresqls/{managedPostgresqlIdSegment}/backups",
            "managed_postgresql_backups.list_organization_managed_postgresql_backups"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("page", options?.Page);
        request.AddQuery("limit", options?.Limit);
        request.AddQuery("sort", options?.Sort);
        request.AddQuery("dir", options?.Dir);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ManagedPostgresqlBackupsPage,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ManagedPostgresqlBackupResponse>> CreateCrdAsync(
        Guid organizationId,
        Guid managedPostgresqlId,
        CreateManagedPostgresqlBackupCrdRequestBody createManagedPostgresqlBackupCrdRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createManagedPostgresqlBackupCrdRequestBody);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var managedPostgresqlIdSegment = ApiRequest.EncodePathParam(
            "managed_postgresql_id",
            managedPostgresqlId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/managed-postgresqls/{managedPostgresqlIdSegment}/backups/crd",
            "managed_postgresql_backups.create_crd"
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
            createManagedPostgresqlBackupCrdRequestBody,
            HyperfluidJsonContext.Default.CreateManagedPostgresqlBackupCrdRequestBody
        );
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ManagedPostgresqlBackupResponse,
            requestOptions,
            cancellationToken
        );
    }
}

/// <summary>A page of <see cref="ManagedPostgresqlBackupsApi.ListOrganizationManagedPostgresqlBackupsAsync"/>: its <see cref="ManagedPostgresqlBackupsPage"/> body,
/// whose properties it repeats, and the paging members.</summary>
public sealed class ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsPage
    : Page<
        ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsPage,
        ManagedPostgresqlBackupsPage,
        ManagedPostgresqlBackupResponse
    >
{
    /// <summary>A page of <paramref name="items"/> from <paramref name="body"/>, for fakes of the operation in tests.</summary>
    /// <param name="body">The decoded response body.</param>
    /// <param name="items">The items of the page.</param>
    /// <param name="next">Fetches the next page; <c>null</c> on the last page.</param>
    public ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsPage(
        ManagedPostgresqlBackupsPage body,
        IReadOnlyList<ManagedPostgresqlBackupResponse> items,
        Func<CancellationToken, Task<ManagedPostgresqlBackupsListOrganizationManagedPostgresqlBackupsPage>>? next = null
    )
        : base(body, items, next) { }

    /// <inheritdoc cref="ManagedPostgresqlBackupsPage.Data"/>
    public IReadOnlyList<ManagedPostgresqlBackupResponse> Data => Body.Data;

    /// <inheritdoc cref="ManagedPostgresqlBackupsPage.Limit"/>
    public long Limit => Body.Limit;

    /// <inheritdoc cref="ManagedPostgresqlBackupsPage.Page"/>
    public long Page => Body.Page;

    /// <inheritdoc cref="ManagedPostgresqlBackupsPage.Total"/>
    public long Total => Body.Total;
}
