// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ChooseRequest;
import cloud.hyperfluid.models.InstructRequest;
import cloud.hyperfluid.models.InstructionEntry;
import cloud.hyperfluid.models.InstructionView;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code yggdrasil.changes.instructions} operations, without blocking: each method returns a
 * {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class YggdrasilChangesInstructionsAsync {
    private final YggdrasilChangesInstructions sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public YggdrasilChangesInstructionsAsync(YggdrasilChangesInstructions sync) {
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
     * The instructions given to the Builder on a Change, the oldest first: each with the Spec edits
     * proposed and kept, the run it started, the files that run changed and the tests of the Build
     * of what it pushed.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<InstructionEntry>> list(
            final UUID organizationId, final UUID harborId, final UUID changeId) {
        return list(organizationId, harborId, changeId, RequestOptions.none());
    }

    /**
     * The instructions given to the Builder on a Change, the oldest first: each with the Spec edits
     * proposed and kept, the run it started, the files that run changed and the tests of the Build
     * of what it pushed.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<InstructionEntry>> list(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, harborId, changeId, requestOptions).sendAsync();
    }

    /**
     * Tell the Builder what to change (UX revision 9.9 F1). Answered at once (202) with the
     * instruction kept in <code>reading</code>; the AI then reads it against the Change's Spec in
     * the background: code-only, it becomes a Plan revision with a Task for it, then a run (<code>
     * building</code>); a change of behaviour comes back as Spec edits proposed in the Change (
     * <code>proposed</code>), which the person keeps, edits or drops before anything runs; edits
     * reaching a feature the Change does not touch wait for <code>scope</code> (<code>needs_choice
     * </code>); a question is answered (<code>answered</code>), even while a proposal waits or
     * building is blocked; a refusal is kept on the row (<code>failed</code>, <code>error</code>:
     * <code>proposal_pending</code> for an instruction while a proposal waits). <code>
     * GET …/instructions</code> follows it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param instructRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<InstructionView> create(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final InstructRequest instructRequest) {
        return create(organizationId, harborId, changeId, instructRequest, RequestOptions.none());
    }

    /**
     * Tell the Builder what to change (UX revision 9.9 F1). Answered at once (202) with the
     * instruction kept in <code>reading</code>; the AI then reads it against the Change's Spec in
     * the background: code-only, it becomes a Plan revision with a Task for it, then a run (<code>
     * building</code>); a change of behaviour comes back as Spec edits proposed in the Change (
     * <code>proposed</code>), which the person keeps, edits or drops before anything runs; edits
     * reaching a feature the Change does not touch wait for <code>scope</code> (<code>needs_choice
     * </code>); a question is answered (<code>answered</code>), even while a proposal waits or
     * building is blocked; a refusal is kept on the row (<code>failed</code>, <code>error</code>:
     * <code>proposal_pending</code> for an instruction while a proposal waits). <code>
     * GET …/instructions</code> follows it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param instructRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<InstructionView> create(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final InstructRequest instructRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(
                        organizationId, harborId, changeId, instructRequest, requestOptions)
                .sendAsync();
    }

    /**
     * Pick a choice of the Builder's question (slice S6). Recorded on the question, once. A choice
     * that changes something is sent as an instruction of its own, pointing where the question
     * pointed, and answered like <code>POST …/instructions</code> (202, the new instruction being
     * read); a "not now" changes nothing and the question comes back (200).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param instructionId the {@code instruction_id} path parameter
     * @param chooseRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<InstructionView> choose(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final UUID instructionId,
            final ChooseRequest chooseRequest) {
        return choose(
                organizationId,
                harborId,
                changeId,
                instructionId,
                chooseRequest,
                RequestOptions.none());
    }

    /**
     * Pick a choice of the Builder's question (slice S6). Recorded on the question, once. A choice
     * that changes something is sent as an instruction of its own, pointing where the question
     * pointed, and answered like <code>POST …/instructions</code> (202, the new instruction being
     * read); a "not now" changes nothing and the question comes back (200).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param instructionId the {@code instruction_id} path parameter
     * @param chooseRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<InstructionView> choose(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final UUID instructionId,
            final ChooseRequest chooseRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeChoose(
                        organizationId,
                        harborId,
                        changeId,
                        instructionId,
                        chooseRequest,
                        requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The instructions given to the Builder on a Change, the oldest first: each with the Spec
         * edits proposed and kept, the run it started, the files that run changed and the tests of
         * the Build of what it pushed.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<InstructionEntry>>> list(
                final UUID organizationId, final UUID harborId, final UUID changeId) {
            return list(organizationId, harborId, changeId, RequestOptions.none());
        }

        /**
         * The instructions given to the Builder on a Change, the oldest first: each with the Spec
         * edits proposed and kept, the run it started, the files that run changed and the tests of
         * the Build of what it pushed.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<InstructionEntry>>> list(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, harborId, changeId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Tell the Builder what to change (UX revision 9.9 F1). Answered at once (202) with the
         * instruction kept in <code>reading</code>; the AI then reads it against the Change's Spec
         * in the background: code-only, it becomes a Plan revision with a Task for it, then a run (
         * <code>building</code>); a change of behaviour comes back as Spec edits proposed in the
         * Change (<code>proposed</code>), which the person keeps, edits or drops before anything
         * runs; edits reaching a feature the Change does not touch wait for <code>scope</code> (
         * <code>needs_choice</code>); a question is answered (<code>answered</code>), even while a
         * proposal waits or building is blocked; a refusal is kept on the row (<code>failed</code>,
         * <code>error</code>: <code>proposal_pending</code> for an instruction while a proposal
         * waits). <code>GET …/instructions</code> follows it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param instructRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<InstructionView>> create(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final InstructRequest instructRequest) {
            return create(
                    organizationId, harborId, changeId, instructRequest, RequestOptions.none());
        }

        /**
         * Tell the Builder what to change (UX revision 9.9 F1). Answered at once (202) with the
         * instruction kept in <code>reading</code>; the AI then reads it against the Change's Spec
         * in the background: code-only, it becomes a Plan revision with a Task for it, then a run (
         * <code>building</code>); a change of behaviour comes back as Spec edits proposed in the
         * Change (<code>proposed</code>), which the person keeps, edits or drops before anything
         * runs; edits reaching a feature the Change does not touch wait for <code>scope</code> (
         * <code>needs_choice</code>); a question is answered (<code>answered</code>), even while a
         * proposal waits or building is blocked; a refusal is kept on the row (<code>failed</code>,
         * <code>error</code>: <code>proposal_pending</code> for an instruction while a proposal
         * waits). <code>GET …/instructions</code> follows it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param instructRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<InstructionView>> create(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final InstructRequest instructRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(
                            organizationId, harborId, changeId, instructRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Pick a choice of the Builder's question (slice S6). Recorded on the question, once. A
         * choice that changes something is sent as an instruction of its own, pointing where the
         * question pointed, and answered like <code>POST …/instructions</code> (202, the new
         * instruction being read); a "not now" changes nothing and the question comes back (200).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param instructionId the {@code instruction_id} path parameter
         * @param chooseRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<InstructionView>> choose(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final UUID instructionId,
                final ChooseRequest chooseRequest) {
            return choose(
                    organizationId,
                    harborId,
                    changeId,
                    instructionId,
                    chooseRequest,
                    RequestOptions.none());
        }

        /**
         * Pick a choice of the Builder's question (slice S6). Recorded on the question, once. A
         * choice that changes something is sent as an instruction of its own, pointing where the
         * question pointed, and answered like <code>POST …/instructions</code> (202, the new
         * instruction being read); a "not now" changes nothing and the question comes back (200).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param instructionId the {@code instruction_id} path parameter
         * @param chooseRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<InstructionView>> choose(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final UUID instructionId,
                final ChooseRequest chooseRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeChoose(
                            organizationId,
                            harborId,
                            changeId,
                            instructionId,
                            chooseRequest,
                            requestOptions)
                    .sendRawAsync();
        }
    }
}
