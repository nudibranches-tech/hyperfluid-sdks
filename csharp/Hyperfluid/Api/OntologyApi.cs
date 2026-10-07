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

/// <summary>The <c>ontology</c> operations, as <see cref="IHyperfluidClient.Ontology"/> exposes them; mock it in tests.</summary>
public interface IOntologyApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    IOntologyApiWithRawResponse WithRawResponse { get; }

    /// <summary>Calls <c>GET /api/v1/orgs/{organization_id}/ontology/action-types</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<ActionType>> ListActionTypesAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/orgs/{organization_id}/ontology/action-types</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="createActionTypeRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ActionType> CreateActionTypeAsync(
        Guid organizationId,
        CreateActionTypeRequest createActionTypeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="actionTypeId">The <c>action_type_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ActionType> RetrieveActionTypeAsync(
        Guid organizationId,
        Guid actionTypeId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="actionTypeId">The <c>action_type_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteActionTypeAsync(
        Guid organizationId,
        Guid actionTypeId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>PATCH /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="actionTypeId">The <c>action_type_id</c> path parameter.</param>
    /// <param name="updateActionTypeRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ActionType> UpdateActionTypeAsync(
        Guid organizationId,
        Guid actionTypeId,
        UpdateActionTypeRequest updateActionTypeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Execute an action type: build one constrained DML statement from the
    /// validated parameters and run it through the caller's JWT.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="actionTypeId">The <c>action_type_id</c> path parameter.</param>
    /// <param name="executeActionRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<ActionResult> ExecuteActionTypeAsync(
        Guid organizationId,
        Guid actionTypeId,
        ExecuteActionRequest executeActionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// One-click persist of a reviewed (possibly user-edited) proposal. Not
    /// idempotent in the HTTP sense but idempotent-*ish* in effect: object types
    /// and link types that already exist (by <c>api_name</c>) are skipped rather than
    /// erroring, so re-submitting after editing only creates what's missing.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="applyOntologyProposalRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AppliedProposal> ApplyAsync(
        Guid organizationId,
        ApplyOntologyProposalRequest applyOntologyProposalRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Natural-language Q&amp;A over the org's semantic model. Grounds the LLM on the
    /// ontology DEFINITIONS only (object types, properties, links, actions — pure
    /// console-DB metadata, no Trino), so it answers "how do X and Y relate?" /
    /// "what can I do to Z?" and returns validated <c>api_name</c> pointers the UI turns
    /// into one-click chips. Invented suggestions are dropped server-side.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="assistantRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<AssistantAnswer> AssistantAsync(
        Guid organizationId,
        AssistantRequest assistantRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// Data Dock schema in, semantic-model proposal out. The schema is fetched
    /// through <c>tiny_query_service.get_schema</c> with the caller's own JWT —
    /// EXACTLY the grounding call <c>generate_dashboard_widgets</c> makes — so
    /// generation can never see more of the dock than the caller is themselves
    /// authorized to query.
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="generateOntologyRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ServerErrorException">500, 503: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<OntologyProposal> GenerateAsync(
        Guid organizationId,
        GenerateOntologyRequest generateOntologyRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/orgs/{organization_id}/ontology/link-types</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<LinkType>> ListLinkTypesAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>POST /api/v1/orgs/{organization_id}/ontology/link-types</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="createLinkTypeRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ConflictException">409: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<LinkType> CreateLinkTypeAsync(
        Guid organizationId,
        CreateLinkTypeRequest createLinkTypeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="linkTypeId">The <c>link_type_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<LinkType> RetrieveLinkTypeAsync(
        Guid organizationId,
        Guid linkTypeId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="linkTypeId">The <c>link_type_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeleteLinkTypeAsync(
        Guid organizationId,
        Guid linkTypeId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>PATCH /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="linkTypeId">The <c>link_type_id</c> path parameter.</param>
    /// <param name="updateLinkTypeRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<LinkType> UpdateLinkTypeAsync(
        Guid organizationId,
        Guid linkTypeId,
        UpdateLinkTypeRequest updateLinkTypeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>GET /api/v1/orgs/{organization_id}/ontology/object-types</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task<List<ObjectType>> ListObjectTypesAsync(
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
    Task<ObjectType> CreateObjectTypeAsync(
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
    Task<ObjectTypeWithProperties> RetrieveObjectTypeAsync(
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
    Task DeleteObjectTypeAsync(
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
    Task<ObjectType> UpdateObjectTypeAsync(
        Guid organizationId,
        Guid objectTypeId,
        UpdateObjectTypeRequest updateObjectTypeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>
    /// A page of an object type's instances (real rows of its backing table).
    /// </summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="objectTypeId">The <c>object_type_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <returns>Awaited, the first <see cref="OntologyListObjectTypeInstancesPage"/>; enumerated with <c>await foreach</c>,
    /// every item of every page, each page fetched as the enumeration reaches it.</returns>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    AsyncPager<OntologyListObjectTypeInstancesPage, ObjectInstance> ListObjectTypeInstancesAsync(
        Guid organizationId,
        Guid objectTypeId,
        OntologyListObjectTypeInstancesOptions? options = null,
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
    Task<ObjectInstance> RetrieveObjectTypeInstanceAsync(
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
    /// <returns>Awaited, the first <see cref="OntologyRetrieveObjectTypeInstanceLinkPage"/>; enumerated with <c>await foreach</c>,
    /// every item of every page, each page fetched as the enumeration reaches it.</returns>
    /// <exception cref="BadRequestException">400: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    AsyncPager<OntologyRetrieveObjectTypeInstanceLinkPage, ObjectInstance> RetrieveObjectTypeInstanceLinkAsync(
        Guid organizationId,
        Guid objectTypeId,
        string primaryKey,
        Guid linkTypeId,
        OntologyRetrieveObjectTypeInstanceLinkOptions? options = null,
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
    Task<PropertyDefinition> CreateObjectTypePropertyAsync(
        Guid organizationId,
        Guid objectTypeId,
        CreatePropertyDefinitionRequest createPropertyDefinitionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>Calls <c>DELETE /api/v1/orgs/{organization_id}/ontology/properties/{property_id}</c>.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="propertyId">The <c>property_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    /// <exception cref="ForbiddenException">403: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    /// <exception cref="NotFoundException">404: <c>Error</c> is the <see cref="Models.ApiErrorBody"/> body.</exception>
    Task DeletePropertyAsync(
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
    Task<PropertyDefinition> UpdatePropertyAsync(
        Guid organizationId,
        Guid propertyId,
        UpdatePropertyDefinitionRequest updatePropertyDefinitionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>ontology</c> operations, returning the status and headers of the response with its body.</summary>
public interface IOntologyApiWithRawResponse
{
    /// <summary><see cref="IOntologyApi.ListActionTypesAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<ActionType>>> ListActionTypesAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IOntologyApi.CreateActionTypeAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="createActionTypeRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ActionType>> CreateActionTypeAsync(
        Guid organizationId,
        CreateActionTypeRequest createActionTypeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IOntologyApi.RetrieveActionTypeAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="actionTypeId">The <c>action_type_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ActionType>> RetrieveActionTypeAsync(
        Guid organizationId,
        Guid actionTypeId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IOntologyApi.DeleteActionTypeAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="actionTypeId">The <c>action_type_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteActionTypeAsync(
        Guid organizationId,
        Guid actionTypeId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IOntologyApi.UpdateActionTypeAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="actionTypeId">The <c>action_type_id</c> path parameter.</param>
    /// <param name="updateActionTypeRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ActionType>> UpdateActionTypeAsync(
        Guid organizationId,
        Guid actionTypeId,
        UpdateActionTypeRequest updateActionTypeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IOntologyApi.ExecuteActionTypeAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="actionTypeId">The <c>action_type_id</c> path parameter.</param>
    /// <param name="executeActionRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ActionResult>> ExecuteActionTypeAsync(
        Guid organizationId,
        Guid actionTypeId,
        ExecuteActionRequest executeActionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IOntologyApi.ApplyAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="applyOntologyProposalRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AppliedProposal>> ApplyAsync(
        Guid organizationId,
        ApplyOntologyProposalRequest applyOntologyProposalRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IOntologyApi.AssistantAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="assistantRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<AssistantAnswer>> AssistantAsync(
        Guid organizationId,
        AssistantRequest assistantRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IOntologyApi.GenerateAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="generateOntologyRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<OntologyProposal>> GenerateAsync(
        Guid organizationId,
        GenerateOntologyRequest generateOntologyRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IOntologyApi.ListLinkTypesAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<LinkType>>> ListLinkTypesAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IOntologyApi.CreateLinkTypeAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="createLinkTypeRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<LinkType>> CreateLinkTypeAsync(
        Guid organizationId,
        CreateLinkTypeRequest createLinkTypeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IOntologyApi.RetrieveLinkTypeAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="linkTypeId">The <c>link_type_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<LinkType>> RetrieveLinkTypeAsync(
        Guid organizationId,
        Guid linkTypeId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IOntologyApi.DeleteLinkTypeAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="linkTypeId">The <c>link_type_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteLinkTypeAsync(
        Guid organizationId,
        Guid linkTypeId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IOntologyApi.UpdateLinkTypeAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="linkTypeId">The <c>link_type_id</c> path parameter.</param>
    /// <param name="updateLinkTypeRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<LinkType>> UpdateLinkTypeAsync(
        Guid organizationId,
        Guid linkTypeId,
        UpdateLinkTypeRequest updateLinkTypeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IOntologyApi.ListObjectTypesAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<List<ObjectType>>> ListObjectTypesAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IOntologyApi.CreateObjectTypeAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="createObjectTypeRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ObjectType>> CreateObjectTypeAsync(
        Guid organizationId,
        CreateObjectTypeRequest createObjectTypeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IOntologyApi.RetrieveObjectTypeAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="objectTypeId">The <c>object_type_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ObjectTypeWithProperties>> RetrieveObjectTypeAsync(
        Guid organizationId,
        Guid objectTypeId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IOntologyApi.DeleteObjectTypeAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="objectTypeId">The <c>object_type_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeleteObjectTypeAsync(
        Guid organizationId,
        Guid objectTypeId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IOntologyApi.UpdateObjectTypeAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="objectTypeId">The <c>object_type_id</c> path parameter.</param>
    /// <param name="updateObjectTypeRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ObjectType>> UpdateObjectTypeAsync(
        Guid organizationId,
        Guid objectTypeId,
        UpdateObjectTypeRequest updateObjectTypeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>The single request of a page of <see cref="IOntologyApi.ListObjectTypeInstancesAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="objectTypeId">The <c>object_type_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<InstancePage>> ListObjectTypeInstancesAsync(
        Guid organizationId,
        Guid objectTypeId,
        OntologyListObjectTypeInstancesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IOntologyApi.RetrieveObjectTypeInstanceAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="objectTypeId">The <c>object_type_id</c> path parameter.</param>
    /// <param name="primaryKey">The <c>primary_key</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<ObjectInstance>> RetrieveObjectTypeInstanceAsync(
        Guid organizationId,
        Guid objectTypeId,
        string primaryKey,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary>The single request of a page of <see cref="IOntologyApi.RetrieveObjectTypeInstanceLinkAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="objectTypeId">The <c>object_type_id</c> path parameter.</param>
    /// <param name="primaryKey">The <c>primary_key</c> path parameter.</param>
    /// <param name="linkTypeId">The <c>link_type_id</c> path parameter.</param>
    /// <param name="options">The query and header parameters.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<InstancePage>> RetrieveObjectTypeInstanceLinkAsync(
        Guid organizationId,
        Guid objectTypeId,
        string primaryKey,
        Guid linkTypeId,
        OntologyRetrieveObjectTypeInstanceLinkOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IOntologyApi.CreateObjectTypePropertyAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="objectTypeId">The <c>object_type_id</c> path parameter.</param>
    /// <param name="createPropertyDefinitionRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<PropertyDefinition>> CreateObjectTypePropertyAsync(
        Guid organizationId,
        Guid objectTypeId,
        CreatePropertyDefinitionRequest createPropertyDefinitionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IOntologyApi.DeletePropertyAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="propertyId">The <c>property_id</c> path parameter.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse> DeletePropertyAsync(
        Guid organizationId,
        Guid propertyId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );

    /// <summary><see cref="IOntologyApi.UpdatePropertyAsync"/>, with the status and headers of the response.</summary>
    /// <param name="organizationId">The <c>organization_id</c> path parameter.</param>
    /// <param name="propertyId">The <c>property_id</c> path parameter.</param>
    /// <param name="updatePropertyDefinitionRequest">The request body.</param>
    /// <param name="requestOptions">Headers, timeout, retries or idempotency key of this call.</param>
    /// <param name="cancellationToken">Cancels the call.</param>
    Task<ApiResponse<PropertyDefinition>> UpdatePropertyAsync(
        Guid organizationId,
        Guid propertyId,
        UpdatePropertyDefinitionRequest updatePropertyDefinitionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    );
}

/// <summary>The <c>ontology</c> operations. Get it from <see cref="HyperfluidClient.Ontology"/>.</summary>
public sealed partial class OntologyApi : IOntologyApi
{
    internal OntologyApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
    }

    /// <inheritdoc cref="IOntologyApi.WithRawResponse"/>
    public OntologyApiWithRawResponse WithRawResponse { get; }

    IOntologyApiWithRawResponse IOntologyApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc/>
    public async Task<List<ActionType>> ListActionTypesAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListActionTypesAsync(organizationId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ActionType> CreateActionTypeAsync(
        Guid organizationId,
        CreateActionTypeRequest createActionTypeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateActionTypeAsync(organizationId, createActionTypeRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ActionType> RetrieveActionTypeAsync(
        Guid organizationId,
        Guid actionTypeId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveActionTypeAsync(organizationId, actionTypeId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteActionTypeAsync(
        Guid organizationId,
        Guid actionTypeId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteActionTypeAsync(organizationId, actionTypeId, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public async Task<ActionType> UpdateActionTypeAsync(
        Guid organizationId,
        Guid actionTypeId,
        UpdateActionTypeRequest updateActionTypeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateActionTypeAsync(
                organizationId,
                actionTypeId,
                updateActionTypeRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ActionResult> ExecuteActionTypeAsync(
        Guid organizationId,
        Guid actionTypeId,
        ExecuteActionRequest executeActionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ExecuteActionTypeAsync(
                organizationId,
                actionTypeId,
                executeActionRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<AppliedProposal> ApplyAsync(
        Guid organizationId,
        ApplyOntologyProposalRequest applyOntologyProposalRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ApplyAsync(organizationId, applyOntologyProposalRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<AssistantAnswer> AssistantAsync(
        Guid organizationId,
        AssistantRequest assistantRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .AssistantAsync(organizationId, assistantRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<OntologyProposal> GenerateAsync(
        Guid organizationId,
        GenerateOntologyRequest generateOntologyRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .GenerateAsync(organizationId, generateOntologyRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<List<LinkType>> ListLinkTypesAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListLinkTypesAsync(organizationId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<LinkType> CreateLinkTypeAsync(
        Guid organizationId,
        CreateLinkTypeRequest createLinkTypeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateLinkTypeAsync(organizationId, createLinkTypeRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<LinkType> RetrieveLinkTypeAsync(
        Guid organizationId,
        Guid linkTypeId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveLinkTypeAsync(organizationId, linkTypeId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteLinkTypeAsync(
        Guid organizationId,
        Guid linkTypeId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteLinkTypeAsync(organizationId, linkTypeId, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public async Task<LinkType> UpdateLinkTypeAsync(
        Guid organizationId,
        Guid linkTypeId,
        UpdateLinkTypeRequest updateLinkTypeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateLinkTypeAsync(organizationId, linkTypeId, updateLinkTypeRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<List<ObjectType>> ListObjectTypesAsync(
        Guid organizationId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .ListObjectTypesAsync(organizationId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ObjectType> CreateObjectTypeAsync(
        Guid organizationId,
        CreateObjectTypeRequest createObjectTypeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateObjectTypeAsync(organizationId, createObjectTypeRequest, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public async Task<ObjectTypeWithProperties> RetrieveObjectTypeAsync(
        Guid organizationId,
        Guid objectTypeId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveObjectTypeAsync(organizationId, objectTypeId, requestOptions, cancellationToken)
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeleteObjectTypeAsync(
        Guid organizationId,
        Guid objectTypeId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeleteObjectTypeAsync(organizationId, objectTypeId, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public async Task<ObjectType> UpdateObjectTypeAsync(
        Guid organizationId,
        Guid objectTypeId,
        UpdateObjectTypeRequest updateObjectTypeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdateObjectTypeAsync(
                organizationId,
                objectTypeId,
                updateObjectTypeRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public AsyncPager<OntologyListObjectTypeInstancesPage, ObjectInstance> ListObjectTypeInstancesAsync(
        Guid organizationId,
        Guid objectTypeId,
        OntologyListObjectTypeInstancesOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        return Paging.Numbered<OntologyListObjectTypeInstancesPage, InstancePage, ObjectInstance>(
            options?.Offset ?? 0,
            1,
            pages: false,
            (param, ct) =>
                WithRawResponse.ListObjectTypeInstancesAsync(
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
    public async Task<ObjectInstance> RetrieveObjectTypeInstanceAsync(
        Guid organizationId,
        Guid objectTypeId,
        string primaryKey,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .RetrieveObjectTypeInstanceAsync(
                organizationId,
                objectTypeId,
                primaryKey,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public AsyncPager<OntologyRetrieveObjectTypeInstanceLinkPage, ObjectInstance> RetrieveObjectTypeInstanceLinkAsync(
        Guid organizationId,
        Guid objectTypeId,
        string primaryKey,
        Guid linkTypeId,
        OntologyRetrieveObjectTypeInstanceLinkOptions? options = null,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentException.ThrowIfNullOrEmpty(primaryKey);
        return Paging.Numbered<OntologyRetrieveObjectTypeInstanceLinkPage, InstancePage, ObjectInstance>(
            options?.Offset ?? 0,
            1,
            pages: false,
            (param, ct) =>
                WithRawResponse.RetrieveObjectTypeInstanceLinkAsync(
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

    /// <inheritdoc/>
    public async Task<PropertyDefinition> CreateObjectTypePropertyAsync(
        Guid organizationId,
        Guid objectTypeId,
        CreatePropertyDefinitionRequest createPropertyDefinitionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .CreateObjectTypePropertyAsync(
                organizationId,
                objectTypeId,
                createPropertyDefinitionRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }

    /// <inheritdoc/>
    public Task DeletePropertyAsync(
        Guid organizationId,
        Guid propertyId,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    ) => WithRawResponse.DeletePropertyAsync(organizationId, propertyId, requestOptions, cancellationToken);

    /// <inheritdoc/>
    public async Task<PropertyDefinition> UpdatePropertyAsync(
        Guid organizationId,
        Guid propertyId,
        UpdatePropertyDefinitionRequest updatePropertyDefinitionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        var response = await WithRawResponse
            .UpdatePropertyAsync(
                organizationId,
                propertyId,
                updatePropertyDefinitionRequest,
                requestOptions,
                cancellationToken
            )
            .ConfigureAwait(false);
        return response.Value;
    }
}

/// <summary>The <c>ontology</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class OntologyApiWithRawResponse : IOntologyApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal OntologyApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<ActionType>>> ListActionTypesAsync(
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
            $"/api/v1/orgs/{organizationIdSegment}/ontology/action-types",
            "ontology.list_action_types"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListActionType,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ActionType>> CreateActionTypeAsync(
        Guid organizationId,
        CreateActionTypeRequest createActionTypeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createActionTypeRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/orgs/{organizationIdSegment}/ontology/action-types",
            "ontology.create_action_type"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(createActionTypeRequest, HyperfluidJsonContext.Default.CreateActionTypeRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ActionType,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ActionType>> RetrieveActionTypeAsync(
        Guid organizationId,
        Guid actionTypeId,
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
        var actionTypeIdSegment = ApiRequest.EncodePathParam(
            "action_type_id",
            actionTypeId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/orgs/{organizationIdSegment}/ontology/action-types/{actionTypeIdSegment}",
            "ontology.retrieve_action_type"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ActionType,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteActionTypeAsync(
        Guid organizationId,
        Guid actionTypeId,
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
        var actionTypeIdSegment = ApiRequest.EncodePathParam(
            "action_type_id",
            actionTypeId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/orgs/{organizationIdSegment}/ontology/action-types/{actionTypeIdSegment}",
            "ontology.delete_action_type"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ActionType>> UpdateActionTypeAsync(
        Guid organizationId,
        Guid actionTypeId,
        UpdateActionTypeRequest updateActionTypeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(updateActionTypeRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var actionTypeIdSegment = ApiRequest.EncodePathParam(
            "action_type_id",
            actionTypeId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Patch,
            $"/api/v1/orgs/{organizationIdSegment}/ontology/action-types/{actionTypeIdSegment}",
            "ontology.update_action_type"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(updateActionTypeRequest, HyperfluidJsonContext.Default.UpdateActionTypeRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ActionType,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ActionResult>> ExecuteActionTypeAsync(
        Guid organizationId,
        Guid actionTypeId,
        ExecuteActionRequest executeActionRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(executeActionRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var actionTypeIdSegment = ApiRequest.EncodePathParam(
            "action_type_id",
            actionTypeId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/orgs/{organizationIdSegment}/ontology/action-types/{actionTypeIdSegment}/execute",
            "ontology.execute_action_type"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(executeActionRequest, HyperfluidJsonContext.Default.ExecuteActionRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.ActionResult,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AppliedProposal>> ApplyAsync(
        Guid organizationId,
        ApplyOntologyProposalRequest applyOntologyProposalRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(applyOntologyProposalRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/orgs/{organizationIdSegment}/ontology/apply",
            "ontology.apply"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(applyOntologyProposalRequest, HyperfluidJsonContext.Default.ApplyOntologyProposalRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AppliedProposal,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<AssistantAnswer>> AssistantAsync(
        Guid organizationId,
        AssistantRequest assistantRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(assistantRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/orgs/{organizationIdSegment}/ontology/assistant",
            "ontology.assistant"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(assistantRequest, HyperfluidJsonContext.Default.AssistantRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.AssistantAnswer,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<OntologyProposal>> GenerateAsync(
        Guid organizationId,
        GenerateOntologyRequest generateOntologyRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(generateOntologyRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/orgs/{organizationIdSegment}/ontology/generate",
            "ontology.generate"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("500", HyperfluidJsonContext.Default.ApiErrorBody),
            new("503", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(generateOntologyRequest, HyperfluidJsonContext.Default.GenerateOntologyRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.OntologyProposal,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<LinkType>>> ListLinkTypesAsync(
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
            $"/api/v1/orgs/{organizationIdSegment}/ontology/link-types",
            "ontology.list_link_types"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.JsonListLinkType,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<LinkType>> CreateLinkTypeAsync(
        Guid organizationId,
        CreateLinkTypeRequest createLinkTypeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(createLinkTypeRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Post,
            $"/api/v1/orgs/{organizationIdSegment}/ontology/link-types",
            "ontology.create_link_type"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
            new("409", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(createLinkTypeRequest, HyperfluidJsonContext.Default.CreateLinkTypeRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.LinkType,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<LinkType>> RetrieveLinkTypeAsync(
        Guid organizationId,
        Guid linkTypeId,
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
        var linkTypeIdSegment = ApiRequest.EncodePathParam(
            "link_type_id",
            linkTypeId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Get,
            $"/api/v1/orgs/{organizationIdSegment}/ontology/link-types/{linkTypeIdSegment}",
            "ontology.retrieve_link_type"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.LinkType,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse> DeleteLinkTypeAsync(
        Guid organizationId,
        Guid linkTypeId,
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
        var linkTypeIdSegment = ApiRequest.EncodePathParam(
            "link_type_id",
            linkTypeId,
            HyperfluidJsonContext.Default.Guid,
            "simple",
            false
        );
        var request = new ApiRequest(
            HttpMethod.Delete,
            $"/api/v1/orgs/{organizationIdSegment}/ontology/link-types/{linkTypeIdSegment}",
            "ontology.delete_link_type"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<LinkType>> UpdateLinkTypeAsync(
        Guid organizationId,
        Guid linkTypeId,
        UpdateLinkTypeRequest updateLinkTypeRequest,
        RequestOptions? requestOptions = null,
        CancellationToken cancellationToken = default
    )
    {
        ArgumentNullException.ThrowIfNull(updateLinkTypeRequest);

        var organizationIdSegment = ApiRequest.EncodePathParam(
            "organization_id",
            organizationId,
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
            HttpMethod.Patch,
            $"/api/v1/orgs/{organizationIdSegment}/ontology/link-types/{linkTypeIdSegment}",
            "ontology.update_link_type"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("400", HyperfluidJsonContext.Default.ApiErrorBody),
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        request.SetJsonBody(updateLinkTypeRequest, HyperfluidJsonContext.Default.UpdateLinkTypeRequest);
        return _transport.SendJsonAsync(
            request,
            HyperfluidJsonContext.Default.LinkType,
            requestOptions,
            cancellationToken
        );
    }

    /// <inheritdoc/>
    public Task<ApiResponse<List<ObjectType>>> ListObjectTypesAsync(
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
            "ontology.list_object_types"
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
    public Task<ApiResponse<ObjectType>> CreateObjectTypeAsync(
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
            "ontology.create_object_type"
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
    public Task<ApiResponse<ObjectTypeWithProperties>> RetrieveObjectTypeAsync(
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
            "ontology.retrieve_object_type"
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
    public Task<ApiResponse> DeleteObjectTypeAsync(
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
            "ontology.delete_object_type"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<ObjectType>> UpdateObjectTypeAsync(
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
            "ontology.update_object_type"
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
    public Task<ApiResponse<InstancePage>> ListObjectTypeInstancesAsync(
        Guid organizationId,
        Guid objectTypeId,
        OntologyListObjectTypeInstancesOptions? options = null,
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
            "ontology.list_object_type_instances"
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
    public Task<ApiResponse<ObjectInstance>> RetrieveObjectTypeInstanceAsync(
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
            "ontology.retrieve_object_type_instance"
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
    public Task<ApiResponse<InstancePage>> RetrieveObjectTypeInstanceLinkAsync(
        Guid organizationId,
        Guid objectTypeId,
        string primaryKey,
        Guid linkTypeId,
        OntologyRetrieveObjectTypeInstanceLinkOptions? options = null,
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
            "ontology.retrieve_object_type_instance_link"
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
    public Task<ApiResponse<PropertyDefinition>> CreateObjectTypePropertyAsync(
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
            "ontology.create_object_type_property"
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

    /// <inheritdoc/>
    public Task<ApiResponse> DeletePropertyAsync(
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
            "ontology.delete_property"
        );
        request.ErrorTypes = new KeyValuePair<string, JsonTypeInfo>[]
        {
            new("403", HyperfluidJsonContext.Default.ApiErrorBody),
            new("404", HyperfluidJsonContext.Default.ApiErrorBody),
        };
        return _transport.SendAsync(request, requestOptions, cancellationToken);
    }

    /// <inheritdoc/>
    public Task<ApiResponse<PropertyDefinition>> UpdatePropertyAsync(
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
            "ontology.update_property"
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

/// <summary>A page of <see cref="OntologyApi.ListObjectTypeInstancesAsync"/>: its <see cref="InstancePage"/> body,
/// whose properties it repeats, and the paging members.</summary>
public sealed class OntologyListObjectTypeInstancesPage
    : Page<OntologyListObjectTypeInstancesPage, InstancePage, ObjectInstance>
{
    /// <summary>A page of <paramref name="items"/> from <paramref name="body"/>, for fakes of the operation in tests.</summary>
    /// <param name="body">The decoded response body.</param>
    /// <param name="items">The items of the page.</param>
    /// <param name="next">Fetches the next page; <c>null</c> on the last page.</param>
    public OntologyListObjectTypeInstancesPage(
        InstancePage body,
        IReadOnlyList<ObjectInstance> items,
        Func<CancellationToken, Task<OntologyListObjectTypeInstancesPage>>? next = null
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

/// <summary>A page of <see cref="OntologyApi.RetrieveObjectTypeInstanceLinkAsync"/>: its <see cref="InstancePage"/> body,
/// whose properties it repeats, and the paging members.</summary>
public sealed class OntologyRetrieveObjectTypeInstanceLinkPage
    : Page<OntologyRetrieveObjectTypeInstanceLinkPage, InstancePage, ObjectInstance>
{
    /// <summary>A page of <paramref name="items"/> from <paramref name="body"/>, for fakes of the operation in tests.</summary>
    /// <param name="body">The decoded response body.</param>
    /// <param name="items">The items of the page.</param>
    /// <param name="next">Fetches the next page; <c>null</c> on the last page.</param>
    public OntologyRetrieveObjectTypeInstanceLinkPage(
        InstancePage body,
        IReadOnlyList<ObjectInstance> items,
        Func<CancellationToken, Task<OntologyRetrieveObjectTypeInstanceLinkPage>>? next = null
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
