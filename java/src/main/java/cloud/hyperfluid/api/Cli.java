// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.models.CliVersionResponse;

import okhttp3.HttpUrl;

/**
 * The {@code cli} operations, blocking. {@link #withRawResponse()} has the same methods returning
 * the status and headers along with the body.
 */
public final class Cli {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Cli(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/cli/version}.
     *
     * @return the response body
     */
    public CliVersionResponse retrieveVersion() {
        return retrieveVersion(RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/cli/version}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CliVersionResponse retrieveVersion(final RequestOptions requestOptions) {
        return exchangeRetrieveVersion(requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<CliVersionResponse> exchangeRetrieveVersion(
            final RequestOptions requestOptions) {
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v1/cli/version").build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(CliVersionResponse.class);
    }

    /**
     * {@code GET /downloads/hfctl-darwin-aarch64}.
     *
     * @return the response body
     */
    public byte[] downloadDarwinAarch64() {
        return downloadDarwinAarch64(RequestOptions.none());
    }

    /**
     * {@code GET /downloads/hfctl-darwin-aarch64}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public byte[] downloadDarwinAarch64(final RequestOptions requestOptions) {
        return exchangeDownloadDarwinAarch64(requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<byte[]> exchangeDownloadDarwinAarch64(
            final RequestOptions requestOptions) {
        HttpUrl url =
                client.newUrlBuilder().addPathSegments("downloads/hfctl-darwin-aarch64").build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningBytes();
    }

    /**
     * {@code GET /downloads/hfctl-darwin-aarch64.sha256}.
     *
     * @return the response body
     */
    public String downloadDarwinAarch64Sha256() {
        return downloadDarwinAarch64Sha256(RequestOptions.none());
    }

    /**
     * {@code GET /downloads/hfctl-darwin-aarch64.sha256}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public String downloadDarwinAarch64Sha256(final RequestOptions requestOptions) {
        return exchangeDownloadDarwinAarch64Sha256(requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<String> exchangeDownloadDarwinAarch64Sha256(
            final RequestOptions requestOptions) {
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("downloads/hfctl-darwin-aarch64.sha256")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningText();
    }

    /**
     * {@code GET /downloads/hfctl-darwin-x86_64}.
     *
     * @return the response body
     */
    public byte[] downloadDarwinX86() {
        return downloadDarwinX86(RequestOptions.none());
    }

    /**
     * {@code GET /downloads/hfctl-darwin-x86_64}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public byte[] downloadDarwinX86(final RequestOptions requestOptions) {
        return exchangeDownloadDarwinX86(requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<byte[]> exchangeDownloadDarwinX86(
            final RequestOptions requestOptions) {
        HttpUrl url =
                client.newUrlBuilder().addPathSegments("downloads/hfctl-darwin-x86_64").build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningBytes();
    }

    /**
     * {@code GET /downloads/hfctl-darwin-x86_64.sha256}.
     *
     * @return the response body
     */
    public String downloadDarwinX86Sha256() {
        return downloadDarwinX86Sha256(RequestOptions.none());
    }

    /**
     * {@code GET /downloads/hfctl-darwin-x86_64.sha256}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public String downloadDarwinX86Sha256(final RequestOptions requestOptions) {
        return exchangeDownloadDarwinX86Sha256(requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<String> exchangeDownloadDarwinX86Sha256(
            final RequestOptions requestOptions) {
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("downloads/hfctl-darwin-x86_64.sha256")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningText();
    }

    /**
     * {@code GET /downloads/hfctl-linux-aarch64}.
     *
     * @return the response body
     */
    public byte[] downloadAarch64() {
        return downloadAarch64(RequestOptions.none());
    }

    /**
     * {@code GET /downloads/hfctl-linux-aarch64}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public byte[] downloadAarch64(final RequestOptions requestOptions) {
        return exchangeDownloadAarch64(requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<byte[]> exchangeDownloadAarch64(
            final RequestOptions requestOptions) {
        HttpUrl url =
                client.newUrlBuilder().addPathSegments("downloads/hfctl-linux-aarch64").build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningBytes();
    }

    /**
     * {@code GET /downloads/hfctl-linux-aarch64.sha256}.
     *
     * @return the response body
     */
    public String downloadAarch64Sha256() {
        return downloadAarch64Sha256(RequestOptions.none());
    }

    /**
     * {@code GET /downloads/hfctl-linux-aarch64.sha256}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public String downloadAarch64Sha256(final RequestOptions requestOptions) {
        return exchangeDownloadAarch64Sha256(requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<String> exchangeDownloadAarch64Sha256(
            final RequestOptions requestOptions) {
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("downloads/hfctl-linux-aarch64.sha256")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningText();
    }

    /**
     * {@code GET /downloads/hfctl-linux-x86_64}.
     *
     * @return the response body
     */
    public byte[] downloadX86() {
        return downloadX86(RequestOptions.none());
    }

    /**
     * {@code GET /downloads/hfctl-linux-x86_64}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public byte[] downloadX86(final RequestOptions requestOptions) {
        return exchangeDownloadX86(requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<byte[]> exchangeDownloadX86(final RequestOptions requestOptions) {
        HttpUrl url =
                client.newUrlBuilder().addPathSegments("downloads/hfctl-linux-x86_64").build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningBytes();
    }

    /**
     * {@code GET /downloads/hfctl-linux-x86_64.sha256}.
     *
     * @return the response body
     */
    public String downloadX86Sha256() {
        return downloadX86Sha256(RequestOptions.none());
    }

    /**
     * {@code GET /downloads/hfctl-linux-x86_64.sha256}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public String downloadX86Sha256(final RequestOptions requestOptions) {
        return exchangeDownloadX86Sha256(requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<String> exchangeDownloadX86Sha256(
            final RequestOptions requestOptions) {
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("downloads/hfctl-linux-x86_64.sha256")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningText();
    }

    /**
     * {@code GET /downloads/hfctl-windows-x86_64.exe}.
     *
     * @return the response body
     */
    public byte[] downloadWindowsX86() {
        return downloadWindowsX86(RequestOptions.none());
    }

    /**
     * {@code GET /downloads/hfctl-windows-x86_64.exe}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public byte[] downloadWindowsX86(final RequestOptions requestOptions) {
        return exchangeDownloadWindowsX86(requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<byte[]> exchangeDownloadWindowsX86(
            final RequestOptions requestOptions) {
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("downloads/hfctl-windows-x86_64.exe")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningBytes();
    }

    /**
     * {@code GET /downloads/hfctl-windows-x86_64.exe.sha256}.
     *
     * @return the response body
     */
    public String downloadWindowsX86Sha256() {
        return downloadWindowsX86Sha256(RequestOptions.none());
    }

    /**
     * {@code GET /downloads/hfctl-windows-x86_64.exe.sha256}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public String downloadWindowsX86Sha256(final RequestOptions requestOptions) {
        return exchangeDownloadWindowsX86Sha256(requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<String> exchangeDownloadWindowsX86Sha256(
            final RequestOptions requestOptions) {
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("downloads/hfctl-windows-x86_64.exe.sha256")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningText();
    }

    /**
     * {@code GET /downloads/install.ps1}.
     *
     * @return the response body
     */
    public String downloadInstallPs1() {
        return downloadInstallPs1(RequestOptions.none());
    }

    /**
     * {@code GET /downloads/install.ps1}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public String downloadInstallPs1(final RequestOptions requestOptions) {
        return exchangeDownloadInstallPs1(requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<String> exchangeDownloadInstallPs1(
            final RequestOptions requestOptions) {
        HttpUrl url = client.newUrlBuilder().addPathSegments("downloads/install.ps1").build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returningText();
    }

    /**
     * {@code GET /downloads/install.sh}.
     *
     * @return the response body
     */
    public String downloadInstallSh() {
        return downloadInstallSh(RequestOptions.none());
    }

    /**
     * {@code GET /downloads/install.sh}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public String downloadInstallSh(final RequestOptions requestOptions) {
        return exchangeDownloadInstallSh(requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<String> exchangeDownloadInstallSh(
            final RequestOptions requestOptions) {
        HttpUrl url = client.newUrlBuilder().addPathSegments("downloads/install.sh").build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returningText();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/cli/version}.
         *
         * @return the status, headers and body
         */
        public ApiResponse<CliVersionResponse> retrieveVersion() {
            return retrieveVersion(RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/cli/version}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CliVersionResponse> retrieveVersion(
                final RequestOptions requestOptions) {
            return Cli.this.exchangeRetrieveVersion(requestOptions).sendRaw();
        }

        /**
         * {@code GET /downloads/hfctl-darwin-aarch64}.
         *
         * @return the status, headers and body
         */
        public ApiResponse<byte[]> downloadDarwinAarch64() {
            return downloadDarwinAarch64(RequestOptions.none());
        }

        /**
         * {@code GET /downloads/hfctl-darwin-aarch64}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<byte[]> downloadDarwinAarch64(final RequestOptions requestOptions) {
            return Cli.this.exchangeDownloadDarwinAarch64(requestOptions).sendRaw();
        }

        /**
         * {@code GET /downloads/hfctl-darwin-aarch64.sha256}.
         *
         * @return the status, headers and body
         */
        public ApiResponse<String> downloadDarwinAarch64Sha256() {
            return downloadDarwinAarch64Sha256(RequestOptions.none());
        }

        /**
         * {@code GET /downloads/hfctl-darwin-aarch64.sha256}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<String> downloadDarwinAarch64Sha256(
                final RequestOptions requestOptions) {
            return Cli.this.exchangeDownloadDarwinAarch64Sha256(requestOptions).sendRaw();
        }

        /**
         * {@code GET /downloads/hfctl-darwin-x86_64}.
         *
         * @return the status, headers and body
         */
        public ApiResponse<byte[]> downloadDarwinX86() {
            return downloadDarwinX86(RequestOptions.none());
        }

        /**
         * {@code GET /downloads/hfctl-darwin-x86_64}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<byte[]> downloadDarwinX86(final RequestOptions requestOptions) {
            return Cli.this.exchangeDownloadDarwinX86(requestOptions).sendRaw();
        }

        /**
         * {@code GET /downloads/hfctl-darwin-x86_64.sha256}.
         *
         * @return the status, headers and body
         */
        public ApiResponse<String> downloadDarwinX86Sha256() {
            return downloadDarwinX86Sha256(RequestOptions.none());
        }

        /**
         * {@code GET /downloads/hfctl-darwin-x86_64.sha256}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<String> downloadDarwinX86Sha256(final RequestOptions requestOptions) {
            return Cli.this.exchangeDownloadDarwinX86Sha256(requestOptions).sendRaw();
        }

        /**
         * {@code GET /downloads/hfctl-linux-aarch64}.
         *
         * @return the status, headers and body
         */
        public ApiResponse<byte[]> downloadAarch64() {
            return downloadAarch64(RequestOptions.none());
        }

        /**
         * {@code GET /downloads/hfctl-linux-aarch64}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<byte[]> downloadAarch64(final RequestOptions requestOptions) {
            return Cli.this.exchangeDownloadAarch64(requestOptions).sendRaw();
        }

        /**
         * {@code GET /downloads/hfctl-linux-aarch64.sha256}.
         *
         * @return the status, headers and body
         */
        public ApiResponse<String> downloadAarch64Sha256() {
            return downloadAarch64Sha256(RequestOptions.none());
        }

        /**
         * {@code GET /downloads/hfctl-linux-aarch64.sha256}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<String> downloadAarch64Sha256(final RequestOptions requestOptions) {
            return Cli.this.exchangeDownloadAarch64Sha256(requestOptions).sendRaw();
        }

        /**
         * {@code GET /downloads/hfctl-linux-x86_64}.
         *
         * @return the status, headers and body
         */
        public ApiResponse<byte[]> downloadX86() {
            return downloadX86(RequestOptions.none());
        }

        /**
         * {@code GET /downloads/hfctl-linux-x86_64}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<byte[]> downloadX86(final RequestOptions requestOptions) {
            return Cli.this.exchangeDownloadX86(requestOptions).sendRaw();
        }

        /**
         * {@code GET /downloads/hfctl-linux-x86_64.sha256}.
         *
         * @return the status, headers and body
         */
        public ApiResponse<String> downloadX86Sha256() {
            return downloadX86Sha256(RequestOptions.none());
        }

        /**
         * {@code GET /downloads/hfctl-linux-x86_64.sha256}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<String> downloadX86Sha256(final RequestOptions requestOptions) {
            return Cli.this.exchangeDownloadX86Sha256(requestOptions).sendRaw();
        }

        /**
         * {@code GET /downloads/hfctl-windows-x86_64.exe}.
         *
         * @return the status, headers and body
         */
        public ApiResponse<byte[]> downloadWindowsX86() {
            return downloadWindowsX86(RequestOptions.none());
        }

        /**
         * {@code GET /downloads/hfctl-windows-x86_64.exe}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<byte[]> downloadWindowsX86(final RequestOptions requestOptions) {
            return Cli.this.exchangeDownloadWindowsX86(requestOptions).sendRaw();
        }

        /**
         * {@code GET /downloads/hfctl-windows-x86_64.exe.sha256}.
         *
         * @return the status, headers and body
         */
        public ApiResponse<String> downloadWindowsX86Sha256() {
            return downloadWindowsX86Sha256(RequestOptions.none());
        }

        /**
         * {@code GET /downloads/hfctl-windows-x86_64.exe.sha256}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<String> downloadWindowsX86Sha256(final RequestOptions requestOptions) {
            return Cli.this.exchangeDownloadWindowsX86Sha256(requestOptions).sendRaw();
        }

        /**
         * {@code GET /downloads/install.ps1}.
         *
         * @return the status, headers and body
         */
        public ApiResponse<String> downloadInstallPs1() {
            return downloadInstallPs1(RequestOptions.none());
        }

        /**
         * {@code GET /downloads/install.ps1}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<String> downloadInstallPs1(final RequestOptions requestOptions) {
            return Cli.this.exchangeDownloadInstallPs1(requestOptions).sendRaw();
        }

        /**
         * {@code GET /downloads/install.sh}.
         *
         * @return the status, headers and body
         */
        public ApiResponse<String> downloadInstallSh() {
            return downloadInstallSh(RequestOptions.none());
        }

        /**
         * {@code GET /downloads/install.sh}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<String> downloadInstallSh(final RequestOptions requestOptions) {
            return Cli.this.exchangeDownloadInstallSh(requestOptions).sendRaw();
        }
    }
}
