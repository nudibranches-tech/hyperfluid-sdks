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

/// <summary>The <c>app_templates</c> operations, as <see cref="IHyperfluidClient.AppTemplates"/> exposes them; mock it in tests.</summary>
public interface IAppTemplatesApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IAppTemplatesApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/app-templates</c>.</summary>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<AppTemplateResponse>> ListAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/app-templates/{name}/{version}</c>.</summary>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="version">The <c>version</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AppTemplateResponse> RetrieveAsync(
        string name,
        string version,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/app-templates/{name}/{version}/crd</c>.</summary>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="version">The <c>version</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task RetrieveCrdAsync(
        string name,
        string version,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>app_templates</c> operations, returning the status and headers of the response with its body.</summary>
public interface IAppTemplatesApiWithRawResponse
{
    /// <summary><see cref="IAppTemplatesApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<AppTemplateResponse>>> ListAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAppTemplatesApi.RetrieveAsync"/>, with the status and headers of the response.</summary>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="version">The <c>version</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AppTemplateResponse>> RetrieveAsync(
        string name,
        string version,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAppTemplatesApi.RetrieveCrdAsync"/>, with the status and headers of the response.</summary>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="version">The <c>version</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> RetrieveCrdAsync(
        string name,
        string version,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>app_templates</c> operations. Get it from <see cref="HyperfluidClient.AppTemplates"/>.</summary>
public sealed partial class AppTemplatesApi : IAppTemplatesApi
{
    internal AppTemplatesApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IAppTemplatesApi.WithRawResponse"/>
    public AppTemplatesApiWithRawResponse WithRawResponse { get; }

    IAppTemplatesApiWithRawResponse IAppTemplatesApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<List<AppTemplateResponse>> ListAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse.ListAsync(requestOptions, cancellationToken).ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<AppTemplateResponse> RetrieveAsync(
        string name,
        string version,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveAsync(name, version, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task RetrieveCrdAsync(
        string name,
        string version,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.RetrieveCrdAsync(name, version, requestOptions, cancellationToken);
}

/// <summary>The <c>app_templates</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class AppTemplatesApiWithRawResponse : IAppTemplatesApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal AppTemplatesApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<AppTemplateResponse>>> ListAsync(
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var request = new ApiRequest(HttpMethod.Get, "/api/v1/app-templates", "app_templates.list");
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListAppTemplateResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AppTemplateResponse>> RetrieveAsync(
        string name,
        string version,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(name);
        ArgumentException.ThrowIfNullOrEmpty(version);

        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/app-templates/{Uri.EscapeDataString(name)}/{Uri.EscapeDataString(version)}",
            "app_templates.retrieve"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AppTemplateResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> RetrieveCrdAsync(
        string name,
        string version,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(name);
        ArgumentException.ThrowIfNullOrEmpty(version);

        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/app-templates/{Uri.EscapeDataString(name)}/{Uri.EscapeDataString(version)}/crd",
            "app_templates.retrieve_crd"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }
}
