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

/// <summary>The <c>virtual_desktops</c> operations, as <see cref="IHyperfluidClient.VirtualDesktops"/> exposes them; mock it in tests.</summary>
public interface IVirtualDesktopsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IVirtualDesktopsApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// The virtual desktops the caller owns in one environment, with whether each
    /// can be opened now.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ListMyVirtualDesktopsResponse> ListAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Opens a Bluewarp session on the caller's own desktop.
    /// </summary>
    /// <remarks>
    /// Every check runs first, in the RDP mint's order with the transport steps
    /// (build contract 1.9). The session is written and its <c>Authorized</c> audit
    /// row acknowledged, the relay ticket registered, and only then the
    /// 60-second token signed. The token is bound to the key whose thumbprint the
    /// body names and is verified by the desktop's host; there is no username and
    /// no password. Never cached.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="openVirtualDesktopBluewarpSessionBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="RateLimitException">429: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<OpenVirtualDesktopBluewarpSessionResponse> CreateOrganizationVirtualMachineBluewarpSessionAsync(
        Guid organizationId,
        Guid instanceId,
        OpenVirtualDesktopBluewarpSessionBody openVirtualDesktopBluewarpSessionBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Renews the caller's running Bluewarp session.
    /// </summary>
    /// <remarks>
    /// Re-runs the mint's checks (membership and permission by the route's
    /// guards; feature, desktop, owner, transport, recording, quarantine here) and
    /// signs a token with the same session, key, hard end and host, whose grants
    /// can only narrow. A refusal answers its code and the host then ends the
    /// session when its lease runs out. Never cached.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<RenewVirtualDesktopBluewarpSessionResponse> RenewOrganizationVirtualMachineBluewarpSessionAsync(
        Guid organizationId,
        Guid instanceId,
        Guid sessionId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Opens a session on the caller's own desktop.
    /// </summary>
    /// <remarks>
    /// Every check runs first (README 1.8). The session is written and its
    /// <c>Authorized</c> audit row acknowledged before the 60-second token is signed;
    /// the response carries the one-session guest password and is never cached.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="RateLimitException">429: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<OpenVirtualDesktopSessionResponse> CreateOrganizationVirtualMachineDesktopSessionAsync(
        Guid organizationId,
        Guid instanceId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Sets or removes a desktop's transport override.
    /// </summary>
    /// <remarks>
    /// The desktop's owner, or anyone holding <c>virtual_machine:desktop_break_glass</c>
    /// on it with a <c>reason</c>. The override must name a transport the rules allow;
    /// <c>null</c> removes it. Audited (<c>virtual_desktop_transport</c>) before the write.
    /// A running desktop is restarted by the operator to apply it: the same
    /// conditional write sets a fresh <c>spec.restartRequest</c> (the caller does not
    /// restart it). A stopped desktop moves at its next start; meanwhile the
    /// change is reported as <c>pending</c>.
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="setVirtualDesktopTransportBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task UpdateOrganizationVirtualMachineDesktopTransportAsync(
        Guid organizationId,
        Guid instanceId,
        SetVirtualDesktopTransportBody setVirtualDesktopTransportBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>virtual_desktops</c> operations, returning the status and headers of the response with its body.</summary>
public interface IVirtualDesktopsApiWithRawResponse
{
    /// <summary><see cref="IVirtualDesktopsApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="harborId">The <c>harbor_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ListMyVirtualDesktopsResponse>> ListAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IVirtualDesktopsApi.CreateOrganizationVirtualMachineBluewarpSessionAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="openVirtualDesktopBluewarpSessionBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<OpenVirtualDesktopBluewarpSessionResponse>> CreateOrganizationVirtualMachineBluewarpSessionAsync(
        Guid organizationId,
        Guid instanceId,
        OpenVirtualDesktopBluewarpSessionBody openVirtualDesktopBluewarpSessionBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IVirtualDesktopsApi.RenewOrganizationVirtualMachineBluewarpSessionAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="sessionId">The <c>session_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<RenewVirtualDesktopBluewarpSessionResponse>> RenewOrganizationVirtualMachineBluewarpSessionAsync(
        Guid organizationId,
        Guid instanceId,
        Guid sessionId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IVirtualDesktopsApi.CreateOrganizationVirtualMachineDesktopSessionAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<OpenVirtualDesktopSessionResponse>> CreateOrganizationVirtualMachineDesktopSessionAsync(
        Guid organizationId,
        Guid instanceId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IVirtualDesktopsApi.UpdateOrganizationVirtualMachineDesktopTransportAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="setVirtualDesktopTransportBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> UpdateOrganizationVirtualMachineDesktopTransportAsync(
        Guid organizationId,
        Guid instanceId,
        SetVirtualDesktopTransportBody setVirtualDesktopTransportBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>virtual_desktops</c> operations. Get it from <see cref="HyperfluidClient.VirtualDesktops"/>.</summary>
public sealed partial class VirtualDesktopsApi : IVirtualDesktopsApi
{
    internal VirtualDesktopsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IVirtualDesktopsApi.WithRawResponse"/>
    public VirtualDesktopsApiWithRawResponse WithRawResponse { get; }

    IVirtualDesktopsApiWithRawResponse IVirtualDesktopsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<ListMyVirtualDesktopsResponse> ListAsync(
        Guid organizationId,
        Guid harborId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListAsync(organizationId, harborId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<OpenVirtualDesktopBluewarpSessionResponse> CreateOrganizationVirtualMachineBluewarpSessionAsync(
        Guid organizationId,
        Guid instanceId,
        OpenVirtualDesktopBluewarpSessionBody openVirtualDesktopBluewarpSessionBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateOrganizationVirtualMachineBluewarpSessionAsync(
                organizationId,
                instanceId,
                openVirtualDesktopBluewarpSessionBody,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<RenewVirtualDesktopBluewarpSessionResponse> RenewOrganizationVirtualMachineBluewarpSessionAsync(
        Guid organizationId,
        Guid instanceId,
        Guid sessionId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RenewOrganizationVirtualMachineBluewarpSessionAsync(
                organizationId,
                instanceId,
                sessionId,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<OpenVirtualDesktopSessionResponse> CreateOrganizationVirtualMachineDesktopSessionAsync(
        Guid organizationId,
        Guid instanceId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateOrganizationVirtualMachineDesktopSessionAsync(
                organizationId,
                instanceId,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task UpdateOrganizationVirtualMachineDesktopTransportAsync(
        Guid organizationId,
        Guid instanceId,
        SetVirtualDesktopTransportBody setVirtualDesktopTransportBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) =>
        WithRawResponse.UpdateOrganizationVirtualMachineDesktopTransportAsync(
            organizationId,
            instanceId,
            setVirtualDesktopTransportBody,
            requestOptions,
            cancellationToken
        );
}

/// <summary>The <c>virtual_desktops</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class VirtualDesktopsApiWithRawResponse : IVirtualDesktopsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal VirtualDesktopsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ListMyVirtualDesktopsResponse>> ListAsync(
        Guid organizationId,
        Guid harborId,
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
        var harborIdSegment = ApiRequest.EncodePathParam(
            "harbor_id",
            harborId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{harborIdSegment}/virtual-desktops",
            "virtual_desktops.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ListMyVirtualDesktopsResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<
        ApiResponse<OpenVirtualDesktopBluewarpSessionResponse>
    > CreateOrganizationVirtualMachineBluewarpSessionAsync(
        Guid organizationId,
        Guid instanceId,
        OpenVirtualDesktopBluewarpSessionBody openVirtualDesktopBluewarpSessionBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(openVirtualDesktopBluewarpSessionBody);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var instanceIdSegment = ApiRequest.EncodePathParam(
            "instance_id",
            instanceId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/virtual-machines/{instanceIdSegment}/bluewarp-sessions",
            "virtual_desktops.create_organization_virtual_machine_bluewarp_session"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
            new("429", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(
            openVirtualDesktopBluewarpSessionBody,
            HyperfluidJsonContext.Default.OpenVirtualDesktopBluewarpSessionBody
        );
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.OpenVirtualDesktopBluewarpSessionResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<
        ApiResponse<RenewVirtualDesktopBluewarpSessionResponse>
    > RenewOrganizationVirtualMachineBluewarpSessionAsync(
        Guid organizationId,
        Guid instanceId,
        Guid sessionId,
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
        var instanceIdSegment = ApiRequest.EncodePathParam(
            "instance_id",
            instanceId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var sessionIdSegment = ApiRequest.EncodePathParam(
            "session_id",
            sessionId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/virtual-machines/{instanceIdSegment}/bluewarp-sessions/{sessionIdSegment}/renew",
            "virtual_desktops.renew_organization_virtual_machine_bluewarp_session"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.RenewVirtualDesktopBluewarpSessionResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<OpenVirtualDesktopSessionResponse>> CreateOrganizationVirtualMachineDesktopSessionAsync(
        Guid organizationId,
        Guid instanceId,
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
        var instanceIdSegment = ApiRequest.EncodePathParam(
            "instance_id",
            instanceId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/virtual-machines/{instanceIdSegment}/desktop-sessions",
            "virtual_desktops.create_organization_virtual_machine_desktop_session"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("429", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.OpenVirtualDesktopSessionResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> UpdateOrganizationVirtualMachineDesktopTransportAsync(
        Guid organizationId,
        Guid instanceId,
        SetVirtualDesktopTransportBody setVirtualDesktopTransportBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(setVirtualDesktopTransportBody);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var instanceIdSegment = ApiRequest.EncodePathParam(
            "instance_id",
            instanceId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Put,
            $"/api/v1/organizations/{organizationIdSegment}/virtual-machines/{instanceIdSegment}/desktop-transport",
            "virtual_desktops.update_organization_virtual_machine_desktop_transport"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(
            setVirtualDesktopTransportBody,
            HyperfluidJsonContext.Default.SetVirtualDesktopTransportBody
        );
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }
}
