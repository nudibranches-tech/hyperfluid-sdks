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

/// <summary>The <c>managed_postgresql_identity_login</c> operations, as <see cref="IHyperfluidClient.ManagedPostgresqlIdentityLogin"/> exposes them; mock it in tests.</summary>
public interface IManagedPostgresqlIdentityLoginApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IManagedPostgresqlIdentityLoginApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// What the caller needs to sign in to this database with the organization account.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<IdentityLoginInfo> RetrieveOrganizationManagedPostgresqlIdentityLoginAsync(
        Guid organizationId,
        Guid instanceId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Ask for a database role for the caller, named after their account.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="enrollIdentityLoginRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="RateLimitException">429: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<IdentityLoginInfo> UpdateOrganizationManagedPostgresqlIdentityLoginEnrollmentAsync(
        Guid organizationId,
        Guid instanceId,
        EnrollIdentityLoginRequest enrollIdentityLoginRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Give up the caller's own database role.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteOrganizationManagedPostgresqlIdentityLoginEnrollmentAsync(
        Guid organizationId,
        Guid instanceId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Give the caller a temporary password for this database, in place of the one
    /// they had. Enrols them if they were not.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="issueTemporaryPasswordRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="RateLimitException">429: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<IdentityLoginInfo> UpdateOrganizationManagedPostgresqlIdentityLoginPasswordAsync(
        Guid organizationId,
        Guid instanceId,
        IssueTemporaryPasswordRequest issueTemporaryPasswordRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Give up the caller's temporary password before its end.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task RevokeManagedPostgresqlTemporaryPasswordAsync(
        Guid organizationId,
        Guid instanceId,
        ManagedPostgresqlIdentityLoginRevokeManagedPostgresqlTemporaryPasswordOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>managed_postgresql_identity_login</c> operations, returning the status and headers of the response with its body.</summary>
public interface IManagedPostgresqlIdentityLoginApiWithRawResponse
{
    /// <summary><see cref="IManagedPostgresqlIdentityLoginApi.RetrieveOrganizationManagedPostgresqlIdentityLoginAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<IdentityLoginInfo>> RetrieveOrganizationManagedPostgresqlIdentityLoginAsync(
        Guid organizationId,
        Guid instanceId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IManagedPostgresqlIdentityLoginApi.UpdateOrganizationManagedPostgresqlIdentityLoginEnrollmentAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="enrollIdentityLoginRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<IdentityLoginInfo>> UpdateOrganizationManagedPostgresqlIdentityLoginEnrollmentAsync(
        Guid organizationId,
        Guid instanceId,
        EnrollIdentityLoginRequest enrollIdentityLoginRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IManagedPostgresqlIdentityLoginApi.DeleteOrganizationManagedPostgresqlIdentityLoginEnrollmentAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteOrganizationManagedPostgresqlIdentityLoginEnrollmentAsync(
        Guid organizationId,
        Guid instanceId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IManagedPostgresqlIdentityLoginApi.UpdateOrganizationManagedPostgresqlIdentityLoginPasswordAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="issueTemporaryPasswordRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<IdentityLoginInfo>> UpdateOrganizationManagedPostgresqlIdentityLoginPasswordAsync(
        Guid organizationId,
        Guid instanceId,
        IssueTemporaryPasswordRequest issueTemporaryPasswordRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IManagedPostgresqlIdentityLoginApi.RevokeManagedPostgresqlTemporaryPasswordAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="instanceId">The <c>instance_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> RevokeManagedPostgresqlTemporaryPasswordAsync(
        Guid organizationId,
        Guid instanceId,
        ManagedPostgresqlIdentityLoginRevokeManagedPostgresqlTemporaryPasswordOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>managed_postgresql_identity_login</c> operations. Get it from <see cref="HyperfluidClient.ManagedPostgresqlIdentityLogin"/>.</summary>
public sealed partial class ManagedPostgresqlIdentityLoginApi : IManagedPostgresqlIdentityLoginApi
{
    internal ManagedPostgresqlIdentityLoginApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IManagedPostgresqlIdentityLoginApi.WithRawResponse"/>
    public ManagedPostgresqlIdentityLoginApiWithRawResponse WithRawResponse { get; }

    IManagedPostgresqlIdentityLoginApiWithRawResponse IManagedPostgresqlIdentityLoginApi.WithRawResponse =>
        WithRawResponse;

    /// <inheritdoc/>
    public async Task<IdentityLoginInfo> RetrieveOrganizationManagedPostgresqlIdentityLoginAsync(
        Guid organizationId,
        Guid instanceId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveOrganizationManagedPostgresqlIdentityLoginAsync(
                organizationId,
                instanceId,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<IdentityLoginInfo> UpdateOrganizationManagedPostgresqlIdentityLoginEnrollmentAsync(
        Guid organizationId,
        Guid instanceId,
        EnrollIdentityLoginRequest enrollIdentityLoginRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateOrganizationManagedPostgresqlIdentityLoginEnrollmentAsync(
                organizationId,
                instanceId,
                enrollIdentityLoginRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteOrganizationManagedPostgresqlIdentityLoginEnrollmentAsync(
        Guid organizationId,
        Guid instanceId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) =>
        WithRawResponse.DeleteOrganizationManagedPostgresqlIdentityLoginEnrollmentAsync(
            organizationId,
            instanceId,
            requestOptions,
            cancellationToken
        );

    /// <inheritdoc/>
    public async Task<IdentityLoginInfo> UpdateOrganizationManagedPostgresqlIdentityLoginPasswordAsync(
        Guid organizationId,
        Guid instanceId,
        IssueTemporaryPasswordRequest issueTemporaryPasswordRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateOrganizationManagedPostgresqlIdentityLoginPasswordAsync(
                organizationId,
                instanceId,
                issueTemporaryPasswordRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task RevokeManagedPostgresqlTemporaryPasswordAsync(
        Guid organizationId,
        Guid instanceId,
        ManagedPostgresqlIdentityLoginRevokeManagedPostgresqlTemporaryPasswordOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) =>
        WithRawResponse.RevokeManagedPostgresqlTemporaryPasswordAsync(
            organizationId,
            instanceId,
            options,
            requestOptions,
            cancellationToken
        );
}

/// <summary>The <c>managed_postgresql_identity_login</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class ManagedPostgresqlIdentityLoginApiWithRawResponse : IManagedPostgresqlIdentityLoginApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal ManagedPostgresqlIdentityLoginApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<IdentityLoginInfo>> RetrieveOrganizationManagedPostgresqlIdentityLoginAsync(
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
            $"/api/v1/organizations/{organizationIdSegment}/managed-postgresqls/{instanceIdSegment}/identity-login",
            "managed_postgresql_identity_login.retrieve_organization_managed_postgresql_identity_login"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.IdentityLoginInfo,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<IdentityLoginInfo>> UpdateOrganizationManagedPostgresqlIdentityLoginEnrollmentAsync(
        Guid organizationId,
        Guid instanceId,
        EnrollIdentityLoginRequest enrollIdentityLoginRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(enrollIdentityLoginRequest);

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
            $"/api/v1/organizations/{organizationIdSegment}/managed-postgresqls/{instanceIdSegment}/identity-login/enrollment",
            "managed_postgresql_identity_login.update_organization_managed_postgresql_identity_login_enrollment"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("429", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(enrollIdentityLoginRequest, HyperfluidJsonContext.Default.EnrollIdentityLoginRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.IdentityLoginInfo,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteOrganizationManagedPostgresqlIdentityLoginEnrollmentAsync(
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
            HttpMethod.Delete,
            $"/api/v1/organizations/{organizationIdSegment}/managed-postgresqls/{instanceIdSegment}/identity-login/enrollment",
            "managed_postgresql_identity_login.delete_organization_managed_postgresql_identity_login_enrollment"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<IdentityLoginInfo>> UpdateOrganizationManagedPostgresqlIdentityLoginPasswordAsync(
        Guid organizationId,
        Guid instanceId,
        IssueTemporaryPasswordRequest issueTemporaryPasswordRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(issueTemporaryPasswordRequest);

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
            $"/api/v1/organizations/{organizationIdSegment}/managed-postgresqls/{instanceIdSegment}/identity-login/password",
            "managed_postgresql_identity_login.update_organization_managed_postgresql_identity_login_password"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("429", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(issueTemporaryPasswordRequest, HyperfluidJsonContext.Default.IssueTemporaryPasswordRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.IdentityLoginInfo,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> RevokeManagedPostgresqlTemporaryPasswordAsync(
        Guid organizationId,
        Guid instanceId,
        ManagedPostgresqlIdentityLoginRevokeManagedPostgresqlTemporaryPasswordOptions? options = null,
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
            HttpMethod.Delete,
            $"/api/v1/organizations/{organizationIdSegment}/managed-postgresqls/{instanceIdSegment}/identity-login/password",
            "managed_postgresql_identity_login.revoke_managed_postgresql_temporary_password"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("password_id", options?.PasswordId);
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }
}
