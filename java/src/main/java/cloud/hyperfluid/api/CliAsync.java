// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CliVersionResponse;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code cli} operations, without blocking: each method returns a {@link CompletableFuture}.
 * Obtained from {@code client.async()}.
 */
public final class CliAsync {
    private final Cli sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public CliAsync(Cli sync) {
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
     * {@code GET /api/v1/cli/version}.
     *
     * @return the response body, once received
     */
    public CompletableFuture<CliVersionResponse> retrieveVersion() {
        return retrieveVersion(RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/cli/version}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CliVersionResponse> retrieveVersion(
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveVersion(requestOptions).sendAsync();
    }

    /**
     * {@code GET /downloads/hfctl-darwin-aarch64}.
     *
     * @return the response body, once received
     */
    public CompletableFuture<byte[]> downloadDarwinAarch64() {
        return downloadDarwinAarch64(RequestOptions.none());
    }

    /**
     * {@code GET /downloads/hfctl-darwin-aarch64}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<byte[]> downloadDarwinAarch64(final RequestOptions requestOptions) {
        return sync.exchangeDownloadDarwinAarch64(requestOptions).sendAsync();
    }

    /**
     * {@code GET /downloads/hfctl-darwin-aarch64.sha256}.
     *
     * @return the response body, once received
     */
    public CompletableFuture<String> downloadDarwinAarch64Sha256() {
        return downloadDarwinAarch64Sha256(RequestOptions.none());
    }

    /**
     * {@code GET /downloads/hfctl-darwin-aarch64.sha256}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<String> downloadDarwinAarch64Sha256(
            final RequestOptions requestOptions) {
        return sync.exchangeDownloadDarwinAarch64Sha256(requestOptions).sendAsync();
    }

    /**
     * {@code GET /downloads/hfctl-darwin-x86_64}.
     *
     * @return the response body, once received
     */
    public CompletableFuture<byte[]> downloadDarwinX86() {
        return downloadDarwinX86(RequestOptions.none());
    }

    /**
     * {@code GET /downloads/hfctl-darwin-x86_64}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<byte[]> downloadDarwinX86(final RequestOptions requestOptions) {
        return sync.exchangeDownloadDarwinX86(requestOptions).sendAsync();
    }

    /**
     * {@code GET /downloads/hfctl-darwin-x86_64.sha256}.
     *
     * @return the response body, once received
     */
    public CompletableFuture<String> downloadDarwinX86Sha256() {
        return downloadDarwinX86Sha256(RequestOptions.none());
    }

    /**
     * {@code GET /downloads/hfctl-darwin-x86_64.sha256}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<String> downloadDarwinX86Sha256(final RequestOptions requestOptions) {
        return sync.exchangeDownloadDarwinX86Sha256(requestOptions).sendAsync();
    }

    /**
     * {@code GET /downloads/hfctl-linux-aarch64}.
     *
     * @return the response body, once received
     */
    public CompletableFuture<byte[]> downloadAarch64() {
        return downloadAarch64(RequestOptions.none());
    }

    /**
     * {@code GET /downloads/hfctl-linux-aarch64}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<byte[]> downloadAarch64(final RequestOptions requestOptions) {
        return sync.exchangeDownloadAarch64(requestOptions).sendAsync();
    }

    /**
     * {@code GET /downloads/hfctl-linux-aarch64.sha256}.
     *
     * @return the response body, once received
     */
    public CompletableFuture<String> downloadAarch64Sha256() {
        return downloadAarch64Sha256(RequestOptions.none());
    }

    /**
     * {@code GET /downloads/hfctl-linux-aarch64.sha256}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<String> downloadAarch64Sha256(final RequestOptions requestOptions) {
        return sync.exchangeDownloadAarch64Sha256(requestOptions).sendAsync();
    }

    /**
     * {@code GET /downloads/hfctl-linux-x86_64}.
     *
     * @return the response body, once received
     */
    public CompletableFuture<byte[]> downloadX86() {
        return downloadX86(RequestOptions.none());
    }

    /**
     * {@code GET /downloads/hfctl-linux-x86_64}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<byte[]> downloadX86(final RequestOptions requestOptions) {
        return sync.exchangeDownloadX86(requestOptions).sendAsync();
    }

    /**
     * {@code GET /downloads/hfctl-linux-x86_64.sha256}.
     *
     * @return the response body, once received
     */
    public CompletableFuture<String> downloadX86Sha256() {
        return downloadX86Sha256(RequestOptions.none());
    }

    /**
     * {@code GET /downloads/hfctl-linux-x86_64.sha256}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<String> downloadX86Sha256(final RequestOptions requestOptions) {
        return sync.exchangeDownloadX86Sha256(requestOptions).sendAsync();
    }

    /**
     * {@code GET /downloads/hfctl-windows-x86_64.exe}.
     *
     * @return the response body, once received
     */
    public CompletableFuture<byte[]> downloadWindowsX86() {
        return downloadWindowsX86(RequestOptions.none());
    }

    /**
     * {@code GET /downloads/hfctl-windows-x86_64.exe}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<byte[]> downloadWindowsX86(final RequestOptions requestOptions) {
        return sync.exchangeDownloadWindowsX86(requestOptions).sendAsync();
    }

    /**
     * {@code GET /downloads/hfctl-windows-x86_64.exe.sha256}.
     *
     * @return the response body, once received
     */
    public CompletableFuture<String> downloadWindowsX86Sha256() {
        return downloadWindowsX86Sha256(RequestOptions.none());
    }

    /**
     * {@code GET /downloads/hfctl-windows-x86_64.exe.sha256}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<String> downloadWindowsX86Sha256(final RequestOptions requestOptions) {
        return sync.exchangeDownloadWindowsX86Sha256(requestOptions).sendAsync();
    }

    /**
     * {@code GET /downloads/install.ps1}.
     *
     * @return the response body, once received
     */
    public CompletableFuture<String> downloadInstallPs1() {
        return downloadInstallPs1(RequestOptions.none());
    }

    /**
     * {@code GET /downloads/install.ps1}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<String> downloadInstallPs1(final RequestOptions requestOptions) {
        return sync.exchangeDownloadInstallPs1(requestOptions).sendAsync();
    }

    /**
     * {@code GET /downloads/install.sh}.
     *
     * @return the response body, once received
     */
    public CompletableFuture<String> downloadInstallSh() {
        return downloadInstallSh(RequestOptions.none());
    }

    /**
     * {@code GET /downloads/install.sh}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<String> downloadInstallSh(final RequestOptions requestOptions) {
        return sync.exchangeDownloadInstallSh(requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/cli/version}.
         *
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CliVersionResponse>> retrieveVersion() {
            return retrieveVersion(RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/cli/version}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CliVersionResponse>> retrieveVersion(
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveVersion(requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /downloads/hfctl-darwin-aarch64}.
         *
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<byte[]>> downloadDarwinAarch64() {
            return downloadDarwinAarch64(RequestOptions.none());
        }

        /**
         * {@code GET /downloads/hfctl-darwin-aarch64}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<byte[]>> downloadDarwinAarch64(
                final RequestOptions requestOptions) {
            return sync.exchangeDownloadDarwinAarch64(requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /downloads/hfctl-darwin-aarch64.sha256}.
         *
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<String>> downloadDarwinAarch64Sha256() {
            return downloadDarwinAarch64Sha256(RequestOptions.none());
        }

        /**
         * {@code GET /downloads/hfctl-darwin-aarch64.sha256}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<String>> downloadDarwinAarch64Sha256(
                final RequestOptions requestOptions) {
            return sync.exchangeDownloadDarwinAarch64Sha256(requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /downloads/hfctl-darwin-x86_64}.
         *
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<byte[]>> downloadDarwinX86() {
            return downloadDarwinX86(RequestOptions.none());
        }

        /**
         * {@code GET /downloads/hfctl-darwin-x86_64}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<byte[]>> downloadDarwinX86(
                final RequestOptions requestOptions) {
            return sync.exchangeDownloadDarwinX86(requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /downloads/hfctl-darwin-x86_64.sha256}.
         *
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<String>> downloadDarwinX86Sha256() {
            return downloadDarwinX86Sha256(RequestOptions.none());
        }

        /**
         * {@code GET /downloads/hfctl-darwin-x86_64.sha256}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<String>> downloadDarwinX86Sha256(
                final RequestOptions requestOptions) {
            return sync.exchangeDownloadDarwinX86Sha256(requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /downloads/hfctl-linux-aarch64}.
         *
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<byte[]>> downloadAarch64() {
            return downloadAarch64(RequestOptions.none());
        }

        /**
         * {@code GET /downloads/hfctl-linux-aarch64}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<byte[]>> downloadAarch64(
                final RequestOptions requestOptions) {
            return sync.exchangeDownloadAarch64(requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /downloads/hfctl-linux-aarch64.sha256}.
         *
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<String>> downloadAarch64Sha256() {
            return downloadAarch64Sha256(RequestOptions.none());
        }

        /**
         * {@code GET /downloads/hfctl-linux-aarch64.sha256}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<String>> downloadAarch64Sha256(
                final RequestOptions requestOptions) {
            return sync.exchangeDownloadAarch64Sha256(requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /downloads/hfctl-linux-x86_64}.
         *
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<byte[]>> downloadX86() {
            return downloadX86(RequestOptions.none());
        }

        /**
         * {@code GET /downloads/hfctl-linux-x86_64}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<byte[]>> downloadX86(
                final RequestOptions requestOptions) {
            return sync.exchangeDownloadX86(requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /downloads/hfctl-linux-x86_64.sha256}.
         *
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<String>> downloadX86Sha256() {
            return downloadX86Sha256(RequestOptions.none());
        }

        /**
         * {@code GET /downloads/hfctl-linux-x86_64.sha256}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<String>> downloadX86Sha256(
                final RequestOptions requestOptions) {
            return sync.exchangeDownloadX86Sha256(requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /downloads/hfctl-windows-x86_64.exe}.
         *
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<byte[]>> downloadWindowsX86() {
            return downloadWindowsX86(RequestOptions.none());
        }

        /**
         * {@code GET /downloads/hfctl-windows-x86_64.exe}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<byte[]>> downloadWindowsX86(
                final RequestOptions requestOptions) {
            return sync.exchangeDownloadWindowsX86(requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /downloads/hfctl-windows-x86_64.exe.sha256}.
         *
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<String>> downloadWindowsX86Sha256() {
            return downloadWindowsX86Sha256(RequestOptions.none());
        }

        /**
         * {@code GET /downloads/hfctl-windows-x86_64.exe.sha256}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<String>> downloadWindowsX86Sha256(
                final RequestOptions requestOptions) {
            return sync.exchangeDownloadWindowsX86Sha256(requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /downloads/install.ps1}.
         *
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<String>> downloadInstallPs1() {
            return downloadInstallPs1(RequestOptions.none());
        }

        /**
         * {@code GET /downloads/install.ps1}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<String>> downloadInstallPs1(
                final RequestOptions requestOptions) {
            return sync.exchangeDownloadInstallPs1(requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /downloads/install.sh}.
         *
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<String>> downloadInstallSh() {
            return downloadInstallSh(RequestOptions.none());
        }

        /**
         * {@code GET /downloads/install.sh}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<String>> downloadInstallSh(
                final RequestOptions requestOptions) {
            return sync.exchangeDownloadInstallSh(requestOptions).sendRawAsync();
        }
    }
}
