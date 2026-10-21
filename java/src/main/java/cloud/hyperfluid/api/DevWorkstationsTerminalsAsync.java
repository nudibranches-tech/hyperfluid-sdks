// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.RenameTerminalRequest;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code dev_workstations.terminals} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class DevWorkstationsTerminalsAsync {
    private final DevWorkstationsTerminals sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public DevWorkstationsTerminalsAsync(DevWorkstationsTerminals sync) {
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
     * {@code GET /api/dev/workstations/{id}/terminals}.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<String>> list(final UUID id) {
        return list(id, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/terminals}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<String>> list(
            final UUID id, final RequestOptions requestOptions) {
        return sync.exchangeList(id, requestOptions).sendAsync();
    }

    /**
     * {@code DELETE /api/dev/workstations/{id}/terminals/{name}}.
     *
     * @param id the {@code id} path parameter
     * @param name the {@code name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(final UUID id, final String name) {
        return delete(id, name, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/dev/workstations/{id}/terminals/{name}}.
     *
     * @param id the {@code id} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID id, final String name, final RequestOptions requestOptions) {
        return sync.exchangeDelete(id, name, requestOptions).sendAsync();
    }

    /**
     * {@code PATCH /api/dev/workstations/{id}/terminals/{name}}.
     *
     * @param id the {@code id} path parameter
     * @param name the {@code name} path parameter
     * @param renameTerminalRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<List<String>> update(
            final UUID id, final String name, final RenameTerminalRequest renameTerminalRequest) {
        return update(id, name, renameTerminalRequest, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/dev/workstations/{id}/terminals/{name}}.
     *
     * @param id the {@code id} path parameter
     * @param name the {@code name} path parameter
     * @param renameTerminalRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<String>> update(
            final UUID id,
            final String name,
            final RenameTerminalRequest renameTerminalRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(id, name, renameTerminalRequest, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/dev/workstations/{id}/terminals}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<String>>> list(final UUID id) {
            return list(id, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/terminals}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<String>>> list(
                final UUID id, final RequestOptions requestOptions) {
            return sync.exchangeList(id, requestOptions).sendRawAsync();
        }

        /**
         * {@code DELETE /api/dev/workstations/{id}/terminals/{name}}.
         *
         * @param id the {@code id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(final UUID id, final String name) {
            return delete(id, name, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/dev/workstations/{id}/terminals/{name}}.
         *
         * @param id the {@code id} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID id, final String name, final RequestOptions requestOptions) {
            return sync.exchangeDelete(id, name, requestOptions).sendRawAsync();
        }

        /**
         * {@code PATCH /api/dev/workstations/{id}/terminals/{name}}.
         *
         * @param id the {@code id} path parameter
         * @param name the {@code name} path parameter
         * @param renameTerminalRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<String>>> update(
                final UUID id,
                final String name,
                final RenameTerminalRequest renameTerminalRequest) {
            return update(id, name, renameTerminalRequest, RequestOptions.none());
        }

        /**
         * {@code PATCH /api/dev/workstations/{id}/terminals/{name}}.
         *
         * @param id the {@code id} path parameter
         * @param name the {@code name} path parameter
         * @param renameTerminalRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<String>>> update(
                final UUID id,
                final String name,
                final RenameTerminalRequest renameTerminalRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(id, name, renameTerminalRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
