// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.AppliedProposal;
import cloud.hyperfluid.models.ApplyOntologyProposalRequest;
import cloud.hyperfluid.models.AssistantAnswer;
import cloud.hyperfluid.models.AssistantRequest;
import cloud.hyperfluid.models.GenerateOntologyRequest;
import cloud.hyperfluid.models.OntologyProposal;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code ontology} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Ontology {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final OntologyActionTypes actionTypes;

    private final OntologyLinkTypes linkTypes;

    private final OntologyObjectTypes objectTypes;

    private final OntologyProperties properties;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Ontology(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.actionTypes = new OntologyActionTypes(client);

        this.linkTypes = new OntologyLinkTypes(client);

        this.objectTypes = new OntologyObjectTypes(client);

        this.properties = new OntologyProperties(client);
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
     * The {@code action_types} operations.
     *
     * @return the operations
     */
    public OntologyActionTypes actionTypes() {
        return actionTypes;
    }

    /**
     * The {@code link_types} operations.
     *
     * @return the operations
     */
    public OntologyLinkTypes linkTypes() {
        return linkTypes;
    }

    /**
     * The {@code object_types} operations.
     *
     * @return the operations
     */
    public OntologyObjectTypes objectTypes() {
        return objectTypes;
    }

    /**
     * The {@code properties} operations.
     *
     * @return the operations
     */
    public OntologyProperties properties() {
        return properties;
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

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code action_types} operations.
         *
         * @return the operations
         */
        public OntologyActionTypes.WithRawResponse actionTypes() {
            return Ontology.this.actionTypes.withRawResponse();
        }

        /**
         * The {@code link_types} operations.
         *
         * @return the operations
         */
        public OntologyLinkTypes.WithRawResponse linkTypes() {
            return Ontology.this.linkTypes.withRawResponse();
        }

        /**
         * The {@code object_types} operations.
         *
         * @return the operations
         */
        public OntologyObjectTypes.WithRawResponse objectTypes() {
            return Ontology.this.objectTypes.withRawResponse();
        }

        /**
         * The {@code properties} operations.
         *
         * @return the operations
         */
        public OntologyProperties.WithRawResponse properties() {
            return Ontology.this.properties.withRawResponse();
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
    }
}
