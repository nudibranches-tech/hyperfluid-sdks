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

/// <summary>The <c>ontology.object_types</c> operations, as <see cref="IOntologyApi.ObjectTypes"/> exposes them; mock it in tests.</summary>
public interface IOntologyObjectTypesApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IOntologyObjectTypesApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>instances</c> operations.</summary>
    IOntologyObjectTypesInstancesApi Instances { get; }

    /// <summary>Calls <c>GET /api/v1/orgs/{organization_id}/ontology/object-types</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<ObjectType>> ListAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/orgs/{organization_id}/ontology/object-types</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="createObjectTypeRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ObjectType> CreateAsync(
        Guid organizationId,
        CreateObjectTypeRequest createObjectTypeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="objectTypeId">The <c>object_type_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ObjectTypeWithProperties> RetrieveAsync(
        Guid organizationId,
        Guid objectTypeId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="objectTypeId">The <c>object_type_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteAsync(
        Guid organizationId,
        Guid objectTypeId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>PATCH /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="objectTypeId">The <c>object_type_id</c> path parameter.</param>
    /// <param name="updateObjectTypeRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ObjectType> UpdateAsync(
        Guid organizationId,
        Guid objectTypeId,
        UpdateObjectTypeRequest updateObjectTypeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/properties</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="objectTypeId">The <c>object_type_id</c> path parameter.</param>
    /// <param name="createPropertyDefinitionRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<PropertyDefinition> CreatePropertyAsync(
        Guid organizationId,
        Guid objectTypeId,
        CreatePropertyDefinitionRequest createPropertyDefinitionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>ontology.object_types</c> operations, returning the status and headers of the response with its body.</summary>
public interface IOntologyObjectTypesApiWithRawResponse
{
    /// <summary>The <c>instances</c> operations, returning the status and headers of the response with its body.</summary>
    IOntologyObjectTypesInstancesApiWithRawResponse Instances { get; }

    /// <summary><see cref="IOntologyObjectTypesApi.ListAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<ObjectType>>> ListAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IOntologyObjectTypesApi.CreateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="createObjectTypeRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ObjectType>> CreateAsync(
        Guid organizationId,
        CreateObjectTypeRequest createObjectTypeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IOntologyObjectTypesApi.RetrieveAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="objectTypeId">The <c>object_type_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ObjectTypeWithProperties>> RetrieveAsync(
        Guid organizationId,
        Guid objectTypeId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IOntologyObjectTypesApi.DeleteAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="objectTypeId">The <c>object_type_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteAsync(
        Guid organizationId,
        Guid objectTypeId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IOntologyObjectTypesApi.UpdateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="objectTypeId">The <c>object_type_id</c> path parameter.</param>
    /// <param name="updateObjectTypeRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ObjectType>> UpdateAsync(
        Guid organizationId,
        Guid objectTypeId,
        UpdateObjectTypeRequest updateObjectTypeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IOntologyObjectTypesApi.CreatePropertyAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="objectTypeId">The <c>object_type_id</c> path parameter.</param>
    /// <param name="createPropertyDefinitionRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<PropertyDefinition>> CreatePropertyAsync(
        Guid organizationId,
        Guid objectTypeId,
        CreatePropertyDefinitionRequest createPropertyDefinitionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>ontology.object_types</c> operations. Get it from <see cref="OntologyApi.ObjectTypes"/>.</summary>
public sealed partial class OntologyObjectTypesApi : IOntologyObjectTypesApi
{
    internal OntologyObjectTypesApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        Instances = new(transport);
    }

    /// <inheritdoc cref="IOntologyObjectTypesApi.WithRawResponse"/>
    public OntologyObjectTypesApiWithRawResponse WithRawResponse { get; }

    IOntologyObjectTypesApiWithRawResponse IOntologyObjectTypesApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="IOntologyObjectTypesApi.Instances"/>
    public OntologyObjectTypesInstancesApi Instances { get; }

    IOntologyObjectTypesInstancesApi IOntologyObjectTypesApi.Instances => Instances;

    /// <inheritdoc/>
    public async Task<List<ObjectType>> ListAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListAsync(organizationId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ObjectType> CreateAsync(
        Guid organizationId,
        CreateObjectTypeRequest createObjectTypeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateAsync(organizationId, createObjectTypeRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ObjectTypeWithProperties> RetrieveAsync(
        Guid organizationId,
        Guid objectTypeId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveAsync(organizationId, objectTypeId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteAsync(
        Guid organizationId,
        Guid objectTypeId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteAsync(organizationId, objectTypeId, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public async Task<ObjectType> UpdateAsync(
        Guid organizationId,
        Guid objectTypeId,
        UpdateObjectTypeRequest updateObjectTypeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateAsync(organizationId, objectTypeId, updateObjectTypeRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<PropertyDefinition> CreatePropertyAsync(
        Guid organizationId,
        Guid objectTypeId,
        CreatePropertyDefinitionRequest createPropertyDefinitionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreatePropertyAsync(
                organizationId,
                objectTypeId,
                createPropertyDefinitionRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>ontology.object_types</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class OntologyObjectTypesApiWithRawResponse : IOntologyObjectTypesApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal OntologyObjectTypesApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        Instances = new(transport);
    }

    /// <inheritdoc cref="IOntologyObjectTypesApiWithRawResponse.Instances"/>
    public OntologyObjectTypesInstancesApiWithRawResponse Instances { get; }

    IOntologyObjectTypesInstancesApiWithRawResponse IOntologyObjectTypesApiWithRawResponse.Instances => Instances;

    /// <inheritdoc/>
    public Task<ApiResponse<List<ObjectType>>> ListAsync(
        Guid organizationId,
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
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/orgs/{organizationIdSegment}/ontology/object-types",
            "ontology_object_types.list"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListObjectType,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ObjectType>> CreateAsync(
        Guid organizationId,
        CreateObjectTypeRequest createObjectTypeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createObjectTypeRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/orgs/{organizationIdSegment}/ontology/object-types",
            "ontology_object_types.create"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(createObjectTypeRequest, HyperfluidJsonContext.Default.CreateObjectTypeRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ObjectType,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ObjectTypeWithProperties>> RetrieveAsync(
        Guid organizationId,
        Guid objectTypeId,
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
            $"/api/v1/orgs/{organizationIdSegment}/ontology/object-types/{objectTypeIdSegment}",
            "ontology_object_types.retrieve"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ObjectTypeWithProperties,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteAsync(
        Guid organizationId,
        Guid objectTypeId,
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
            HttpMethod.Delete,
            $"/api/v1/orgs/{organizationIdSegment}/ontology/object-types/{objectTypeIdSegment}",
            "ontology_object_types.delete"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ObjectType>> UpdateAsync(
        Guid organizationId,
        Guid objectTypeId,
        UpdateObjectTypeRequest updateObjectTypeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(updateObjectTypeRequest);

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
            HttpMethod.Patch,
            $"/api/v1/orgs/{organizationIdSegment}/ontology/object-types/{objectTypeIdSegment}",
            "ontology_object_types.update"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(updateObjectTypeRequest, HyperfluidJsonContext.Default.UpdateObjectTypeRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ObjectType,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<PropertyDefinition>> CreatePropertyAsync(
        Guid organizationId,
        Guid objectTypeId,
        CreatePropertyDefinitionRequest createPropertyDefinitionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createPropertyDefinitionRequest);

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
            HttpMethod.Post,
            $"/api/v1/orgs/{organizationIdSegment}/ontology/object-types/{objectTypeIdSegment}/properties",
            "ontology_object_types.create_property"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(
            createPropertyDefinitionRequest,
            HyperfluidJsonContext.Default.CreatePropertyDefinitionRequest
        );
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.PropertyDefinition,
            requestOptions,
            cancellationToken
        );
    }
}
