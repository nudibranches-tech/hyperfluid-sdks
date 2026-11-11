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

/// <summary>The <c>managed_postgre_sq_ls.managed_postgresqls.extensions</c> operations, as <see cref="IManagedPostgreSqLsManagedPostgresqlsApi.Extensions"/> exposes them; mock it in tests.</summary>
public interface IManagedPostgreSqLsManagedPostgresqlsExtensionsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IManagedPostgreSqLsManagedPostgresqlsExtensionsApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/extensions</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ManagedPostgresqlExtensionsResponse> ListAsync(
        Guid organizationId,
        Guid instanceId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>PUT /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/extensions</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="setManagedPostgresqlExtensionsRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task UpdateAsync(
        Guid organizationId,
        Guid instanceId,
        SetManagedPostgresqlExtensionsRequestBody setManagedPostgresqlExtensionsRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>managed_postgre_sq_ls.managed_postgresqls.extensions</c> operations, returning the status and headers of the response with its body.</summary>
public interface IManagedPostgreSqLsManagedPostgresqlsExtensionsApiWithRawResponse
{
    /// <summary><see cref="IManagedPostgreSqLsManagedPostgresqlsExtensionsApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ManagedPostgresqlExtensionsResponse>> ListAsync(
        Guid organizationId,
        Guid instanceId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IManagedPostgreSqLsManagedPostgresqlsExtensionsApi.UpdateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="setManagedPostgresqlExtensionsRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> UpdateAsync(
        Guid organizationId,
        Guid instanceId,
        SetManagedPostgresqlExtensionsRequestBody setManagedPostgresqlExtensionsRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>managed_postgre_sq_ls.managed_postgresqls.extensions</c> operations. Get it from <see cref="ManagedPostgreSqLsManagedPostgresqlsApi.Extensions"/>.</summary>
public sealed partial class ManagedPostgreSqLsManagedPostgresqlsExtensionsApi
    : IManagedPostgreSqLsManagedPostgresqlsExtensionsApi
{
    internal ManagedPostgreSqLsManagedPostgresqlsExtensionsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IManagedPostgreSqLsManagedPostgresqlsExtensionsApi.WithRawResponse"/>
    public ManagedPostgreSqLsManagedPostgresqlsExtensionsApiWithRawResponse WithRawResponse { get; }

    IManagedPostgreSqLsManagedPostgresqlsExtensionsApiWithRawResponse IManagedPostgreSqLsManagedPostgresqlsExtensionsApi.WithRawResponse =>
        WithRawResponse;

    /// <inheritdoc/>
    public async Task<ManagedPostgresqlExtensionsResponse> ListAsync(
        Guid organizationId,
        Guid instanceId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListAsync(organizationId, instanceId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task UpdateAsync(
        Guid organizationId,
        Guid instanceId,
        SetManagedPostgresqlExtensionsRequestBody setManagedPostgresqlExtensionsRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) =>
        WithRawResponse.UpdateAsync(
            organizationId,
            instanceId,
            setManagedPostgresqlExtensionsRequestBody,
            requestOptions,
            cancellationToken
        );
}

/// <summary>The <c>managed_postgre_sq_ls.managed_postgresqls.extensions</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class ManagedPostgreSqLsManagedPostgresqlsExtensionsApiWithRawResponse
    : IManagedPostgreSqLsManagedPostgresqlsExtensionsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal ManagedPostgreSqLsManagedPostgresqlsExtensionsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ManagedPostgresqlExtensionsResponse>> ListAsync(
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
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/managed-postgresqls/{instanceIdSegment}/extensions",
            "managed_postgre_sq_ls_managed_postgresqls_extensions.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ManagedPostgresqlExtensionsResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> UpdateAsync(
        Guid organizationId,
        Guid instanceId,
        SetManagedPostgresqlExtensionsRequestBody setManagedPostgresqlExtensionsRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(setManagedPostgresqlExtensionsRequestBody);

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
            $"/api/v1/organizations/{organizationIdSegment}/managed-postgresqls/{instanceIdSegment}/extensions",
            "managed_postgre_sq_ls_managed_postgresqls_extensions.update"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(
            setManagedPostgresqlExtensionsRequestBody,
            HyperfluidJsonContext.Default.SetManagedPostgresqlExtensionsRequestBody
        );
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }
}
