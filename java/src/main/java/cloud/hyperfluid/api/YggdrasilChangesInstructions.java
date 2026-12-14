// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.ChooseRequest;
import cloud.hyperfluid.models.InstructRequest;
import cloud.hyperfluid.models.InstructionEntry;
import cloud.hyperfluid.models.InstructionView;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code yggdrasil.changes.instructions} operations, blocking. {@link #withRawResponse()} has
 * the same methods returning the status and headers along with the body.
 */
public final class YggdrasilChangesInstructions {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public YggdrasilChangesInstructions(HyperfluidHttpClient client) {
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
     * The instructions given to the Builder on a Change, the oldest first: each with the Spec edits
     * proposed and kept, the run it started, the files that run changed and the tests of the Build
     * of what it pushed.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @return the response body
     */
    public List<InstructionEntry> list(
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
     * @return the response body
     */
    public List<InstructionEntry> list(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final RequestOptions requestOptions) {
        return exchangeList(organizationId, harborId, changeId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<InstructionEntry>> exchangeList(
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
                        .addPathSegments("instructions")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(new TypeReference<List<InstructionEntry>>() {});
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
     * @return the response body
     */
    public InstructionView create(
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
     * @return the response body
     */
    public InstructionView create(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final InstructRequest instructRequest,
            final RequestOptions requestOptions) {
        return exchangeCreate(organizationId, harborId, changeId, instructRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<InstructionView> exchangeCreate(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final InstructRequest instructRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(changeId, "change_id");
        Objects.requireNonNull(instructRequest, "body");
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
                        .addPathSegments("instructions")
                        .build();
        return client.call("POST", url)
                .json(instructRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "422")
                .options(requestOptions)
                .returning(InstructionView.class);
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
     * @return the response body
     */
    public InstructionView choose(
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
     * @return the response body
     */
    public InstructionView choose(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final UUID instructionId,
            final ChooseRequest chooseRequest,
            final RequestOptions requestOptions) {
        return exchangeChoose(
                        organizationId,
                        harborId,
                        changeId,
                        instructionId,
                        chooseRequest,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<InstructionView> exchangeChoose(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final UUID instructionId,
            final ChooseRequest chooseRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(changeId, "change_id");
        Objects.requireNonNull(instructionId, "instruction_id");
        Objects.requireNonNull(chooseRequest, "body");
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
                        .addPathSegments("instructions")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "instruction_id",
                                        Utils.encodePathParam(
                                                "instruction_id", instructionId, "simple", false)))
                        .addPathSegments("choose")
                        .build();
        return client.call("POST", url)
                .json(chooseRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "422")
                .options(requestOptions)
                .returning(InstructionView.class);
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
         * @return the status, headers and body
         */
        public ApiResponse<List<InstructionEntry>> list(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<InstructionEntry>> list(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final RequestOptions requestOptions) {
            return YggdrasilChangesInstructions.this
                    .exchangeList(organizationId, harborId, changeId, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<InstructionView> create(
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
         * @return the status, headers and body
         */
        public ApiResponse<InstructionView> create(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final InstructRequest instructRequest,
                final RequestOptions requestOptions) {
            return YggdrasilChangesInstructions.this
                    .exchangeCreate(
                            organizationId, harborId, changeId, instructRequest, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<InstructionView> choose(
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
         * @return the status, headers and body
         */
        public ApiResponse<InstructionView> choose(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final UUID instructionId,
                final ChooseRequest chooseRequest,
                final RequestOptions requestOptions) {
            return YggdrasilChangesInstructions.this
                    .exchangeChoose(
                            organizationId,
                            harborId,
                            changeId,
                            instructionId,
                            chooseRequest,
                            requestOptions)
                    .sendRaw();
        }
    }
}
