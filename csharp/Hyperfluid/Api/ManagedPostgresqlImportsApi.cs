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

/// <summary>The <c>managed_postgresql_imports</c> operations, as <see cref="IHyperfluidClient.ManagedPostgresqlImports"/> exposes them; mock it in tests.</summary>
public interface IManagedPostgresqlImportsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IManagedPostgresqlImportsApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="importId">The <c>import_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ManagedPostgresqlImportResponse> RetrieveAsync(
        Guid organizationId,
        Guid importId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/crd</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="importId">The <c>import_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ManagedPostgresqlImportCrdResponse> RetrieveCrdAsync(
        Guid organizationId,
        Guid importId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/crd</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="importId">The <c>import_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteCrdAsync(
        Guid organizationId,
        Guid importId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/managed-postgresql-imports/{import_id}/logs</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="importId">The <c>import_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ManagedPostgresqlImportLogsResponse> ListLogsAsync(
        Guid organizationId,
        Guid importId,
        ManagedPostgresqlImportsListLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="managedPostgresqlId">The <c>managed_postgresql_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <returns>Awaited, the first <see cref="ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsPage"/>; enumerated with <c>await foreach</c>,
    /// every item of every page, each page fetched as the enumeration reaches it.</returns>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    AsyncPager<
        ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsPage,
        ManagedPostgresqlImportResponse
    > ListOrganizationManagedPostgresqlImportsAsync(
        Guid organizationId,
        Guid managedPostgresqlId,
        ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/abort-multipart</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="managedPostgresqlId">The <c>managed_postgresql_id</c> path parameter.</param>
    /// <param name="abortManagedPostgresqlImportUploadRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task ImportsAbortMultipartOrganizationManagedPostgresqlAsync(
        Guid organizationId,
        Guid managedPostgresqlId,
        AbortManagedPostgresqlImportUploadRequestBody abortManagedPostgresqlImportUploadRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/complete-multipart</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="managedPostgresqlId">The <c>managed_postgresql_id</c> path parameter.</param>
    /// <param name="completeManagedPostgresqlImportUploadRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task CompleteUploadAsync(
        Guid organizationId,
        Guid managedPostgresqlId,
        CompleteManagedPostgresqlImportUploadRequestBody completeManagedPostgresqlImportUploadRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/crd</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="managedPostgresqlId">The <c>managed_postgresql_id</c> path parameter.</param>
    /// <param name="createManagedPostgresqlImportCrdRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ManagedPostgresqlImportResponse> CreateCrdAsync(
        Guid organizationId,
        Guid managedPostgresqlId,
        CreateManagedPostgresqlImportCrdRequestBody createManagedPostgresqlImportCrdRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/prepare-upload</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="managedPostgresqlId">The <c>managed_postgresql_id</c> path parameter.</param>
    /// <param name="prepareManagedPostgresqlImportUploadRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<PrepareManagedPostgresqlImportUploadResponse> ImportsPrepareUploadOrganizationManagedPostgresqlAsync(
        Guid organizationId,
        Guid managedPostgresqlId,
        PrepareManagedPostgresqlImportUploadRequestBody prepareManagedPostgresqlImportUploadRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>PUT /api/v1/organizations/{organization_id}/managed-postgresqls/{managed_postgresql_id}/imports/upload</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="managedPostgresqlId">The <c>managed_postgresql_id</c> path parameter.</param>
    /// <param name="body">The request body.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<UploadManagedPostgresqlImportResponse> UploadAsync(
        Guid organizationId,
        Guid managedPostgresqlId,
        Upload body,
        ManagedPostgresqlImportsUploadOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>managed_postgresql_imports</c> operations, returning the status and headers of the response with its body.</summary>
public interface IManagedPostgresqlImportsApiWithRawResponse
{
    /// <summary><see cref="IManagedPostgresqlImportsApi.RetrieveAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="importId">The <c>import_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ManagedPostgresqlImportResponse>> RetrieveAsync(
        Guid organizationId,
        Guid importId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IManagedPostgresqlImportsApi.RetrieveCrdAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="importId">The <c>import_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ManagedPostgresqlImportCrdResponse>> RetrieveCrdAsync(
        Guid organizationId,
        Guid importId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IManagedPostgresqlImportsApi.DeleteCrdAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="importId">The <c>import_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteCrdAsync(
        Guid organizationId,
        Guid importId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IManagedPostgresqlImportsApi.ListLogsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="importId">The <c>import_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ManagedPostgresqlImportLogsResponse>> ListLogsAsync(
        Guid organizationId,
        Guid importId,
        ManagedPostgresqlImportsListLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>The single request of a page of <see cref="IManagedPostgresqlImportsApi.ListOrganizationManagedPostgresqlImportsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="managedPostgresqlId">The <c>managed_postgresql_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ManagedPostgresqlImportsPage>> ListOrganizationManagedPostgresqlImportsAsync(
        Guid organizationId,
        Guid managedPostgresqlId,
        ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IManagedPostgresqlImportsApi.ImportsAbortMultipartOrganizationManagedPostgresqlAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="managedPostgresqlId">The <c>managed_postgresql_id</c> path parameter.</param>
    /// <param name="abortManagedPostgresqlImportUploadRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> ImportsAbortMultipartOrganizationManagedPostgresqlAsync(
        Guid organizationId,
        Guid managedPostgresqlId,
        AbortManagedPostgresqlImportUploadRequestBody abortManagedPostgresqlImportUploadRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IManagedPostgresqlImportsApi.CompleteUploadAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="managedPostgresqlId">The <c>managed_postgresql_id</c> path parameter.</param>
    /// <param name="completeManagedPostgresqlImportUploadRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> CompleteUploadAsync(
        Guid organizationId,
        Guid managedPostgresqlId,
        CompleteManagedPostgresqlImportUploadRequestBody completeManagedPostgresqlImportUploadRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IManagedPostgresqlImportsApi.CreateCrdAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="managedPostgresqlId">The <c>managed_postgresql_id</c> path parameter.</param>
    /// <param name="createManagedPostgresqlImportCrdRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ManagedPostgresqlImportResponse>> CreateCrdAsync(
        Guid organizationId,
        Guid managedPostgresqlId,
        CreateManagedPostgresqlImportCrdRequestBody createManagedPostgresqlImportCrdRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IManagedPostgresqlImportsApi.ImportsPrepareUploadOrganizationManagedPostgresqlAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="managedPostgresqlId">The <c>managed_postgresql_id</c> path parameter.</param>
    /// <param name="prepareManagedPostgresqlImportUploadRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<
        ApiResponse<PrepareManagedPostgresqlImportUploadResponse>
    > ImportsPrepareUploadOrganizationManagedPostgresqlAsync(
        Guid organizationId,
        Guid managedPostgresqlId,
        PrepareManagedPostgresqlImportUploadRequestBody prepareManagedPostgresqlImportUploadRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IManagedPostgresqlImportsApi.UploadAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="managedPostgresqlId">The <c>managed_postgresql_id</c> path parameter.</param>
    /// <param name="body">The request body.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<UploadManagedPostgresqlImportResponse>> UploadAsync(
        Guid organizationId,
        Guid managedPostgresqlId,
        Upload body,
        ManagedPostgresqlImportsUploadOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>managed_postgresql_imports</c> operations. Get it from <see cref="HyperfluidClient.ManagedPostgresqlImports"/>.</summary>
public sealed partial class ManagedPostgresqlImportsApi : IManagedPostgresqlImportsApi
{
    internal ManagedPostgresqlImportsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IManagedPostgresqlImportsApi.WithRawResponse"/>
    public ManagedPostgresqlImportsApiWithRawResponse WithRawResponse { get; }

    IManagedPostgresqlImportsApiWithRawResponse IManagedPostgresqlImportsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<ManagedPostgresqlImportResponse> RetrieveAsync(
        Guid organizationId,
        Guid importId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveAsync(organizationId, importId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ManagedPostgresqlImportCrdResponse> RetrieveCrdAsync(
        Guid organizationId,
        Guid importId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveCrdAsync(organizationId, importId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteCrdAsync(
        Guid organizationId,
        Guid importId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteCrdAsync(organizationId, importId, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public async Task<ManagedPostgresqlImportLogsResponse> ListLogsAsync(
        Guid organizationId,
        Guid importId,
        ManagedPostgresqlImportsListLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListLogsAsync(organizationId, importId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public AsyncPager<
        ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsPage,
        ManagedPostgresqlImportResponse
    > ListOrganizationManagedPostgresqlImportsAsync(
        Guid organizationId,
        Guid managedPostgresqlId,
        ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        return Paging.Numbered<
            ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsPage,
            ManagedPostgresqlImportsPage,
            ManagedPostgresqlImportResponse
        >(
            options?.Page ?? 0,
            0,
            pages: true,
            (param, ct) =>
                WithRawResponse.ListOrganizationManagedPostgresqlImportsAsync(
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
    public Task ImportsAbortMultipartOrganizationManagedPostgresqlAsync(
        Guid organizationId,
        Guid managedPostgresqlId,
        AbortManagedPostgresqlImportUploadRequestBody abortManagedPostgresqlImportUploadRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) =>
        WithRawResponse.ImportsAbortMultipartOrganizationManagedPostgresqlAsync(
            organizationId,
            managedPostgresqlId,
            abortManagedPostgresqlImportUploadRequestBody,
            requestOptions,
            cancellationToken
        );

    /// <inheritdoc/>
    public Task CompleteUploadAsync(
        Guid organizationId,
        Guid managedPostgresqlId,
        CompleteManagedPostgresqlImportUploadRequestBody completeManagedPostgresqlImportUploadRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) =>
        WithRawResponse.CompleteUploadAsync(
            organizationId,
            managedPostgresqlId,
            completeManagedPostgresqlImportUploadRequestBody,
            requestOptions,
            cancellationToken
        );

    /// <inheritdoc/>
    public async Task<ManagedPostgresqlImportResponse> CreateCrdAsync(
        Guid organizationId,
        Guid managedPostgresqlId,
        CreateManagedPostgresqlImportCrdRequestBody createManagedPostgresqlImportCrdRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateCrdAsync(
                organizationId,
                managedPostgresqlId,
                createManagedPostgresqlImportCrdRequestBody,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<PrepareManagedPostgresqlImportUploadResponse> ImportsPrepareUploadOrganizationManagedPostgresqlAsync(
        Guid organizationId,
        Guid managedPostgresqlId,
        PrepareManagedPostgresqlImportUploadRequestBody prepareManagedPostgresqlImportUploadRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ImportsPrepareUploadOrganizationManagedPostgresqlAsync(
                organizationId,
                managedPostgresqlId,
                prepareManagedPostgresqlImportUploadRequestBody,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<UploadManagedPostgresqlImportResponse> UploadAsync(
        Guid organizationId,
        Guid managedPostgresqlId,
        Upload body,
        ManagedPostgresqlImportsUploadOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UploadAsync(organizationId, managedPostgresqlId, body, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>managed_postgresql_imports</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class ManagedPostgresqlImportsApiWithRawResponse : IManagedPostgresqlImportsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal ManagedPostgresqlImportsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ManagedPostgresqlImportResponse>> RetrieveAsync(
        Guid organizationId,
        Guid importId,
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
        var importIdSegment = ApiRequest.EncodePathParam(
            "import_id",
            importId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/managed-postgresql-imports/{importIdSegment}",
            "managed_postgresql_imports.retrieve"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ManagedPostgresqlImportResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ManagedPostgresqlImportCrdResponse>> RetrieveCrdAsync(
        Guid organizationId,
        Guid importId,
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
        var importIdSegment = ApiRequest.EncodePathParam(
            "import_id",
            importId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/managed-postgresql-imports/{importIdSegment}/crd",
            "managed_postgresql_imports.retrieve_crd"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ManagedPostgresqlImportCrdResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteCrdAsync(
        Guid organizationId,
        Guid importId,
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
        var importIdSegment = ApiRequest.EncodePathParam(
            "import_id",
            importId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/organizations/{organizationIdSegment}/managed-postgresql-imports/{importIdSegment}/crd",
            "managed_postgresql_imports.delete_crd"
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
    public Task<ApiResponse<ManagedPostgresqlImportLogsResponse>> ListLogsAsync(
        Guid organizationId,
        Guid importId,
        ManagedPostgresqlImportsListLogsOptions? options = null,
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
        var importIdSegment = ApiRequest.EncodePathParam(
            "import_id",
            importId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/managed-postgresql-imports/{importIdSegment}/logs",
            "managed_postgresql_imports.list_logs"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("tail_lines", options?.TailLines);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ManagedPostgresqlImportLogsResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ManagedPostgresqlImportsPage>> ListOrganizationManagedPostgresqlImportsAsync(
        Guid organizationId,
        Guid managedPostgresqlId,
        ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsOptions? options = null,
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
            $"/api/v1/organizations/{organizationIdSegment}/managed-postgresqls/{managedPostgresqlIdSegment}/imports",
            "managed_postgresql_imports.list_organization_managed_postgresql_imports"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("page", options?.Page);
        request.AddQuery("limit", options?.Limit);
        request.AddQuery("sort", options?.Sort);
        request.AddQuery("dir", options?.Dir);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ManagedPostgresqlImportsPage,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> ImportsAbortMultipartOrganizationManagedPostgresqlAsync(
        Guid organizationId,
        Guid managedPostgresqlId,
        AbortManagedPostgresqlImportUploadRequestBody abortManagedPostgresqlImportUploadRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(abortManagedPostgresqlImportUploadRequestBody);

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
            $"/api/v1/organizations/{organizationIdSegment}/managed-postgresqls/{managedPostgresqlIdSegment}/imports/abort-multipart",
            "managed_postgresql_imports.imports_abort_multipart_organization_managed_postgresql"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(
            abortManagedPostgresqlImportUploadRequestBody,
            HyperfluidJsonContext.Default.AbortManagedPostgresqlImportUploadRequestBody
        );
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse> CompleteUploadAsync(
        Guid organizationId,
        Guid managedPostgresqlId,
        CompleteManagedPostgresqlImportUploadRequestBody completeManagedPostgresqlImportUploadRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(completeManagedPostgresqlImportUploadRequestBody);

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
            $"/api/v1/organizations/{organizationIdSegment}/managed-postgresqls/{managedPostgresqlIdSegment}/imports/complete-multipart",
            "managed_postgresql_imports.complete_upload"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(
            completeManagedPostgresqlImportUploadRequestBody,
            HyperfluidJsonContext.Default.CompleteManagedPostgresqlImportUploadRequestBody
        );
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ManagedPostgresqlImportResponse>> CreateCrdAsync(
        Guid organizationId,
        Guid managedPostgresqlId,
        CreateManagedPostgresqlImportCrdRequestBody createManagedPostgresqlImportCrdRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createManagedPostgresqlImportCrdRequestBody);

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
            $"/api/v1/organizations/{organizationIdSegment}/managed-postgresqls/{managedPostgresqlIdSegment}/imports/crd",
            "managed_postgresql_imports.create_crd"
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
            createManagedPostgresqlImportCrdRequestBody,
            HyperfluidJsonContext.Default.CreateManagedPostgresqlImportCrdRequestBody
        );
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ManagedPostgresqlImportResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<
        ApiResponse<PrepareManagedPostgresqlImportUploadResponse>
    > ImportsPrepareUploadOrganizationManagedPostgresqlAsync(
        Guid organizationId,
        Guid managedPostgresqlId,
        PrepareManagedPostgresqlImportUploadRequestBody prepareManagedPostgresqlImportUploadRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(prepareManagedPostgresqlImportUploadRequestBody);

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
            $"/api/v1/organizations/{organizationIdSegment}/managed-postgresqls/{managedPostgresqlIdSegment}/imports/prepare-upload",
            "managed_postgresql_imports.imports_prepare_upload_organization_managed_postgresql"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(
            prepareManagedPostgresqlImportUploadRequestBody,
            HyperfluidJsonContext.Default.PrepareManagedPostgresqlImportUploadRequestBody
        );
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.PrepareManagedPostgresqlImportUploadResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<UploadManagedPostgresqlImportResponse>> UploadAsync(
        Guid organizationId,
        Guid managedPostgresqlId,
        Upload body,
        ManagedPostgresqlImportsUploadOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(body);
        ArgumentNullException.ThrowIfNull(options);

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
            HttpMethod.Put,
            $"/api/v1/organizations/{organizationIdSegment}/managed-postgresqls/{managedPostgresqlIdSegment}/imports/upload",
            "managed_postgresql_imports.upload"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("bucket_name", options.BucketName);
        request.AddQuery("file_name", options.FileName);
        request.AddQuery("size_bytes", options.SizeBytes);
        request.SetUploadBody(body);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.UploadManagedPostgresqlImportResponse,
            requestOptions,
            cancellationToken
        );
    }
}

/// <summary>A page of <see cref="ManagedPostgresqlImportsApi.ListOrganizationManagedPostgresqlImportsAsync"/>: its <see cref="ManagedPostgresqlImportsPage"/> body,
/// whose properties it repeats, and the paging members.</summary>
public sealed class ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsPage
    : Page<
        ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsPage,
        ManagedPostgresqlImportsPage,
        ManagedPostgresqlImportResponse
    >
{
    /// <summary>A page of <paramref name="items"/> from <paramref name="body"/>, for fakes of the operation in tests.</summary>
    /// <param name="body">The decoded response body.</param>
    /// <param name="items">The items of the page.</param>
    /// <param name="next">Fetches the next page; <c>null</c> on the last page.</param>
    public ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsPage(
        ManagedPostgresqlImportsPage body,
        IReadOnlyList<ManagedPostgresqlImportResponse> items,
        Func<CancellationToken, Task<ManagedPostgresqlImportsListOrganizationManagedPostgresqlImportsPage>>? next = null
    )
        : base(body, items, next) { }

    /// <inheritdoc cref="ManagedPostgresqlImportsPage.Data"/>
    public IReadOnlyList<ManagedPostgresqlImportResponse> Data => Body.Data;

    /// <inheritdoc cref="ManagedPostgresqlImportsPage.Limit"/>
    public long Limit => Body.Limit;

    /// <inheritdoc cref="ManagedPostgresqlImportsPage.Page"/>
    public long Page => Body.Page;

    /// <inheritdoc cref="ManagedPostgresqlImportsPage.Total"/>
    public long Total => Body.Total;
}
