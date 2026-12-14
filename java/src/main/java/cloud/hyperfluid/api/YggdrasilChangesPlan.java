// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.DraftEvent;
import cloud.hyperfluid.models.EditPlanRequest;
import cloud.hyperfluid.models.GeneratePlanRequest;
import cloud.hyperfluid.models.PlanView;
import cloud.hyperfluid.streaming.EventStream;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code yggdrasil.changes.plan} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class YggdrasilChangesPlan {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public YggdrasilChangesPlan(HyperfluidHttpClient client) {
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
     * Edit the Plan: the next revision, with a new hash, so no approval of the old one counts. What
     * a machine derives (touched nodes, edges, data, approvals required) is put back as the Change
     * says it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param editPlanRequest the request body
     * @return the response body
     */
    public PlanView update(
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
     * @return the response body
     */
    public PlanView update(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final EditPlanRequest editPlanRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdate(organizationId, harborId, changeId, editPlanRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<PlanView> exchangeUpdate(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final EditPlanRequest editPlanRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(changeId, "change_id");
        Objects.requireNonNull(editPlanRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("yggdrasil/changes")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "change_id",
                                        Utils.encodePathParam(
                                                "change_id", changeId, "simple", false)))
                        .addPathSegments("plan")
                        .build();
        return client.call("PUT", url)
                .json(editPlanRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "403",
                        "404",
                        "409",
                        "422",
                        "502")
                .options(requestOptions)
                .returning(PlanView.class);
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
     * @return the response body
     */
    public EventStream<DraftEvent> create(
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
     * @return the response body
     */
    public EventStream<DraftEvent> create(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final GeneratePlanRequest generatePlanRequest,
            final RequestOptions requestOptions) {
        return exchangeCreate(
                        organizationId, harborId, changeId, generatePlanRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<EventStream<DraftEvent>> exchangeCreate(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final GeneratePlanRequest generatePlanRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(changeId, "change_id");
        Objects.requireNonNull(generatePlanRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("yggdrasil/changes")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "change_id",
                                        Utils.encodePathParam(
                                                "change_id", changeId, "simple", false)))
                        .addPathSegments("plan")
                        .build();
        return client.call("POST", url)
                .json(generatePlanRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "429")
                .options(requestOptions)
                .returningEvents(DraftEvent.class);
    }

    /**
     * Keep the plan: a stale Plan is kept over the items that moved, as a person's revision.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @return the response body
     */
    public PlanView keep(final UUID organizationId, final UUID harborId, final UUID changeId) {
        return keep(organizationId, harborId, changeId, RequestOptions.none());
    }

    /**
     * Keep the plan: a stale Plan is kept over the items that moved, as a person's revision.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public PlanView keep(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        return exchangeKeep(organizationId, harborId, changeId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<PlanView> exchangeKeep(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(changeId, "change_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("yggdrasil/changes")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "change_id",
                                        Utils.encodePathParam(
                                                "change_id", changeId, "simple", false)))
                        .addPathSegments("plan/keep")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(PlanView.class);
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
         * @return the status, headers and body
         */
        public ApiResponse<PlanView> update(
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
         * @return the status, headers and body
         */
        public ApiResponse<PlanView> update(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final EditPlanRequest editPlanRequest,
                final RequestOptions requestOptions) {
            return YggdrasilChangesPlan.this
                    .exchangeUpdate(
                            organizationId, harborId, changeId, editPlanRequest, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<EventStream<DraftEvent>> create(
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
         * @return the status, headers and body
         */
        public ApiResponse<EventStream<DraftEvent>> create(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final GeneratePlanRequest generatePlanRequest,
                final RequestOptions requestOptions) {
            return YggdrasilChangesPlan.this
                    .exchangeCreate(
                            organizationId, harborId, changeId, generatePlanRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * Keep the plan: a stale Plan is kept over the items that moved, as a person's revision.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<PlanView> keep(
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
         * @return the status, headers and body
         */
        public ApiResponse<PlanView> keep(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final RequestOptions requestOptions) {
            return YggdrasilChangesPlan.this
                    .exchangeKeep(organizationId, harborId, changeId, requestOptions)
                    .sendRaw();
        }
    }
}
