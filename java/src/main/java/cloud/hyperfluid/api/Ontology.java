// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.Page;
import cloud.hyperfluid.Paginator;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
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

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code ontology} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Ontology {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Ontology(HyperfluidHttpClient client) {
        this.client = client;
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
     * @return the response body
     */
    public List<ActionType> listActionTypes(final UUID organizationId) {
        return listActionTypes(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/ontology/action-types}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<ActionType> listActionTypes(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeListActionTypes(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<ActionType>> exchangeListActionTypes(
            final UUID organizationId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/orgs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("ontology/action-types")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<ActionType>>() {});
    }

    /**
     * {@code POST /api/v1/orgs/{organization_id}/ontology/action-types}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createActionTypeRequest the request body
     * @return the response body
     */
    public ActionType createActionType(
            final UUID organizationId, final CreateActionTypeRequest createActionTypeRequest) {
        return createActionType(organizationId, createActionTypeRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/orgs/{organization_id}/ontology/action-types}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createActionTypeRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ActionType createActionType(
            final UUID organizationId,
            final CreateActionTypeRequest createActionTypeRequest,
            final RequestOptions requestOptions) {
        return exchangeCreateActionType(organizationId, createActionTypeRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ActionType> exchangeCreateActionType(
            final UUID organizationId,
            final CreateActionTypeRequest createActionTypeRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(createActionTypeRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/orgs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("ontology/action-types")
                        .build();
        return client.call("POST", url)
                .json(createActionTypeRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returning(ActionType.class);
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param actionTypeId the {@code action_type_id} path parameter
     * @return the response body
     */
    public ActionType retrieveActionType(final UUID organizationId, final UUID actionTypeId) {
        return retrieveActionType(organizationId, actionTypeId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param actionTypeId the {@code action_type_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ActionType retrieveActionType(
            final UUID organizationId,
            final UUID actionTypeId,
            final RequestOptions requestOptions) {
        return exchangeRetrieveActionType(organizationId, actionTypeId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ActionType> exchangeRetrieveActionType(
            final UUID organizationId,
            final UUID actionTypeId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(actionTypeId, "action_type_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/orgs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("ontology/action-types")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "action_type_id",
                                        Utils.encodePathParam(
                                                "action_type_id", actionTypeId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(ActionType.class);
    }

    /**
     * {@code DELETE /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param actionTypeId the {@code action_type_id} path parameter
     */
    public void deleteActionType(final UUID organizationId, final UUID actionTypeId) {
        deleteActionType(organizationId, actionTypeId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param actionTypeId the {@code action_type_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteActionType(
            final UUID organizationId,
            final UUID actionTypeId,
            final RequestOptions requestOptions) {
        exchangeDeleteActionType(organizationId, actionTypeId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteActionType(
            final UUID organizationId,
            final UUID actionTypeId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(actionTypeId, "action_type_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/orgs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("ontology/action-types")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "action_type_id",
                                        Utils.encodePathParam(
                                                "action_type_id", actionTypeId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code PATCH /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param actionTypeId the {@code action_type_id} path parameter
     * @param updateActionTypeRequest the request body
     * @return the response body
     */
    public ActionType updateActionType(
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
     * @return the response body
     */
    public ActionType updateActionType(
            final UUID organizationId,
            final UUID actionTypeId,
            final UpdateActionTypeRequest updateActionTypeRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdateActionType(
                        organizationId, actionTypeId, updateActionTypeRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ActionType> exchangeUpdateActionType(
            final UUID organizationId,
            final UUID actionTypeId,
            final UpdateActionTypeRequest updateActionTypeRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(actionTypeId, "action_type_id");
        Objects.requireNonNull(updateActionTypeRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/orgs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("ontology/action-types")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "action_type_id",
                                        Utils.encodePathParam(
                                                "action_type_id", actionTypeId, "simple", false)))
                        .build();
        return client.call("PATCH", url)
                .json(updateActionTypeRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returning(ActionType.class);
    }

    /**
     * Execute an action type: build one constrained DML statement from the validated parameters and
     * run it through the caller's JWT.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param actionTypeId the {@code action_type_id} path parameter
     * @param executeActionRequest the request body
     * @return the response body
     */
    public ActionResult executeActionType(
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
     * @return the response body
     */
    public ActionResult executeActionType(
            final UUID organizationId,
            final UUID actionTypeId,
            final ExecuteActionRequest executeActionRequest,
            final RequestOptions requestOptions) {
        return exchangeExecuteActionType(
                        organizationId, actionTypeId, executeActionRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ActionResult> exchangeExecuteActionType(
            final UUID organizationId,
            final UUID actionTypeId,
            final ExecuteActionRequest executeActionRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(actionTypeId, "action_type_id");
        Objects.requireNonNull(executeActionRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/orgs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("ontology/action-types")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "action_type_id",
                                        Utils.encodePathParam(
                                                "action_type_id", actionTypeId, "simple", false)))
                        .addPathSegments("execute")
                        .build();
        return client.call("POST", url)
                .json(executeActionRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returning(ActionResult.class);
    }

    /**
     * One-click persist of a reviewed (possibly user-edited) proposal. Not idempotent in the HTTP
     * sense but idempotent-*ish* in effect: object types and link types that already exist (by
     * <code>api_name</code>) are skipped rather than erroring, so re-submitting after editing only
     * creates what's missing.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param applyOntologyProposalRequest the request body
     * @return the response body
     */
    public AppliedProposal apply(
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
     * @return the response body
     */
    public AppliedProposal apply(
            final UUID organizationId,
            final ApplyOntologyProposalRequest applyOntologyProposalRequest,
            final RequestOptions requestOptions) {
        return exchangeApply(organizationId, applyOntologyProposalRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<AppliedProposal> exchangeApply(
            final UUID organizationId,
            final ApplyOntologyProposalRequest applyOntologyProposalRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(applyOntologyProposalRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/orgs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("ontology/apply")
                        .build();
        return client.call("POST", url)
                .json(applyOntologyProposalRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403")
                .options(requestOptions)
                .returning(AppliedProposal.class);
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
     * @return the response body
     */
    public AssistantAnswer assistant(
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
     * @return the response body
     */
    public AssistantAnswer assistant(
            final UUID organizationId,
            final AssistantRequest assistantRequest,
            final RequestOptions requestOptions) {
        return exchangeAssistant(organizationId, assistantRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<AssistantAnswer> exchangeAssistant(
            final UUID organizationId,
            final AssistantRequest assistantRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(assistantRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/orgs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("ontology/assistant")
                        .build();
        return client.call("POST", url)
                .json(assistantRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500", "503")
                .options(requestOptions)
                .returning(AssistantAnswer.class);
    }

    /**
     * Data Dock schema in, semantic-model proposal out. The schema is fetched through <code>
     * tiny_query_service.get_schema</code> with the caller's own JWT — EXACTLY the grounding call
     * <code>generate_dashboard_widgets</code> makes — so generation can never see more of the dock
     * than the caller is themselves authorized to query.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param generateOntologyRequest the request body
     * @return the response body
     */
    public OntologyProposal generate(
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
     * @return the response body
     */
    public OntologyProposal generate(
            final UUID organizationId,
            final GenerateOntologyRequest generateOntologyRequest,
            final RequestOptions requestOptions) {
        return exchangeGenerate(organizationId, generateOntologyRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<OntologyProposal> exchangeGenerate(
            final UUID organizationId,
            final GenerateOntologyRequest generateOntologyRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(generateOntologyRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/orgs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("ontology/generate")
                        .build();
        return client.call("POST", url)
                .json(generateOntologyRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "500", "503")
                .options(requestOptions)
                .returning(OntologyProposal.class);
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/ontology/link-types}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public List<LinkType> listLinkTypes(final UUID organizationId) {
        return listLinkTypes(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/ontology/link-types}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<LinkType> listLinkTypes(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeListLinkTypes(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<LinkType>> exchangeListLinkTypes(
            final UUID organizationId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/orgs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("ontology/link-types")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<LinkType>>() {});
    }

    /**
     * {@code POST /api/v1/orgs/{organization_id}/ontology/link-types}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createLinkTypeRequest the request body
     * @return the response body
     */
    public LinkType createLinkType(
            final UUID organizationId, final CreateLinkTypeRequest createLinkTypeRequest) {
        return createLinkType(organizationId, createLinkTypeRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/orgs/{organization_id}/ontology/link-types}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createLinkTypeRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public LinkType createLinkType(
            final UUID organizationId,
            final CreateLinkTypeRequest createLinkTypeRequest,
            final RequestOptions requestOptions) {
        return exchangeCreateLinkType(organizationId, createLinkTypeRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<LinkType> exchangeCreateLinkType(
            final UUID organizationId,
            final CreateLinkTypeRequest createLinkTypeRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(createLinkTypeRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/orgs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("ontology/link-types")
                        .build();
        return client.call("POST", url)
                .json(createLinkTypeRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returning(LinkType.class);
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param linkTypeId the {@code link_type_id} path parameter
     * @return the response body
     */
    public LinkType retrieveLinkType(final UUID organizationId, final UUID linkTypeId) {
        return retrieveLinkType(organizationId, linkTypeId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param linkTypeId the {@code link_type_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public LinkType retrieveLinkType(
            final UUID organizationId, final UUID linkTypeId, final RequestOptions requestOptions) {
        return exchangeRetrieveLinkType(organizationId, linkTypeId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<LinkType> exchangeRetrieveLinkType(
            final UUID organizationId, final UUID linkTypeId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(linkTypeId, "link_type_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/orgs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("ontology/link-types")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "link_type_id",
                                        Utils.encodePathParam(
                                                "link_type_id", linkTypeId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(LinkType.class);
    }

    /**
     * {@code DELETE /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param linkTypeId the {@code link_type_id} path parameter
     */
    public void deleteLinkType(final UUID organizationId, final UUID linkTypeId) {
        deleteLinkType(organizationId, linkTypeId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param linkTypeId the {@code link_type_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteLinkType(
            final UUID organizationId, final UUID linkTypeId, final RequestOptions requestOptions) {
        exchangeDeleteLinkType(organizationId, linkTypeId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteLinkType(
            final UUID organizationId, final UUID linkTypeId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(linkTypeId, "link_type_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/orgs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("ontology/link-types")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "link_type_id",
                                        Utils.encodePathParam(
                                                "link_type_id", linkTypeId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code PATCH /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param linkTypeId the {@code link_type_id} path parameter
     * @param updateLinkTypeRequest the request body
     * @return the response body
     */
    public LinkType updateLinkType(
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
     * @return the response body
     */
    public LinkType updateLinkType(
            final UUID organizationId,
            final UUID linkTypeId,
            final UpdateLinkTypeRequest updateLinkTypeRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdateLinkType(
                        organizationId, linkTypeId, updateLinkTypeRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<LinkType> exchangeUpdateLinkType(
            final UUID organizationId,
            final UUID linkTypeId,
            final UpdateLinkTypeRequest updateLinkTypeRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(linkTypeId, "link_type_id");
        Objects.requireNonNull(updateLinkTypeRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/orgs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("ontology/link-types")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "link_type_id",
                                        Utils.encodePathParam(
                                                "link_type_id", linkTypeId, "simple", false)))
                        .build();
        return client.call("PATCH", url)
                .json(updateLinkTypeRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returning(LinkType.class);
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/ontology/object-types}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public List<ObjectType> listObjectTypes(final UUID organizationId) {
        return listObjectTypes(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/ontology/object-types}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<ObjectType> listObjectTypes(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeListObjectTypes(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<ObjectType>> exchangeListObjectTypes(
            final UUID organizationId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/orgs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("ontology/object-types")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<ObjectType>>() {});
    }

    /**
     * {@code POST /api/v1/orgs/{organization_id}/ontology/object-types}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createObjectTypeRequest the request body
     * @return the response body
     */
    public ObjectType createObjectType(
            final UUID organizationId, final CreateObjectTypeRequest createObjectTypeRequest) {
        return createObjectType(organizationId, createObjectTypeRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/orgs/{organization_id}/ontology/object-types}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createObjectTypeRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ObjectType createObjectType(
            final UUID organizationId,
            final CreateObjectTypeRequest createObjectTypeRequest,
            final RequestOptions requestOptions) {
        return exchangeCreateObjectType(organizationId, createObjectTypeRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ObjectType> exchangeCreateObjectType(
            final UUID organizationId,
            final CreateObjectTypeRequest createObjectTypeRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(createObjectTypeRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/orgs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("ontology/object-types")
                        .build();
        return client.call("POST", url)
                .json(createObjectTypeRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "409")
                .options(requestOptions)
                .returning(ObjectType.class);
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @return the response body
     */
    public ObjectTypeWithProperties retrieveObjectType(
            final UUID organizationId, final UUID objectTypeId) {
        return retrieveObjectType(organizationId, objectTypeId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ObjectTypeWithProperties retrieveObjectType(
            final UUID organizationId,
            final UUID objectTypeId,
            final RequestOptions requestOptions) {
        return exchangeRetrieveObjectType(organizationId, objectTypeId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ObjectTypeWithProperties> exchangeRetrieveObjectType(
            final UUID organizationId,
            final UUID objectTypeId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(objectTypeId, "object_type_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/orgs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("ontology/object-types")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "object_type_id",
                                        Utils.encodePathParam(
                                                "object_type_id", objectTypeId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(ObjectTypeWithProperties.class);
    }

    /**
     * {@code DELETE /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     */
    public void deleteObjectType(final UUID organizationId, final UUID objectTypeId) {
        deleteObjectType(organizationId, objectTypeId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteObjectType(
            final UUID organizationId,
            final UUID objectTypeId,
            final RequestOptions requestOptions) {
        exchangeDeleteObjectType(organizationId, objectTypeId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteObjectType(
            final UUID organizationId,
            final UUID objectTypeId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(objectTypeId, "object_type_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/orgs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("ontology/object-types")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "object_type_id",
                                        Utils.encodePathParam(
                                                "object_type_id", objectTypeId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code PATCH /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @param updateObjectTypeRequest the request body
     * @return the response body
     */
    public ObjectType updateObjectType(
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
     * @return the response body
     */
    public ObjectType updateObjectType(
            final UUID organizationId,
            final UUID objectTypeId,
            final UpdateObjectTypeRequest updateObjectTypeRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdateObjectType(
                        organizationId, objectTypeId, updateObjectTypeRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ObjectType> exchangeUpdateObjectType(
            final UUID organizationId,
            final UUID objectTypeId,
            final UpdateObjectTypeRequest updateObjectTypeRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(objectTypeId, "object_type_id");
        Objects.requireNonNull(updateObjectTypeRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/orgs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("ontology/object-types")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "object_type_id",
                                        Utils.encodePathParam(
                                                "object_type_id", objectTypeId, "simple", false)))
                        .build();
        return client.call("PATCH", url)
                .json(updateObjectTypeRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(ObjectType.class);
    }

    /**
     * A page of an object type's instances (real rows of its backing table).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @return the response body
     */
    public InstancePage listObjectTypeInstances(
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
     * @return the response body
     */
    public InstancePage listObjectTypeInstances(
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
     * @return the response body
     */
    public InstancePage listObjectTypeInstances(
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
     * @return the response body
     */
    public InstancePage listObjectTypeInstances(
            final UUID organizationId,
            final UUID objectTypeId,
            final OntologyListObjectTypeInstancesOptions options,
            final RequestOptions requestOptions) {
        return exchangeListObjectTypeInstances(
                        organizationId, objectTypeId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<InstancePage> exchangeListObjectTypeInstances(
            final UUID organizationId,
            final UUID objectTypeId,
            final OntologyListObjectTypeInstancesOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(objectTypeId, "object_type_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/orgs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("ontology/object-types")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "object_type_id",
                                        Utils.encodePathParam(
                                                "object_type_id", objectTypeId, "simple", false)))
                        .addPathSegments("instances");
        Long value1 = options.limit().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value1));
        }
        Long value2 = options.offset().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("offset", Utils.serializeQueryParam(value2));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returning(InstancePage.class);
    }

    /**
     * Iterates over every item of {@link #listObjectTypeInstances}, fetching further pages on
     * demand.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @return every item, across pages
     */
    public Paginator<ObjectInstance> listObjectTypeInstancesIter(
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
    public Paginator<ObjectInstance> listObjectTypeInstancesIter(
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
    public Paginator<ObjectInstance> listObjectTypeInstancesIter(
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
    public Paginator<ObjectInstance> listObjectTypeInstancesIter(
            final UUID organizationId,
            final UUID objectTypeId,
            final OntologyListObjectTypeInstancesOptions options,
            final RequestOptions requestOptions) {
        return new Paginator<>(
                () ->
                        pageOfListObjectTypeInstances(
                                organizationId, objectTypeId, options, requestOptions));
    }

    private Page<ObjectInstance> pageOfListObjectTypeInstances(
            final UUID organizationId,
            final UUID objectTypeId,
            final OntologyListObjectTypeInstancesOptions options,
            final RequestOptions requestOptions) {
        InstancePage response =
                listObjectTypeInstances(organizationId, objectTypeId, options, requestOptions);
        List<ObjectInstance> items = itemsOfListObjectTypeInstances(response);
        Long next = nextOfListObjectTypeInstances(response, items, options.offset().orElse(0L));
        return Page.of(
                items,
                next == null
                        ? null
                        : () ->
                                pageOfListObjectTypeInstances(
                                        organizationId,
                                        objectTypeId,
                                        options.toBuilder().offset(next).build(),
                                        requestOptions));
    }

    static List<ObjectInstance> itemsOfListObjectTypeInstances(InstancePage response) {
        return Utils.optional(response.instances()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static Long nextOfListObjectTypeInstances(
            InstancePage response, List<ObjectInstance> items, Long current) {
        if (items.isEmpty() || !Utils.optional(response.hasMore()).orElse(true)) {
            return null;
        }
        Long next = current + items.size();
        return next;
    }

    /**
     * One instance by its primary-key value.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @param primaryKey the {@code primary_key} path parameter
     * @return the response body
     */
    public ObjectInstance retrieveObjectTypeInstance(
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
     * @return the response body
     */
    public ObjectInstance retrieveObjectTypeInstance(
            final UUID organizationId,
            final UUID objectTypeId,
            final String primaryKey,
            final RequestOptions requestOptions) {
        return exchangeRetrieveObjectTypeInstance(
                        organizationId, objectTypeId, primaryKey, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ObjectInstance> exchangeRetrieveObjectTypeInstance(
            final UUID organizationId,
            final UUID objectTypeId,
            final String primaryKey,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(objectTypeId, "object_type_id");
        Objects.requireNonNull(primaryKey, "primary_key");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/orgs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("ontology/object-types")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "object_type_id",
                                        Utils.encodePathParam(
                                                "object_type_id", objectTypeId, "simple", false)))
                        .addPathSegments("instances")
                        .addPathSegment(Utils.pathSegment("primary_key", primaryKey))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returning(ObjectInstance.class);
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
     * @return the response body
     */
    public InstancePage retrieveObjectTypeInstanceLink(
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
     * @return the response body
     */
    public InstancePage retrieveObjectTypeInstanceLink(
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
     * @return the response body
     */
    public InstancePage retrieveObjectTypeInstanceLink(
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
     * @return the response body
     */
    public InstancePage retrieveObjectTypeInstanceLink(
            final UUID organizationId,
            final UUID objectTypeId,
            final String primaryKey,
            final UUID linkTypeId,
            final OntologyRetrieveObjectTypeInstanceLinkOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieveObjectTypeInstanceLink(
                        organizationId,
                        objectTypeId,
                        primaryKey,
                        linkTypeId,
                        options,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<InstancePage> exchangeRetrieveObjectTypeInstanceLink(
            final UUID organizationId,
            final UUID objectTypeId,
            final String primaryKey,
            final UUID linkTypeId,
            final OntologyRetrieveObjectTypeInstanceLinkOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(objectTypeId, "object_type_id");
        Objects.requireNonNull(primaryKey, "primary_key");
        Objects.requireNonNull(linkTypeId, "link_type_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/orgs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("ontology/object-types")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "object_type_id",
                                        Utils.encodePathParam(
                                                "object_type_id", objectTypeId, "simple", false)))
                        .addPathSegments("instances")
                        .addPathSegment(Utils.pathSegment("primary_key", primaryKey))
                        .addPathSegments("links")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "link_type_id",
                                        Utils.encodePathParam(
                                                "link_type_id", linkTypeId, "simple", false)));
        Long value1 = options.limit().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value1));
        }
        Long value2 = options.offset().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("offset", Utils.serializeQueryParam(value2));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returning(InstancePage.class);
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
    public Paginator<ObjectInstance> retrieveObjectTypeInstanceLinkIter(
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
    public Paginator<ObjectInstance> retrieveObjectTypeInstanceLinkIter(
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
    public Paginator<ObjectInstance> retrieveObjectTypeInstanceLinkIter(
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
    public Paginator<ObjectInstance> retrieveObjectTypeInstanceLinkIter(
            final UUID organizationId,
            final UUID objectTypeId,
            final String primaryKey,
            final UUID linkTypeId,
            final OntologyRetrieveObjectTypeInstanceLinkOptions options,
            final RequestOptions requestOptions) {
        return new Paginator<>(
                () ->
                        pageOfRetrieveObjectTypeInstanceLink(
                                organizationId,
                                objectTypeId,
                                primaryKey,
                                linkTypeId,
                                options,
                                requestOptions));
    }

    private Page<ObjectInstance> pageOfRetrieveObjectTypeInstanceLink(
            final UUID organizationId,
            final UUID objectTypeId,
            final String primaryKey,
            final UUID linkTypeId,
            final OntologyRetrieveObjectTypeInstanceLinkOptions options,
            final RequestOptions requestOptions) {
        InstancePage response =
                retrieveObjectTypeInstanceLink(
                        organizationId,
                        objectTypeId,
                        primaryKey,
                        linkTypeId,
                        options,
                        requestOptions);
        List<ObjectInstance> items = itemsOfRetrieveObjectTypeInstanceLink(response);
        Long next =
                nextOfRetrieveObjectTypeInstanceLink(response, items, options.offset().orElse(0L));
        return Page.of(
                items,
                next == null
                        ? null
                        : () ->
                                pageOfRetrieveObjectTypeInstanceLink(
                                        organizationId,
                                        objectTypeId,
                                        primaryKey,
                                        linkTypeId,
                                        options.toBuilder().offset(next).build(),
                                        requestOptions));
    }

    static List<ObjectInstance> itemsOfRetrieveObjectTypeInstanceLink(InstancePage response) {
        return Utils.optional(response.instances()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static Long nextOfRetrieveObjectTypeInstanceLink(
            InstancePage response, List<ObjectInstance> items, Long current) {
        if (items.isEmpty() || !Utils.optional(response.hasMore()).orElse(true)) {
            return null;
        }
        Long next = current + items.size();
        return next;
    }

    /**
     * {@code POST
     * /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/properties}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param objectTypeId the {@code object_type_id} path parameter
     * @param createPropertyDefinitionRequest the request body
     * @return the response body
     */
    public PropertyDefinition createObjectTypeProperty(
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
     * @return the response body
     */
    public PropertyDefinition createObjectTypeProperty(
            final UUID organizationId,
            final UUID objectTypeId,
            final CreatePropertyDefinitionRequest createPropertyDefinitionRequest,
            final RequestOptions requestOptions) {
        return exchangeCreateObjectTypeProperty(
                        organizationId,
                        objectTypeId,
                        createPropertyDefinitionRequest,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<PropertyDefinition> exchangeCreateObjectTypeProperty(
            final UUID organizationId,
            final UUID objectTypeId,
            final CreatePropertyDefinitionRequest createPropertyDefinitionRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(objectTypeId, "object_type_id");
        Objects.requireNonNull(createPropertyDefinitionRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/orgs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("ontology/object-types")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "object_type_id",
                                        Utils.encodePathParam(
                                                "object_type_id", objectTypeId, "simple", false)))
                        .addPathSegments("properties")
                        .build();
        return client.call("POST", url)
                .json(createPropertyDefinitionRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(PropertyDefinition.class);
    }

    /**
     * {@code DELETE /api/v1/orgs/{organization_id}/ontology/properties/{property_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param propertyId the {@code property_id} path parameter
     */
    public void deleteProperty(final UUID organizationId, final UUID propertyId) {
        deleteProperty(organizationId, propertyId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/orgs/{organization_id}/ontology/properties/{property_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param propertyId the {@code property_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteProperty(
            final UUID organizationId, final UUID propertyId, final RequestOptions requestOptions) {
        exchangeDeleteProperty(organizationId, propertyId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteProperty(
            final UUID organizationId, final UUID propertyId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(propertyId, "property_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/orgs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("ontology/properties")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "property_id",
                                        Utils.encodePathParam(
                                                "property_id", propertyId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code PATCH /api/v1/orgs/{organization_id}/ontology/properties/{property_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param propertyId the {@code property_id} path parameter
     * @param updatePropertyDefinitionRequest the request body
     * @return the response body
     */
    public PropertyDefinition updateProperty(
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
     * @return the response body
     */
    public PropertyDefinition updateProperty(
            final UUID organizationId,
            final UUID propertyId,
            final UpdatePropertyDefinitionRequest updatePropertyDefinitionRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdateProperty(
                        organizationId, propertyId, updatePropertyDefinitionRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<PropertyDefinition> exchangeUpdateProperty(
            final UUID organizationId,
            final UUID propertyId,
            final UpdatePropertyDefinitionRequest updatePropertyDefinitionRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(propertyId, "property_id");
        Objects.requireNonNull(updatePropertyDefinitionRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/orgs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("ontology/properties")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "property_id",
                                        Utils.encodePathParam(
                                                "property_id", propertyId, "simple", false)))
                        .build();
        return client.call("PATCH", url)
                .json(updatePropertyDefinitionRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(PropertyDefinition.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/orgs/{organization_id}/ontology/action-types}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<ActionType>> listActionTypes(final UUID organizationId) {
            return listActionTypes(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/ontology/action-types}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<ActionType>> listActionTypes(
                final UUID organizationId, final RequestOptions requestOptions) {
            return Ontology.this.exchangeListActionTypes(organizationId, requestOptions).sendRaw();
        }

        /**
         * {@code POST /api/v1/orgs/{organization_id}/ontology/action-types}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createActionTypeRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<ActionType> createActionType(
                final UUID organizationId, final CreateActionTypeRequest createActionTypeRequest) {
            return createActionType(organizationId, createActionTypeRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/orgs/{organization_id}/ontology/action-types}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createActionTypeRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ActionType> createActionType(
                final UUID organizationId,
                final CreateActionTypeRequest createActionTypeRequest,
                final RequestOptions requestOptions) {
            return Ontology.this
                    .exchangeCreateActionType(
                            organizationId, createActionTypeRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param actionTypeId the {@code action_type_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ActionType> retrieveActionType(
                final UUID organizationId, final UUID actionTypeId) {
            return retrieveActionType(organizationId, actionTypeId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param actionTypeId the {@code action_type_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ActionType> retrieveActionType(
                final UUID organizationId,
                final UUID actionTypeId,
                final RequestOptions requestOptions) {
            return Ontology.this
                    .exchangeRetrieveActionType(organizationId, actionTypeId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param actionTypeId the {@code action_type_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteActionType(
                final UUID organizationId, final UUID actionTypeId) {
            return deleteActionType(organizationId, actionTypeId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param actionTypeId the {@code action_type_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteActionType(
                final UUID organizationId,
                final UUID actionTypeId,
                final RequestOptions requestOptions) {
            return Ontology.this
                    .exchangeDeleteActionType(organizationId, actionTypeId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PATCH /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param actionTypeId the {@code action_type_id} path parameter
         * @param updateActionTypeRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<ActionType> updateActionType(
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
         * @return the status, headers and body
         */
        public ApiResponse<ActionType> updateActionType(
                final UUID organizationId,
                final UUID actionTypeId,
                final UpdateActionTypeRequest updateActionTypeRequest,
                final RequestOptions requestOptions) {
            return Ontology.this
                    .exchangeUpdateActionType(
                            organizationId, actionTypeId, updateActionTypeRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * Execute an action type: build one constrained DML statement from the validated parameters
         * and run it through the caller's JWT.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param actionTypeId the {@code action_type_id} path parameter
         * @param executeActionRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<ActionResult> executeActionType(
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
         * @return the status, headers and body
         */
        public ApiResponse<ActionResult> executeActionType(
                final UUID organizationId,
                final UUID actionTypeId,
                final ExecuteActionRequest executeActionRequest,
                final RequestOptions requestOptions) {
            return Ontology.this
                    .exchangeExecuteActionType(
                            organizationId, actionTypeId, executeActionRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * One-click persist of a reviewed (possibly user-edited) proposal. Not idempotent in the
         * HTTP sense but idempotent-*ish* in effect: object types and link types that already exist
         * (by <code>api_name</code>) are skipped rather than erroring, so re-submitting after
         * editing only creates what's missing.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param applyOntologyProposalRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<AppliedProposal> apply(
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
         * @return the status, headers and body
         */
        public ApiResponse<AppliedProposal> apply(
                final UUID organizationId,
                final ApplyOntologyProposalRequest applyOntologyProposalRequest,
                final RequestOptions requestOptions) {
            return Ontology.this
                    .exchangeApply(organizationId, applyOntologyProposalRequest, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<AssistantAnswer> assistant(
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
         * @return the status, headers and body
         */
        public ApiResponse<AssistantAnswer> assistant(
                final UUID organizationId,
                final AssistantRequest assistantRequest,
                final RequestOptions requestOptions) {
            return Ontology.this
                    .exchangeAssistant(organizationId, assistantRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * Data Dock schema in, semantic-model proposal out. The schema is fetched through <code>
         * tiny_query_service.get_schema</code> with the caller's own JWT — EXACTLY the grounding
         * call <code>generate_dashboard_widgets</code> makes — so generation can never see more of
         * the dock than the caller is themselves authorized to query.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param generateOntologyRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<OntologyProposal> generate(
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
         * @return the status, headers and body
         */
        public ApiResponse<OntologyProposal> generate(
                final UUID organizationId,
                final GenerateOntologyRequest generateOntologyRequest,
                final RequestOptions requestOptions) {
            return Ontology.this
                    .exchangeGenerate(organizationId, generateOntologyRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/ontology/link-types}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<LinkType>> listLinkTypes(final UUID organizationId) {
            return listLinkTypes(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/ontology/link-types}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<LinkType>> listLinkTypes(
                final UUID organizationId, final RequestOptions requestOptions) {
            return Ontology.this.exchangeListLinkTypes(organizationId, requestOptions).sendRaw();
        }

        /**
         * {@code POST /api/v1/orgs/{organization_id}/ontology/link-types}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createLinkTypeRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<LinkType> createLinkType(
                final UUID organizationId, final CreateLinkTypeRequest createLinkTypeRequest) {
            return createLinkType(organizationId, createLinkTypeRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/orgs/{organization_id}/ontology/link-types}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createLinkTypeRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<LinkType> createLinkType(
                final UUID organizationId,
                final CreateLinkTypeRequest createLinkTypeRequest,
                final RequestOptions requestOptions) {
            return Ontology.this
                    .exchangeCreateLinkType(organizationId, createLinkTypeRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param linkTypeId the {@code link_type_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<LinkType> retrieveLinkType(
                final UUID organizationId, final UUID linkTypeId) {
            return retrieveLinkType(organizationId, linkTypeId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param linkTypeId the {@code link_type_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<LinkType> retrieveLinkType(
                final UUID organizationId,
                final UUID linkTypeId,
                final RequestOptions requestOptions) {
            return Ontology.this
                    .exchangeRetrieveLinkType(organizationId, linkTypeId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param linkTypeId the {@code link_type_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteLinkType(final UUID organizationId, final UUID linkTypeId) {
            return deleteLinkType(organizationId, linkTypeId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param linkTypeId the {@code link_type_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteLinkType(
                final UUID organizationId,
                final UUID linkTypeId,
                final RequestOptions requestOptions) {
            return Ontology.this
                    .exchangeDeleteLinkType(organizationId, linkTypeId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PATCH /api/v1/orgs/{organization_id}/ontology/link-types/{link_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param linkTypeId the {@code link_type_id} path parameter
         * @param updateLinkTypeRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<LinkType> updateLinkType(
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
         * @return the status, headers and body
         */
        public ApiResponse<LinkType> updateLinkType(
                final UUID organizationId,
                final UUID linkTypeId,
                final UpdateLinkTypeRequest updateLinkTypeRequest,
                final RequestOptions requestOptions) {
            return Ontology.this
                    .exchangeUpdateLinkType(
                            organizationId, linkTypeId, updateLinkTypeRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/ontology/object-types}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<ObjectType>> listObjectTypes(final UUID organizationId) {
            return listObjectTypes(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/ontology/object-types}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<ObjectType>> listObjectTypes(
                final UUID organizationId, final RequestOptions requestOptions) {
            return Ontology.this.exchangeListObjectTypes(organizationId, requestOptions).sendRaw();
        }

        /**
         * {@code POST /api/v1/orgs/{organization_id}/ontology/object-types}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createObjectTypeRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<ObjectType> createObjectType(
                final UUID organizationId, final CreateObjectTypeRequest createObjectTypeRequest) {
            return createObjectType(organizationId, createObjectTypeRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/orgs/{organization_id}/ontology/object-types}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createObjectTypeRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ObjectType> createObjectType(
                final UUID organizationId,
                final CreateObjectTypeRequest createObjectTypeRequest,
                final RequestOptions requestOptions) {
            return Ontology.this
                    .exchangeCreateObjectType(
                            organizationId, createObjectTypeRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ObjectTypeWithProperties> retrieveObjectType(
                final UUID organizationId, final UUID objectTypeId) {
            return retrieveObjectType(organizationId, objectTypeId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ObjectTypeWithProperties> retrieveObjectType(
                final UUID organizationId,
                final UUID objectTypeId,
                final RequestOptions requestOptions) {
            return Ontology.this
                    .exchangeRetrieveObjectType(organizationId, objectTypeId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteObjectType(
                final UUID organizationId, final UUID objectTypeId) {
            return deleteObjectType(organizationId, objectTypeId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteObjectType(
                final UUID organizationId,
                final UUID objectTypeId,
                final RequestOptions requestOptions) {
            return Ontology.this
                    .exchangeDeleteObjectType(organizationId, objectTypeId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PATCH /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @param updateObjectTypeRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<ObjectType> updateObjectType(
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
         * @return the status, headers and body
         */
        public ApiResponse<ObjectType> updateObjectType(
                final UUID organizationId,
                final UUID objectTypeId,
                final UpdateObjectTypeRequest updateObjectTypeRequest,
                final RequestOptions requestOptions) {
            return Ontology.this
                    .exchangeUpdateObjectType(
                            organizationId, objectTypeId, updateObjectTypeRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * A page of an object type's instances (real rows of its backing table).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<InstancePage> listObjectTypeInstances(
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
         * @return the status, headers and body
         */
        public ApiResponse<InstancePage> listObjectTypeInstances(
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
         * @return the status, headers and body
         */
        public ApiResponse<InstancePage> listObjectTypeInstances(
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
         * @return the status, headers and body
         */
        public ApiResponse<InstancePage> listObjectTypeInstances(
                final UUID organizationId,
                final UUID objectTypeId,
                final OntologyListObjectTypeInstancesOptions options,
                final RequestOptions requestOptions) {
            return Ontology.this
                    .exchangeListObjectTypeInstances(
                            organizationId, objectTypeId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * One instance by its primary-key value.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @param primaryKey the {@code primary_key} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ObjectInstance> retrieveObjectTypeInstance(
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
         * @return the status, headers and body
         */
        public ApiResponse<ObjectInstance> retrieveObjectTypeInstance(
                final UUID organizationId,
                final UUID objectTypeId,
                final String primaryKey,
                final RequestOptions requestOptions) {
            return Ontology.this
                    .exchangeRetrieveObjectTypeInstance(
                            organizationId, objectTypeId, primaryKey, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<InstancePage> retrieveObjectTypeInstanceLink(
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
         * @return the status, headers and body
         */
        public ApiResponse<InstancePage> retrieveObjectTypeInstanceLink(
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
         * @return the status, headers and body
         */
        public ApiResponse<InstancePage> retrieveObjectTypeInstanceLink(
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
         * @return the status, headers and body
         */
        public ApiResponse<InstancePage> retrieveObjectTypeInstanceLink(
                final UUID organizationId,
                final UUID objectTypeId,
                final String primaryKey,
                final UUID linkTypeId,
                final OntologyRetrieveObjectTypeInstanceLinkOptions options,
                final RequestOptions requestOptions) {
            return Ontology.this
                    .exchangeRetrieveObjectTypeInstanceLink(
                            organizationId,
                            objectTypeId,
                            primaryKey,
                            linkTypeId,
                            options,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/orgs/{organization_id}/ontology/object-types/{object_type_id}/properties}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param objectTypeId the {@code object_type_id} path parameter
         * @param createPropertyDefinitionRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<PropertyDefinition> createObjectTypeProperty(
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
         * @return the status, headers and body
         */
        public ApiResponse<PropertyDefinition> createObjectTypeProperty(
                final UUID organizationId,
                final UUID objectTypeId,
                final CreatePropertyDefinitionRequest createPropertyDefinitionRequest,
                final RequestOptions requestOptions) {
            return Ontology.this
                    .exchangeCreateObjectTypeProperty(
                            organizationId,
                            objectTypeId,
                            createPropertyDefinitionRequest,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/orgs/{organization_id}/ontology/properties/{property_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param propertyId the {@code property_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteProperty(final UUID organizationId, final UUID propertyId) {
            return deleteProperty(organizationId, propertyId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/orgs/{organization_id}/ontology/properties/{property_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param propertyId the {@code property_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteProperty(
                final UUID organizationId,
                final UUID propertyId,
                final RequestOptions requestOptions) {
            return Ontology.this
                    .exchangeDeleteProperty(organizationId, propertyId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PATCH /api/v1/orgs/{organization_id}/ontology/properties/{property_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param propertyId the {@code property_id} path parameter
         * @param updatePropertyDefinitionRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<PropertyDefinition> updateProperty(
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
         * @return the status, headers and body
         */
        public ApiResponse<PropertyDefinition> updateProperty(
                final UUID organizationId,
                final UUID propertyId,
                final UpdatePropertyDefinitionRequest updatePropertyDefinitionRequest,
                final RequestOptions requestOptions) {
            return Ontology.this
                    .exchangeUpdateProperty(
                            organizationId,
                            propertyId,
                            updatePropertyDefinitionRequest,
                            requestOptions)
                    .sendRaw();
        }
    }
}
