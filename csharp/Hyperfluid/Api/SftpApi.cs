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

/// <summary>The <c>sftp</c> operations, as <see cref="IHyperfluidClient.Sftp"/> exposes them; mock it in tests.</summary>
public interface ISftpApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    ISftpApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/harbors/{harbor_id}/sftp-accounts</c>.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<SftpAccountView>> ListHarborSftpAccountsAsync(
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/harbors/{harbor_id}/sftp-accounts</c>.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="createSftpAccountRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<SftpAccountView> CreateHarborSftpAccountAsync(
        Guid harborId,
        CreateSftpAccountRequest createSftpAccountRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}</c>.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="accountId">The <c>account_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<SftpAccountView> RetrieveHarborSftpAccountAsync(
        Guid harborId,
        Guid accountId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}</c>.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="accountId">The <c>account_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteHarborSftpAccountAsync(
        Guid harborId,
        Guid accountId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>PATCH /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}</c>.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="accountId">The <c>account_id</c> path parameter.</param>
    /// <param name="patchSftpAccountRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<SftpAccountView> UpdateHarborSftpAccountAsync(
        Guid harborId,
        Guid accountId,
        PatchSftpAccountRequest patchSftpAccountRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}/keys</c>.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="accountId">The <c>account_id</c> path parameter.</param>
    /// <param name="sftpKeyInput">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<SftpKeyView> CreateHarborSftpAccountKeyAsync(
        Guid harborId,
        Guid accountId,
        SftpKeyInput sftpKeyInput,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/v1/harbors/{harbor_id}/sftp-accounts/{account_id}/keys/{key_id}</c>.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="accountId">The <c>account_id</c> path parameter.</param>
    /// <param name="keyId">The <c>key_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteHarborSftpAccountKeyAsync(
        Guid harborId,
        Guid accountId,
        Guid keyId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/harbors/{harbor_id}/sftp-buckets</c>.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<SftpBucketView>> ListHarborSftpBucketsAsync(
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/storage/sftp</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<SftpSettingsView> RetrieveAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>PATCH /api/v1/organizations/{organization_id}/storage/sftp</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="patchSftpSettingsRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<SftpSettingsView> UpdateAsync(
        Guid organizationId,
        PatchSftpSettingsRequest patchSftpSettingsRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>sftp</c> operations, returning the status and headers of the response with its body.</summary>
public interface ISftpApiWithRawResponse
{
    /// <summary><see cref="ISftpApi.ListHarborSftpAccountsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<SftpAccountView>>> ListHarborSftpAccountsAsync(
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ISftpApi.CreateHarborSftpAccountAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="createSftpAccountRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<SftpAccountView>> CreateHarborSftpAccountAsync(
        Guid harborId,
        CreateSftpAccountRequest createSftpAccountRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ISftpApi.RetrieveHarborSftpAccountAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="accountId">The <c>account_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<SftpAccountView>> RetrieveHarborSftpAccountAsync(
        Guid harborId,
        Guid accountId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ISftpApi.DeleteHarborSftpAccountAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="accountId">The <c>account_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteHarborSftpAccountAsync(
        Guid harborId,
        Guid accountId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ISftpApi.UpdateHarborSftpAccountAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="accountId">The <c>account_id</c> path parameter.</param>
    /// <param name="patchSftpAccountRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<SftpAccountView>> UpdateHarborSftpAccountAsync(
        Guid harborId,
        Guid accountId,
        PatchSftpAccountRequest patchSftpAccountRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ISftpApi.CreateHarborSftpAccountKeyAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="accountId">The <c>account_id</c> path parameter.</param>
    /// <param name="sftpKeyInput">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<SftpKeyView>> CreateHarborSftpAccountKeyAsync(
        Guid harborId,
        Guid accountId,
        SftpKeyInput sftpKeyInput,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ISftpApi.DeleteHarborSftpAccountKeyAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="accountId">The <c>account_id</c> path parameter.</param>
    /// <param name="keyId">The <c>key_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteHarborSftpAccountKeyAsync(
        Guid harborId,
        Guid accountId,
        Guid keyId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ISftpApi.ListHarborSftpBucketsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<SftpBucketView>>> ListHarborSftpBucketsAsync(
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ISftpApi.RetrieveAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<SftpSettingsView>> RetrieveAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ISftpApi.UpdateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="patchSftpSettingsRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<SftpSettingsView>> UpdateAsync(
        Guid organizationId,
        PatchSftpSettingsRequest patchSftpSettingsRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>sftp</c> operations. Get it from <see cref="HyperfluidClient.Sftp"/>.</summary>
public sealed partial class SftpApi : ISftpApi
{
    internal SftpApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="ISftpApi.WithRawResponse"/>
    public SftpApiWithRawResponse WithRawResponse { get; }

    ISftpApiWithRawResponse ISftpApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<List<SftpAccountView>> ListHarborSftpAccountsAsync(
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListHarborSftpAccountsAsync(harborId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<SftpAccountView> CreateHarborSftpAccountAsync(
        Guid harborId,
        CreateSftpAccountRequest createSftpAccountRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateHarborSftpAccountAsync(harborId, createSftpAccountRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<SftpAccountView> RetrieveHarborSftpAccountAsync(
        Guid harborId,
        Guid accountId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveHarborSftpAccountAsync(harborId, accountId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteHarborSftpAccountAsync(
        Guid harborId,
        Guid accountId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteHarborSftpAccountAsync(harborId, accountId, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public async Task<SftpAccountView> UpdateHarborSftpAccountAsync(
        Guid harborId,
        Guid accountId,
        PatchSftpAccountRequest patchSftpAccountRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateHarborSftpAccountAsync(
                harborId,
                accountId,
                patchSftpAccountRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<SftpKeyView> CreateHarborSftpAccountKeyAsync(
        Guid harborId,
        Guid accountId,
        SftpKeyInput sftpKeyInput,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateHarborSftpAccountKeyAsync(harborId, accountId, sftpKeyInput, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteHarborSftpAccountKeyAsync(
        Guid harborId,
        Guid accountId,
        Guid keyId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteHarborSftpAccountKeyAsync(harborId, accountId, keyId, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public async Task<List<SftpBucketView>> ListHarborSftpBucketsAsync(
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListHarborSftpBucketsAsync(harborId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<SftpSettingsView> RetrieveAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveAsync(organizationId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<SftpSettingsView> UpdateAsync(
        Guid organizationId,
        PatchSftpSettingsRequest patchSftpSettingsRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateAsync(organizationId, patchSftpSettingsRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>sftp</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class SftpApiWithRawResponse : ISftpApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal SftpApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<SftpAccountView>>> ListHarborSftpAccountsAsync(
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/harbors/{harborIdSegment}/sftp-accounts",
            "sftp.list_harbor_sftp_accounts"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListSftpAccountView,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<SftpAccountView>> CreateHarborSftpAccountAsync(
        Guid harborId,
        CreateSftpAccountRequest createSftpAccountRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createSftpAccountRequest);

        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/harbors/{harborIdSegment}/sftp-accounts",
            "sftp.create_harbor_sftp_account"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(createSftpAccountRequest, HyperfluidJsonContext.Default.CreateSftpAccountRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.SftpAccountView,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<SftpAccountView>> RetrieveHarborSftpAccountAsync(
        Guid harborId,
        Guid accountId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var accountIdSegment = ApiRequest.EncodePathParam(
            "account_id",
            accountId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/harbors/{harborIdSegment}/sftp-accounts/{accountIdSegment}",
            "sftp.retrieve_harbor_sftp_account"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.SftpAccountView,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteHarborSftpAccountAsync(
        Guid harborId,
        Guid accountId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var accountIdSegment = ApiRequest.EncodePathParam(
            "account_id",
            accountId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/harbors/{harborIdSegment}/sftp-accounts/{accountIdSegment}",
            "sftp.delete_harbor_sftp_account"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<SftpAccountView>> UpdateHarborSftpAccountAsync(
        Guid harborId,
        Guid accountId,
        PatchSftpAccountRequest patchSftpAccountRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(patchSftpAccountRequest);

        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var accountIdSegment = ApiRequest.EncodePathParam(
            "account_id",
            accountId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Patch,
            $"/api/v1/harbors/{harborIdSegment}/sftp-accounts/{accountIdSegment}",
            "sftp.update_harbor_sftp_account"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(patchSftpAccountRequest, HyperfluidJsonContext.Default.PatchSftpAccountRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.SftpAccountView,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<SftpKeyView>> CreateHarborSftpAccountKeyAsync(
        Guid harborId,
        Guid accountId,
        SftpKeyInput sftpKeyInput,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(sftpKeyInput);

        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var accountIdSegment = ApiRequest.EncodePathParam(
            "account_id",
            accountId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/harbors/{harborIdSegment}/sftp-accounts/{accountIdSegment}/keys",
            "sftp.create_harbor_sftp_account_key"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(sftpKeyInput, HyperfluidJsonContext.Default.SftpKeyInput);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.SftpKeyView,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteHarborSftpAccountKeyAsync(
        Guid harborId,
        Guid accountId,
        Guid keyId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var accountIdSegment = ApiRequest.EncodePathParam(
            "account_id",
            accountId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var keyIdSegment = ApiRequest.EncodePathParam(
            "key_id",
            keyId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/harbors/{harborIdSegment}/sftp-accounts/{accountIdSegment}/keys/{keyIdSegment}",
            "sftp.delete_harbor_sftp_account_key"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<SftpBucketView>>> ListHarborSftpBucketsAsync(
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/harbors/{harborIdSegment}/sftp-buckets",
            "sftp.list_harbor_sftp_buckets"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListSftpBucketView,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<SftpSettingsView>> RetrieveAsync(
        Guid organizationId,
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
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/storage/sftp",
            "sftp.retrieve"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.SftpSettingsView,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<SftpSettingsView>> UpdateAsync(
        Guid organizationId,
        PatchSftpSettingsRequest patchSftpSettingsRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(patchSftpSettingsRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Patch,
            $"/api/v1/organizations/{organizationIdSegment}/storage/sftp",
            "sftp.update"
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
        request.SetJsonBody(patchSftpSettingsRequest, HyperfluidJsonContext.Default.PatchSftpSettingsRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.SftpSettingsView,
            requestOptions,
            cancellationToken
        );
    }
}
