// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ChangeView;
import cloud.hyperfluid.models.DropProposalRequest;
import cloud.hyperfluid.models.InstructionResult;
import cloud.hyperfluid.models.KeepProposalRequest;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code yggdrasil.changes.proposal} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class YggdrasilChangesProposalAsync {
    private final YggdrasilChangesProposal sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public YggdrasilChangesProposalAsync(YggdrasilChangesProposal sync) {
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
     * Drop proposed Spec edits, or the whole proposal with its instruction.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param dropProposalRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<ChangeView> drop(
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
     * @return the response body, once received
     */
    public CompletableFuture<ChangeView> drop(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final DropProposalRequest dropProposalRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeDrop(
                        organizationId, harborId, changeId, dropProposalRequest, requestOptions)
                .sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<InstructionResult> keep(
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
     * @return the response body, once received
     */
    public CompletableFuture<InstructionResult> keep(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final KeepProposalRequest keepProposalRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeKeep(
                        organizationId, harborId, changeId, keepProposalRequest, requestOptions)
                .sendAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ChangeView>> drop(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ChangeView>> drop(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final DropProposalRequest dropProposalRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeDrop(
                            organizationId, harborId, changeId, dropProposalRequest, requestOptions)
                    .sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<InstructionResult>> keep(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<InstructionResult>> keep(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final KeepProposalRequest keepProposalRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeKeep(
                            organizationId, harborId, changeId, keepProposalRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
