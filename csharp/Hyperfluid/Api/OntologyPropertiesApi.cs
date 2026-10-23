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

/// <summary>The <c>ontology.properties</c> operations, as <see cref="IOntologyApi.Properties"/> exposes them; mock it in tests.</summary>
public interface IOntologyPropertiesApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IOntologyPropertiesApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>DELETE /api/v1/orgs/{organization_id}/ontology/properties/{property_id}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="propertyId">The <c>property_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteAsync(
        Guid organizationId,
        Guid propertyId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>PATCH /api/v1/orgs/{organization_id}/ontology/properties/{property_id}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="propertyId">The <c>property_id</c> path parameter.</param>
    /// <param name="updatePropertyDefinitionRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<PropertyDefinition> UpdateAsync(
        Guid organizationId,
        Guid propertyId,
        UpdatePropertyDefinitionRequest updatePropertyDefinitionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>ontology.properties</c> operations, returning the status and headers of the response with its body.</summary>
public interface IOntologyPropertiesApiWithRawResponse
{
    /// <summary><see cref="IOntologyPropertiesApi.DeleteAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="propertyId">The <c>property_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteAsync(
        Guid organizationId,
        Guid propertyId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IOntologyPropertiesApi.UpdateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="propertyId">The <c>property_id</c> path parameter.</param>
    /// <param name="updatePropertyDefinitionRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<PropertyDefinition>> UpdateAsync(
        Guid organizationId,
        Guid propertyId,
        UpdatePropertyDefinitionRequest updatePropertyDefinitionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>ontology.properties</c> operations. Get it from <see cref="OntologyApi.Properties"/>.</summary>
public sealed partial class OntologyPropertiesApi : IOntologyPropertiesApi
{
    internal OntologyPropertiesApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IOntologyPropertiesApi.WithRawResponse"/>
    public OntologyPropertiesApiWithRawResponse WithRawResponse { get; }

    IOntologyPropertiesApiWithRawResponse IOntologyPropertiesApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public Task DeleteAsync(
        Guid organizationId,
        Guid propertyId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteAsync(organizationId, propertyId, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public async Task<PropertyDefinition> UpdateAsync(
        Guid organizationId,
        Guid propertyId,
        UpdatePropertyDefinitionRequest updatePropertyDefinitionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateAsync(organizationId, propertyId, updatePropertyDefinitionRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>ontology.properties</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class OntologyPropertiesApiWithRawResponse : IOntologyPropertiesApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal OntologyPropertiesApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteAsync(
        Guid organizationId,
        Guid propertyId,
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
        var propertyIdSegment = ApiRequest.EncodePathParam(
            "property_id",
            propertyId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/orgs/{organizationIdSegment}/ontology/properties/{propertyIdSegment}",
            "ontology_properties.delete"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<PropertyDefinition>> UpdateAsync(
        Guid organizationId,
        Guid propertyId,
        UpdatePropertyDefinitionRequest updatePropertyDefinitionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(updatePropertyDefinitionRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var propertyIdSegment = ApiRequest.EncodePathParam(
            "property_id",
            propertyId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Patch,
            $"/api/v1/orgs/{organizationIdSegment}/ontology/properties/{propertyIdSegment}",
            "ontology_properties.update"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(
            updatePropertyDefinitionRequest,
            HyperfluidJsonContext.Default.UpdatePropertyDefinitionRequest
        );
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.PropertyDefinition,
            requestOptions,
            cancellationToken
        );
    }
}
