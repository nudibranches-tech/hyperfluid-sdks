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

/// <summary>The <c>check_name_availability</c> operations, as <see cref="IHyperfluidClient.CheckNameAvailability"/> exposes them; mock it in tests.</summary>
public interface ICheckNameAvailabilityApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    ICheckNameAvailabilityApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/harbors/{name}/available</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<CheckNameAvailabilityResponseData> CheckHarborNameAvailableAsync(
        Guid organizationId,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>check_name_availability</c> operations, returning the status and headers of the response with its body.</summary>
public interface ICheckNameAvailabilityApiWithRawResponse
{
    /// <summary><see cref="ICheckNameAvailabilityApi.CheckHarborNameAvailableAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="name">The <c>name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<CheckNameAvailabilityResponseData>> CheckHarborNameAvailableAsync(
        Guid organizationId,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>check_name_availability</c> operations. Get it from <see cref="HyperfluidClient.CheckNameAvailability"/>.</summary>
public sealed partial class CheckNameAvailabilityApi : ICheckNameAvailabilityApi
{
    internal CheckNameAvailabilityApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="ICheckNameAvailabilityApi.WithRawResponse"/>
    public CheckNameAvailabilityApiWithRawResponse WithRawResponse { get; }

    ICheckNameAvailabilityApiWithRawResponse ICheckNameAvailabilityApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<CheckNameAvailabilityResponseData> CheckHarborNameAvailableAsync(
        Guid organizationId,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CheckHarborNameAvailableAsync(organizationId, name, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>check_name_availability</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class CheckNameAvailabilityApiWithRawResponse : ICheckNameAvailabilityApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal CheckNameAvailabilityApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<CheckNameAvailabilityResponseData>> CheckHarborNameAvailableAsync(
        Guid organizationId,
        string name,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(name);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/harbors/{Uri.EscapeDataString(name)}/available",
            "check_name_availability.check_harbor_name_available"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.CheckNameAvailabilityResponseData,
            requestOptions,
            cancellationToken
        );
    }
}
