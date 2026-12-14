// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.ChangeView;
import cloud.hyperfluid.models.DropProposalRequest;
import cloud.hyperfluid.models.InstructionResult;
import cloud.hyperfluid.models.KeepProposalRequest;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code yggdrasil.changes.proposal} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class YggdrasilChangesProposal {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public YggdrasilChangesProposal(HyperfluidHttpClient client) {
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
     * Drop proposed Spec edits, or the whole proposal with its instruction.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param dropProposalRequest the request body
     * @return the response body
     */
    public ChangeView drop(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final DropProposalRequest dropProposalRequest) {
        return drop(organizationId, harborId, changeId, dropProposalRequest, RequestOptions.none());
    }

    /**
     * Drop proposed Spec edits, or the whole proposal with its instruction.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param dropProposalRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ChangeView drop(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final DropProposalRequest dropProposalRequest,
            final RequestOptions requestOptions) {
        return exchangeDrop(organizationId, harborId, changeId, dropProposalRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ChangeView> exchangeDrop(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final DropProposalRequest dropProposalRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(changeId, "change_id");
        Objects.requireNonNull(dropProposalRequest, "body");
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
                        .addPathSegments("proposal/drop")
                        .build();
        return client.call("POST", url)
                .json(dropProposalRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "422")
                .options(requestOptions)
                .returning(ChangeView.class);
    }

    /**
     * Keep proposed Spec edits (as the Builder wrote them, or with the person's words), or "Keep
     * and build": the kept edits are written to the branch as the caller, then the instruction
     * becomes a Plan revision with a Task and a run.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param keepProposalRequest the request body
     * @return the response body
     */
    public InstructionResult keep(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final KeepProposalRequest keepProposalRequest) {
        return keep(organizationId, harborId, changeId, keepProposalRequest, RequestOptions.none());
    }

    /**
     * Keep proposed Spec edits (as the Builder wrote them, or with the person's words), or "Keep
     * and build": the kept edits are written to the branch as the caller, then the instruction
     * becomes a Plan revision with a Task and a run.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param keepProposalRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public InstructionResult keep(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final KeepProposalRequest keepProposalRequest,
            final RequestOptions requestOptions) {
        return exchangeKeep(organizationId, harborId, changeId, keepProposalRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<InstructionResult> exchangeKeep(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final KeepProposalRequest keepProposalRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(changeId, "change_id");
        Objects.requireNonNull(keepProposalRequest, "body");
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
                        .addPathSegments("proposal/keep")
                        .build();
        return client.call("POST", url)
                .json(keepProposalRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "422")
                .options(requestOptions)
                .returning(InstructionResult.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Drop proposed Spec edits, or the whole proposal with its instruction.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param dropProposalRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<ChangeView> drop(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final DropProposalRequest dropProposalRequest) {
            return drop(
                    organizationId, harborId, changeId, dropProposalRequest, RequestOptions.none());
        }

        /**
         * Drop proposed Spec edits, or the whole proposal with its instruction.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param dropProposalRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ChangeView> drop(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final DropProposalRequest dropProposalRequest,
                final RequestOptions requestOptions) {
            return YggdrasilChangesProposal.this
                    .exchangeDrop(
                            organizationId, harborId, changeId, dropProposalRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * Keep proposed Spec edits (as the Builder wrote them, or with the person's words), or
         * "Keep and build": the kept edits are written to the branch as the caller, then the
         * instruction becomes a Plan revision with a Task and a run.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param keepProposalRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<InstructionResult> keep(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final KeepProposalRequest keepProposalRequest) {
            return keep(
                    organizationId, harborId, changeId, keepProposalRequest, RequestOptions.none());
        }

        /**
         * Keep proposed Spec edits (as the Builder wrote them, or with the person's words), or
         * "Keep and build": the kept edits are written to the branch as the caller, then the
         * instruction becomes a Plan revision with a Task and a run.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param keepProposalRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<InstructionResult> keep(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final KeepProposalRequest keepProposalRequest,
                final RequestOptions requestOptions) {
            return YggdrasilChangesProposal.this
                    .exchangeKeep(
                            organizationId, harborId, changeId, keepProposalRequest, requestOptions)
                    .sendRaw();
        }
    }
}
