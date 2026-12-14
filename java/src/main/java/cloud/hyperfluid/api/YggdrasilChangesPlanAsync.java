// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.DraftEvent;
import cloud.hyperfluid.models.EditPlanRequest;
import cloud.hyperfluid.models.GeneratePlanRequest;
import cloud.hyperfluid.models.PlanView;
import cloud.hyperfluid.streaming.EventStream;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code yggdrasil.changes.plan} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class YggdrasilChangesPlanAsync {
    private final YggdrasilChangesPlan sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public YggdrasilChangesPlanAsync(YggdrasilChangesPlan sync) {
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
     * Edit the Plan: the next revision, with a new hash, so no approval of the old one counts. What
     * a machine derives (touched nodes, edges, data, approvals required) is put back as the Change
     * says it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param editPlanRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<PlanView> update(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final EditPlanRequest editPlanRequest) {
        return update(organizationId, harborId, changeId, editPlanRequest, RequestOptions.none());
    }

    /**
     * Edit the Plan: the next revision, with a new hash, so no approval of the old one counts. What
     * a machine derives (touched nodes, edges, data, approvals required) is put back as the Change
     * says it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param editPlanRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PlanView> update(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final EditPlanRequest editPlanRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(
                        organizationId, harborId, changeId, editPlanRequest, requestOptions)
                .sendAsync();
    }

    /**
     * Have the Plan of the Change written as it goes: a <code>task</code> event per Task, then
     * <code>done</code> with the stored Plan (derived parts, invariants), or <code>error</code>. A
     * Plan that fails an invariant is stored and shows it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param generatePlanRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<EventStream<DraftEvent>> create(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final GeneratePlanRequest generatePlanRequest) {
        return create(
                organizationId, harborId, changeId, generatePlanRequest, RequestOptions.none());
    }

    /**
     * Have the Plan of the Change written as it goes: a <code>task</code> event per Task, then
     * <code>done</code> with the stored Plan (derived parts, invariants), or <code>error</code>. A
     * Plan that fails an invariant is stored and shows it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param generatePlanRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<EventStream<DraftEvent>> create(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final GeneratePlanRequest generatePlanRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(
                        organizationId, harborId, changeId, generatePlanRequest, requestOptions)
                .sendAsync();
    }

    /**
     * Keep the plan: a stale Plan is kept over the items that moved, as a person's revision.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<PlanView> keep(
            final UUID organizationId, final UUID harborId, final UUID changeId) {
        return keep(organizationId, harborId, changeId, RequestOptions.none());
    }

    /**
     * Keep the plan: a stale Plan is kept over the items that moved, as a person's revision.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PlanView> keep(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        return sync.exchangeKeep(organizationId, harborId, changeId, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Edit the Plan: the next revision, with a new hash, so no approval of the old one counts.
         * What a machine derives (touched nodes, edges, data, approvals required) is put back as
         * the Change says it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param editPlanRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PlanView>> update(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final EditPlanRequest editPlanRequest) {
            return update(
                    organizationId, harborId, changeId, editPlanRequest, RequestOptions.none());
        }

        /**
         * Edit the Plan: the next revision, with a new hash, so no approval of the old one counts.
         * What a machine derives (touched nodes, edges, data, approvals required) is put back as
         * the Change says it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param editPlanRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PlanView>> update(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final EditPlanRequest editPlanRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(
                            organizationId, harborId, changeId, editPlanRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Have the Plan of the Change written as it goes: a <code>task</code> event per Task, then
         * <code>done</code> with the stored Plan (derived parts, invariants), or <code>error</code>
         * . A Plan that fails an invariant is stored and shows it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param generatePlanRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EventStream<DraftEvent>>> create(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final GeneratePlanRequest generatePlanRequest) {
            return create(
                    organizationId, harborId, changeId, generatePlanRequest, RequestOptions.none());
        }

        /**
         * Have the Plan of the Change written as it goes: a <code>task</code> event per Task, then
         * <code>done</code> with the stored Plan (derived parts, invariants), or <code>error</code>
         * . A Plan that fails an invariant is stored and shows it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param generatePlanRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EventStream<DraftEvent>>> create(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final GeneratePlanRequest generatePlanRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(
                            organizationId, harborId, changeId, generatePlanRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Keep the plan: a stale Plan is kept over the items that moved, as a person's revision.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PlanView>> keep(
                final UUID organizationId, final UUID harborId, final UUID changeId) {
            return keep(organizationId, harborId, changeId, RequestOptions.none());
        }

        /**
         * Keep the plan: a stale Plan is kept over the items that moved, as a person's revision.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PlanView>> keep(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final RequestOptions requestOptions) {
            return sync.exchangeKeep(organizationId, harborId, changeId, requestOptions)
                    .sendRawAsync();
        }
    }
}
