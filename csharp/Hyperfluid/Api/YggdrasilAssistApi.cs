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

/// <summary>The <c>yggdrasil.assist</c> operations, as <see cref="IYggdrasilApi.Assist"/> exposes them; mock it in tests.</summary>
public interface IYggdrasilAssistApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IYggdrasilAssistApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// The Builder answers a question asked while a person talks their need through, before any product
    /// exists: from the need and the draft so far, in a few plain sentences. Nothing is drafted or kept.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="draftQuestionRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="RateLimitException">429: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<DraftReply> CreateAnswerAsync(
        Guid organizationId,
        Guid harborId,
        DraftQuestionRequest draftQuestionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// The Assistant drafts a Spec as it writes it: <c>capability</c> and <c>item</c> events, then <c>done</c> with
    /// the assembled draft, or <c>error</c>. The stream may be dropped by the browser at any time.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="draftRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="RateLimitException">429: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<EventStream<DraftEvent>> CreateDraftAsync(
        Guid organizationId,
        Guid harborId,
        DraftRequest draftRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Reads a file a person brings (CSV or XLSX, at most 5 MiB) into what the Assistant is told about
    /// it: its columns with the kind of value each holds, its row count and its first rows. The file
    /// is not kept; send the summary back as the <c>file</c> of a draft request.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="body">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ApiException">413: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="RateLimitException">429: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<FileSummary> CreateFileAsync(
        Guid organizationId,
        Guid harborId,
        YggdrasilAssistCreateFileBody body,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>yggdrasil.assist</c> operations, returning the status and headers of the response with its body.</summary>
public interface IYggdrasilAssistApiWithRawResponse
{
    /// <summary><see cref="IYggdrasilAssistApi.CreateAnswerAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="draftQuestionRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<DraftReply>> CreateAnswerAsync(
        Guid organizationId,
        Guid harborId,
        DraftQuestionRequest draftQuestionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IYggdrasilAssistApi.CreateDraftAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="draftRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<EventStream<DraftEvent>>> CreateDraftAsync(
        Guid organizationId,
        Guid harborId,
        DraftRequest draftRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IYggdrasilAssistApi.CreateFileAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="body">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<FileSummary>> CreateFileAsync(
        Guid organizationId,
        Guid harborId,
        YggdrasilAssistCreateFileBody body,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>yggdrasil.assist</c> operations. Get it from <see cref="YggdrasilApi.Assist"/>.</summary>
public sealed partial class YggdrasilAssistApi : IYggdrasilAssistApi
{
    internal YggdrasilAssistApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IYggdrasilAssistApi.WithRawResponse"/>
    public YggdrasilAssistApiWithRawResponse WithRawResponse { get; }

    IYggdrasilAssistApiWithRawResponse IYggdrasilAssistApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<DraftReply> CreateAnswerAsync(
        Guid organizationId,
        Guid harborId,
        DraftQuestionRequest draftQuestionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateAnswerAsync(organizationId, harborId, draftQuestionRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<EventStream<DraftEvent>> CreateDraftAsync(
        Guid organizationId,
        Guid harborId,
        DraftRequest draftRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateDraftAsync(organizationId, harborId, draftRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<FileSummary> CreateFileAsync(
        Guid organizationId,
        Guid harborId,
        YggdrasilAssistCreateFileBody body,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateFileAsync(organizationId, harborId, body, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>yggdrasil.assist</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class YggdrasilAssistApiWithRawResponse : IYggdrasilAssistApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal YggdrasilAssistApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<DraftReply>> CreateAnswerAsync(
        Guid organizationId,
        Guid harborId,
        DraftQuestionRequest draftQuestionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(draftQuestionRequest);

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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/assist/answers",
            "yggdrasil_assist.create_answer"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
            new("429", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(draftQuestionRequest, HyperfluidJsonContext.Default.DraftQuestionRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.DraftReply,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<EventStream<DraftEvent>>> CreateDraftAsync(
        Guid organizationId,
        Guid harborId,
        DraftRequest draftRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(draftRequest);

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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/assist/drafts",
            "yggdrasil_assist.create_draft"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
            new("429", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(draftRequest, HyperfluidJsonContext.Default.DraftRequest);
        return _transport.SendEventStreamAsync(
            request,
            HyperfluidJsonContext.Default.DraftEvent,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<FileSummary>> CreateFileAsync(
        Guid organizationId,
        Guid harborId,
        YggdrasilAssistCreateFileBody body,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(body);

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
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/yggdrasil/assist/files",
            "yggdrasil_assist.create_file"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("413", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
            new("429", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        var form = new MultipartBody();
        form.File("file", body.File);
        request.SetMultipartBody(form);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.FileSummary,
            requestOptions,
            cancellationToken
        );
    }
}

/// <summary>The <c>multipart/form-data</c> fields of <see cref="YggdrasilAssistApi.CreateFileAsync"/>.</summary>
public sealed class YggdrasilAssistCreateFileBody
{
    /// <summary>
    /// A CSV file or an <c>.xlsx</c> workbook, at most 5 MiB.
    /// </summary>
    public required Upload File { get; init; }
}
