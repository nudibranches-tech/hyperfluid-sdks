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

/// <summary>The <c>airflow_connections</c> operations, as <see cref="IHyperfluidClient.AirflowConnections"/> exposes them; mock it in tests.</summary>
public interface IAirflowConnectionsApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IAirflowConnectionsApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<AirflowConnectionResponse>> ListOrganizationAirflowConnectionsAsync(
        Guid organizationId,
        Guid instanceId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="createAirflowConnectionRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AirflowConnectionResponse> CreateOrganizationAirflowConnectionAsync(
        Guid organizationId,
        Guid instanceId,
        CreateAirflowConnectionRequest createAirflowConnectionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="connectionName">The <c>connection_name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AirflowConnectionResponse> RetrieveOrganizationAirflowConnectionAsync(
        Guid organizationId,
        Guid instanceId,
        string connectionName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="connectionName">The <c>connection_name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteOrganizationAirflowConnectionAsync(
        Guid organizationId,
        Guid instanceId,
        string connectionName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>PATCH /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="connectionName">The <c>connection_name</c> path parameter.</param>
    /// <param name="patchAirflowConnectionRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task UpdateOrganizationAirflowConnectionAsync(
        Guid organizationId,
        Guid instanceId,
        string connectionName,
        PatchAirflowConnectionRequest patchAirflowConnectionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// The environment identity asking is not the identity the session is minted
    /// for, and that separation is the whole design.
    /// </summary>
    /// <remarks>
    /// <para>
    /// A task pod authenticates as the environment's data-plane service account —
    /// the one ADR-0020 §3 makes every DAG act as, whose credentials already sit in
    /// the reserved <c>hyperfluid_default</c> row. That proves *which environment* is
    /// asking. What it gets is a session for the **connection's own** scoped
    /// identity, so the access level stays a property of the declaration (D2) and
    /// two connections on one environment still differ.
    /// </para>
    /// <para>
    /// Three checks, none of them redundant:
    /// </para>
    /// <para>
    /// 1. the caller is a service account, and it is *this* environment's
    ///    (<c>Airflow.status.dataPlaneIdentity</c>, published by the operator so the
    ///    derivation lives in one binary);
    /// 2. the declaration is bound to this environment — <c>scoped_connection</c>
    ///    compares the CR's <c>airflowRef.uid</c>, so a same-named replacement does not
    ///    inherit it;
    /// 3. the principal the declaration names is a platform identity owned by that
    ///    very declaration. Without this, a forged <c>status.objectStorePrincipal</c>
    ///    would be a request to mint a session for any subject at all; with it, a
    ///    forged value names an account whose managed owner is not this connection
    ///    and the mint never happens.
    /// </para>
    /// </remarks>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="connectionName">The <c>connection_name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AirflowConnectionS3Session> CreateS3SessionAsync(
        Guid organizationId,
        Guid instanceId,
        string connectionName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>airflow_connections</c> operations, returning the status and headers of the response with its body.</summary>
public interface IAirflowConnectionsApiWithRawResponse
{
    /// <summary><see cref="IAirflowConnectionsApi.ListOrganizationAirflowConnectionsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<AirflowConnectionResponse>>> ListOrganizationAirflowConnectionsAsync(
        Guid organizationId,
        Guid instanceId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAirflowConnectionsApi.CreateOrganizationAirflowConnectionAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="createAirflowConnectionRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AirflowConnectionResponse>> CreateOrganizationAirflowConnectionAsync(
        Guid organizationId,
        Guid instanceId,
        CreateAirflowConnectionRequest createAirflowConnectionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAirflowConnectionsApi.RetrieveOrganizationAirflowConnectionAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="connectionName">The <c>connection_name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AirflowConnectionResponse>> RetrieveOrganizationAirflowConnectionAsync(
        Guid organizationId,
        Guid instanceId,
        string connectionName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAirflowConnectionsApi.DeleteOrganizationAirflowConnectionAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="connectionName">The <c>connection_name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteOrganizationAirflowConnectionAsync(
        Guid organizationId,
        Guid instanceId,
        string connectionName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAirflowConnectionsApi.UpdateOrganizationAirflowConnectionAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="connectionName">The <c>connection_name</c> path parameter.</param>
    /// <param name="patchAirflowConnectionRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> UpdateOrganizationAirflowConnectionAsync(
        Guid organizationId,
        Guid instanceId,
        string connectionName,
        PatchAirflowConnectionRequest patchAirflowConnectionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IAirflowConnectionsApi.CreateS3SessionAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="connectionName">The <c>connection_name</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AirflowConnectionS3Session>> CreateS3SessionAsync(
        Guid organizationId,
        Guid instanceId,
        string connectionName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>airflow_connections</c> operations. Get it from <see cref="HyperfluidClient.AirflowConnections"/>.</summary>
public sealed partial class AirflowConnectionsApi : IAirflowConnectionsApi
{
    internal AirflowConnectionsApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IAirflowConnectionsApi.WithRawResponse"/>
    public AirflowConnectionsApiWithRawResponse WithRawResponse { get; }

    IAirflowConnectionsApiWithRawResponse IAirflowConnectionsApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<List<AirflowConnectionResponse>> ListOrganizationAirflowConnectionsAsync(
        Guid organizationId,
        Guid instanceId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListOrganizationAirflowConnectionsAsync(organizationId, instanceId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<AirflowConnectionResponse> CreateOrganizationAirflowConnectionAsync(
        Guid organizationId,
        Guid instanceId,
        CreateAirflowConnectionRequest createAirflowConnectionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateOrganizationAirflowConnectionAsync(
                organizationId,
                instanceId,
                createAirflowConnectionRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<AirflowConnectionResponse> RetrieveOrganizationAirflowConnectionAsync(
        Guid organizationId,
        Guid instanceId,
        string connectionName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveOrganizationAirflowConnectionAsync(
                organizationId,
                instanceId,
                connectionName,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteOrganizationAirflowConnectionAsync(
        Guid organizationId,
        Guid instanceId,
        string connectionName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) =>
        WithRawResponse.DeleteOrganizationAirflowConnectionAsync(
            organizationId,
            instanceId,
            connectionName,
            requestOptions,
            cancellationToken
        );

    /// <inheritdoc/>
    public Task UpdateOrganizationAirflowConnectionAsync(
        Guid organizationId,
        Guid instanceId,
        string connectionName,
        PatchAirflowConnectionRequest patchAirflowConnectionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) =>
        WithRawResponse.UpdateOrganizationAirflowConnectionAsync(
            organizationId,
            instanceId,
            connectionName,
            patchAirflowConnectionRequest,
            requestOptions,
            cancellationToken
        );

    /// <inheritdoc/>
    public async Task<AirflowConnectionS3Session> CreateS3SessionAsync(
        Guid organizationId,
        Guid instanceId,
        string connectionName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateS3SessionAsync(organizationId, instanceId, connectionName, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>airflow_connections</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class AirflowConnectionsApiWithRawResponse : IAirflowConnectionsApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal AirflowConnectionsApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<AirflowConnectionResponse>>> ListOrganizationAirflowConnectionsAsync(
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
            $"/api/v1/organizations/{organizationIdSegment}/airflows/{instanceIdSegment}/connections",
            "airflow_connections.list_organization_airflow_connections"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListAirflowConnectionResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AirflowConnectionResponse>> CreateOrganizationAirflowConnectionAsync(
        Guid organizationId,
        Guid instanceId,
        CreateAirflowConnectionRequest createAirflowConnectionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createAirflowConnectionRequest);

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
            $"/api/v1/organizations/{organizationIdSegment}/airflows/{instanceIdSegment}/connections",
            "airflow_connections.create_organization_airflow_connection"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(
            createAirflowConnectionRequest,
            HyperfluidJsonContext.Default.CreateAirflowConnectionRequest
        );
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AirflowConnectionResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AirflowConnectionResponse>> RetrieveOrganizationAirflowConnectionAsync(
        Guid organizationId,
        Guid instanceId,
        string connectionName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(connectionName);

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
            $"/api/v1/organizations/{organizationIdSegment}/airflows/{instanceIdSegment}/connections/{Uri.EscapeDataString(connectionName)}",
            "airflow_connections.retrieve_organization_airflow_connection"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AirflowConnectionResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteOrganizationAirflowConnectionAsync(
        Guid organizationId,
        Guid instanceId,
        string connectionName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(connectionName);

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
            HttpMethod.Delete,
            $"/api/v1/organizations/{organizationIdSegment}/airflows/{instanceIdSegment}/connections/{Uri.EscapeDataString(connectionName)}",
            "airflow_connections.delete_organization_airflow_connection"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse> UpdateOrganizationAirflowConnectionAsync(
        Guid organizationId,
        Guid instanceId,
        string connectionName,
        PatchAirflowConnectionRequest patchAirflowConnectionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(connectionName);
        ArgumentNullException.ThrowIfNull(patchAirflowConnectionRequest);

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
            HttpMethod.Patch,
            $"/api/v1/organizations/{organizationIdSegment}/airflows/{instanceIdSegment}/connections/{Uri.EscapeDataString(connectionName)}",
            "airflow_connections.update_organization_airflow_connection"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(patchAirflowConnectionRequest, HyperfluidJsonContext.Default.PatchAirflowConnectionRequest);
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AirflowConnectionS3Session>> CreateS3SessionAsync(
        Guid organizationId,
        Guid instanceId,
        string connectionName,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(connectionName);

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
            $"/api/v1/organizations/{organizationIdSegment}/airflows/{instanceIdSegment}/connections/{Uri.EscapeDataString(connectionName)}/s3-session",
            "airflow_connections.create_s3_session"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AirflowConnectionS3Session,
            requestOptions,
            cancellationToken
        );
    }
}
