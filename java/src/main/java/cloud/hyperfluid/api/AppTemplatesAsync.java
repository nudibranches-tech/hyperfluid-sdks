// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AppTemplateResponse;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code app_templates} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class AppTemplatesAsync {
    private final AppTemplates sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public AppTemplatesAsync(AppTemplates sync) {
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
     * {@code GET /api/v1/app-templates}.
     *
     * @return the response body, once received
     */
    public CompletableFuture<List<AppTemplateResponse>> list() {
        return list(RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/app-templates}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<AppTemplateResponse>> list(final RequestOptions requestOptions) {
        return sync.exchangeList(requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/app-templates/{name}/{version}}.
     *
     * @param name the {@code name} path parameter
     * @param version the {@code version} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<AppTemplateResponse> retrieve(
            final String name, final String version) {
        return retrieve(name, version, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/app-templates/{name}/{version}}.
     *
     * @param name the {@code name} path parameter
     * @param version the {@code version} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AppTemplateResponse> retrieve(
            final String name, final String version, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(name, version, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/app-templates/{name}/{version}/crd}.
     *
     * @param name the {@code name} path parameter
     * @param version the {@code version} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> retrieveCrd(final String name, final String version) {
        return retrieveCrd(name, version, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/app-templates/{name}/{version}/crd}.
     *
     * @param name the {@code name} path parameter
     * @param version the {@code version} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> retrieveCrd(
            final String name, final String version, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveCrd(name, version, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/app-templates}.
         *
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<AppTemplateResponse>>> list() {
            return list(RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/app-templates}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<AppTemplateResponse>>> list(
                final RequestOptions requestOptions) {
            return sync.exchangeList(requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /api/v1/app-templates/{name}/{version}}.
         *
         * @param name the {@code name} path parameter
         * @param version the {@code version} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AppTemplateResponse>> retrieve(
                final String name, final String version) {
            return retrieve(name, version, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/app-templates/{name}/{version}}.
         *
         * @param name the {@code name} path parameter
         * @param version the {@code version} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AppTemplateResponse>> retrieve(
                final String name, final String version, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(name, version, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /api/v1/app-templates/{name}/{version}/crd}.
         *
         * @param name the {@code name} path parameter
         * @param version the {@code version} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> retrieveCrd(
                final String name, final String version) {
            return retrieveCrd(name, version, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/app-templates/{name}/{version}/crd}.
         *
         * @param name the {@code name} path parameter
         * @param version the {@code version} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> retrieveCrd(
                final String name, final String version, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveCrd(name, version, requestOptions).sendRawAsync();
        }
    }
}
