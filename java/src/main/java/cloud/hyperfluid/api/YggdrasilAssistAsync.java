// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.DraftEvent;
import cloud.hyperfluid.models.DraftQuestionRequest;
import cloud.hyperfluid.models.DraftReply;
import cloud.hyperfluid.models.DraftRequest;
import cloud.hyperfluid.models.FileSummary;
import cloud.hyperfluid.streaming.EventStream;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code yggdrasil.assist} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class YggdrasilAssistAsync {
    private final YggdrasilAssist sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public YggdrasilAssistAsync(YggdrasilAssist sync) {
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
     * The Builder answers a question asked while a person talks their need through, before any
     * product exists: from the need and the draft so far, in a few plain sentences. Nothing is
     * drafted or kept.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param draftQuestionRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<DraftReply> createAnswer(
            final UUID organizationId,
            final UUID harborId,
            final DraftQuestionRequest draftQuestionRequest) {
        return createAnswer(organizationId, harborId, draftQuestionRequest, RequestOptions.none());
    }

    /**
     * The Builder answers a question asked while a person talks their need through, before any
     * product exists: from the need and the draft so far, in a few plain sentences. Nothing is
     * drafted or kept.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param draftQuestionRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<DraftReply> createAnswer(
            final UUID organizationId,
            final UUID harborId,
            final DraftQuestionRequest draftQuestionRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateAnswer(
                        organizationId, harborId, draftQuestionRequest, requestOptions)
                .sendAsync();
    }

    /**
     * The Assistant drafts a Spec as it writes it: <code>capability</code> and <code>item</code>
     * events, then <code>done</code> with the assembled draft, or <code>error</code>. The stream
     * may be dropped by the browser at any time.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param draftRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<EventStream<DraftEvent>> createDraft(
            final UUID organizationId, final UUID harborId, final DraftRequest draftRequest) {
        return createDraft(organizationId, harborId, draftRequest, RequestOptions.none());
    }

    /**
     * The Assistant drafts a Spec as it writes it: <code>capability</code> and <code>item</code>
     * events, then <code>done</code> with the assembled draft, or <code>error</code>. The stream
     * may be dropped by the browser at any time.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param draftRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<EventStream<DraftEvent>> createDraft(
            final UUID organizationId,
            final UUID harborId,
            final DraftRequest draftRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateDraft(organizationId, harborId, draftRequest, requestOptions)
                .sendAsync();
    }

    /**
     * Reads a file a person brings (CSV or XLSX, at most 5 MiB) into what the Assistant is told
     * about it: its columns with the kind of value each holds, its row count and its first rows.
     * The file is not kept; send the summary back as the <code>file</code> of a draft request.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param body the request body
     * @return the response body, once received
     */
    public CompletableFuture<FileSummary> createFile(
            final UUID organizationId,
            final UUID harborId,
            final YggdrasilAssist.CreateFileBody body) {
        return createFile(organizationId, harborId, body, RequestOptions.none());
    }

    /**
     * Reads a file a person brings (CSV or XLSX, at most 5 MiB) into what the Assistant is told
     * about it: its columns with the kind of value each holds, its row count and its first rows.
     * The file is not kept; send the summary back as the <code>file</code> of a draft request.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param body the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<FileSummary> createFile(
            final UUID organizationId,
            final UUID harborId,
            final YggdrasilAssist.CreateFileBody body,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateFile(organizationId, harborId, body, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The Builder answers a question asked while a person talks their need through, before any
         * product exists: from the need and the draft so far, in a few plain sentences. Nothing is
         * drafted or kept.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param draftQuestionRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DraftReply>> createAnswer(
                final UUID organizationId,
                final UUID harborId,
                final DraftQuestionRequest draftQuestionRequest) {
            return createAnswer(
                    organizationId, harborId, draftQuestionRequest, RequestOptions.none());
        }

        /**
         * The Builder answers a question asked while a person talks their need through, before any
         * product exists: from the need and the draft so far, in a few plain sentences. Nothing is
         * drafted or kept.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param draftQuestionRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DraftReply>> createAnswer(
                final UUID organizationId,
                final UUID harborId,
                final DraftQuestionRequest draftQuestionRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateAnswer(
                            organizationId, harborId, draftQuestionRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * The Assistant drafts a Spec as it writes it: <code>capability</code> and <code>item
         * </code> events, then <code>done</code> with the assembled draft, or <code>error</code>.
         * The stream may be dropped by the browser at any time.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param draftRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EventStream<DraftEvent>>> createDraft(
                final UUID organizationId, final UUID harborId, final DraftRequest draftRequest) {
            return createDraft(organizationId, harborId, draftRequest, RequestOptions.none());
        }

        /**
         * The Assistant drafts a Spec as it writes it: <code>capability</code> and <code>item
         * </code> events, then <code>done</code> with the assembled draft, or <code>error</code>.
         * The stream may be dropped by the browser at any time.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param draftRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EventStream<DraftEvent>>> createDraft(
                final UUID organizationId,
                final UUID harborId,
                final DraftRequest draftRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateDraft(organizationId, harborId, draftRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Reads a file a person brings (CSV or XLSX, at most 5 MiB) into what the Assistant is told
         * about it: its columns with the kind of value each holds, its row count and its first
         * rows. The file is not kept; send the summary back as the <code>file</code> of a draft
         * request.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param body the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FileSummary>> createFile(
                final UUID organizationId,
                final UUID harborId,
                final YggdrasilAssist.CreateFileBody body) {
            return createFile(organizationId, harborId, body, RequestOptions.none());
        }

        /**
         * Reads a file a person brings (CSV or XLSX, at most 5 MiB) into what the Assistant is told
         * about it: its columns with the kind of value each holds, its row count and its first
         * rows. The file is not kept; send the summary back as the <code>file</code> of a draft
         * request.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param body the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FileSummary>> createFile(
                final UUID organizationId,
                final UUID harborId,
                final YggdrasilAssist.CreateFileBody body,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateFile(organizationId, harborId, body, requestOptions)
                    .sendRawAsync();
        }
    }
}
