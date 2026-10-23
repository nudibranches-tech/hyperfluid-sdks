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

/// <summary>The <c>atlas.entries</c> operations, as <see cref="IAtlasApi.Entries"/> exposes them; mock it in tests.</summary>
public interface IAtlasEntriesApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IAtlasEntriesApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>PUT /api/v1/organizations/{organization_id}/docs/entries/{entry_id}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="entryId">The <c>entry_id</c> path parameter.</param>
    /// <param name="atlasSaveEntry">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AtlasEntry> UpdateAsync(
        Guid organizationId,
        Guid entryId,
        AtlasSaveEntry atlasSaveEntry,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/v1/organizations/{organization_id}/docs/entries/{entry_id}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="entryId">The <c>entry_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteAsync(
        Guid organizationId,
        Guid entryId,
        AtlasEntriesDeleteOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/docs/entries/{entry_id}/history</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="entryId">The <c>entry_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<AtlasProcedureRevision>> ListHistoryAsync(
        Guid organizationId,
        Guid entryId,
        AtlasEntriesListHistoryOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>atlas.entries</c> operations, returning the status and headers of the response with its body.</summary>
public interface IAtlasEntriesApiWithRawResponse
{
    /// <summary><see cref="IAtlasEntriesApi.UpdateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="entryId">The <c>entry_id</c> path parameter.</param>
    /// <param name="atlasSaveEntry">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AtlasEntry>> UpdateAsync(
        Guid organizationId,
        Guid entryId,
        AtlasSaveEntry atlasSaveEntry,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAtlasEntriesApi.DeleteAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="entryId">The <c>entry_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteAsync(
        Guid organizationId,
        Guid entryId,
        AtlasEntriesDeleteOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAtlasEntriesApi.ListHistoryAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="entryId">The <c>entry_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<AtlasProcedureRevision>>> ListHistoryAsync(
        Guid organizationId,
        Guid entryId,
        AtlasEntriesListHistoryOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>atlas.entries</c> operations. Get it from <see cref="AtlasApi.Entries"/>.</summary>
public sealed partial class AtlasEntriesApi : IAtlasEntriesApi
{
    internal AtlasEntriesApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IAtlasEntriesApi.WithRawResponse"/>
    public AtlasEntriesApiWithRawResponse WithRawResponse { get; }

    IAtlasEntriesApiWithRawResponse IAtlasEntriesApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<AtlasEntry> UpdateAsync(
        Guid organizationId,
        Guid entryId,
        AtlasSaveEntry atlasSaveEntry,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateAsync(organizationId, entryId, atlasSaveEntry, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteAsync(
        Guid organizationId,
        Guid entryId,
        AtlasEntriesDeleteOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteAsync(organizationId, entryId, options, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public async Task<List<AtlasProcedureRevision>> ListHistoryAsync(
        Guid organizationId,
        Guid entryId,
        AtlasEntriesListHistoryOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListHistoryAsync(organizationId, entryId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>atlas.entries</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class AtlasEntriesApiWithRawResponse : IAtlasEntriesApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal AtlasEntriesApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AtlasEntry>> UpdateAsync(
        Guid organizationId,
        Guid entryId,
        AtlasSaveEntry atlasSaveEntry,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(atlasSaveEntry);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var entryIdSegment = ApiRequest.EncodePathParam(
            "entry_id",
            entryId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Put,
            $"/api/v1/organizations/{organizationIdSegment}/docs/entries/{entryIdSegment}",
            "atlas_entries.update"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(atlasSaveEntry, HyperfluidJsonContext.Default.AtlasSaveEntry);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AtlasEntry,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteAsync(
        Guid organizationId,
        Guid entryId,
        AtlasEntriesDeleteOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(options);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var entryIdSegment = ApiRequest.EncodePathParam(
            "entry_id",
            entryId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/organizations/{organizationIdSegment}/docs/entries/{entryIdSegment}",
            "atlas_entries.delete"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("revision", options.Revision);
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<AtlasProcedureRevision>>> ListHistoryAsync(
        Guid organizationId,
        Guid entryId,
        AtlasEntriesListHistoryOptions? options = null,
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
        var entryIdSegment = ApiRequest.EncodePathParam(
            "entry_id",
            entryId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/docs/entries/{entryIdSegment}/history",
            "atlas_entries.list_history"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("before", options?.Before);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListAtlasProcedureRevision,
            requestOptions,
            cancellationToken
        );
    }
}
