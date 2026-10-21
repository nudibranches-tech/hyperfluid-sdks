// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.ActionResult;
import cloud.hyperfluid.models.ActionType;
import cloud.hyperfluid.models.CreateActionTypeRequest;
import cloud.hyperfluid.models.ExecuteActionRequest;
import cloud.hyperfluid.models.UpdateActionTypeRequest;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code ontology.action_types} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class OntologyActionTypes {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public OntologyActionTypes(HyperfluidHttpClient client) {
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
    public List<ActionType> list(final UUID organizationId) {
        return list(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/ontology/action-types}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<ActionType> list(final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeList(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<ActionType>> exchangeList(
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
    public ActionType create(
            final UUID organizationId, final CreateActionTypeRequest createActionTypeRequest) {
        return create(organizationId, createActionTypeRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/orgs/{organization_id}/ontology/action-types}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createActionTypeRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ActionType create(
            final UUID organizationId,
            final CreateActionTypeRequest createActionTypeRequest,
            final RequestOptions requestOptions) {
        return exchangeCreate(organizationId, createActionTypeRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ActionType> exchangeCreate(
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
    public ActionType retrieve(final UUID organizationId, final UUID actionTypeId) {
        return retrieve(organizationId, actionTypeId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param actionTypeId the {@code action_type_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ActionType retrieve(
            final UUID organizationId,
            final UUID actionTypeId,
            final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, actionTypeId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ActionType> exchangeRetrieve(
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
    public void delete(final UUID organizationId, final UUID actionTypeId) {
        delete(organizationId, actionTypeId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param actionTypeId the {@code action_type_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(
            final UUID organizationId,
            final UUID actionTypeId,
            final RequestOptions requestOptions) {
        exchangeDelete(organizationId, actionTypeId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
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
    public ActionType update(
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
     * @return the response body
     */
    public ActionType update(
            final UUID organizationId,
            final UUID actionTypeId,
            final UpdateActionTypeRequest updateActionTypeRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdate(organizationId, actionTypeId, updateActionTypeRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ActionType> exchangeUpdate(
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
    public ActionResult execute(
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
     * @return the response body
     */
    public ActionResult execute(
            final UUID organizationId,
            final UUID actionTypeId,
            final ExecuteActionRequest executeActionRequest,
            final RequestOptions requestOptions) {
        return exchangeExecute(organizationId, actionTypeId, executeActionRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ActionResult> exchangeExecute(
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

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/orgs/{organization_id}/ontology/action-types}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<ActionType>> list(final UUID organizationId) {
            return list(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/ontology/action-types}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<ActionType>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return OntologyActionTypes.this.exchangeList(organizationId, requestOptions).sendRaw();
        }

        /**
         * {@code POST /api/v1/orgs/{organization_id}/ontology/action-types}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createActionTypeRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<ActionType> create(
                final UUID organizationId, final CreateActionTypeRequest createActionTypeRequest) {
            return create(organizationId, createActionTypeRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/orgs/{organization_id}/ontology/action-types}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createActionTypeRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ActionType> create(
                final UUID organizationId,
                final CreateActionTypeRequest createActionTypeRequest,
                final RequestOptions requestOptions) {
            return OntologyActionTypes.this
                    .exchangeCreate(organizationId, createActionTypeRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param actionTypeId the {@code action_type_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ActionType> retrieve(
                final UUID organizationId, final UUID actionTypeId) {
            return retrieve(organizationId, actionTypeId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param actionTypeId the {@code action_type_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ActionType> retrieve(
                final UUID organizationId,
                final UUID actionTypeId,
                final RequestOptions requestOptions) {
            return OntologyActionTypes.this
                    .exchangeRetrieve(organizationId, actionTypeId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param actionTypeId the {@code action_type_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(final UUID organizationId, final UUID actionTypeId) {
            return delete(organizationId, actionTypeId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/orgs/{organization_id}/ontology/action-types/{action_type_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param actionTypeId the {@code action_type_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId,
                final UUID actionTypeId,
                final RequestOptions requestOptions) {
            return OntologyActionTypes.this
                    .exchangeDelete(organizationId, actionTypeId, requestOptions)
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
        public ApiResponse<ActionType> update(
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
         * @return the status, headers and body
         */
        public ApiResponse<ActionType> update(
                final UUID organizationId,
                final UUID actionTypeId,
                final UpdateActionTypeRequest updateActionTypeRequest,
                final RequestOptions requestOptions) {
            return OntologyActionTypes.this
                    .exchangeUpdate(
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
        public ApiResponse<ActionResult> execute(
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
         * @return the status, headers and body
         */
        public ApiResponse<ActionResult> execute(
                final UUID organizationId,
                final UUID actionTypeId,
                final ExecuteActionRequest executeActionRequest,
                final RequestOptions requestOptions) {
            return OntologyActionTypes.this
                    .exchangeExecute(
                            organizationId, actionTypeId, executeActionRequest, requestOptions)
                    .sendRaw();
        }
    }
}
