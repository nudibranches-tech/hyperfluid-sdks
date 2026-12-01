// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CodeFileContent;
import cloud.hyperfluid.models.CodeFileEntry;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code code.sessions.files} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class CodeSessionsFiles {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public CodeSessionsFiles(HyperfluidHttpClient client) {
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
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/file}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @return the response body
     */
    public CodeFileContent retrieve(
            final UUID organizationId, final UUID harborId, final UUID sessionId) {
        return retrieve(
                organizationId,
                harborId,
                sessionId,
                CodeSessionsFilesRetrieveOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/file}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public CodeFileContent retrieve(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final CodeSessionsFilesRetrieveOptions options) {
        return retrieve(organizationId, harborId, sessionId, options, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/file}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CodeFileContent retrieve(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        return retrieve(
                organizationId,
                harborId,
                sessionId,
                CodeSessionsFilesRetrieveOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/file}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CodeFileContent retrieve(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final CodeSessionsFilesRetrieveOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, harborId, sessionId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<CodeFileContent> exchangeRetrieve(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final CodeSessionsFilesRetrieveOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(sessionId, "session_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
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
                        .addPathSegments("code/sessions")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "session_id",
                                        Utils.encodePathParam(
                                                "session_id", sessionId, "simple", false)))
                        .addPathSegments("file");
        String value1 = options.path().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("path", value1);
        }
        String value2 = options.repository().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("repository", value2);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returning(CodeFileContent.class);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/files}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @return the response body
     */
    public List<CodeFileEntry> list(
            final UUID organizationId, final UUID harborId, final UUID sessionId) {
        return list(
                organizationId,
                harborId,
                sessionId,
                CodeSessionsFilesListOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/files}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public List<CodeFileEntry> list(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final CodeSessionsFilesListOptions options) {
        return list(organizationId, harborId, sessionId, options, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/files}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<CodeFileEntry> list(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        return list(
                organizationId,
                harborId,
                sessionId,
                CodeSessionsFilesListOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/files}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<CodeFileEntry> list(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final CodeSessionsFilesListOptions options,
            final RequestOptions requestOptions) {
        return exchangeList(organizationId, harborId, sessionId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<CodeFileEntry>> exchangeList(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final CodeSessionsFilesListOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(sessionId, "session_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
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
                        .addPathSegments("code/sessions")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "session_id",
                                        Utils.encodePathParam(
                                                "session_id", sessionId, "simple", false)))
                        .addPathSegments("files");
        String value1 = options.path().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("path", value1);
        }
        String value2 = options.repository().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("repository", value2);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returning(new TypeReference<List<CodeFileEntry>>() {});
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/file}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<CodeFileContent> retrieve(
                final UUID organizationId, final UUID harborId, final UUID sessionId) {
            return retrieve(
                    organizationId,
                    harborId,
                    sessionId,
                    CodeSessionsFilesRetrieveOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/file}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<CodeFileContent> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final CodeSessionsFilesRetrieveOptions options) {
            return retrieve(organizationId, harborId, sessionId, options, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/file}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CodeFileContent> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final RequestOptions requestOptions) {
            return retrieve(
                    organizationId,
                    harborId,
                    sessionId,
                    CodeSessionsFilesRetrieveOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/file}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CodeFileContent> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final CodeSessionsFilesRetrieveOptions options,
                final RequestOptions requestOptions) {
            return CodeSessionsFiles.this
                    .exchangeRetrieve(organizationId, harborId, sessionId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/files}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<CodeFileEntry>> list(
                final UUID organizationId, final UUID harborId, final UUID sessionId) {
            return list(
                    organizationId,
                    harborId,
                    sessionId,
                    CodeSessionsFilesListOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/files}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<List<CodeFileEntry>> list(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final CodeSessionsFilesListOptions options) {
            return list(organizationId, harborId, sessionId, options, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/files}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<CodeFileEntry>> list(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final RequestOptions requestOptions) {
            return list(
                    organizationId,
                    harborId,
                    sessionId,
                    CodeSessionsFilesListOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/files}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<CodeFileEntry>> list(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final CodeSessionsFilesListOptions options,
                final RequestOptions requestOptions) {
            return CodeSessionsFiles.this
                    .exchangeList(organizationId, harborId, sessionId, options, requestOptions)
                    .sendRaw();
        }
    }
}
