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

/// <summary>The <c>get_invitation_preview</c> operations, as <see cref="IHyperfluidClient.GetInvitationPreview"/> exposes them; mock it in tests.</summary>
public interface IGetInvitationPreviewApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IGetInvitationPreviewApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/invitations/{token}/preview</c>.</summary>
    /// <param name="token">The <c>token</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<InvitationPreview> PreviewInvitationAsync(
        string token,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>get_invitation_preview</c> operations, returning the status and headers of the response with its body.</summary>
public interface IGetInvitationPreviewApiWithRawResponse
{
    /// <summary><see cref="IGetInvitationPreviewApi.PreviewInvitationAsync"/>, with the status and headers of the response.</summary>
    /// <param name="token">The <c>token</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<InvitationPreview>> PreviewInvitationAsync(
        string token,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>get_invitation_preview</c> operations. Get it from <see cref="HyperfluidClient.GetInvitationPreview"/>.</summary>
public sealed partial class GetInvitationPreviewApi : IGetInvitationPreviewApi
{
    internal GetInvitationPreviewApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IGetInvitationPreviewApi.WithRawResponse"/>
    public GetInvitationPreviewApiWithRawResponse WithRawResponse { get; }

    IGetInvitationPreviewApiWithRawResponse IGetInvitationPreviewApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<InvitationPreview> PreviewInvitationAsync(
        string token,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .PreviewInvitationAsync(token, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>get_invitation_preview</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class GetInvitationPreviewApiWithRawResponse : IGetInvitationPreviewApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal GetInvitationPreviewApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<InvitationPreview>> PreviewInvitationAsync(
        string token,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(token);

        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/invitations/{Uri.EscapeDataString(token)}/preview",
            "get_invitation_preview.preview_invitation"
        );
        request.Security = [];
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.InvitationPreview,
            requestOptions,
            cancellationToken
        );
    }
}
