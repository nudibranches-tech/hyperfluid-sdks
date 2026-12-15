// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.DraftEvent;
import cloud.hyperfluid.models.DraftQuestionRequest;
import cloud.hyperfluid.models.DraftReply;
import cloud.hyperfluid.models.DraftRequest;
import cloud.hyperfluid.models.FileSummary;
import cloud.hyperfluid.streaming.EventStream;
import cloud.hyperfluid.streaming.Multipart;
import cloud.hyperfluid.streaming.Upload;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code yggdrasil.assist} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class YggdrasilAssist {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public YggdrasilAssist(HyperfluidHttpClient client) {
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
     * Multipart form fields of {@link #createFile}, immutable: build them with {@link #builder()}.
     */
    public static final class CreateFileBody {
        private final Upload file;

        private CreateFileBody(Builder builder) {
            this.file = builder.file;
        }

        /**
         * A builder of the form.
         *
         * @return a new builder
         */
        public static Builder builder() {
            return new Builder();
        }

        /**
         * A CSV file or an <code>.xlsx</code> workbook, at most 5 MiB.
         *
         * @return the value
         */
        public Upload file() {
            return file;
        }

        /** Builds {@link CreateFileBody}. */
        public static final class Builder {
            private Upload file;

            private Builder() {}

            /**
             * A CSV file or an <code>.xlsx</code> workbook, at most 5 MiB.
             *
             * @param file the value
             * @return this builder
             */
            public Builder file(Upload file) {
                this.file = file;
                return this;
            }

            /**
             * The form.
             *
             * @return the immutable form
             * @throws IllegalStateException when a required field is not set
             */
            public CreateFileBody build() {
                Utils.checkRequired(file, "file");
                return new CreateFileBody(this);
            }
        }
    }

    /**
     * The Builder answers a question asked while a person talks their need through, before any
     * product exists: from the need and the draft so far, in a few plain sentences. Nothing is
     * drafted or kept.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param draftQuestionRequest the request body
     * @return the response body
     */
    public DraftReply createAnswer(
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
     * @return the response body
     */
    public DraftReply createAnswer(
            final UUID organizationId,
            final UUID harborId,
            final DraftQuestionRequest draftQuestionRequest,
            final RequestOptions requestOptions) {
        return exchangeCreateAnswer(organizationId, harborId, draftQuestionRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<DraftReply> exchangeCreateAnswer(
            final UUID organizationId,
            final UUID harborId,
            final DraftQuestionRequest draftQuestionRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(draftQuestionRequest, "body");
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
                        .addPathSegments("yggdrasil/assist/answers")
                        .build();
        return client.call("POST", url)
                .json(draftQuestionRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "409", "422", "429")
                .options(requestOptions)
                .returning(DraftReply.class);
    }

    /**
     * The Assistant drafts a Spec as it writes it: <code>capability</code> and <code>item</code>
     * events, then <code>done</code> with the assembled draft, or <code>error</code>. The stream
     * may be dropped by the browser at any time.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param draftRequest the request body
     * @return the response body
     */
    public EventStream<DraftEvent> createDraft(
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
     * @return the response body
     */
    public EventStream<DraftEvent> createDraft(
            final UUID organizationId,
            final UUID harborId,
            final DraftRequest draftRequest,
            final RequestOptions requestOptions) {
        return exchangeCreateDraft(organizationId, harborId, draftRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<EventStream<DraftEvent>> exchangeCreateDraft(
            final UUID organizationId,
            final UUID harborId,
            final DraftRequest draftRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(draftRequest, "body");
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
                        .addPathSegments("yggdrasil/assist/drafts")
                        .build();
        return client.call("POST", url)
                .json(draftRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "422", "429")
                .options(requestOptions)
                .returningEvents(DraftEvent.class);
    }

    /**
     * Reads a file a person brings (CSV or XLSX, at most 5 MiB) into what the Assistant is told
     * about it: its columns with the kind of value each holds, its row count and its first rows.
     * The file is not kept; send the summary back as the <code>file</code> of a draft request.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param body the request body
     * @return the response body
     */
    public FileSummary createFile(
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
     * @return the response body
     */
    public FileSummary createFile(
            final UUID organizationId,
            final UUID harborId,
            final YggdrasilAssist.CreateFileBody body,
            final RequestOptions requestOptions) {
        return exchangeCreateFile(organizationId, harborId, body, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<FileSummary> exchangeCreateFile(
            final UUID organizationId,
            final UUID harborId,
            final YggdrasilAssist.CreateFileBody body,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(body, "body");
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
                        .addPathSegments("yggdrasil/assist/files")
                        .build();
        return client.call("POST", url)
                .body(new Multipart().file("file", body.file()).build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "413", "422", "429")
                .options(requestOptions)
                .returning(FileSummary.class);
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
         * @return the status, headers and body
         */
        public ApiResponse<DraftReply> createAnswer(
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
         * @return the status, headers and body
         */
        public ApiResponse<DraftReply> createAnswer(
                final UUID organizationId,
                final UUID harborId,
                final DraftQuestionRequest draftQuestionRequest,
                final RequestOptions requestOptions) {
            return YggdrasilAssist.this
                    .exchangeCreateAnswer(
                            organizationId, harborId, draftQuestionRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * The Assistant drafts a Spec as it writes it: <code>capability</code> and <code>item
         * </code> events, then <code>done</code> with the assembled draft, or <code>error</code>.
         * The stream may be dropped by the browser at any time.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param draftRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<EventStream<DraftEvent>> createDraft(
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
         * @return the status, headers and body
         */
        public ApiResponse<EventStream<DraftEvent>> createDraft(
                final UUID organizationId,
                final UUID harborId,
                final DraftRequest draftRequest,
                final RequestOptions requestOptions) {
            return YggdrasilAssist.this
                    .exchangeCreateDraft(organizationId, harborId, draftRequest, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<FileSummary> createFile(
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
         * @return the status, headers and body
         */
        public ApiResponse<FileSummary> createFile(
                final UUID organizationId,
                final UUID harborId,
                final YggdrasilAssist.CreateFileBody body,
                final RequestOptions requestOptions) {
            return YggdrasilAssist.this
                    .exchangeCreateFile(organizationId, harborId, body, requestOptions)
                    .sendRaw();
        }
    }
}
