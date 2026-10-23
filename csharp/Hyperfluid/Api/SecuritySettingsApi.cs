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

/// <summary>The <c>security.settings</c> operations, as <see cref="ISecurityApi.Settings"/> exposes them; mock it in tests.</summary>
public interface ISecuritySettingsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    ISecuritySettingsApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// Get datadock security settings.
    /// </summary>
    /// <param name="dataDockId">The <c>data_dock_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<DataDockSecuritySettingsResponse> GetDataDockSecuritySettingsHandlerAsync(
        Guid dataDockId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Update datadock security settings.
    /// </summary>
    /// <param name="dataDockId">The <c>data_dock_id</c> path parameter.</param>
    /// <param name="updateDataDockSecuritySettingsBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<DataDockSecuritySettingsResponse> UpdateDataDockSecuritySettingsHandlerAsync(
        Guid dataDockId,
        UpdateDataDockSecuritySettingsBody updateDataDockSecuritySettingsBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Get organization security settings.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<OrgSecuritySettingsResponse> GetOrgSecuritySettingsHandlerAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Update organization security settings.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="updateOrgSecuritySettingsBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<OrgSecuritySettingsResponse> UpdateOrgSecuritySettingsHandlerAsync(
        Guid organizationId,
        UpdateOrgSecuritySettingsBody updateOrgSecuritySettingsBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>security.settings</c> operations, returning the status and headers of the response with its body.</summary>
public interface ISecuritySettingsApiWithRawResponse
{
    /// <summary><see cref="ISecuritySettingsApi.GetDataDockSecuritySettingsHandlerAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataDockId">The <c>data_dock_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<DataDockSecuritySettingsResponse>> GetDataDockSecuritySettingsHandlerAsync(
        Guid dataDockId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ISecuritySettingsApi.UpdateDataDockSecuritySettingsHandlerAsync"/>, with the status and headers of the response.</summary>
    /// <param name="dataDockId">The <c>data_dock_id</c> path parameter.</param>
    /// <param name="updateDataDockSecuritySettingsBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<DataDockSecuritySettingsResponse>> UpdateDataDockSecuritySettingsHandlerAsync(
        Guid dataDockId,
        UpdateDataDockSecuritySettingsBody updateDataDockSecuritySettingsBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ISecuritySettingsApi.GetOrgSecuritySettingsHandlerAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<OrgSecuritySettingsResponse>> GetOrgSecuritySettingsHandlerAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="ISecuritySettingsApi.UpdateOrgSecuritySettingsHandlerAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="updateOrgSecuritySettingsBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<OrgSecuritySettingsResponse>> UpdateOrgSecuritySettingsHandlerAsync(
        Guid organizationId,
        UpdateOrgSecuritySettingsBody updateOrgSecuritySettingsBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>security.settings</c> operations. Get it from <see cref="SecurityApi.Settings"/>.</summary>
public sealed partial class SecuritySettingsApi : ISecuritySettingsApi
{
    internal SecuritySettingsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="ISecuritySettingsApi.WithRawResponse"/>
    public SecuritySettingsApiWithRawResponse WithRawResponse { get; }

    ISecuritySettingsApiWithRawResponse ISecuritySettingsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<DataDockSecuritySettingsResponse> GetDataDockSecuritySettingsHandlerAsync(
        Guid dataDockId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .GetDataDockSecuritySettingsHandlerAsync(dataDockId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<DataDockSecuritySettingsResponse> UpdateDataDockSecuritySettingsHandlerAsync(
        Guid dataDockId,
        UpdateDataDockSecuritySettingsBody updateDataDockSecuritySettingsBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateDataDockSecuritySettingsHandlerAsync(
                dataDockId,
                updateDataDockSecuritySettingsBody,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<OrgSecuritySettingsResponse> GetOrgSecuritySettingsHandlerAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .GetOrgSecuritySettingsHandlerAsync(organizationId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<OrgSecuritySettingsResponse> UpdateOrgSecuritySettingsHandlerAsync(
        Guid organizationId,
        UpdateOrgSecuritySettingsBody updateOrgSecuritySettingsBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateOrgSecuritySettingsHandlerAsync(
                organizationId,
                updateOrgSecuritySettingsBody,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>security.settings</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class SecuritySettingsApiWithRawResponse : ISecuritySettingsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal SecuritySettingsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<DataDockSecuritySettingsResponse>> GetDataDockSecuritySettingsHandlerAsync(
        Guid dataDockId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var dataDockIdSegment = ApiRequest.EncodePathParam(
            "data_dock_id",
            dataDockId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/data-docks/{dataDockIdSegment}/security/settings",
            "security_settings.get_data_dock_security_settings_handler"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.DataDockSecuritySettingsResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<DataDockSecuritySettingsResponse>> UpdateDataDockSecuritySettingsHandlerAsync(
        Guid dataDockId,
        UpdateDataDockSecuritySettingsBody updateDataDockSecuritySettingsBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(updateDataDockSecuritySettingsBody);

        var dataDockIdSegment = ApiRequest.EncodePathParam(
            "data_dock_id",
            dataDockId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Put,
            $"/api/v1/data-docks/{dataDockIdSegment}/security/settings",
            "security_settings.update_data_dock_security_settings_handler"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(
            updateDataDockSecuritySettingsBody,
            HyperfluidJsonContext.Default.UpdateDataDockSecuritySettingsBody
        );
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.DataDockSecuritySettingsResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<OrgSecuritySettingsResponse>> GetOrgSecuritySettingsHandlerAsync(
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
            $"/api/v1/orgs/{organizationIdSegment}/security/settings",
            "security_settings.get_org_security_settings_handler"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.OrgSecuritySettingsResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<OrgSecuritySettingsResponse>> UpdateOrgSecuritySettingsHandlerAsync(
        Guid organizationId,
        UpdateOrgSecuritySettingsBody updateOrgSecuritySettingsBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(updateOrgSecuritySettingsBody);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Put,
            $"/api/v1/orgs/{organizationIdSegment}/security/settings",
            "security_settings.update_org_security_settings_handler"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(updateOrgSecuritySettingsBody, HyperfluidJsonContext.Default.UpdateOrgSecuritySettingsBody);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.OrgSecuritySettingsResponse,
            requestOptions,
            cancellationToken
        );
    }
}
