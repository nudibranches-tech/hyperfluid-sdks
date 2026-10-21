// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AppliedProposal;
import cloud.hyperfluid.models.ApplyOntologyProposalRequest;
import cloud.hyperfluid.models.AssistantAnswer;
import cloud.hyperfluid.models.AssistantRequest;
import cloud.hyperfluid.models.GenerateOntologyRequest;
import cloud.hyperfluid.models.OntologyProposal;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code ontology} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class OntologyAsync {
    private final Ontology sync;
    private final WithRawResponse withRawResponse;

    private final OntologyActionTypesAsync actionTypes;

    private final OntologyLinkTypesAsync linkTypes;

    private final OntologyObjectTypesAsync objectTypes;

    private final OntologyPropertiesAsync properties;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public OntologyAsync(Ontology sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.actionTypes = new OntologyActionTypesAsync(sync.actionTypes());

        this.linkTypes = new OntologyLinkTypesAsync(sync.linkTypes());

        this.objectTypes = new OntologyObjectTypesAsync(sync.objectTypes());

        this.properties = new OntologyPropertiesAsync(sync.properties());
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
    public OntologyActionTypesAsync actionTypes() {
        return actionTypes;
    }

    /**
     * The {@code link_types} operations.
     *
     * @return the operations
     */
    public OntologyLinkTypesAsync linkTypes() {
        return linkTypes;
    }

    /**
     * The {@code object_types} operations.
     *
     * @return the operations
     */
    public OntologyObjectTypesAsync objectTypes() {
        return objectTypes;
    }

    /**
     * The {@code properties} operations.
     *
     * @return the operations
     */
    public OntologyPropertiesAsync properties() {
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

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code action_types} operations.
         *
         * @return the operations
         */
        public OntologyActionTypesAsync.WithRawResponse actionTypes() {
            return OntologyAsync.this.actionTypes.withRawResponse();
        }

        /**
         * The {@code link_types} operations.
         *
         * @return the operations
         */
        public OntologyLinkTypesAsync.WithRawResponse linkTypes() {
            return OntologyAsync.this.linkTypes.withRawResponse();
        }

        /**
         * The {@code object_types} operations.
         *
         * @return the operations
         */
        public OntologyObjectTypesAsync.WithRawResponse objectTypes() {
            return OntologyAsync.this.objectTypes.withRawResponse();
        }

        /**
         * The {@code properties} operations.
         *
         * @return the operations
         */
        public OntologyPropertiesAsync.WithRawResponse properties() {
            return OntologyAsync.this.properties.withRawResponse();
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
    }
}
