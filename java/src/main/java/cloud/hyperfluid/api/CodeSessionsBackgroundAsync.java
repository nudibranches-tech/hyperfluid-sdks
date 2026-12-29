// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code code.sessions.background} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class CodeSessionsBackgroundAsync {
    private final CodeSessionsBackground sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public CodeSessionsBackgroundAsync(CodeSessionsBackground sync) {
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
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/background}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> create(
            final UUID organizationId, final UUID harborId, final UUID sessionId) {
        return create(organizationId, harborId, sessionId, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/background}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> create(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(organizationId, harborId, sessionId, requestOptions).sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/background/{command_id}/abort}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param commandId the {@code command_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> abort(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final String commandId) {
        return abort(organizationId, harborId, sessionId, commandId, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/background/{command_id}/abort}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param commandId the {@code command_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> abort(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final String commandId,
            final RequestOptions requestOptions) {
        return sync.exchangeAbort(organizationId, harborId, sessionId, commandId, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/background}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> create(
                final UUID organizationId, final UUID harborId, final UUID sessionId) {
            return create(organizationId, harborId, sessionId, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/background}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> create(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(organizationId, harborId, sessionId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/background/{command_id}/abort}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param commandId the {@code command_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> abort(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final String commandId) {
            return abort(organizationId, harborId, sessionId, commandId, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/background/{command_id}/abort}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param commandId the {@code command_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> abort(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final String commandId,
                final RequestOptions requestOptions) {
            return sync.exchangeAbort(
                            organizationId, harborId, sessionId, commandId, requestOptions)
                    .sendRawAsync();
        }
    }
}
