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

/// <summary>The <c>virtual_desktops.channel_rules</c> operations, as <see cref="IVirtualDesktopsApi.ChannelRules"/> exposes them; mock it in tests.</summary>
public interface IVirtualDesktopsChannelRulesApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IVirtualDesktopsChannelRulesApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// The organization's rule on the session channels of its virtual desktops.
    /// </summary>
    /// <remarks>
    /// Returns the stored rule (no rights when the organization never set one:
    /// nothing is allowed), the ceiling of the installation and the platform for
    /// this organization, and the effective rights and limits within it. Each
    /// desktop (its flags) and its host may narrow them further. <c>updated_by</c> is
    /// only there for a caller who may change the rule (<c>organization:update</c>).
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<VirtualDesktopChannelRulesResponse> ListAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Replaces the organization's rule on the session channels of its virtual
    /// desktops.
    /// </summary>
    /// <remarks>
    /// Rights are grant names, direction by direction (<c>clipboard_to_host</c> is
    /// the user's paste into the desktop, <c>clipboard_from_host</c> the desktop's
    /// text leaving it…); <c>drive_from_host</c> needs <c>drive_to_host</c>. A right or a
    /// limit above the ceiling of the installation or the platform is refused
    /// with the layer that closes it. The body carries the <c>revision</c> the form
    /// was loaded with (0 when the organization had no rule): when the rule
    /// changed since, nothing is saved and the answer is <c>409</c>
    /// <c>CHANNEL_RULE_CHANGED</c>, so that a form opened earlier never puts back a
    /// right another administrator turned off. The change is audited
    /// (<c>virtual_desktop_channel_rules</c>, before and after) before it is stored,
    /// and refused when the audit pipeline cannot take it in <c>failClosed</c> mode.
    /// New sessions get the rule; a right turned off reaches running sessions at
    /// their next renewal, within about two minutes.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="putVirtualDesktopChannelRulesBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<VirtualDesktopChannelRulesResponse> UpdateAsync(
        Guid organizationId,
        PutVirtualDesktopChannelRulesBody putVirtualDesktopChannelRulesBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>virtual_desktops.channel_rules</c> operations, returning the status and headers of the response with its body.</summary>
public interface IVirtualDesktopsChannelRulesApiWithRawResponse
{
    /// <summary><see cref="IVirtualDesktopsChannelRulesApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<VirtualDesktopChannelRulesResponse>> ListAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IVirtualDesktopsChannelRulesApi.UpdateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="putVirtualDesktopChannelRulesBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<VirtualDesktopChannelRulesResponse>> UpdateAsync(
        Guid organizationId,
        PutVirtualDesktopChannelRulesBody putVirtualDesktopChannelRulesBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>virtual_desktops.channel_rules</c> operations. Get it from <see cref="VirtualDesktopsApi.ChannelRules"/>.</summary>
public sealed partial class VirtualDesktopsChannelRulesApi : IVirtualDesktopsChannelRulesApi
{
    internal VirtualDesktopsChannelRulesApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IVirtualDesktopsChannelRulesApi.WithRawResponse"/>
    public VirtualDesktopsChannelRulesApiWithRawResponse WithRawResponse { get; }

    IVirtualDesktopsChannelRulesApiWithRawResponse IVirtualDesktopsChannelRulesApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<VirtualDesktopChannelRulesResponse> ListAsync(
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
    public async Task<VirtualDesktopChannelRulesResponse> UpdateAsync(
        Guid organizationId,
        PutVirtualDesktopChannelRulesBody putVirtualDesktopChannelRulesBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateAsync(organizationId, putVirtualDesktopChannelRulesBody, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>virtual_desktops.channel_rules</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class VirtualDesktopsChannelRulesApiWithRawResponse : IVirtualDesktopsChannelRulesApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal VirtualDesktopsChannelRulesApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<VirtualDesktopChannelRulesResponse>> ListAsync(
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
            $"/api/v1/orgs/{organizationIdSegment}/virtual-desktops/channel-rules",
            "virtual_desktops_channel_rules.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.VirtualDesktopChannelRulesResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<VirtualDesktopChannelRulesResponse>> UpdateAsync(
        Guid organizationId,
        PutVirtualDesktopChannelRulesBody putVirtualDesktopChannelRulesBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(putVirtualDesktopChannelRulesBody);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Put,
            $"/api/v1/orgs/{organizationIdSegment}/virtual-desktops/channel-rules",
            "virtual_desktops_channel_rules.update"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(
            putVirtualDesktopChannelRulesBody,
            HyperfluidJsonContext.Default.PutVirtualDesktopChannelRulesBody
        );
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.VirtualDesktopChannelRulesResponse,
            requestOptions,
            cancellationToken
        );
    }
}
