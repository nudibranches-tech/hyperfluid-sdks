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

/// <summary>The <c>managed_postgre_sq_ls.managed_postgresqls</c> operations, as <see cref="IManagedPostgreSqLsApi.ManagedPostgresqls"/> exposes them; mock it in tests.</summary>
public interface IManagedPostgreSqLsManagedPostgresqlsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IManagedPostgreSqLsManagedPostgresqlsApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>crd</c> operations.</summary>
    IManagedPostgreSqLsManagedPostgresqlsCrdApi Crd { get; }

    /// <summary>The <c>extensions</c> operations.</summary>
    IManagedPostgreSqLsManagedPostgresqlsExtensionsApi Extensions { get; }

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ManagedPostgresqlResponse> RetrieveAsync(
        Guid organizationId,
        Guid instanceId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/logs</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="UnauthorizedException">401: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<EventStream> ListLogsAsync(
        Guid organizationId,
        Guid instanceId,
        ManagedPostgreSqLsManagedPostgresqlsListLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>managed_postgre_sq_ls.managed_postgresqls</c> operations, returning the status and headers of the response with its body.</summary>
public interface IManagedPostgreSqLsManagedPostgresqlsApiWithRawResponse
{
    /// <summary>The <c>crd</c> operations, returning the status and headers of the response with its body.</summary>
    IManagedPostgreSqLsManagedPostgresqlsCrdApiWithRawResponse Crd { get; }

    /// <summary>The <c>extensions</c> operations, returning the status and headers of the response with its body.</summary>
    IManagedPostgreSqLsManagedPostgresqlsExtensionsApiWithRawResponse Extensions { get; }

    /// <summary><see cref="IManagedPostgreSqLsManagedPostgresqlsApi.RetrieveAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ManagedPostgresqlResponse>> RetrieveAsync(
        Guid organizationId,
        Guid instanceId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IManagedPostgreSqLsManagedPostgresqlsApi.ListLogsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<EventStream>> ListLogsAsync(
        Guid organizationId,
        Guid instanceId,
        ManagedPostgreSqLsManagedPostgresqlsListLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>managed_postgre_sq_ls.managed_postgresqls</c> operations. Get it from <see cref="ManagedPostgreSqLsApi.ManagedPostgresqls"/>.</summary>
public sealed partial class ManagedPostgreSqLsManagedPostgresqlsApi : IManagedPostgreSqLsManagedPostgresqlsApi
{
    internal ManagedPostgreSqLsManagedPostgresqlsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        Crd = new(transport);
        Extensions = new(transport);
    }

    /// <inheritdoc cref="IManagedPostgreSqLsManagedPostgresqlsApi.WithRawResponse"/>
    public ManagedPostgreSqLsManagedPostgresqlsApiWithRawResponse WithRawResponse { get; }

    IManagedPostgreSqLsManagedPostgresqlsApiWithRawResponse IManagedPostgreSqLsManagedPostgresqlsApi.WithRawResponse =>
        WithRawResponse;

    /// <inheritdoc cref="IManagedPostgreSqLsManagedPostgresqlsApi.Crd"/>
    public ManagedPostgreSqLsManagedPostgresqlsCrdApi Crd { get; }

    IManagedPostgreSqLsManagedPostgresqlsCrdApi IManagedPostgreSqLsManagedPostgresqlsApi.Crd => Crd;

    /// <inheritdoc cref="IManagedPostgreSqLsManagedPostgresqlsApi.Extensions"/>
    public ManagedPostgreSqLsManagedPostgresqlsExtensionsApi Extensions { get; }

    IManagedPostgreSqLsManagedPostgresqlsExtensionsApi IManagedPostgreSqLsManagedPostgresqlsApi.Extensions =>
        Extensions;

    /// <inheritdoc/>
    public async Task<ManagedPostgresqlResponse> RetrieveAsync(
        Guid organizationId,
        Guid instanceId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveAsync(organizationId, instanceId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<EventStream> ListLogsAsync(
        Guid organizationId,
        Guid instanceId,
        ManagedPostgreSqLsManagedPostgresqlsListLogsOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListLogsAsync(organizationId, instanceId, options, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>managed_postgre_sq_ls.managed_postgresqls</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class ManagedPostgreSqLsManagedPostgresqlsApiWithRawResponse
    : IManagedPostgreSqLsManagedPostgresqlsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal ManagedPostgreSqLsManagedPostgresqlsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        Crd = new(transport);
        Extensions = new(transport);
    }

    /// <inheritdoc cref="IManagedPostgreSqLsManagedPostgresqlsApiWithRawResponse.Crd"/>
    public ManagedPostgreSqLsManagedPostgresqlsCrdApiWithRawResponse Crd { get; }

    IManagedPostgreSqLsManagedPostgresqlsCrdApiWithRawResponse IManagedPostgreSqLsManagedPostgresqlsApiWithRawResponse.Crd =>
        Crd;

    /// <inheritdoc cref="IManagedPostgreSqLsManagedPostgresqlsApiWithRawResponse.Extensions"/>
    public ManagedPostgreSqLsManagedPostgresqlsExtensionsApiWithRawResponse Extensions { get; }

    IManagedPostgreSqLsManagedPostgresqlsExtensionsApiWithRawResponse IManagedPostgreSqLsManagedPostgresqlsApiWithRawResponse.Extensions =>
        Extensions;

    /// <inheritdoc/>
    public Task<ApiResponse<ManagedPostgresqlResponse>> RetrieveAsync(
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
            $"/api/v1/organizations/{organizationIdSegment}/managed-postgresqls/{instanceIdSegment}",
            "managed_postgre_sq_ls_managed_postgresqls.retrieve"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ManagedPostgresqlResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<EventStream>> ListLogsAsync(
        Guid organizationId,
        Guid instanceId,
        ManagedPostgreSqLsManagedPostgresqlsListLogsOptions? options = null,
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
            $"/api/v1/organizations/{organizationIdSegment}/managed-postgresqls/{instanceIdSegment}/logs",
            "managed_postgre_sq_ls_managed_postgresqls.list_logs"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("401", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("tail_lines", options?.TailLines);
        request.AddQuery("follow", options?.Follow);
        return _transport.SendEventStreamAsync(request, requestOptions, cancellationToken);
    }
}
