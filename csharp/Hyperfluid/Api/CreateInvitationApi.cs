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

/// <summary>The <c>create_invitation</c> operations, as <see cref="IHyperfluidClient.CreateInvitation"/> exposes them; mock it in tests.</summary>
public interface ICreateInvitationApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    ICreateInvitationApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/invitations</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="createInvitationRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<IssuedInvitation> CreateOrganizationInvitationAsync(
        Guid organizationId,
        CreateInvitationRequest createInvitationRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>create_invitation</c> operations, returning the status and headers of the response with its body.</summary>
public interface ICreateInvitationApiWithRawResponse
{
    /// <summary><see cref="ICreateInvitationApi.CreateOrganizationInvitationAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="createInvitationRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<IssuedInvitation>> CreateOrganizationInvitationAsync(
        Guid organizationId,
        CreateInvitationRequest createInvitationRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>create_invitation</c> operations. Get it from <see cref="HyperfluidClient.CreateInvitation"/>.</summary>
public sealed partial class CreateInvitationApi : ICreateInvitationApi
{
    internal CreateInvitationApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="ICreateInvitationApi.WithRawResponse"/>
    public CreateInvitationApiWithRawResponse WithRawResponse { get; }

    ICreateInvitationApiWithRawResponse ICreateInvitationApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<IssuedInvitation> CreateOrganizationInvitationAsync(
        Guid organizationId,
        CreateInvitationRequest createInvitationRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateOrganizationInvitationAsync(
                organizationId,
                createInvitationRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>create_invitation</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class CreateInvitationApiWithRawResponse : ICreateInvitationApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal CreateInvitationApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<IssuedInvitation>> CreateOrganizationInvitationAsync(
        Guid organizationId,
        CreateInvitationRequest createInvitationRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createInvitationRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/invitations",
            "create_invitation.create_organization_invitation"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(createInvitationRequest, HyperfluidJsonContext.Default.CreateInvitationRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.IssuedInvitation,
            requestOptions,
            cancellationToken
        );
    }
}
