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

/// <summary>The <c>flink_artifacts</c> operations, as <see cref="IHyperfluidClient.FlinkArtifacts"/> exposes them; mock it in tests.</summary>
public interface IFlinkArtifactsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IFlinkArtifactsApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>DELETE /api/v1/flink-artifacts/{artifact_id}</c>.</summary>
    /// <param name="artifactId">The <c>artifact_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteAsync(
        Guid artifactId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-artifacts</c>.</summary>
    /// <param name="orgId">The <c>org_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <returns>Awaited, the first <see cref="FlinkArtifactsListPage"/>; enumerated with <c>await foreach</c>,
    /// every item of every page, each page fetched as the enumeration reaches it.</returns>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    AsyncPager<FlinkArtifactsListPage, FlinkArtifactResponse> ListAsync(
        Guid orgId,
        Guid harborId,
        FlinkArtifactsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-artifacts</c>.</summary>
    /// <param name="orgId">The <c>org_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="body">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ApiException">413: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<FlinkArtifactResponse> UploadAsync(
        Guid orgId,
        Guid harborId,
        FlinkArtifactsUploadBody body,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>flink_artifacts</c> operations, returning the status and headers of the response with its body.</summary>
public interface IFlinkArtifactsApiWithRawResponse
{
    /// <summary><see cref="IFlinkArtifactsApi.DeleteAsync"/>, with the status and headers of the response.</summary>
    /// <param name="artifactId">The <c>artifact_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteAsync(
        Guid artifactId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>The single request of a page of <see cref="IFlinkArtifactsApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="orgId">The <c>org_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<FlinkArtifactsPage>> ListAsync(
        Guid orgId,
        Guid harborId,
        FlinkArtifactsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IFlinkArtifactsApi.UploadAsync"/>, with the status and headers of the response.</summary>
    /// <param name="orgId">The <c>org_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="body">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<FlinkArtifactResponse>> UploadAsync(
        Guid orgId,
        Guid harborId,
        FlinkArtifactsUploadBody body,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>flink_artifacts</c> operations. Get it from <see cref="HyperfluidClient.FlinkArtifacts"/>.</summary>
public sealed partial class FlinkArtifactsApi : IFlinkArtifactsApi
{
    internal FlinkArtifactsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IFlinkArtifactsApi.WithRawResponse"/>
    public FlinkArtifactsApiWithRawResponse WithRawResponse { get; }

    IFlinkArtifactsApiWithRawResponse IFlinkArtifactsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public Task DeleteAsync(
        Guid artifactId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteAsync(artifactId, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public AsyncPager<FlinkArtifactsListPage, FlinkArtifactResponse> ListAsync(
        Guid orgId,
        Guid harborId,
        FlinkArtifactsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        return Paging.Numbered<FlinkArtifactsListPage, FlinkArtifactsPage, FlinkArtifactResponse>(
            options?.Page ?? 0,
            0,
            pages: true,
            (param, ct) =>
                WithRawResponse.ListAsync(
                    orgId,
                    harborId,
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
    public async Task<FlinkArtifactResponse> UploadAsync(
        Guid orgId,
        Guid harborId,
        FlinkArtifactsUploadBody body,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UploadAsync(orgId, harborId, body, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>flink_artifacts</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class FlinkArtifactsApiWithRawResponse : IFlinkArtifactsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal FlinkArtifactsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteAsync(
        Guid artifactId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var artifactIdSegment = ApiRequest.EncodePathParam(
            "artifact_id",
            artifactId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/flink-artifacts/{artifactIdSegment}",
            "flink_artifacts.delete"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("502", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<FlinkArtifactsPage>> ListAsync(
        Guid orgId,
        Guid harborId,
        FlinkArtifactsListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var orgIdSegment = ApiRequest.EncodePathParam(
            "org_id",
            orgId,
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
            $"/api/v1/organizations/{orgIdSegment}/harbors/{harborIdSegment}/flink-artifacts",
            "flink_artifacts.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("page", options?.Page);
        request.AddQuery("limit", options?.Limit);
        request.AddQuery("search", options?.Search);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.FlinkArtifactsPage,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<FlinkArtifactResponse>> UploadAsync(
        Guid orgId,
        Guid harborId,
        FlinkArtifactsUploadBody body,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(body);

        var orgIdSegment = ApiRequest.EncodePathParam(
            "org_id",
            orgId,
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
            $"/api/v1/organizations/{orgIdSegment}/harbors/{harborIdSegment}/flink-artifacts",
            "flink_artifacts.upload"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("413", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
            new("502", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        var form = new MultipartBody();
        form.File("file", body.File);
        form.Field("name", body.Name, HyperfluidJsonContext.Default.Options);
        form.Field("version", body.Version, HyperfluidJsonContext.Default.Options);
        request.SetMultipartBody(form);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.FlinkArtifactResponse,
            requestOptions,
            cancellationToken
        );
    }
}

/// <summary>The <c>multipart/form-data</c> fields of <see cref="FlinkArtifactsApi.UploadAsync"/>.</summary>
public sealed class FlinkArtifactsUploadBody
{
    /// <summary>
    /// The jar: at most 256 MiB, a zip with <c>META-INF/MANIFEST.MF</c>.
    /// </summary>
    public required Upload File { get; init; }

    /// <summary>
    /// Lowercase letters, digits, <c>.</c>, <c>_</c> and <c>-</c>.
    /// </summary>
    public required string Name { get; init; }

    /// <summary>The <c>version</c> field.</summary>
    public required string Version { get; init; }
}

/// <summary>A page of <see cref="FlinkArtifactsApi.ListAsync"/>: its <see cref="FlinkArtifactsPage"/> body,
/// whose properties it repeats, and the paging members.</summary>
public sealed class FlinkArtifactsListPage : Page<FlinkArtifactsListPage, FlinkArtifactsPage, FlinkArtifactResponse>
{
    /// <summary>A page of <paramref name="items"/> from <paramref name="body"/>, for fakes of the operation in tests.</summary>
    /// <param name="body">The decoded response body.</param>
    /// <param name="items">The items of the page.</param>
    /// <param name="next">Fetches the next page; <c>null</c> on the last page.</param>
    public FlinkArtifactsListPage(
        FlinkArtifactsPage body,
        IReadOnlyList<FlinkArtifactResponse> items,
        Func<CancellationToken, Task<FlinkArtifactsListPage>>? next = null
    )
        : base(body, items, next) { }

    /// <inheritdoc cref="FlinkArtifactsPage.Data"/>
    public IReadOnlyList<FlinkArtifactResponse> Data => Body.Data;

    /// <inheritdoc cref="FlinkArtifactsPage.Limit"/>
    public long Limit => Body.Limit;

    /// <inheritdoc cref="FlinkArtifactsPage.Page"/>
    public long Page => Body.Page;

    /// <inheritdoc cref="FlinkArtifactsPage.Total"/>
    public long Total => Body.Total;
}
