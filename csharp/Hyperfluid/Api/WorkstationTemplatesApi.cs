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

/// <summary>The <c>workstation_templates</c> operations, as <see cref="IHyperfluidClient.WorkstationTemplates"/> exposes them; mock it in tests.</summary>
public interface IWorkstationTemplatesApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IWorkstationTemplatesApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// List all workstation templates the authenticated user is entitled to see:
    /// platform templates (visible to all) + org-scoped templates in any of the
    /// user's orgs + user-scoped templates owned by the user.
    /// </summary>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<WorkstationTemplateResponse>> ListAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Create a new org- or user-scoped workstation template.
    /// Platform-scoped templates are managed via the Helm chart.
    /// </summary>
    /// <param name="createWorkstationTemplateRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<WorkstationTemplateResponse> CreateAsync(
        CreateWorkstationTemplateRequest createWorkstationTemplateRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// List the base images the template authoring form may offer: the images
    /// allowed by the <c>DEV_WORKSTATION_VETTED_BASE_IMAGES</c> environment variable
    /// plus the platform default, minus the ones <c>DEV_WORKSTATION_RETIRED_BASE_IMAGES</c>
    /// retired. A retired base stays vetted — a template already on it keeps
    /// working and stays editable — it is just no longer offered for a new one.
    /// </summary>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<VettedBaseResponse>> ListVettedBasesAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Get a single workstation template by its CRD name.
    /// </summary>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<WorkstationTemplateResponse> RetrieveAsync(
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Update an existing workstation template. Only the owning org/user may edit;
    /// platform templates are immutable via the API.
    /// </summary>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="updateWorkstationTemplateRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<WorkstationTemplateResponse> UpdateAsync(
        string name,
        UpdateWorkstationTemplateRequest updateWorkstationTemplateRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Delete a workstation template. Only the owning org/user may delete.
    /// </summary>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteAsync(string name, RequestOptions? requestOptions = null, CancellationToken cancellationToken = default);
}

/// <summary>The <c>workstation_templates</c> operations, returning the status and headers of the response with its body.</summary>
public interface IWorkstationTemplatesApiWithRawResponse
{
    /// <summary><see cref="IWorkstationTemplatesApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<WorkstationTemplateResponse>>> ListAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IWorkstationTemplatesApi.CreateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="createWorkstationTemplateRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<WorkstationTemplateResponse>> CreateAsync(
        CreateWorkstationTemplateRequest createWorkstationTemplateRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IWorkstationTemplatesApi.ListVettedBasesAsync"/>, with the status and headers of the response.</summary>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<VettedBaseResponse>>> ListVettedBasesAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IWorkstationTemplatesApi.RetrieveAsync"/>, with the status and headers of the response.</summary>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<WorkstationTemplateResponse>> RetrieveAsync(
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IWorkstationTemplatesApi.UpdateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="updateWorkstationTemplateRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<WorkstationTemplateResponse>> UpdateAsync(
        string name,
        UpdateWorkstationTemplateRequest updateWorkstationTemplateRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IWorkstationTemplatesApi.DeleteAsync"/>, with the status and headers of the response.</summary>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteAsync(
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>workstation_templates</c> operations. Get it from <see cref="HyperfluidClient.WorkstationTemplates"/>.</summary>
public sealed partial class WorkstationTemplatesApi : IWorkstationTemplatesApi
{
    internal WorkstationTemplatesApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IWorkstationTemplatesApi.WithRawResponse"/>
    public WorkstationTemplatesApiWithRawResponse WithRawResponse { get; }

    IWorkstationTemplatesApiWithRawResponse IWorkstationTemplatesApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<List<WorkstationTemplateResponse>> ListAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse.ListAsync(requestOptions, cancellationToken).ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<WorkstationTemplateResponse> CreateAsync(
        CreateWorkstationTemplateRequest createWorkstationTemplateRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateAsync(createWorkstationTemplateRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<List<VettedBaseResponse>> ListVettedBasesAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListVettedBasesAsync(requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<WorkstationTemplateResponse> RetrieveAsync(
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveAsync(name, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<WorkstationTemplateResponse> UpdateAsync(
        string name,
        UpdateWorkstationTemplateRequest updateWorkstationTemplateRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateAsync(name, updateWorkstationTemplateRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteAsync(
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteAsync(name, requestOptions, cancellationToken);
}

/// <summary>The <c>workstation_templates</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class WorkstationTemplatesApiWithRawResponse : IWorkstationTemplatesApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal WorkstationTemplatesApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<WorkstationTemplateResponse>>> ListAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var request = new ApiRequest(HttpMethod.Get, "/api/workstation-templates", "workstation_templates.list");
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListWorkstationTemplateResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<WorkstationTemplateResponse>> CreateAsync(
        CreateWorkstationTemplateRequest createWorkstationTemplateRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createWorkstationTemplateRequest);

        var request = new ApiRequest(HttpMethod.Post, "/api/workstation-templates", "workstation_templates.create");
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(
            createWorkstationTemplateRequest,
            HyperfluidJsonContext.Default.CreateWorkstationTemplateRequest
        );
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.WorkstationTemplateResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<VettedBaseResponse>>> ListVettedBasesAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var request = new ApiRequest(
            HttpMethod.Get,
            "/api/workstation-templates/vetted-bases",
            "workstation_templates.list_vetted_bases"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListVettedBaseResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<WorkstationTemplateResponse>> RetrieveAsync(
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(name);

        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/workstation-templates/{Uri.EscapeDataString(name)}",
            "workstation_templates.retrieve"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.WorkstationTemplateResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<WorkstationTemplateResponse>> UpdateAsync(
        string name,
        UpdateWorkstationTemplateRequest updateWorkstationTemplateRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(name);
        ArgumentNullException.ThrowIfNull(updateWorkstationTemplateRequest);

        var request = new ApiRequest(
            HttpMethod.Put,
            $"/api/workstation-templates/{Uri.EscapeDataString(name)}",
            "workstation_templates.update"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(
            updateWorkstationTemplateRequest,
            HyperfluidJsonContext.Default.UpdateWorkstationTemplateRequest
        );
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.WorkstationTemplateResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteAsync(
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(name);

        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/workstation-templates/{Uri.EscapeDataString(name)}",
            "workstation_templates.delete"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }
}
