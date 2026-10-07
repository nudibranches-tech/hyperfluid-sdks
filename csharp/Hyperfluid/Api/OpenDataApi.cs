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

/// <summary>The <c>open_data</c> operations, as <see cref="IHyperfluidClient.OpenData"/> exposes them; mock it in tests.</summary>
public interface IOpenDataApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IOpenDataApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// Returns the open data catalog. No auth required — this endpoint only returns
    /// static public dataset metadata (names, descriptions, column schemas, public URLs).
    /// Same pattern as <c>handle_get_console_config</c>.
    /// </summary>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<OpenDataCatalogResponse> RetrieveCatalogAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Returns all registered opendata connectors with their params JSON Schema.
    /// No auth required — this is static public metadata.
    /// </summary>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ListConnectorsResponse> ListConnectorsAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Triggers an opendata connector ingestion by creating a Pipeline CRD.
    /// The connector identified by <c>connector_slug</c> fetches data and writes a
    /// Parquet object to the per-org Ceph RGW bucket resolved from
    /// <c>data_container_id</c>.  Requires org-editor role on the pipeline's org.
    /// </summary>
    /// <param name="createConnectorIngestRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<PipelineResponseData> CreateIngestionAsync(
        CreateConnectorIngestRequest createConnectorIngestRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>open_data</c> operations, returning the status and headers of the response with its body.</summary>
public interface IOpenDataApiWithRawResponse
{
    /// <summary><see cref="IOpenDataApi.RetrieveCatalogAsync"/>, with the status and headers of the response.</summary>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<OpenDataCatalogResponse>> RetrieveCatalogAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IOpenDataApi.ListConnectorsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ListConnectorsResponse>> ListConnectorsAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IOpenDataApi.CreateIngestionAsync"/>, with the status and headers of the response.</summary>
    /// <param name="createConnectorIngestRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<PipelineResponseData>> CreateIngestionAsync(
        CreateConnectorIngestRequest createConnectorIngestRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>open_data</c> operations. Get it from <see cref="HyperfluidClient.OpenData"/>.</summary>
public sealed partial class OpenDataApi : IOpenDataApi
{
    internal OpenDataApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IOpenDataApi.WithRawResponse"/>
    public OpenDataApiWithRawResponse WithRawResponse { get; }

    IOpenDataApiWithRawResponse IOpenDataApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<OpenDataCatalogResponse> RetrieveCatalogAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveCatalogAsync(requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ListConnectorsResponse> ListConnectorsAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListConnectorsAsync(requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<PipelineResponseData> CreateIngestionAsync(
        CreateConnectorIngestRequest createConnectorIngestRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateIngestionAsync(createConnectorIngestRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>open_data</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class OpenDataApiWithRawResponse : IOpenDataApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal OpenDataApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<OpenDataCatalogResponse>> RetrieveCatalogAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var request = new ApiRequest(HttpMethod.Get, "/api/v1/open-data/catalog", "open_data.retrieve_catalog");
        request.Security = [];
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.OpenDataCatalogResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ListConnectorsResponse>> ListConnectorsAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var request = new ApiRequest(HttpMethod.Get, "/api/v1/opendata/connectors", "open_data.list_connectors");
        request.Security = [];
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ListConnectorsResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<PipelineResponseData>> CreateIngestionAsync(
        CreateConnectorIngestRequest createConnectorIngestRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createConnectorIngestRequest);

        var request = new ApiRequest(HttpMethod.Post, "/api/v1/opendata/ingestions", "open_data.create_ingestion");
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(createConnectorIngestRequest, HyperfluidJsonContext.Default.CreateConnectorIngestRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.PipelineResponseData,
            requestOptions,
            cancellationToken
        );
    }
}
