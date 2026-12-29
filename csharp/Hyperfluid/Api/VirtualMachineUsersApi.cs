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

/// <summary>The <c>virtual_machine_users</c> operations, as <see cref="IHyperfluidClient.VirtualMachineUsers"/> exposes them; mock it in tests.</summary>
public interface IVirtualMachineUsersApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IVirtualMachineUsersApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="vmId">The <c>vm_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <returns>Awaited, the first <see cref="VirtualMachineUsersListOrganizationVirtualMachineUsersPage"/>; enumerated with <c>await foreach</c>,
    /// every item of every page, each page fetched as the enumeration reaches it.</returns>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    AsyncPager<
        VirtualMachineUsersListOrganizationVirtualMachineUsersPage,
        VirtualMachineUserResponse
    > ListOrganizationVirtualMachineUsersAsync(
        Guid organizationId,
        Guid vmId,
        VirtualMachineUsersListOrganizationVirtualMachineUsersOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/crd</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="vmId">The <c>vm_id</c> path parameter.</param>
    /// <param name="createVirtualMachineUserCrdRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<VirtualMachineUserResponse> CreateCrdAsync(
        Guid organizationId,
        Guid vmId,
        CreateVirtualMachineUserCrdRequestBody createVirtualMachineUserCrdRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/tags</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="vmId">The <c>vm_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<TagOptions> ListOrganizationVirtualMachineUsersTagsAsync(
        Guid organizationId,
        Guid vmId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/{user_id}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="vmId">The <c>vm_id</c> path parameter.</param>
    /// <param name="userId">The <c>user_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<VirtualMachineUserResponse> RetrieveOrganizationVirtualMachineUserAsync(
        Guid organizationId,
        Guid vmId,
        Guid userId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>PATCH /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/{user_id}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="vmId">The <c>vm_id</c> path parameter.</param>
    /// <param name="userId">The <c>user_id</c> path parameter.</param>
    /// <param name="patchVirtualMachineUserRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<VirtualMachineUserResponse> UpdateOrganizationVirtualMachineUserAsync(
        Guid organizationId,
        Guid vmId,
        Guid userId,
        PatchVirtualMachineUserRequestBody patchVirtualMachineUserRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/v1/organizations/{organization_id}/virtual-machines/{vm_id}/users/{user_id}/crd</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="vmId">The <c>vm_id</c> path parameter.</param>
    /// <param name="userId">The <c>user_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="UnprocessableEntityException">422: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteOrganizationVirtualMachineUserCrdAsync(
        Guid organizationId,
        Guid vmId,
        Guid userId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>virtual_machine_users</c> operations, returning the status and headers of the response with its body.</summary>
public interface IVirtualMachineUsersApiWithRawResponse
{
    /// <summary>The single request of a page of <see cref="IVirtualMachineUsersApi.ListOrganizationVirtualMachineUsersAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="vmId">The <c>vm_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<VirtualMachineUsersPage>> ListOrganizationVirtualMachineUsersAsync(
        Guid organizationId,
        Guid vmId,
        VirtualMachineUsersListOrganizationVirtualMachineUsersOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IVirtualMachineUsersApi.CreateCrdAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="vmId">The <c>vm_id</c> path parameter.</param>
    /// <param name="createVirtualMachineUserCrdRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<VirtualMachineUserResponse>> CreateCrdAsync(
        Guid organizationId,
        Guid vmId,
        CreateVirtualMachineUserCrdRequestBody createVirtualMachineUserCrdRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IVirtualMachineUsersApi.ListOrganizationVirtualMachineUsersTagsAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="vmId">The <c>vm_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<TagOptions>> ListOrganizationVirtualMachineUsersTagsAsync(
        Guid organizationId,
        Guid vmId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IVirtualMachineUsersApi.RetrieveOrganizationVirtualMachineUserAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="vmId">The <c>vm_id</c> path parameter.</param>
    /// <param name="userId">The <c>user_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<VirtualMachineUserResponse>> RetrieveOrganizationVirtualMachineUserAsync(
        Guid organizationId,
        Guid vmId,
        Guid userId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IVirtualMachineUsersApi.UpdateOrganizationVirtualMachineUserAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="vmId">The <c>vm_id</c> path parameter.</param>
    /// <param name="userId">The <c>user_id</c> path parameter.</param>
    /// <param name="patchVirtualMachineUserRequestBody">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<VirtualMachineUserResponse>> UpdateOrganizationVirtualMachineUserAsync(
        Guid organizationId,
        Guid vmId,
        Guid userId,
        PatchVirtualMachineUserRequestBody patchVirtualMachineUserRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IVirtualMachineUsersApi.DeleteOrganizationVirtualMachineUserCrdAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="vmId">The <c>vm_id</c> path parameter.</param>
    /// <param name="userId">The <c>user_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteOrganizationVirtualMachineUserCrdAsync(
        Guid organizationId,
        Guid vmId,
        Guid userId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>virtual_machine_users</c> operations. Get it from <see cref="HyperfluidClient.VirtualMachineUsers"/>.</summary>
public sealed partial class VirtualMachineUsersApi : IVirtualMachineUsersApi
{
    internal VirtualMachineUsersApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IVirtualMachineUsersApi.WithRawResponse"/>
    public VirtualMachineUsersApiWithRawResponse WithRawResponse { get; }

    IVirtualMachineUsersApiWithRawResponse IVirtualMachineUsersApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public AsyncPager<
        VirtualMachineUsersListOrganizationVirtualMachineUsersPage,
        VirtualMachineUserResponse
    > ListOrganizationVirtualMachineUsersAsync(
        Guid organizationId,
        Guid vmId,
        VirtualMachineUsersListOrganizationVirtualMachineUsersOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        return Paging.Numbered<
            VirtualMachineUsersListOrganizationVirtualMachineUsersPage,
            VirtualMachineUsersPage,
            VirtualMachineUserResponse
        >(
            options?.Page ?? 0,
            0,
            pages: true,
            (param, ct) =>
                WithRawResponse.ListOrganizationVirtualMachineUsersAsync(
                    organizationId,
                    vmId,
                    (options ?? new()) with
                    {
                        Page = (long)param,
                    },
                    requestOptions,
                    ct
                ),
            (body, items, next) => new(body, items, next),
            body => body.Data,
            null,
            null,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public async Task<VirtualMachineUserResponse> CreateCrdAsync(
        Guid organizationId,
        Guid vmId,
        CreateVirtualMachineUserCrdRequestBody createVirtualMachineUserCrdRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateCrdAsync(
                organizationId,
                vmId,
                createVirtualMachineUserCrdRequestBody,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<TagOptions> ListOrganizationVirtualMachineUsersTagsAsync(
        Guid organizationId,
        Guid vmId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListOrganizationVirtualMachineUsersTagsAsync(organizationId, vmId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<VirtualMachineUserResponse> RetrieveOrganizationVirtualMachineUserAsync(
        Guid organizationId,
        Guid vmId,
        Guid userId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveOrganizationVirtualMachineUserAsync(
                organizationId,
                vmId,
                userId,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<VirtualMachineUserResponse> UpdateOrganizationVirtualMachineUserAsync(
        Guid organizationId,
        Guid vmId,
        Guid userId,
        PatchVirtualMachineUserRequestBody patchVirtualMachineUserRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateOrganizationVirtualMachineUserAsync(
                organizationId,
                vmId,
                userId,
                patchVirtualMachineUserRequestBody,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteOrganizationVirtualMachineUserCrdAsync(
        Guid organizationId,
        Guid vmId,
        Guid userId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) =>
        WithRawResponse.DeleteOrganizationVirtualMachineUserCrdAsync(
            organizationId,
            vmId,
            userId,
            requestOptions,
            cancellationToken
        );
}

/// <summary>The <c>virtual_machine_users</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class VirtualMachineUsersApiWithRawResponse : IVirtualMachineUsersApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal VirtualMachineUsersApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<VirtualMachineUsersPage>> ListOrganizationVirtualMachineUsersAsync(
        Guid organizationId,
        Guid vmId,
        VirtualMachineUsersListOrganizationVirtualMachineUsersOptions? options = null,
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
        var vmIdSegment = ApiRequest.EncodePathParam(
            "vm_id",
            vmId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/virtual-machines/{vmIdSegment}/users",
            "virtual_machine_users.list_organization_virtual_machine_users"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("page", options?.Page);
        request.AddQuery("limit", options?.Limit);
        request.AddQuery("search", options?.Search);
        request.AddQuery("sort", options?.Sort);
        request.AddQuery("dir", options?.Dir);
        request.AddQuery("tags", options?.Tags);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.VirtualMachineUsersPage,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<VirtualMachineUserResponse>> CreateCrdAsync(
        Guid organizationId,
        Guid vmId,
        CreateVirtualMachineUserCrdRequestBody createVirtualMachineUserCrdRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createVirtualMachineUserCrdRequestBody);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var vmIdSegment = ApiRequest.EncodePathParam(
            "vm_id",
            vmId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/organizations/{organizationIdSegment}/virtual-machines/{vmIdSegment}/users/crd",
            "virtual_machine_users.create_crd"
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
        request.SetJsonBody(
            createVirtualMachineUserCrdRequestBody,
            HyperfluidJsonContext.Default.CreateVirtualMachineUserCrdRequestBody
        );
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.VirtualMachineUserResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<TagOptions>> ListOrganizationVirtualMachineUsersTagsAsync(
        Guid organizationId,
        Guid vmId,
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
        var vmIdSegment = ApiRequest.EncodePathParam(
            "vm_id",
            vmId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/virtual-machines/{vmIdSegment}/users/tags",
            "virtual_machine_users.list_organization_virtual_machine_users_tags"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.TagOptions,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<VirtualMachineUserResponse>> RetrieveOrganizationVirtualMachineUserAsync(
        Guid organizationId,
        Guid vmId,
        Guid userId,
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
        var vmIdSegment = ApiRequest.EncodePathParam(
            "vm_id",
            vmId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var userIdSegment = ApiRequest.EncodePathParam(
            "user_id",
            userId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/organizations/{organizationIdSegment}/virtual-machines/{vmIdSegment}/users/{userIdSegment}",
            "virtual_machine_users.retrieve_organization_virtual_machine_user"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.VirtualMachineUserResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<VirtualMachineUserResponse>> UpdateOrganizationVirtualMachineUserAsync(
        Guid organizationId,
        Guid vmId,
        Guid userId,
        PatchVirtualMachineUserRequestBody patchVirtualMachineUserRequestBody,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(patchVirtualMachineUserRequestBody);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var vmIdSegment = ApiRequest.EncodePathParam(
            "vm_id",
            vmId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var userIdSegment = ApiRequest.EncodePathParam(
            "user_id",
            userId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Patch,
            $"/api/v1/organizations/{organizationIdSegment}/virtual-machines/{vmIdSegment}/users/{userIdSegment}",
            "virtual_machine_users.update_organization_virtual_machine_user"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(
            patchVirtualMachineUserRequestBody,
            HyperfluidJsonContext.Default.PatchVirtualMachineUserRequestBody
        );
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.VirtualMachineUserResponse,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteOrganizationVirtualMachineUserCrdAsync(
        Guid organizationId,
        Guid vmId,
        Guid userId,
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
        var vmIdSegment = ApiRequest.EncodePathParam(
            "vm_id",
            vmId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var userIdSegment = ApiRequest.EncodePathParam(
            "user_id",
            userId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/organizations/{organizationIdSegment}/virtual-machines/{vmIdSegment}/users/{userIdSegment}/crd",
            "virtual_machine_users.delete_organization_virtual_machine_user_crd"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("422", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }
}

/// <summary>A page of <see cref="VirtualMachineUsersApi.ListOrganizationVirtualMachineUsersAsync"/>: its <see cref="VirtualMachineUsersPage"/> body,
/// whose properties it repeats, and the paging members.</summary>
public sealed class VirtualMachineUsersListOrganizationVirtualMachineUsersPage
    : Page<
        VirtualMachineUsersListOrganizationVirtualMachineUsersPage,
        VirtualMachineUsersPage,
        VirtualMachineUserResponse
    >
{
    /// <summary>A page of <paramref name="items"/> from <paramref name="body"/>, for fakes of the operation in tests.</summary>
    /// <param name="body">The decoded response body.</param>
    /// <param name="items">The items of the page.</param>
    /// <param name="next">Fetches the next page; <c>null</c> on the last page.</param>
    public VirtualMachineUsersListOrganizationVirtualMachineUsersPage(
        VirtualMachineUsersPage body,
        IReadOnlyList<VirtualMachineUserResponse> items,
        Func<CancellationToken, Task<VirtualMachineUsersListOrganizationVirtualMachineUsersPage>>? next = null
    )
        : base(body, items, next) { }

    /// <inheritdoc cref="VirtualMachineUsersPage.Data"/>
    public IReadOnlyList<VirtualMachineUserResponse> Data => Body.Data;

    /// <inheritdoc cref="VirtualMachineUsersPage.Limit"/>
    public long Limit => Body.Limit;

    /// <inheritdoc cref="VirtualMachineUsersPage.Page"/>
    public long Page => Body.Page;

    /// <inheritdoc cref="VirtualMachineUsersPage.Total"/>
    public long Total => Body.Total;
}
