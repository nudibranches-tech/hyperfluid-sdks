// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CodeFileContent;
import cloud.hyperfluid.models.CodeFileEntry;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code code.sessions.files} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class CodeSessionsFilesAsync {
    private final CodeSessionsFiles sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public CodeSessionsFilesAsync(CodeSessionsFiles sync) {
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
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/file}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<CodeFileContent> retrieve(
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
     * @return the response body, once received
     */
    public CompletableFuture<CodeFileContent> retrieve(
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
     * @return the response body, once received
     */
    public CompletableFuture<CodeFileContent> retrieve(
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
     * @return the response body, once received
     */
    public CompletableFuture<CodeFileContent> retrieve(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final CodeSessionsFilesRetrieveOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, harborId, sessionId, options, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/files}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<CodeFileEntry>> list(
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
     * @return the response body, once received
     */
    public CompletableFuture<List<CodeFileEntry>> list(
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
     * @return the response body, once received
     */
    public CompletableFuture<List<CodeFileEntry>> list(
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
     * @return the response body, once received
     */
    public CompletableFuture<List<CodeFileEntry>> list(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final CodeSessionsFilesListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, harborId, sessionId, options, requestOptions)
                .sendAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeFileContent>> retrieve(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeFileContent>> retrieve(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeFileContent>> retrieve(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeFileContent>> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final CodeSessionsFilesRetrieveOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(
                            organizationId, harborId, sessionId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/files}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<CodeFileEntry>>> list(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<CodeFileEntry>>> list(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<CodeFileEntry>>> list(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<CodeFileEntry>>> list(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final CodeSessionsFilesListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, harborId, sessionId, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
