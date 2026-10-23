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

/// <summary>The <c>ontology.object_types.instances</c> operations, as <see cref="IOntologyObjectTypesApi.Instances"/> exposes them; mock it in tests.</summary>
public interface IOntologyObjectTypesInstancesApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IOntologyObjectTypesInstancesApiWithRawResponse WithRawResponse { get; }

    /// <summary>
    /// A page of an object type's instances (real rows of its backing table).
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="objectTypeId">The <c>object_type_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <returns>Awaited, the first <see cref="OntologyObjectTypesInstancesListPage"/>; enumerated with <c>await foreach</c>,
    /// every item of every page, each page fetched as the enumeration reaches it.</returns>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    AsyncPager<OntologyObjectTypesInstancesListPage, ObjectInstance> ListAsync(
        Guid organizationId,
        Guid objectTypeId,
        OntologyObjectTypesInstancesListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// One instance by its primary-key value.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="objectTypeId">The <c>object_type_id</c> path parameter.</param>
    /// <param name="primaryKey">The <c>primary_key</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ObjectInstance> RetrieveAsync(
        Guid organizationId,
        Guid objectTypeId,
        string primaryKey,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Instances reachable from one instance across a link type — the graph
    /// traversal (e.g. a patient's encounters). Resolves the link direction, reads
    /// the join value off the source instance, then queries the other side.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="objectTypeId">The <c>object_type_id</c> path parameter.</param>
    /// <param name="primaryKey">The <c>primary_key</c> path parameter.</param>
    /// <param name="linkTypeId">The <c>link_type_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <returns>Awaited, the first <see cref="OntologyObjectTypesInstancesRetrieveLinkPage"/>; enumerated with <c>await foreach</c>,
    /// every item of every page, each page fetched as the enumeration reaches it.</returns>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    AsyncPager<OntologyObjectTypesInstancesRetrieveLinkPage, ObjectInstance> RetrieveLinkAsync(
        Guid organizationId,
        Guid objectTypeId,
        string primaryKey,
        Guid linkTypeId,
        OntologyObjectTypesInstancesRetrieveLinkOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>ontology.object_types.instances</c> operations, returning the status and headers of the response with its body.</summary>
public interface IOntologyObjectTypesInstancesApiWithRawResponse
{
    /// <summary>The single request of a page of <see cref="IOntologyObjectTypesInstancesApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="objectTypeId">The <c>object_type_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<InstancePage>> ListAsync(
        Guid organizationId,
        Guid objectTypeId,
        OntologyObjectTypesInstancesListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IOntologyObjectTypesInstancesApi.RetrieveAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="objectTypeId">The <c>object_type_id</c> path parameter.</param>
    /// <param name="primaryKey">The <c>primary_key</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ObjectInstance>> RetrieveAsync(
        Guid organizationId,
        Guid objectTypeId,
        string primaryKey,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>The single request of a page of <see cref="IOntologyObjectTypesInstancesApi.RetrieveLinkAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="objectTypeId">The <c>object_type_id</c> path parameter.</param>
    /// <param name="primaryKey">The <c>primary_key</c> path parameter.</param>
    /// <param name="linkTypeId">The <c>link_type_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<InstancePage>> RetrieveLinkAsync(
        Guid organizationId,
        Guid objectTypeId,
        string primaryKey,
        Guid linkTypeId,
        OntologyObjectTypesInstancesRetrieveLinkOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>ontology.object_types.instances</c> operations. Get it from <see cref="OntologyObjectTypesApi.Instances"/>.</summary>
public sealed partial class OntologyObjectTypesInstancesApi : IOntologyObjectTypesInstancesApi
{
    internal OntologyObjectTypesInstancesApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IOntologyObjectTypesInstancesApi.WithRawResponse"/>
    public OntologyObjectTypesInstancesApiWithRawResponse WithRawResponse { get; }

    IOntologyObjectTypesInstancesApiWithRawResponse IOntologyObjectTypesInstancesApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public AsyncPager<OntologyObjectTypesInstancesListPage, ObjectInstance> ListAsync(
        Guid organizationId,
        Guid objectTypeId,
        OntologyObjectTypesInstancesListOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        return Paging.Numbered<OntologyObjectTypesInstancesListPage, InstancePage, ObjectInstance>(
            options?.Offset ?? 0,
            1,
            pages: false,
            (param, ct) =>
                WithRawResponse.ListAsync(
                    organizationId,
                    objectTypeId,
                    (options ?? new()) with
                    {
                        Offset = (long)param,
                    },
                    requestOptions,
                    ct
                ),
            (body, items, next) => new(body, items, next),
            body => body.Instances,
            body => body.HasMore,
            null,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public async Task<ObjectInstance> RetrieveAsync(
        Guid organizationId,
        Guid objectTypeId,
        string primaryKey,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveAsync(organizationId, objectTypeId, primaryKey, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public AsyncPager<OntologyObjectTypesInstancesRetrieveLinkPage, ObjectInstance> RetrieveLinkAsync(
        Guid organizationId,
        Guid objectTypeId,
        string primaryKey,
        Guid linkTypeId,
        OntologyObjectTypesInstancesRetrieveLinkOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(primaryKey);
        return Paging.Numbered<OntologyObjectTypesInstancesRetrieveLinkPage, InstancePage, ObjectInstance>(
            options?.Offset ?? 0,
            1,
            pages: false,
            (param, ct) =>
                WithRawResponse.RetrieveLinkAsync(
                    organizationId,
                    objectTypeId,
                    primaryKey,
                    linkTypeId,
                    (options ?? new()) with
                    {
                        Offset = (long)param,
                    },
                    requestOptions,
                    ct
                ),
            (body, items, next) => new(body, items, next),
            body => body.Instances,
            body => body.HasMore,
            null,
            cancellationToken
        );
    }
}

/// <summary>The <c>ontology.object_types.instances</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class OntologyObjectTypesInstancesApiWithRawResponse : IOntologyObjectTypesInstancesApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal OntologyObjectTypesInstancesApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<InstancePage>> ListAsync(
        Guid organizationId,
        Guid objectTypeId,
        OntologyObjectTypesInstancesListOptions? options = null,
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
        var objectTypeIdSegment = ApiRequest.EncodePathParam(
            "object_type_id",
            objectTypeId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/orgs/{organizationIdSegment}/ontology/object-types/{objectTypeIdSegment}/instances",
            "ontology_object_types_instances.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("limit", options?.Limit);
        request.AddQuery("offset", options?.Offset);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.InstancePage,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ObjectInstance>> RetrieveAsync(
        Guid organizationId,
        Guid objectTypeId,
        string primaryKey,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(primaryKey);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var objectTypeIdSegment = ApiRequest.EncodePathParam(
            "object_type_id",
            objectTypeId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/orgs/{organizationIdSegment}/ontology/object-types/{objectTypeIdSegment}/instances/{Uri.EscapeDataString(primaryKey)}",
            "ontology_object_types_instances.retrieve"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ObjectInstance,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<InstancePage>> RetrieveLinkAsync(
        Guid organizationId,
        Guid objectTypeId,
        string primaryKey,
        Guid linkTypeId,
        OntologyObjectTypesInstancesRetrieveLinkOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(primaryKey);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var objectTypeIdSegment = ApiRequest.EncodePathParam(
            "object_type_id",
            objectTypeId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var linkTypeIdSegment = ApiRequest.EncodePathParam(
            "link_type_id",
            linkTypeId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/orgs/{organizationIdSegment}/ontology/object-types/{objectTypeIdSegment}/instances/{Uri.EscapeDataString(primaryKey)}/links/{linkTypeIdSegment}",
            "ontology_object_types_instances.retrieve_link"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.AddQuery("limit", options?.Limit);
        request.AddQuery("offset", options?.Offset);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.InstancePage,
            requestOptions,
            cancellationToken
        );
    }
}

/// <summary>A page of <see cref="OntologyObjectTypesInstancesApi.ListAsync"/>: its <see cref="InstancePage"/> body,
/// whose properties it repeats, and the paging members.</summary>
public sealed class OntologyObjectTypesInstancesListPage
    : Page<OntologyObjectTypesInstancesListPage, InstancePage, ObjectInstance>
{
    /// <summary>A page of <paramref name="items"/> from <paramref name="body"/>, for fakes of the operation in tests.</summary>
    /// <param name="body">The decoded response body.</param>
    /// <param name="items">The items of the page.</param>
    /// <param name="next">Fetches the next page; <c>null</c> on the last page.</param>
    public OntologyObjectTypesInstancesListPage(
        InstancePage body,
        IReadOnlyList<ObjectInstance> items,
        Func<CancellationToken, Task<OntologyObjectTypesInstancesListPage>>? next = null
    )
        : base(body, items, next) { }

    /// <inheritdoc cref="InstancePage.HasMore"/>
    public bool HasMore => Body.HasMore;

    /// <inheritdoc cref="InstancePage.Instances"/>
    public IReadOnlyList<ObjectInstance> Instances => Body.Instances;

    /// <inheritdoc cref="InstancePage.Limit"/>
    public long Limit => Body.Limit;

    /// <inheritdoc cref="InstancePage.ObjectTypeId"/>
    public Guid ObjectTypeId => Body.ObjectTypeId;

    /// <inheritdoc cref="InstancePage.Offset"/>
    public long Offset => Body.Offset;
}

/// <summary>A page of <see cref="OntologyObjectTypesInstancesApi.RetrieveLinkAsync"/>: its <see cref="InstancePage"/> body,
/// whose properties it repeats, and the paging members.</summary>
public sealed class OntologyObjectTypesInstancesRetrieveLinkPage
    : Page<OntologyObjectTypesInstancesRetrieveLinkPage, InstancePage, ObjectInstance>
{
    /// <summary>A page of <paramref name="items"/> from <paramref name="body"/>, for fakes of the operation in tests.</summary>
    /// <param name="body">The decoded response body.</param>
    /// <param name="items">The items of the page.</param>
    /// <param name="next">Fetches the next page; <c>null</c> on the last page.</param>
    public OntologyObjectTypesInstancesRetrieveLinkPage(
        InstancePage body,
        IReadOnlyList<ObjectInstance> items,
        Func<CancellationToken, Task<OntologyObjectTypesInstancesRetrieveLinkPage>>? next = null
    )
        : base(body, items, next) { }

    /// <inheritdoc cref="InstancePage.HasMore"/>
    public bool HasMore => Body.HasMore;

    /// <inheritdoc cref="InstancePage.Instances"/>
    public IReadOnlyList<ObjectInstance> Instances => Body.Instances;

    /// <inheritdoc cref="InstancePage.Limit"/>
    public long Limit => Body.Limit;

    /// <inheritdoc cref="InstancePage.ObjectTypeId"/>
    public Guid ObjectTypeId => Body.ObjectTypeId;

    /// <inheritdoc cref="InstancePage.Offset"/>
    public long Offset => Body.Offset;
}
