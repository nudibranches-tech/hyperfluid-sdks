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

/// <summary>The <c>converters</c> operations, as <see cref="IHyperfluidClient.Converters"/> exposes them; mock it in tests.</summary>
public interface IConvertersApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IConvertersApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// Preview how a file would import
    /// </summary>
    /// <remarks>
    /// Reads the file without writing anything: its format, its sheets, the
    /// header row detected on each, the columns and types a table would get,
    /// and the first rows. Send <c>sheet</c> + <c>header_row</c> to see the effect of
    /// another header row.
    /// </remarks>
    /// <param name="body">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ApiException">413: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<FilePreview> FilePreviewAsync(
        ConvertersFilePreviewBody body,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Import a CSV file or a spreadsheet into an Iceberg table
    /// </summary>
    /// <remarks>
    /// The table is created — with column types inferred from a workbook's
    /// cells, or all <c>VARCHAR</c> for a CSV — or appended to if it exists, each
    /// column cast to the type the table already has. Either all rows land or
    /// none do.
    /// </remarks>
    /// <param name="body">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ApiException">413: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503, 504: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">503, 504: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<FileImportResult> FileToTableAsync(
        ConvertersFileToTableBody body,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>converters</c> operations, returning the status and headers of the response with its body.</summary>
public interface IConvertersApiWithRawResponse
{
    /// <summary><see cref="IConvertersApi.FilePreviewAsync"/>, with the status and headers of the response.</summary>
    /// <param name="body">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<FilePreview>> FilePreviewAsync(
        ConvertersFilePreviewBody body,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IConvertersApi.FileToTableAsync"/>, with the status and headers of the response.</summary>
    /// <param name="body">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<FileImportResult>> FileToTableAsync(
        ConvertersFileToTableBody body,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>converters</c> operations. Get it from <see cref="HyperfluidClient.Converters"/>.</summary>
public sealed partial class ConvertersApi : IConvertersApi
{
    internal ConvertersApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IConvertersApi.WithRawResponse"/>
    public ConvertersApiWithRawResponse WithRawResponse { get; }

    IConvertersApiWithRawResponse IConvertersApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<FilePreview> FilePreviewAsync(
        ConvertersFilePreviewBody body,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .FilePreviewAsync(body, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<FileImportResult> FileToTableAsync(
        ConvertersFileToTableBody body,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .FileToTableAsync(body, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>converters</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class ConvertersApiWithRawResponse : IConvertersApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal ConvertersApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<FilePreview>> FilePreviewAsync(
        ConvertersFilePreviewBody body,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(body);

        var request = new ApiRequest(HttpMethod.Post, "/api/v1/converters/file-preview", "converters.file_preview");
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("413", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        var form = new MultipartBody();
        form.Field("data_container_id", body.DataContainerId, HyperfluidJsonContext.Default.Options);
        form.File("file", body.File);
        if (body.HeaderRow is not null)
        {
            form.Field("header_row", body.HeaderRow, HyperfluidJsonContext.Default.Options);
        }
        if (body.Separator is not null)
        {
            form.Field("separator", body.Separator, HyperfluidJsonContext.Default.Options);
        }
        if (body.Sheet is not null)
        {
            form.Field("sheet", body.Sheet, HyperfluidJsonContext.Default.Options);
        }
        request.SetMultipartBody(form);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.FilePreview,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<FileImportResult>> FileToTableAsync(
        ConvertersFileToTableBody body,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(body);

        var request = new ApiRequest(HttpMethod.Post, "/api/v1/converters/file-to-table", "converters.file_to_table");
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("413", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
            new("504", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        var form = new MultipartBody();
        form.Field("data_container_id", body.DataContainerId, HyperfluidJsonContext.Default.Options);
        form.File("file", body.File);
        if (body.HeaderRow is not null)
        {
            form.Field("header_row", body.HeaderRow, HyperfluidJsonContext.Default.Options);
        }
        form.Field("schema_name", body.SchemaName, HyperfluidJsonContext.Default.Options);
        if (body.Separator is not null)
        {
            form.Field("separator", body.Separator, HyperfluidJsonContext.Default.Options);
        }
        if (body.Sheet is not null)
        {
            form.Field("sheet", body.Sheet, HyperfluidJsonContext.Default.Options);
        }
        if (body.TableName is not null)
        {
            form.Field("table_name", body.TableName, HyperfluidJsonContext.Default.Options);
        }
        request.SetMultipartBody(form);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.FileImportResult,
            requestOptions,
            cancellationToken
        );
    }
}

/// <summary>The <c>multipart/form-data</c> fields of <see cref="ConvertersApi.FilePreviewAsync"/>.</summary>
public sealed class ConvertersFilePreviewBody
{
    /// <summary>
    /// The Iceberg data container the file is meant for. Previewing takes
    /// the same permission as importing.
    /// </summary>
    public required Guid DataContainerId { get; init; }

    /// <summary>
    /// The file: CSV, or an <c>.xlsx</c>, <c>.xlsm</c>, <c>.xlsb</c>, <c>.xls</c> or <c>.ods</c>
    /// workbook.
    /// </summary>
    public required Upload File { get; init; }

    /// <summary>
    /// Workbook only: the 1-based header row of <c>sheet</c>. Detected when
    /// omitted — and always detected for the other sheets.
    /// </summary>
    public int? HeaderRow { get; init; }

    /// <summary>
    /// CSV only: the delimiter. Guessed when omitted.
    /// </summary>
    public string? Separator { get; init; }

    /// <summary>
    /// Workbook only: the sheet <c>header_row</c> applies to. Defaults to the
    /// first worksheet.
    /// </summary>
    public string? Sheet { get; init; }
}

/// <summary>The <c>multipart/form-data</c> fields of <see cref="ConvertersApi.FileToTableAsync"/>.</summary>
public sealed class ConvertersFileToTableBody
{
    /// <summary>
    /// The Iceberg data container (catalog) holding the target schema.
    /// </summary>
    public required Guid DataContainerId { get; init; }

    /// <summary>
    /// The file: CSV, or an <c>.xlsx</c>, <c>.xlsm</c>, <c>.xlsb</c>, <c>.xls</c> or <c>.ods</c>
    /// workbook. The format is told from the content, not the name.
    /// </summary>
    public required Upload File { get; init; }

    /// <summary>
    /// Workbook only: the 1-based row number of the header, as the
    /// spreadsheet shows it. Detected when omitted.
    /// </summary>
    public int? HeaderRow { get; init; }

    /// <summary>
    /// The target schema.
    /// </summary>
    public required string SchemaName { get; init; }

    /// <summary>
    /// CSV only: the delimiter (a single character, or <c>\t</c>). Guessed from
    /// the content when omitted.
    /// </summary>
    public string? Separator { get; init; }

    /// <summary>
    /// Workbook only: the sheet to import. Defaults to the first worksheet.
    /// </summary>
    public string? Sheet { get; init; }

    /// <summary>
    /// The target table: created if it does not exist, appended to if it
    /// does. Defaults to a name derived from the file name.
    /// </summary>
    public string? TableName { get; init; }
}
