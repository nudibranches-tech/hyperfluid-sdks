// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.AsyncPage;
import cloud.hyperfluid.AsyncPaginator;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ActionResult;
import cloud.hyperfluid.models.ActionType;
import cloud.hyperfluid.models.AppliedProposal;
import cloud.hyperfluid.models.ApplyOntologyProposalRequest;
import cloud.hyperfluid.models.AssistantAnswer;
import cloud.hyperfluid.models.AssistantRequest;
import cloud.hyperfluid.models.CreateActionTypeRequest;
import cloud.hyperfluid.models.CreateLinkTypeRequest;
import cloud.hyperfluid.models.CreateObjectTypeRequest;
import cloud.hyperfluid.models.CreatePropertyDefinitionRequest;
import cloud.hyperfluid.models.ExecuteActionRequest;
import cloud.hyperfluid.models.GenerateOntologyRequest;
import cloud.hyperfluid.models.InstancePage;
import cloud.hyperfluid.models.LinkType;
import cloud.hyperfluid.models.ObjectInstance;
import cloud.hyperfluid.models.ObjectType;
import cloud.hyperfluid.models.ObjectTypeWithProperties;
import cloud.hyperfluid.models.OntologyProposal;
import cloud.hyperfluid.models.PropertyDefinition;
import cloud.hyperfluid.models.UpdateActionTypeRequest;
import cloud.hyperfluid.models.UpdateLinkTypeRequest;
import cloud.hyperfluid.models.UpdateObjectTypeRequest;
import cloud.hyperfluid.models.UpdatePropertyDefinitionRequest;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code ontology} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class OntologyAsync {
    private final Ontology sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public OntologyAsync(Ontology sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();
    }

    /**
     * The same operations, returning the status and headers along with the body.
     *
     * @return the operations
     */
    public WithRawResponse withRawResponse() {
        return withRawResponse;
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/ontology/action-types}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<ActionType>> listActionTypes(final UUID organizationId) {
        return listActionTypes(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/ontology/action-types}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<ActionType>> listActionTypes(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeListActionTypes(organizationId, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/orgs/{organization_id}/ontology/action-types}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createActionTypeRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<ActionType> createActionType(
            final UUID organizationId, final CreateActionTypeRequest createActionTypeRequest) {
        return createActionType(organizationId, createActionTypeRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/orgs/{organization_id}/ontology/action-types}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createActionTypeRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ActionType> createActionType(
            final UUID organizationId,
            final CreateActionTypeRequest createActionTypeRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateActionType(
                        organizationId, createActionTypeRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param actionTypeId the {@code action_type_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ActionType> retrieveActionType(
            final UUID organizationId, final UUID actionTypeId) {
        return retrieveActionType(organizationId, actionTypeId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param actionTypeId the {@code action_type_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ActionType> retrieveActionType(
            final UUID organizationId,
            final UUID actionTypeId,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveActionType(organizationId, actionTypeId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param actionTypeId the {@code action_type_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteActionType(
            final UUID organizationId, final UUID actionTypeId) {
        return deleteActionType(organizationId, actionTypeId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param actionTypeId the {@code action_type_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteActionType(
            final UUID organizationId,
            final UUID actionTypeId,
            final RequestOptions requestOptions) {
        return sync.exchangeDeleteActionType(organizationId, actionTypeId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code PATCH /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param actionTypeId the {@code action_type_id} path parameter
     * @param updateActionTypeRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<ActionType> updateActionType(
            final UUID organizationId,
            final UUID actionTypeId,
            final UpdateActionTypeRequest updateActionTypeRequest) {
        return updateActionType(
                organizationId, actionTypeId, updateActionTypeRequest, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param actionTypeId the {@code action_type_id} path parameter
     * @param updateActionTypeRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ActionType> updateActionType(
            final UUID organizationId,
            final UUID actionTypeId,
            final UpdateActionTypeRequest updateActionTypeRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateActionType(
                        organizationId, actionTypeId, updateActionTypeRequest, requestOptions)
                .sendAsync();
    }

    /**
     * Execute an action type: build one constrained DML statement from the validated parameters and
     * run it through the caller's JWT.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param actionTypeId the {@code action_type_id} path parameter
     * @param executeActionRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<ActionResult> executeActionType(
            final UUID organizationId,
            final UUID actionTypeId,
            final ExecuteActionRequest executeActionRequest) {
        return executeActionType(
                organizationId, actionTypeId, executeActionRequest, RequestOptions.none());
    }

    /**
     * Execute an action type: build one constrained DML statement from the validated parameters and
     * run it through the caller's JWT.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param actionTypeId the {@code action_type_id} path parameter
     * @param executeActionRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ActionResult> executeActionType(
            final UUID organizationId,
            final UUID actionTypeId,
            final ExecuteActionRequest executeActionRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeExecuteActionType(
                        organizationId, actionTypeId, executeActionRequest, requestOptions)
                .sendAsync();
    }

    /**
     * One-click persist of a reviewed (possibly user-edited) proposal. Not idempotent in the HTTP
     * sense but idempotent-*ish* in effect: object types and link types that already exist (by
     * <code>api_name</code>) are skipped rather than erroring, so re-submitting after editing only
     * creates what's missing.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param applyOntologyProposalRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<AppliedProposal> apply(
            final UUID organizationId,
            final ApplyOntologyProposalRequest applyOntologyProposalRequest) {
        return apply(organizationId, applyOntologyProposalRequest, RequestOptions.none());
    }

    /**
     * One-click persist of a reviewed (possibly user-edited) proposal. Not idempotent in the HTTP
     * sense but idempotent-*ish* in effect: object types and link types that already exist (by
     * <code>api_name</code>) are skipped rather than erroring, so re-submitting after editing only
     * creates what's missing.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param applyOntologyProposalRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AppliedProposal> apply(
            final UUID organizationId,
            final ApplyOntologyProposalRequest applyOntologyProposalRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeApply(organizationId, applyOntologyProposalRequest, requestOptions)
                .sendAsync();
    }

    /**
     * Natural-language Q&amp;A over the org's semantic model. Grounds the LLM on the ontology
     * DEFINITIONS only (object types, properties, links, actions — pure console-DB metadata, no
     * Trino), so it answers "how do X and Y relate?" / "what can I do to Z?" and returns validated
     * <code>api_name</code> pointers the UI turns into one-click chips. Invented suggestions are
     * dropped server-side.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param assistantRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<AssistantAnswer> assistant(
            final UUID organizationId, final AssistantRequest assistantRequest) {
        return assistant(organizationId, assistantRequest, RequestOptions.none());
    }

    /**
     * Natural-language Q&amp;A over the org's semantic model. Grounds the LLM on the ontology
     * DEFINITIONS only (object types, properties, links, actions — pure console-DB metadata, no
     * Trino), so it answers "how do X and Y relate?" / "what can I do to Z?" and returns validated
     * <code>api_name</code> pointers the UI turns into one-click chips. Invented suggestions are
     * dropped server-side.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param assistantRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AssistantAnswer> assistant(
            final UUID organizationId,
            final AssistantRequest assistantRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeAssistant(organizationId, assistantRequest, requestOptions).sendAsync();
    }

    /**
     * Data Dock schema in, semantic-model proposal out. The schema is fetched through <code>
     * tiny_query_service.get_schema</code> with the caller's own JWT — EXACTLY the grounding call
     * <code>generate_dashboard_widgets</code> makes — so generation can never see more of the dock
     * than the caller is themselves authorized to query.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param generateOntologyRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<OntologyProposal> generate(
            final UUID organizationId, final GenerateOntologyRequest generateOntologyRequest) {
        return generate(organizationId, generateOntologyRequest, RequestOptions.none());
    }

    /**
     * Data Dock schema in, semantic-model proposal out. The schema is fetched through <code>
     * tiny_query_service.get_schema</code> with the caller's own JWT — EXACTLY the grounding call
     * <code>generate_dashboard_widgets</code> makes — so generation can never see more of the dock
     * than the caller is themselves authorized to query.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param generateOntologyRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<OntologyProposal> generate(
            final UUID organizationId,
            final GenerateOntologyRequest generateOntologyRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeGenerate(organizationId, generateOntologyRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/ontology/link-types}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<LinkType>> listLinkTypes(final UUID organizationId) {
        return listLinkTypes(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/ontology/link-types}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<LinkType>> listLinkTypes(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeListLinkTypes(organizationId, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/orgs/{organization_id}/ontology/link-types}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createLinkTypeRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<LinkType> createLinkType(
            final UUID organizationId, final CreateLinkTypeRequest createLinkTypeRequest) {
        return createLinkType(organizationId, createLinkTypeRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/orgs/{organization_id}/ontology/link-types}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createLinkTypeRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<LinkType> createLinkType(
            final UUID organizationId,
            final CreateLinkTypeRequest createLinkTypeRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateLinkType(organizationId, createLinkTypeRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param linkTypeId the {@code link_type_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<LinkType> retrieveLinkType(
            final UUID organizationId, final UUID linkTypeId) {
        return retrieveLinkType(organizationId, linkTypeId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param linkTypeId the {@code link_type_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<LinkType> retrieveLinkType(
            final UUID organizationId, final UUID linkTypeId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveLinkType(organizationId, linkTypeId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param linkTypeId the {@code link_type_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteLinkType(
            final UUID organizationId, final UUID linkTypeId) {
        return deleteLinkType(organizationId, linkTypeId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param linkTypeId the {@code link_type_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteLinkType(
            final UUID organizationId, final UUID linkTypeId, final RequestOptions requestOptions) {
        return sync.exchangeDeleteLinkType(organizationId, linkTypeId, requestOptions).sendAsync();
    }

    /**
     * {@code PATCH /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param linkTypeId the {@code link_type_id} path parameter
     * @param updateLinkTypeRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<LinkType> updateLinkType(
            final UUID organizationId,
            final UUID linkTypeId,
            final UpdateLinkTypeRequest updateLinkTypeRequest) {
        return updateLinkType(
                organizationId, linkTypeId, updateLinkTypeRequest, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param linkTypeId the {@code link_type_id} path parameter
     * @param updateLinkTypeRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<LinkType> updateLinkType(
            final UUID organizationId,
            final UUID linkTypeId,
            final UpdateLinkTypeRequest updateLinkTypeRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateLinkType(
                        organizationId, linkTypeId, updateLinkTypeRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/ontology/object-types}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<ObjectType>> listObjectTypes(final UUID organizationId) {
        return listObjectTypes(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/ontology/object-types}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<ObjectType>> listObjectTypes(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeListObjectTypes(organizationId, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/orgs/{organization_id}/ontology/object-types}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createObjectTypeRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<ObjectType> createObjectType(
            final UUID organizationId, final CreateObjectTypeRequest createObjectTypeRequest) {
        return createObjectType(organizationId, createObjectTypeRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/orgs/{organization_id}/ontology/object-types}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createObjectTypeRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ObjectType> createObjectType(
            final UUID organizationId,
            final CreateObjectTypeRequest createObjectTypeRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateObjectType(
                        organizationId, createObjectTypeRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ObjectTypeWithProperties> retrieveObjectType(
            final UUID organizationId, final UUID objectTypeId) {
        return retrieveObjectType(organizationId, objectTypeId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ObjectTypeWithProperties> retrieveObjectType(
            final UUID organizationId,
            final UUID objectTypeId,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveObjectType(organizationId, objectTypeId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteObjectType(
            final UUID organizationId, final UUID objectTypeId) {
        return deleteObjectType(organizationId, objectTypeId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteObjectType(
            final UUID organizationId,
            final UUID objectTypeId,
            final RequestOptions requestOptions) {
        return sync.exchangeDeleteObjectType(organizationId, objectTypeId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code PATCH /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @param updateObjectTypeRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<ObjectType> updateObjectType(
            final UUID organizationId,
            final UUID objectTypeId,
            final UpdateObjectTypeRequest updateObjectTypeRequest) {
        return updateObjectType(
                organizationId, objectTypeId, updateObjectTypeRequest, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @param updateObjectTypeRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ObjectType> updateObjectType(
            final UUID organizationId,
            final UUID objectTypeId,
            final UpdateObjectTypeRequest updateObjectTypeRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateObjectType(
                        organizationId, objectTypeId, updateObjectTypeRequest, requestOptions)
                .sendAsync();
    }

    /**
     * A page of an object type's instances (real rows of its backing table).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<InstancePage> listObjectTypeInstances(
            final UUID organizationId, final UUID objectTypeId) {
        return listObjectTypeInstances(
                organizationId,
                objectTypeId,
                OntologyListObjectTypeInstancesOptions.none(),
                RequestOptions.none());
    }

    /**
     * A page of an object type's instances (real rows of its backing table).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<InstancePage> listObjectTypeInstances(
            final UUID organizationId,
            final UUID objectTypeId,
            final OntologyListObjectTypeInstancesOptions options) {
        return listObjectTypeInstances(
                organizationId, objectTypeId, options, RequestOptions.none());
    }

    /**
     * A page of an object type's instances (real rows of its backing table).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<InstancePage> listObjectTypeInstances(
            final UUID organizationId,
            final UUID objectTypeId,
            final RequestOptions requestOptions) {
        return listObjectTypeInstances(
                organizationId,
                objectTypeId,
                OntologyListObjectTypeInstancesOptions.none(),
                requestOptions);
    }

    /**
     * A page of an object type's instances (real rows of its backing table).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<InstancePage> listObjectTypeInstances(
            final UUID organizationId,
            final UUID objectTypeId,
            final OntologyListObjectTypeInstancesOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListObjectTypeInstances(
                        organizationId, objectTypeId, options, requestOptions)
                .sendAsync();
    }

    /**
     * Iterates over every item of {@link #listObjectTypeInstances}, fetching further pages on
     * demand.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @return every item, across pages
     */
    public AsyncPaginator<ObjectInstance> listObjectTypeInstancesIter(
            final UUID organizationId, final UUID objectTypeId) {
        return listObjectTypeInstancesIter(
                organizationId,
                objectTypeId,
                OntologyListObjectTypeInstancesOptions.none(),
                RequestOptions.none());
    }

    /**
     * Iterates over every item of {@link #listObjectTypeInstances}, fetching further pages on
     * demand.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @param options the optional parameters, the first page's included
     * @return every item, across pages
     */
    public AsyncPaginator<ObjectInstance> listObjectTypeInstancesIter(
            final UUID organizationId,
            final UUID objectTypeId,
            final OntologyListObjectTypeInstancesOptions options) {
        return listObjectTypeInstancesIter(
                organizationId, objectTypeId, options, RequestOptions.none());
    }

    /**
     * Iterates over every item of {@link #listObjectTypeInstances}, fetching further pages on
     * demand.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @param requestOptions headers, timeout and retries of each call
     * @return every item, across pages
     */
    public AsyncPaginator<ObjectInstance> listObjectTypeInstancesIter(
            final UUID organizationId,
            final UUID objectTypeId,
            final RequestOptions requestOptions) {
        return listObjectTypeInstancesIter(
                organizationId,
                objectTypeId,
                OntologyListObjectTypeInstancesOptions.none(),
                requestOptions);
    }

    /**
     * Iterates over every item of {@link #listObjectTypeInstances}, fetching further pages on
     * demand.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @param options the optional parameters, the first page's included
     * @param requestOptions headers, timeout and retries of each call
     * @return every item, across pages
     */
    public AsyncPaginator<ObjectInstance> listObjectTypeInstancesIter(
            final UUID organizationId,
            final UUID objectTypeId,
            final OntologyListObjectTypeInstancesOptions options,
            final RequestOptions requestOptions) {
        return new AsyncPaginator<>(
                () ->
                        pageOfListObjectTypeInstances(
                                organizationId, objectTypeId, options, requestOptions));
    }

    private CompletableFuture<AsyncPage<ObjectInstance>> pageOfListObjectTypeInstances(
            final UUID organizationId,
            final UUID objectTypeId,
            final OntologyListObjectTypeInstancesOptions options,
            final RequestOptions requestOptions) {
        return listObjectTypeInstances(organizationId, objectTypeId, options, requestOptions)
                .thenApply(
                        response -> {
                            List<ObjectInstance> items =
                                    Ontology.itemsOfListObjectTypeInstances(response);
                            Long next =
                                    Ontology.nextOfListObjectTypeInstances(
                                            response, items, options.offset().orElse(0L));
                            return AsyncPage.of(
                                    items,
                                    next == null
                                            ? null
                                            : () ->
                                                    pageOfListObjectTypeInstances(
                                                            organizationId,
                                                            objectTypeId,
                                                            options.toBuilder()
                                                                    .offset(next)
                                                                    .build(),
                                                            requestOptions));
                        });
    }

    /**
     * One instance by its primary-key value.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @param primaryKey the {@code primary_key} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ObjectInstance> retrieveObjectTypeInstance(
            final UUID organizationId, final UUID objectTypeId, final String primaryKey) {
        return retrieveObjectTypeInstance(
                organizationId, objectTypeId, primaryKey, RequestOptions.none());
    }

    /**
     * One instance by its primary-key value.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @param primaryKey the {@code primary_key} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ObjectInstance> retrieveObjectTypeInstance(
            final UUID organizationId,
            final UUID objectTypeId,
            final String primaryKey,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveObjectTypeInstance(
                        organizationId, objectTypeId, primaryKey, requestOptions)
                .sendAsync();
    }

    /**
     * Instances reachable from one instance across a link type — the graph traversal (e.g. a
     * patient's encounters). Resolves the link direction, reads the join value off the source
     * instance, then queries the other side.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @param primaryKey the {@code primary_key} path parameter
     * @param linkTypeId the {@code link_type_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<InstancePage> retrieveObjectTypeInstanceLink(
            final UUID organizationId,
            final UUID objectTypeId,
            final String primaryKey,
            final UUID linkTypeId) {
        return retrieveObjectTypeInstanceLink(
                organizationId,
                objectTypeId,
                primaryKey,
                linkTypeId,
                OntologyRetrieveObjectTypeInstanceLinkOptions.none(),
                RequestOptions.none());
    }

    /**
     * Instances reachable from one instance across a link type — the graph traversal (e.g. a
     * patient's encounters). Resolves the link direction, reads the join value off the source
     * instance, then queries the other side.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @param primaryKey the {@code primary_key} path parameter
     * @param linkTypeId the {@code link_type_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<InstancePage> retrieveObjectTypeInstanceLink(
            final UUID organizationId,
            final UUID objectTypeId,
            final String primaryKey,
            final UUID linkTypeId,
            final OntologyRetrieveObjectTypeInstanceLinkOptions options) {
        return retrieveObjectTypeInstanceLink(
                organizationId,
                objectTypeId,
                primaryKey,
                linkTypeId,
                options,
                RequestOptions.none());
    }

    /**
     * Instances reachable from one instance across a link type — the graph traversal (e.g. a
     * patient's encounters). Resolves the link direction, reads the join value off the source
     * instance, then queries the other side.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @param primaryKey the {@code primary_key} path parameter
     * @param linkTypeId the {@code link_type_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<InstancePage> retrieveObjectTypeInstanceLink(
            final UUID organizationId,
            final UUID objectTypeId,
            final String primaryKey,
            final UUID linkTypeId,
            final RequestOptions requestOptions) {
        return retrieveObjectTypeInstanceLink(
                organizationId,
                objectTypeId,
                primaryKey,
                linkTypeId,
                OntologyRetrieveObjectTypeInstanceLinkOptions.none(),
                requestOptions);
    }

    /**
     * Instances reachable from one instance across a link type — the graph traversal (e.g. a
     * patient's encounters). Resolves the link direction, reads the join value off the source
     * instance, then queries the other side.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @param primaryKey the {@code primary_key} path parameter
     * @param linkTypeId the {@code link_type_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<InstancePage> retrieveObjectTypeInstanceLink(
            final UUID organizationId,
            final UUID objectTypeId,
            final String primaryKey,
            final UUID linkTypeId,
            final OntologyRetrieveObjectTypeInstanceLinkOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveObjectTypeInstanceLink(
                        organizationId,
                        objectTypeId,
                        primaryKey,
                        linkTypeId,
                        options,
                        requestOptions)
                .sendAsync();
    }

    /**
     * Iterates over every item of {@link #retrieveObjectTypeInstanceLink}, fetching further pages
     * on demand.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @param primaryKey the {@code primary_key} path parameter
     * @param linkTypeId the {@code link_type_id} path parameter
     * @return every item, across pages
     */
    public AsyncPaginator<ObjectInstance> retrieveObjectTypeInstanceLinkIter(
            final UUID organizationId,
            final UUID objectTypeId,
            final String primaryKey,
            final UUID linkTypeId) {
        return retrieveObjectTypeInstanceLinkIter(
                organizationId,
                objectTypeId,
                primaryKey,
                linkTypeId,
                OntologyRetrieveObjectTypeInstanceLinkOptions.none(),
                RequestOptions.none());
    }

    /**
     * Iterates over every item of {@link #retrieveObjectTypeInstanceLink}, fetching further pages
     * on demand.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @param primaryKey the {@code primary_key} path parameter
     * @param linkTypeId the {@code link_type_id} path parameter
     * @param options the optional parameters, the first page's included
     * @return every item, across pages
     */
    public AsyncPaginator<ObjectInstance> retrieveObjectTypeInstanceLinkIter(
            final UUID organizationId,
            final UUID objectTypeId,
            final String primaryKey,
            final UUID linkTypeId,
            final OntologyRetrieveObjectTypeInstanceLinkOptions options) {
        return retrieveObjectTypeInstanceLinkIter(
                organizationId,
                objectTypeId,
                primaryKey,
                linkTypeId,
                options,
                RequestOptions.none());
    }

    /**
     * Iterates over every item of {@link #retrieveObjectTypeInstanceLink}, fetching further pages
     * on demand.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @param primaryKey the {@code primary_key} path parameter
     * @param linkTypeId the {@code link_type_id} path parameter
     * @param requestOptions headers, timeout and retries of each call
     * @return every item, across pages
     */
    public AsyncPaginator<ObjectInstance> retrieveObjectTypeInstanceLinkIter(
            final UUID organizationId,
            final UUID objectTypeId,
            final String primaryKey,
            final UUID linkTypeId,
            final RequestOptions requestOptions) {
        return retrieveObjectTypeInstanceLinkIter(
                organizationId,
                objectTypeId,
                primaryKey,
                linkTypeId,
                OntologyRetrieveObjectTypeInstanceLinkOptions.none(),
                requestOptions);
    }

    /**
     * Iterates over every item of {@link #retrieveObjectTypeInstanceLink}, fetching further pages
     * on demand.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @param primaryKey the {@code primary_key} path parameter
     * @param linkTypeId the {@code link_type_id} path parameter
     * @param options the optional parameters, the first page's included
     * @param requestOptions headers, timeout and retries of each call
     * @return every item, across pages
     */
    public AsyncPaginator<ObjectInstance> retrieveObjectTypeInstanceLinkIter(
            final UUID organizationId,
            final UUID objectTypeId,
            final String primaryKey,
            final UUID linkTypeId,
            final OntologyRetrieveObjectTypeInstanceLinkOptions options,
            final RequestOptions requestOptions) {
        return new AsyncPaginator<>(
                () ->
                        pageOfRetrieveObjectTypeInstanceLink(
                                organizationId,
                                objectTypeId,
                                primaryKey,
                                linkTypeId,
                                options,
                                requestOptions));
    }

    private CompletableFuture<AsyncPage<ObjectInstance>> pageOfRetrieveObjectTypeInstanceLink(
            final UUID organizationId,
            final UUID objectTypeId,
            final String primaryKey,
            final UUID linkTypeId,
            final OntologyRetrieveObjectTypeInstanceLinkOptions options,
            final RequestOptions requestOptions) {
        return retrieveObjectTypeInstanceLink(
                        organizationId,
                        objectTypeId,
                        primaryKey,
                        linkTypeId,
                        options,
                        requestOptions)
                .thenApply(
                        response -> {
                            List<ObjectInstance> items =
                                    Ontology.itemsOfRetrieveObjectTypeInstanceLink(response);
                            Long next =
                                    Ontology.nextOfRetrieveObjectTypeInstanceLink(
                                            response, items, options.offset().orElse(0L));
                            return AsyncPage.of(
                                    items,
                                    next == null
                                            ? null
                                            : () ->
                                                    pageOfRetrieveObjectTypeInstanceLink(
                                                            organizationId,
                                                            objectTypeId,
                                                            primaryKey,
                                                            linkTypeId,
                                                            options.toBuilder()
                                                                    .offset(next)
                                                                    .build(),
                                                            requestOptions));
                        });
    }

    /**
     * {@code POST
     * /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/properties}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @param createPropertyDefinitionRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<PropertyDefinition> createObjectTypeProperty(
            final UUID organizationId,
            final UUID objectTypeId,
            final CreatePropertyDefinitionRequest createPropertyDefinitionRequest) {
        return createObjectTypeProperty(
                organizationId,
                objectTypeId,
                createPropertyDefinitionRequest,
                RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/properties}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @param createPropertyDefinitionRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PropertyDefinition> createObjectTypeProperty(
            final UUID organizationId,
            final UUID objectTypeId,
            final CreatePropertyDefinitionRequest createPropertyDefinitionRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateObjectTypeProperty(
                        organizationId,
                        objectTypeId,
                        createPropertyDefinitionRequest,
                        requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE /api/v1/orgs/{organization_id}/ontology/properties/{property_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param propertyId the {@code property_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteProperty(
            final UUID organizationId, final UUID propertyId) {
        return deleteProperty(organizationId, propertyId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/orgs/{organization_id}/ontology/properties/{property_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param propertyId the {@code property_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteProperty(
            final UUID organizationId, final UUID propertyId, final RequestOptions requestOptions) {
        return sync.exchangeDeleteProperty(organizationId, propertyId, requestOptions).sendAsync();
    }

    /**
     * {@code PATCH /api/v1/orgs/{organization_id}/ontology/properties/{property_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param propertyId the {@code property_id} path parameter
     * @param updatePropertyDefinitionRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<PropertyDefinition> updateProperty(
            final UUID organizationId,
            final UUID propertyId,
            final UpdatePropertyDefinitionRequest updatePropertyDefinitionRequest) {
        return updateProperty(
                organizationId, propertyId, updatePropertyDefinitionRequest, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/orgs/{organization_id}/ontology/properties/{property_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param propertyId the {@code property_id} path parameter
     * @param updatePropertyDefinitionRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PropertyDefinition> updateProperty(
            final UUID organizationId,
            final UUID propertyId,
            final UpdatePropertyDefinitionRequest updatePropertyDefinitionRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateProperty(
                        organizationId, propertyId, updatePropertyDefinitionRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/orgs/{organization_id}/ontology/action-types}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ActionType>>> listActionTypes(
                final UUID organizationId) {
            return listActionTypes(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/ontology/action-types}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ActionType>>> listActionTypes(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeListActionTypes(organizationId, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/orgs/{organization_id}/ontology/action-types}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createActionTypeRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ActionType>> createActionType(
                final UUID organizationId, final CreateActionTypeRequest createActionTypeRequest) {
            return createActionType(organizationId, createActionTypeRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/orgs/{organization_id}/ontology/action-types}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createActionTypeRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ActionType>> createActionType(
                final UUID organizationId,
                final CreateActionTypeRequest createActionTypeRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateActionType(
                            organizationId, createActionTypeRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param actionTypeId the {@code action_type_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ActionType>> retrieveActionType(
                final UUID organizationId, final UUID actionTypeId) {
            return retrieveActionType(organizationId, actionTypeId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param actionTypeId the {@code action_type_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ActionType>> retrieveActionType(
                final UUID organizationId,
                final UUID actionTypeId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveActionType(organizationId, actionTypeId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param actionTypeId the {@code action_type_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteActionType(
                final UUID organizationId, final UUID actionTypeId) {
            return deleteActionType(organizationId, actionTypeId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param actionTypeId the {@code action_type_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteActionType(
                final UUID organizationId,
                final UUID actionTypeId,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteActionType(organizationId, actionTypeId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PATCH /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param actionTypeId the {@code action_type_id} path parameter
         * @param updateActionTypeRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ActionType>> updateActionType(
                final UUID organizationId,
                final UUID actionTypeId,
                final UpdateActionTypeRequest updateActionTypeRequest) {
            return updateActionType(
                    organizationId, actionTypeId, updateActionTypeRequest, RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param actionTypeId the {@code action_type_id} path parameter
         * @param updateActionTypeRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ActionType>> updateActionType(
                final UUID organizationId,
                final UUID actionTypeId,
                final UpdateActionTypeRequest updateActionTypeRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateActionType(
                            organizationId, actionTypeId, updateActionTypeRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Execute an action type: build one constrained DML statement from the validated parameters
         * and run it through the caller's JWT.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param actionTypeId the {@code action_type_id} path parameter
         * @param executeActionRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ActionResult>> executeActionType(
                final UUID organizationId,
                final UUID actionTypeId,
                final ExecuteActionRequest executeActionRequest) {
            return executeActionType(
                    organizationId, actionTypeId, executeActionRequest, RequestOptions.none());
        }

        /**
         * Execute an action type: build one constrained DML statement from the validated parameters
         * and run it through the caller's JWT.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param actionTypeId the {@code action_type_id} path parameter
         * @param executeActionRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ActionResult>> executeActionType(
                final UUID organizationId,
                final UUID actionTypeId,
                final ExecuteActionRequest executeActionRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeExecuteActionType(
                            organizationId, actionTypeId, executeActionRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * One-click persist of a reviewed (possibly user-edited) proposal. Not idempotent in the
         * HTTP sense but idempotent-*ish* in effect: object types and link types that already exist
         * (by <code>api_name</code>) are skipped rather than erroring, so re-submitting after
         * editing only creates what's missing.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param applyOntologyProposalRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AppliedProposal>> apply(
                final UUID organizationId,
                final ApplyOntologyProposalRequest applyOntologyProposalRequest) {
            return apply(organizationId, applyOntologyProposalRequest, RequestOptions.none());
        }

        /**
         * One-click persist of a reviewed (possibly user-edited) proposal. Not idempotent in the
         * HTTP sense but idempotent-*ish* in effect: object types and link types that already exist
         * (by <code>api_name</code>) are skipped rather than erroring, so re-submitting after
         * editing only creates what's missing.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param applyOntologyProposalRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AppliedProposal>> apply(
                final UUID organizationId,
                final ApplyOntologyProposalRequest applyOntologyProposalRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeApply(organizationId, applyOntologyProposalRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Natural-language Q&amp;A over the org's semantic model. Grounds the LLM on the ontology
         * DEFINITIONS only (object types, properties, links, actions — pure console-DB metadata, no
         * Trino), so it answers "how do X and Y relate?" / "what can I do to Z?" and returns
         * validated <code>api_name</code> pointers the UI turns into one-click chips. Invented
         * suggestions are dropped server-side.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param assistantRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AssistantAnswer>> assistant(
                final UUID organizationId, final AssistantRequest assistantRequest) {
            return assistant(organizationId, assistantRequest, RequestOptions.none());
        }

        /**
         * Natural-language Q&amp;A over the org's semantic model. Grounds the LLM on the ontology
         * DEFINITIONS only (object types, properties, links, actions — pure console-DB metadata, no
         * Trino), so it answers "how do X and Y relate?" / "what can I do to Z?" and returns
         * validated <code>api_name</code> pointers the UI turns into one-click chips. Invented
         * suggestions are dropped server-side.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param assistantRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AssistantAnswer>> assistant(
                final UUID organizationId,
                final AssistantRequest assistantRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeAssistant(organizationId, assistantRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Data Dock schema in, semantic-model proposal out. The schema is fetched through <code>
         * tiny_query_service.get_schema</code> with the caller's own JWT — EXACTLY the grounding
         * call <code>generate_dashboard_widgets</code> makes — so generation can never see more of
         * the dock than the caller is themselves authorized to query.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param generateOntologyRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OntologyProposal>> generate(
                final UUID organizationId, final GenerateOntologyRequest generateOntologyRequest) {
            return generate(organizationId, generateOntologyRequest, RequestOptions.none());
        }

        /**
         * Data Dock schema in, semantic-model proposal out. The schema is fetched through <code>
         * tiny_query_service.get_schema</code> with the caller's own JWT — EXACTLY the grounding
         * call <code>generate_dashboard_widgets</code> makes — so generation can never see more of
         * the dock than the caller is themselves authorized to query.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param generateOntologyRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OntologyProposal>> generate(
                final UUID organizationId,
                final GenerateOntologyRequest generateOntologyRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeGenerate(organizationId, generateOntologyRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/ontology/link-types}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<LinkType>>> listLinkTypes(
                final UUID organizationId) {
            return listLinkTypes(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/ontology/link-types}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<LinkType>>> listLinkTypes(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeListLinkTypes(organizationId, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/orgs/{organization_id}/ontology/link-types}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createLinkTypeRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<LinkType>> createLinkType(
                final UUID organizationId, final CreateLinkTypeRequest createLinkTypeRequest) {
            return createLinkType(organizationId, createLinkTypeRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/orgs/{organization_id}/ontology/link-types}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createLinkTypeRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<LinkType>> createLinkType(
                final UUID organizationId,
                final CreateLinkTypeRequest createLinkTypeRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateLinkType(
                            organizationId, createLinkTypeRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param linkTypeId the {@code link_type_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<LinkType>> retrieveLinkType(
                final UUID organizationId, final UUID linkTypeId) {
            return retrieveLinkType(organizationId, linkTypeId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param linkTypeId the {@code link_type_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<LinkType>> retrieveLinkType(
                final UUID organizationId,
                final UUID linkTypeId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveLinkType(organizationId, linkTypeId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param linkTypeId the {@code link_type_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteLinkType(
                final UUID organizationId, final UUID linkTypeId) {
            return deleteLinkType(organizationId, linkTypeId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param linkTypeId the {@code link_type_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteLinkType(
                final UUID organizationId,
                final UUID linkTypeId,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteLinkType(organizationId, linkTypeId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PATCH /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param linkTypeId the {@code link_type_id} path parameter
         * @param updateLinkTypeRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<LinkType>> updateLinkType(
                final UUID organizationId,
                final UUID linkTypeId,
                final UpdateLinkTypeRequest updateLinkTypeRequest) {
            return updateLinkType(
                    organizationId, linkTypeId, updateLinkTypeRequest, RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param linkTypeId the {@code link_type_id} path parameter
         * @param updateLinkTypeRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<LinkType>> updateLinkType(
                final UUID organizationId,
                final UUID linkTypeId,
                final UpdateLinkTypeRequest updateLinkTypeRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateLinkType(
                            organizationId, linkTypeId, updateLinkTypeRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/ontology/object-types}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ObjectType>>> listObjectTypes(
                final UUID organizationId) {
            return listObjectTypes(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/ontology/object-types}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ObjectType>>> listObjectTypes(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeListObjectTypes(organizationId, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/orgs/{organization_id}/ontology/object-types}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createObjectTypeRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ObjectType>> createObjectType(
                final UUID organizationId, final CreateObjectTypeRequest createObjectTypeRequest) {
            return createObjectType(organizationId, createObjectTypeRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/orgs/{organization_id}/ontology/object-types}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createObjectTypeRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ObjectType>> createObjectType(
                final UUID organizationId,
                final CreateObjectTypeRequest createObjectTypeRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateObjectType(
                            organizationId, createObjectTypeRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ObjectTypeWithProperties>> retrieveObjectType(
                final UUID organizationId, final UUID objectTypeId) {
            return retrieveObjectType(organizationId, objectTypeId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ObjectTypeWithProperties>> retrieveObjectType(
                final UUID organizationId,
                final UUID objectTypeId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveObjectType(organizationId, objectTypeId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteObjectType(
                final UUID organizationId, final UUID objectTypeId) {
            return deleteObjectType(organizationId, objectTypeId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteObjectType(
                final UUID organizationId,
                final UUID objectTypeId,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteObjectType(organizationId, objectTypeId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PATCH /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @param updateObjectTypeRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ObjectType>> updateObjectType(
                final UUID organizationId,
                final UUID objectTypeId,
                final UpdateObjectTypeRequest updateObjectTypeRequest) {
            return updateObjectType(
                    organizationId, objectTypeId, updateObjectTypeRequest, RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @param updateObjectTypeRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ObjectType>> updateObjectType(
                final UUID organizationId,
                final UUID objectTypeId,
                final UpdateObjectTypeRequest updateObjectTypeRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateObjectType(
                            organizationId, objectTypeId, updateObjectTypeRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * A page of an object type's instances (real rows of its backing table).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<InstancePage>> listObjectTypeInstances(
                final UUID organizationId, final UUID objectTypeId) {
            return listObjectTypeInstances(
                    organizationId,
                    objectTypeId,
                    OntologyListObjectTypeInstancesOptions.none(),
                    RequestOptions.none());
        }

        /**
         * A page of an object type's instances (real rows of its backing table).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<InstancePage>> listObjectTypeInstances(
                final UUID organizationId,
                final UUID objectTypeId,
                final OntologyListObjectTypeInstancesOptions options) {
            return listObjectTypeInstances(
                    organizationId, objectTypeId, options, RequestOptions.none());
        }

        /**
         * A page of an object type's instances (real rows of its backing table).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<InstancePage>> listObjectTypeInstances(
                final UUID organizationId,
                final UUID objectTypeId,
                final RequestOptions requestOptions) {
            return listObjectTypeInstances(
                    organizationId,
                    objectTypeId,
                    OntologyListObjectTypeInstancesOptions.none(),
                    requestOptions);
        }

        /**
         * A page of an object type's instances (real rows of its backing table).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<InstancePage>> listObjectTypeInstances(
                final UUID organizationId,
                final UUID objectTypeId,
                final OntologyListObjectTypeInstancesOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListObjectTypeInstances(
                            organizationId, objectTypeId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * One instance by its primary-key value.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @param primaryKey the {@code primary_key} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ObjectInstance>> retrieveObjectTypeInstance(
                final UUID organizationId, final UUID objectTypeId, final String primaryKey) {
            return retrieveObjectTypeInstance(
                    organizationId, objectTypeId, primaryKey, RequestOptions.none());
        }

        /**
         * One instance by its primary-key value.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @param primaryKey the {@code primary_key} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ObjectInstance>> retrieveObjectTypeInstance(
                final UUID organizationId,
                final UUID objectTypeId,
                final String primaryKey,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveObjectTypeInstance(
                            organizationId, objectTypeId, primaryKey, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Instances reachable from one instance across a link type — the graph traversal (e.g. a
         * patient's encounters). Resolves the link direction, reads the join value off the source
         * instance, then queries the other side.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @param primaryKey the {@code primary_key} path parameter
         * @param linkTypeId the {@code link_type_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<InstancePage>> retrieveObjectTypeInstanceLink(
                final UUID organizationId,
                final UUID objectTypeId,
                final String primaryKey,
                final UUID linkTypeId) {
            return retrieveObjectTypeInstanceLink(
                    organizationId,
                    objectTypeId,
                    primaryKey,
                    linkTypeId,
                    OntologyRetrieveObjectTypeInstanceLinkOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Instances reachable from one instance across a link type — the graph traversal (e.g. a
         * patient's encounters). Resolves the link direction, reads the join value off the source
         * instance, then queries the other side.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @param primaryKey the {@code primary_key} path parameter
         * @param linkTypeId the {@code link_type_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<InstancePage>> retrieveObjectTypeInstanceLink(
                final UUID organizationId,
                final UUID objectTypeId,
                final String primaryKey,
                final UUID linkTypeId,
                final OntologyRetrieveObjectTypeInstanceLinkOptions options) {
            return retrieveObjectTypeInstanceLink(
                    organizationId,
                    objectTypeId,
                    primaryKey,
                    linkTypeId,
                    options,
                    RequestOptions.none());
        }

        /**
         * Instances reachable from one instance across a link type — the graph traversal (e.g. a
         * patient's encounters). Resolves the link direction, reads the join value off the source
         * instance, then queries the other side.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @param primaryKey the {@code primary_key} path parameter
         * @param linkTypeId the {@code link_type_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<InstancePage>> retrieveObjectTypeInstanceLink(
                final UUID organizationId,
                final UUID objectTypeId,
                final String primaryKey,
                final UUID linkTypeId,
                final RequestOptions requestOptions) {
            return retrieveObjectTypeInstanceLink(
                    organizationId,
                    objectTypeId,
                    primaryKey,
                    linkTypeId,
                    OntologyRetrieveObjectTypeInstanceLinkOptions.none(),
                    requestOptions);
        }

        /**
         * Instances reachable from one instance across a link type — the graph traversal (e.g. a
         * patient's encounters). Resolves the link direction, reads the join value off the source
         * instance, then queries the other side.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @param primaryKey the {@code primary_key} path parameter
         * @param linkTypeId the {@code link_type_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<InstancePage>> retrieveObjectTypeInstanceLink(
                final UUID organizationId,
                final UUID objectTypeId,
                final String primaryKey,
                final UUID linkTypeId,
                final OntologyRetrieveObjectTypeInstanceLinkOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveObjectTypeInstanceLink(
                            organizationId,
                            objectTypeId,
                            primaryKey,
                            linkTypeId,
                            options,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/properties}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @param createPropertyDefinitionRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PropertyDefinition>> createObjectTypeProperty(
                final UUID organizationId,
                final UUID objectTypeId,
                final CreatePropertyDefinitionRequest createPropertyDefinitionRequest) {
            return createObjectTypeProperty(
                    organizationId,
                    objectTypeId,
                    createPropertyDefinitionRequest,
                    RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/properties}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @param createPropertyDefinitionRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PropertyDefinition>> createObjectTypeProperty(
                final UUID organizationId,
                final UUID objectTypeId,
                final CreatePropertyDefinitionRequest createPropertyDefinitionRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateObjectTypeProperty(
                            organizationId,
                            objectTypeId,
                            createPropertyDefinitionRequest,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/orgs/{organization_id}/ontology/properties/{property_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param propertyId the {@code property_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteProperty(
                final UUID organizationId, final UUID propertyId) {
            return deleteProperty(organizationId, propertyId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/orgs/{organization_id}/ontology/properties/{property_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param propertyId the {@code property_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteProperty(
                final UUID organizationId,
                final UUID propertyId,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteProperty(organizationId, propertyId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PATCH /api/v1/orgs/{organization_id}/ontology/properties/{property_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param propertyId the {@code property_id} path parameter
         * @param updatePropertyDefinitionRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PropertyDefinition>> updateProperty(
                final UUID organizationId,
                final UUID propertyId,
                final UpdatePropertyDefinitionRequest updatePropertyDefinitionRequest) {
            return updateProperty(
                    organizationId,
                    propertyId,
                    updatePropertyDefinitionRequest,
                    RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/orgs/{organization_id}/ontology/properties/{property_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param propertyId the {@code property_id} path parameter
         * @param updatePropertyDefinitionRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PropertyDefinition>> updateProperty(
                final UUID organizationId,
                final UUID propertyId,
                final UpdatePropertyDefinitionRequest updatePropertyDefinitionRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateProperty(
                            organizationId,
                            propertyId,
                            updatePropertyDefinitionRequest,
                            requestOptions)
                    .sendRawAsync();
        }
    }
}
