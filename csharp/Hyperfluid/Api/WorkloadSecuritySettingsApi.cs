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

/// <summary>The <c>workload_security.settings</c> operations, as <see cref="IWorkloadSecurityApi.Settings"/> exposes them; mock it in tests.</summary>
public interface IWorkloadSecuritySettingsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IWorkloadSecuritySettingsApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/workload-security/settings</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<OrgWorkloadScanSettingsResponse> ListAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>PUT /api/v1/organizations/{organization_id}/workload-security/settings</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="setOrgSettingsBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<OrgWorkloadScanSettingsResponse> UpdateAsync(
        Guid organizationId,
        SetOrgSettingsBody setOrgSettingsBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>workload_security.settings</c> operations, returning the status and headers of the response with its body.</summary>
public interface IWorkloadSecuritySettingsApiWithRawResponse
{
    /// <summary><see cref="IWorkloadSecuritySettingsApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<OrgWorkloadScanSettingsResponse>> ListAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IWorkloadSecuritySettingsApi.UpdateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="setOrgSettingsBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<OrgWorkloadScanSettingsResponse>> UpdateAsync(
        Guid organizationId,
        SetOrgSettingsBody setOrgSettingsBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>workload_security.settings</c> operations. Get it from <see cref="WorkloadSecurityApi.Settings"/>.</summary>
public sealed partial class WorkloadSecuritySettingsApi : IWorkloadSecuritySettingsApi
{
    internal WorkloadSecuritySettingsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IWorkloadSecuritySettingsApi.WithRawResponse"/>
    public WorkloadSecuritySettingsApiWithRawResponse WithRawResponse { get; }

    IWorkloadSecuritySettingsApiWithRawResponse IWorkloadSecuritySettingsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<OrgWorkloadScanSettingsResponse> ListAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListAsync(organizationId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<OrgWorkloadScanSettingsResponse> UpdateAsync(
        Guid organizationId,
        SetOrgSettingsBody setOrgSettingsBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateAsync(organizationId, setOrgSettingsBody, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>workload_security.settings</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class WorkloadSecuritySettingsApiWithRawResponse : IWorkloadSecuritySettingsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal WorkloadSecuritySettingsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<OrgWorkloadScanSettingsResponse>> ListAsync(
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
            $"/api/v1/organizations/{organizationIdSegment}/workload-security/settings",
            "workload_security_settings.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.OrgWorkloadScanSettingsResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<OrgWorkloadScanSettingsResponse>> UpdateAsync(
        Guid organizationId,
        SetOrgSettingsBody setOrgSettingsBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(setOrgSettingsBody);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Put,
            $"/api/v1/organizations/{organizationIdSegment}/workload-security/settings",
            "workload_security_settings.update"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(setOrgSettingsBody, HyperfluidJsonContext.Default.SetOrgSettingsBody);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.OrgWorkloadScanSettingsResponse,
            requestOptions,
            cancellationToken
        );
    }
}
