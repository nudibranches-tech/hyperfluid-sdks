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

/// <summary>The <c>dev_workstations_files</c> operations, as <see cref="IHyperfluidClient.DevWorkstationsFiles"/> exposes them; mock it in tests.</summary>
public interface IDevWorkstationsFilesApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IDevWorkstationsFilesApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/dev/workstations/{id}/agent/file</c>.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<FileContent> RetrieveDevWorkstationAgentFileAsync(
        Guid id,
        DevWorkstationsFilesRetrieveDevWorkstationAgentFileOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>PUT /api/dev/workstations/{id}/agent/file</c>.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="writeFileRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<WriteFileResponse> UpdateDevWorkstationAgentFileAsync(
        Guid id,
        WriteFileRequest writeFileRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/dev/workstations/{id}/agent/file</c>.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteDevWorkstationAgentFileAsync(
        Guid id,
        DevWorkstationsFilesDeleteDevWorkstationAgentFileOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/dev/workstations/{id}/agent/folder</c>.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="createFolderRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task CreateFolderAsync(
        Guid id,
        CreateFolderRequest createFolderRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>dev_workstations_files</c> operations, returning the status and headers of the response with its body.</summary>
public interface IDevWorkstationsFilesApiWithRawResponse
{
    /// <summary><see cref="IDevWorkstationsFilesApi.RetrieveDevWorkstationAgentFileAsync"/>, with the status and headers of the response.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<FileContent>> RetrieveDevWorkstationAgentFileAsync(
        Guid id,
        DevWorkstationsFilesRetrieveDevWorkstationAgentFileOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsFilesApi.UpdateDevWorkstationAgentFileAsync"/>, with the status and headers of the response.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="writeFileRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<WriteFileResponse>> UpdateDevWorkstationAgentFileAsync(
        Guid id,
        WriteFileRequest writeFileRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsFilesApi.DeleteDevWorkstationAgentFileAsync"/>, with the status and headers of the response.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteDevWorkstationAgentFileAsync(
        Guid id,
        DevWorkstationsFilesDeleteDevWorkstationAgentFileOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsFilesApi.CreateFolderAsync"/>, with the status and headers of the response.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="createFolderRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> CreateFolderAsync(
        Guid id,
        CreateFolderRequest createFolderRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>dev_workstations_files</c> operations. Get it from <see cref="HyperfluidClient.DevWorkstationsFiles"/>.</summary>
public sealed partial class DevWorkstationsFilesApi : IDevWorkstationsFilesApi
{
    internal DevWorkstationsFilesApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IDevWorkstationsFilesApi.WithRawResponse"/>
    public DevWorkstationsFilesApiWithRawResponse WithRawResponse { get; }

    IDevWorkstationsFilesApiWithRawResponse IDevWorkstationsFilesApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<FileContent> RetrieveDevWorkstationAgentFileAsync(
        Guid id,
        DevWorkstationsFilesRetrieveDevWorkstationAgentFileOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveDevWorkstationAgentFileAsync(id, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<WriteFileResponse> UpdateDevWorkstationAgentFileAsync(
        Guid id,
        WriteFileRequest writeFileRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateDevWorkstationAgentFileAsync(id, writeFileRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteDevWorkstationAgentFileAsync(
        Guid id,
        DevWorkstationsFilesDeleteDevWorkstationAgentFileOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteDevWorkstationAgentFileAsync(id, options, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public Task CreateFolderAsync(
        Guid id,
        CreateFolderRequest createFolderRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.CreateFolderAsync(id, createFolderRequest, requestOptions, cancellationToken);
}

/// <summary>The <c>dev_workstations_files</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class DevWorkstationsFilesApiWithRawResponse : IDevWorkstationsFilesApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal DevWorkstationsFilesApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<FileContent>> RetrieveDevWorkstationAgentFileAsync(
        Guid id,
        DevWorkstationsFilesRetrieveDevWorkstationAgentFileOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(options);

        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/dev/workstations/{idSegment}/agent/file",
            "dev_workstations_files.retrieve_dev_workstation_agent_file"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("path", options.Path);
        request.AddQuery("repo", options.Repo);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.FileContent,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<WriteFileResponse>> UpdateDevWorkstationAgentFileAsync(
        Guid id,
        WriteFileRequest writeFileRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(writeFileRequest);

        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var request = new ApiRequest(
            HttpMethod.Put,
            $"/api/dev/workstations/{idSegment}/agent/file",
            "dev_workstations_files.update_dev_workstation_agent_file"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(writeFileRequest, HyperfluidJsonContext.Default.WriteFileRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.WriteFileResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteDevWorkstationAgentFileAsync(
        Guid id,
        DevWorkstationsFilesDeleteDevWorkstationAgentFileOptions options,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(options);

        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/dev/workstations/{idSegment}/agent/file",
            "dev_workstations_files.delete_dev_workstation_agent_file"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("path", options.Path);
        request.AddQuery("repo", options.Repo);
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse> CreateFolderAsync(
        Guid id,
        CreateFolderRequest createFolderRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createFolderRequest);

        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/dev/workstations/{idSegment}/agent/folder",
            "dev_workstations_files.create_folder"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(createFolderRequest, HyperfluidJsonContext.Default.CreateFolderRequest);
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }
}
