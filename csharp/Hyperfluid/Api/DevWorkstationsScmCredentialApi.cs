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

/// <summary>The <c>dev_workstations_scm_credential</c> operations, as <see cref="IHyperfluidClient.DevWorkstationsScmCredential"/> exposes them; mock it in tests.</summary>
public interface IDevWorkstationsScmCredentialApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IDevWorkstationsScmCredentialApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>PUT /api/dev/workstations/{id}/scm-credential</c>.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="replaceWorkstationScmCredentialRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">502: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<DevWorkstationResponse> UpdateDevWorkstationScmCredentialAsync(
        Guid id,
        ReplaceWorkstationScmCredentialRequest replaceWorkstationScmCredentialRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/dev/workstations/{id}/scm-credential/health</c>.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<WorkstationScmCredentialHealth> CheckHealthAsync(
        Guid id,
        DevWorkstationsScmCredentialCheckHealthOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/dev/workstations/{id}/scm-credential/refresh</c>.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="refreshWorkstationScmCredentialRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="RateLimitException">429: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<WorkstationScmCredentialRefreshResponse> RefreshScmCredentialAsync(
        Guid id,
        RefreshWorkstationScmCredentialRequest refreshWorkstationScmCredentialRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/dev/workstations/{id}/scm-credential/restart</c>.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="RateLimitException">429: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<WorkstationScmCredentialRefreshResponse> ScmCredentialRestartDevWorkstationAsync(
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/dev/workstations/{id}/scm-credential/verify</c>.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="verifyScmTokenRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="RateLimitException">429: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ScmTokenVerification> VerifyScmTokenAsync(
        Guid id,
        VerifyScmTokenRequest verifyScmTokenRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>dev_workstations_scm_credential</c> operations, returning the status and headers of the response with its body.</summary>
public interface IDevWorkstationsScmCredentialApiWithRawResponse
{
    /// <summary><see cref="IDevWorkstationsScmCredentialApi.UpdateDevWorkstationScmCredentialAsync"/>, with the status and headers of the response.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="replaceWorkstationScmCredentialRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<DevWorkstationResponse>> UpdateDevWorkstationScmCredentialAsync(
        Guid id,
        ReplaceWorkstationScmCredentialRequest replaceWorkstationScmCredentialRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsScmCredentialApi.CheckHealthAsync"/>, with the status and headers of the response.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<WorkstationScmCredentialHealth>> CheckHealthAsync(
        Guid id,
        DevWorkstationsScmCredentialCheckHealthOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsScmCredentialApi.RefreshScmCredentialAsync"/>, with the status and headers of the response.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="refreshWorkstationScmCredentialRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<WorkstationScmCredentialRefreshResponse>> RefreshScmCredentialAsync(
        Guid id,
        RefreshWorkstationScmCredentialRequest refreshWorkstationScmCredentialRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsScmCredentialApi.ScmCredentialRestartDevWorkstationAsync"/>, with the status and headers of the response.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<WorkstationScmCredentialRefreshResponse>> ScmCredentialRestartDevWorkstationAsync(
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IDevWorkstationsScmCredentialApi.VerifyScmTokenAsync"/>, with the status and headers of the response.</summary>
    /// <param name="id">The <c>id</c> path parameter.</param>
    /// <param name="verifyScmTokenRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ScmTokenVerification>> VerifyScmTokenAsync(
        Guid id,
        VerifyScmTokenRequest verifyScmTokenRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>dev_workstations_scm_credential</c> operations. Get it from <see cref="HyperfluidClient.DevWorkstationsScmCredential"/>.</summary>
public sealed partial class DevWorkstationsScmCredentialApi : IDevWorkstationsScmCredentialApi
{
    internal DevWorkstationsScmCredentialApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IDevWorkstationsScmCredentialApi.WithRawResponse"/>
    public DevWorkstationsScmCredentialApiWithRawResponse WithRawResponse { get; }

    IDevWorkstationsScmCredentialApiWithRawResponse IDevWorkstationsScmCredentialApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<DevWorkstationResponse> UpdateDevWorkstationScmCredentialAsync(
        Guid id,
        ReplaceWorkstationScmCredentialRequest replaceWorkstationScmCredentialRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateDevWorkstationScmCredentialAsync(
                id,
                replaceWorkstationScmCredentialRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<WorkstationScmCredentialHealth> CheckHealthAsync(
        Guid id,
        DevWorkstationsScmCredentialCheckHealthOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CheckHealthAsync(id, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<WorkstationScmCredentialRefreshResponse> RefreshScmCredentialAsync(
        Guid id,
        RefreshWorkstationScmCredentialRequest refreshWorkstationScmCredentialRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RefreshScmCredentialAsync(id, refreshWorkstationScmCredentialRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<WorkstationScmCredentialRefreshResponse> ScmCredentialRestartDevWorkstationAsync(
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ScmCredentialRestartDevWorkstationAsync(id, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ScmTokenVerification> VerifyScmTokenAsync(
        Guid id,
        VerifyScmTokenRequest verifyScmTokenRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .VerifyScmTokenAsync(id, verifyScmTokenRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>dev_workstations_scm_credential</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class DevWorkstationsScmCredentialApiWithRawResponse : IDevWorkstationsScmCredentialApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal DevWorkstationsScmCredentialApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<DevWorkstationResponse>> UpdateDevWorkstationScmCredentialAsync(
        Guid id,
        ReplaceWorkstationScmCredentialRequest replaceWorkstationScmCredentialRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(replaceWorkstationScmCredentialRequest);

        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var request = new ApiRequest(
            HttpMethod.Put,
            $"/api/dev/workstations/{idSegment}/scm-credential",
            "dev_workstations_scm_credential.update_dev_workstation_scm_credential"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("502", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(
            replaceWorkstationScmCredentialRequest,
            HyperfluidJsonContext.Default.ReplaceWorkstationScmCredentialRequest
        );
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.DevWorkstationResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<WorkstationScmCredentialHealth>> CheckHealthAsync(
        Guid id,
        DevWorkstationsScmCredentialCheckHealthOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/dev/workstations/{idSegment}/scm-credential/health",
            "dev_workstations_scm_credential.check_health"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("refresh", options?.Refresh);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.WorkstationScmCredentialHealth,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<WorkstationScmCredentialRefreshResponse>> RefreshScmCredentialAsync(
        Guid id,
        RefreshWorkstationScmCredentialRequest refreshWorkstationScmCredentialRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(refreshWorkstationScmCredentialRequest);

        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/dev/workstations/{idSegment}/scm-credential/refresh",
            "dev_workstations_scm_credential.refresh_scm_credential"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("429", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(
            refreshWorkstationScmCredentialRequest,
            HyperfluidJsonContext.Default.RefreshWorkstationScmCredentialRequest
        );
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.WorkstationScmCredentialRefreshResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<WorkstationScmCredentialRefreshResponse>> ScmCredentialRestartDevWorkstationAsync(
        Guid id,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/dev/workstations/{idSegment}/scm-credential/restart",
            "dev_workstations_scm_credential.scm_credential_restart_dev_workstation"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("429", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.WorkstationScmCredentialRefreshResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ScmTokenVerification>> VerifyScmTokenAsync(
        Guid id,
        VerifyScmTokenRequest verifyScmTokenRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(verifyScmTokenRequest);

        var idSegment = ApiRequest.EncodePathParam("id", id, HyperfluidJsonContext.Default.Guid, "simple", false);
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/dev/workstations/{idSegment}/scm-credential/verify",
            "dev_workstations_scm_credential.verify_scm_token"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("429", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(verifyScmTokenRequest, HyperfluidJsonContext.Default.VerifyScmTokenRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ScmTokenVerification,
            requestOptions,
            cancellationToken
        );
    }
}
