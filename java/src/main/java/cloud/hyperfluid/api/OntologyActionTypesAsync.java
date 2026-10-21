// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ActionResult;
import cloud.hyperfluid.models.ActionType;
import cloud.hyperfluid.models.CreateActionTypeRequest;
import cloud.hyperfluid.models.ExecuteActionRequest;
import cloud.hyperfluid.models.UpdateActionTypeRequest;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code ontology.action_types} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class OntologyActionTypesAsync {
    private final OntologyActionTypes sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public OntologyActionTypesAsync(OntologyActionTypes sync) {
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
    public CompletableFuture<List<ActionType>> list(final UUID organizationId) {
        return list(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/ontology/action-types}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<ActionType>> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/orgs/{organization_id}/ontology/action-types}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createActionTypeRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<ActionType> create(
            final UUID organizationId, final CreateActionTypeRequest createActionTypeRequest) {
        return create(organizationId, createActionTypeRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/orgs/{organization_id}/ontology/action-types}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createActionTypeRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ActionType> create(
            final UUID organizationId,
            final CreateActionTypeRequest createActionTypeRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(organizationId, createActionTypeRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param actionTypeId the {@code action_type_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ActionType> retrieve(
            final UUID organizationId, final UUID actionTypeId) {
        return retrieve(organizationId, actionTypeId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param actionTypeId the {@code action_type_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ActionType> retrieve(
            final UUID organizationId,
            final UUID actionTypeId,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, actionTypeId, requestOptions).sendAsync();
    }

    /**
     * {@code DELETE /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param actionTypeId the {@code action_type_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(final UUID organizationId, final UUID actionTypeId) {
        return delete(organizationId, actionTypeId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param actionTypeId the {@code action_type_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId,
            final UUID actionTypeId,
            final RequestOptions requestOptions) {
        return sync.exchangeDelete(organizationId, actionTypeId, requestOptions).sendAsync();
    }

    /**
     * {@code PATCH /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param actionTypeId the {@code action_type_id} path parameter
     * @param updateActionTypeRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<ActionType> update(
            final UUID organizationId,
            final UUID actionTypeId,
            final UpdateActionTypeRequest updateActionTypeRequest) {
        return update(organizationId, actionTypeId, updateActionTypeRequest, RequestOptions.none());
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
    public CompletableFuture<ActionType> update(
            final UUID organizationId,
            final UUID actionTypeId,
            final UpdateActionTypeRequest updateActionTypeRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(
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
    public CompletableFuture<ActionResult> execute(
            final UUID organizationId,
            final UUID actionTypeId,
            final ExecuteActionRequest executeActionRequest) {
        return execute(organizationId, actionTypeId, executeActionRequest, RequestOptions.none());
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
    public CompletableFuture<ActionResult> execute(
            final UUID organizationId,
            final UUID actionTypeId,
            final ExecuteActionRequest executeActionRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeExecute(
                        organizationId, actionTypeId, executeActionRequest, requestOptions)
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
        public CompletableFuture<ApiResponse<List<ActionType>>> list(final UUID organizationId) {
            return list(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/ontology/action-types}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ActionType>>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/orgs/{organization_id}/ontology/action-types}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createActionTypeRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ActionType>> create(
                final UUID organizationId, final CreateActionTypeRequest createActionTypeRequest) {
            return create(organizationId, createActionTypeRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/orgs/{organization_id}/ontology/action-types}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createActionTypeRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ActionType>> create(
                final UUID organizationId,
                final CreateActionTypeRequest createActionTypeRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(organizationId, createActionTypeRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param actionTypeId the {@code action_type_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ActionType>> retrieve(
                final UUID organizationId, final UUID actionTypeId) {
            return retrieve(organizationId, actionTypeId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param actionTypeId the {@code action_type_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ActionType>> retrieve(
                final UUID organizationId,
                final UUID actionTypeId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, actionTypeId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param actionTypeId the {@code action_type_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId, final UUID actionTypeId) {
            return delete(organizationId, actionTypeId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param actionTypeId the {@code action_type_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId,
                final UUID actionTypeId,
                final RequestOptions requestOptions) {
            return sync.exchangeDelete(organizationId, actionTypeId, requestOptions).sendRawAsync();
        }

        /**
         * {@code PATCH /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param actionTypeId the {@code action_type_id} path parameter
         * @param updateActionTypeRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ActionType>> update(
                final UUID organizationId,
                final UUID actionTypeId,
                final UpdateActionTypeRequest updateActionTypeRequest) {
            return update(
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
        public CompletableFuture<ApiResponse<ActionType>> update(
                final UUID organizationId,
                final UUID actionTypeId,
                final UpdateActionTypeRequest updateActionTypeRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(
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
        public CompletableFuture<ApiResponse<ActionResult>> execute(
                final UUID organizationId,
                final UUID actionTypeId,
                final ExecuteActionRequest executeActionRequest) {
            return execute(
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
        public CompletableFuture<ApiResponse<ActionResult>> execute(
                final UUID organizationId,
                final UUID actionTypeId,
                final ExecuteActionRequest executeActionRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeExecute(
                            organizationId, actionTypeId, executeActionRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
