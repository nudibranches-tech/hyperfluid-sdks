// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.DiscoveryResponse;
import cloud.hyperfluid.models.DownloadResponse;
import cloud.hyperfluid.models.VersionsResponse;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code terraform_registry} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class TerraformRegistryAsync {
    private final TerraformRegistry sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public TerraformRegistryAsync(TerraformRegistry sync) {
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
     * {@code GET /.well-known/terraform.json}.
     *
     * @return the response body, once received
     */
    public CompletableFuture<DiscoveryResponse> retrieveTerraform() {
        return retrieveTerraform(RequestOptions.none());
    }

    /**
     * {@code GET /.well-known/terraform.json}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<DiscoveryResponse> retrieveTerraform(
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveTerraform(requestOptions).sendAsync();
    }

    /**
     * {@code GET /downloads/terraform-provider/{version}/{filename}}.
     *
     * @param version the {@code version} path parameter
     * @param filename the {@code filename} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> downloadArtifact(final String version, final String filename) {
        return downloadArtifact(version, filename, RequestOptions.none());
    }

    /**
     * {@code GET /downloads/terraform-provider/{version}/{filename}}.
     *
     * @param version the {@code version} path parameter
     * @param filename the {@code filename} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> downloadArtifact(
            final String version, final String filename, final RequestOptions requestOptions) {
        return sync.exchangeDownloadArtifact(version, filename, requestOptions).sendAsync();
    }

    /**
     * {@code GET /v1/providers/{namespace}/{provider_type}/versions}.
     *
     * @param namespace the {@code namespace} path parameter
     * @param providerType the {@code provider_type} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<VersionsResponse> listProviderVersions(
            final String namespace, final String providerType) {
        return listProviderVersions(namespace, providerType, RequestOptions.none());
    }

    /**
     * {@code GET /v1/providers/{namespace}/{provider_type}/versions}.
     *
     * @param namespace the {@code namespace} path parameter
     * @param providerType the {@code provider_type} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<VersionsResponse> listProviderVersions(
            final String namespace,
            final String providerType,
            final RequestOptions requestOptions) {
        return sync.exchangeListProviderVersions(namespace, providerType, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /v1/providers/{namespace}/{provider_type}/{version}/download/{os}/{arch}}.
     *
     * @param namespace the {@code namespace} path parameter
     * @param providerType the {@code provider_type} path parameter
     * @param version the {@code version} path parameter
     * @param os the {@code os} path parameter
     * @param arch the {@code arch} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<DownloadResponse> download(
            final String namespace,
            final String providerType,
            final String version,
            final String os,
            final String arch) {
        return download(namespace, providerType, version, os, arch, RequestOptions.none());
    }

    /**
     * {@code GET /v1/providers/{namespace}/{provider_type}/{version}/download/{os}/{arch}}.
     *
     * @param namespace the {@code namespace} path parameter
     * @param providerType the {@code provider_type} path parameter
     * @param version the {@code version} path parameter
     * @param os the {@code os} path parameter
     * @param arch the {@code arch} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<DownloadResponse> download(
            final String namespace,
            final String providerType,
            final String version,
            final String os,
            final String arch,
            final RequestOptions requestOptions) {
        return sync.exchangeDownload(namespace, providerType, version, os, arch, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /.well-known/terraform.json}.
         *
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DiscoveryResponse>> retrieveTerraform() {
            return retrieveTerraform(RequestOptions.none());
        }

        /**
         * {@code GET /.well-known/terraform.json}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DiscoveryResponse>> retrieveTerraform(
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveTerraform(requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /downloads/terraform-provider/{version}/{filename}}.
         *
         * @param version the {@code version} path parameter
         * @param filename the {@code filename} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> downloadArtifact(
                final String version, final String filename) {
            return downloadArtifact(version, filename, RequestOptions.none());
        }

        /**
         * {@code GET /downloads/terraform-provider/{version}/{filename}}.
         *
         * @param version the {@code version} path parameter
         * @param filename the {@code filename} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> downloadArtifact(
                final String version, final String filename, final RequestOptions requestOptions) {
            return sync.exchangeDownloadArtifact(version, filename, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /v1/providers/{namespace}/{provider_type}/versions}.
         *
         * @param namespace the {@code namespace} path parameter
         * @param providerType the {@code provider_type} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VersionsResponse>> listProviderVersions(
                final String namespace, final String providerType) {
            return listProviderVersions(namespace, providerType, RequestOptions.none());
        }

        /**
         * {@code GET /v1/providers/{namespace}/{provider_type}/versions}.
         *
         * @param namespace the {@code namespace} path parameter
         * @param providerType the {@code provider_type} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<VersionsResponse>> listProviderVersions(
                final String namespace,
                final String providerType,
                final RequestOptions requestOptions) {
            return sync.exchangeListProviderVersions(namespace, providerType, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /v1/providers/{namespace}/{provider_type}/{version}/download/{os}/{arch}}.
         *
         * @param namespace the {@code namespace} path parameter
         * @param providerType the {@code provider_type} path parameter
         * @param version the {@code version} path parameter
         * @param os the {@code os} path parameter
         * @param arch the {@code arch} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DownloadResponse>> download(
                final String namespace,
                final String providerType,
                final String version,
                final String os,
                final String arch) {
            return download(namespace, providerType, version, os, arch, RequestOptions.none());
        }

        /**
         * {@code GET /v1/providers/{namespace}/{provider_type}/{version}/download/{os}/{arch}}.
         *
         * @param namespace the {@code namespace} path parameter
         * @param providerType the {@code provider_type} path parameter
         * @param version the {@code version} path parameter
         * @param os the {@code os} path parameter
         * @param arch the {@code arch} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DownloadResponse>> download(
                final String namespace,
                final String providerType,
                final String version,
                final String os,
                final String arch,
                final RequestOptions requestOptions) {
            return sync.exchangeDownload(namespace, providerType, version, os, arch, requestOptions)
                    .sendRawAsync();
        }
    }
}
