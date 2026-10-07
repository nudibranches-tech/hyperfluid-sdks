// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.DiscoveryResponse;
import cloud.hyperfluid.models.DownloadResponse;
import cloud.hyperfluid.models.VersionsResponse;

import okhttp3.HttpUrl;

import java.util.Objects;

/**
 * The {@code terraform_registry} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class TerraformRegistry {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public TerraformRegistry(HyperfluidHttpClient client) {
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
     * {@code GET /.well-known/terraform.json}.
     *
     * @return the response body
     */
    public DiscoveryResponse retrieveTerraform() {
        return retrieveTerraform(RequestOptions.none());
    }

    /**
     * {@code GET /.well-known/terraform.json}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public DiscoveryResponse retrieveTerraform(final RequestOptions requestOptions) {
        return exchangeRetrieveTerraform(requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<DiscoveryResponse> exchangeRetrieveTerraform(
            final RequestOptions requestOptions) {
        HttpUrl url = client.newUrlBuilder().addPathSegments(".well-known/terraform.json").build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(DiscoveryResponse.class);
    }

    /**
     * {@code GET /downloads/terraform-provider/{version}/{filename}}.
     *
     * @param version the {@code version} path parameter
     * @param filename the {@code filename} path parameter
     */
    public void downloadArtifact(final String version, final String filename) {
        downloadArtifact(version, filename, RequestOptions.none());
    }

    /**
     * {@code GET /downloads/terraform-provider/{version}/{filename}}.
     *
     * @param version the {@code version} path parameter
     * @param filename the {@code filename} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void downloadArtifact(
            final String version, final String filename, final RequestOptions requestOptions) {
        exchangeDownloadArtifact(version, filename, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDownloadArtifact(
            final String version, final String filename, final RequestOptions requestOptions) {
        Objects.requireNonNull(version, "version");
        Objects.requireNonNull(filename, "filename");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("downloads/terraform-provider")
                        .addPathSegment(Utils.pathSegment("version", version))
                        .addPathSegment(Utils.pathSegment("filename", filename))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code GET /v1/providers/{namespace}/{provider_type}/versions}.
     *
     * @param namespace the {@code namespace} path parameter
     * @param providerType the {@code provider_type} path parameter
     * @return the response body
     */
    public VersionsResponse listProviderVersions(
            final String namespace, final String providerType) {
        return listProviderVersions(namespace, providerType, RequestOptions.none());
    }

    /**
     * {@code GET /v1/providers/{namespace}/{provider_type}/versions}.
     *
     * @param namespace the {@code namespace} path parameter
     * @param providerType the {@code provider_type} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public VersionsResponse listProviderVersions(
            final String namespace,
            final String providerType,
            final RequestOptions requestOptions) {
        return exchangeListProviderVersions(namespace, providerType, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<VersionsResponse> exchangeListProviderVersions(
            final String namespace,
            final String providerType,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(namespace, "namespace");
        Objects.requireNonNull(providerType, "provider_type");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("v1/providers")
                        .addPathSegment(Utils.pathSegment("namespace", namespace))
                        .addPathSegment(Utils.pathSegment("provider_type", providerType))
                        .addPathSegments("versions")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(VersionsResponse.class);
    }

    /**
     * {@code GET /v1/providers/{namespace}/{provider_type}/{version}/download/{os}/{arch}}.
     *
     * @param namespace the {@code namespace} path parameter
     * @param providerType the {@code provider_type} path parameter
     * @param version the {@code version} path parameter
     * @param os the {@code os} path parameter
     * @param arch the {@code arch} path parameter
     * @return the response body
     */
    public DownloadResponse download(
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
     * @return the response body
     */
    public DownloadResponse download(
            final String namespace,
            final String providerType,
            final String version,
            final String os,
            final String arch,
            final RequestOptions requestOptions) {
        return exchangeDownload(namespace, providerType, version, os, arch, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<DownloadResponse> exchangeDownload(
            final String namespace,
            final String providerType,
            final String version,
            final String os,
            final String arch,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(namespace, "namespace");
        Objects.requireNonNull(providerType, "provider_type");
        Objects.requireNonNull(version, "version");
        Objects.requireNonNull(os, "os");
        Objects.requireNonNull(arch, "arch");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("v1/providers")
                        .addPathSegment(Utils.pathSegment("namespace", namespace))
                        .addPathSegment(Utils.pathSegment("provider_type", providerType))
                        .addPathSegment(Utils.pathSegment("version", version))
                        .addPathSegments("download")
                        .addPathSegment(Utils.pathSegment("os", os))
                        .addPathSegment(Utils.pathSegment("arch", arch))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(DownloadResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /.well-known/terraform.json}.
         *
         * @return the status, headers and body
         */
        public ApiResponse<DiscoveryResponse> retrieveTerraform() {
            return retrieveTerraform(RequestOptions.none());
        }

        /**
         * {@code GET /.well-known/terraform.json}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<DiscoveryResponse> retrieveTerraform(
                final RequestOptions requestOptions) {
            return TerraformRegistry.this.exchangeRetrieveTerraform(requestOptions).sendRaw();
        }

        /**
         * {@code GET /downloads/terraform-provider/{version}/{filename}}.
         *
         * @param version the {@code version} path parameter
         * @param filename the {@code filename} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> downloadArtifact(final String version, final String filename) {
            return downloadArtifact(version, filename, RequestOptions.none());
        }

        /**
         * {@code GET /downloads/terraform-provider/{version}/{filename}}.
         *
         * @param version the {@code version} path parameter
         * @param filename the {@code filename} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> downloadArtifact(
                final String version, final String filename, final RequestOptions requestOptions) {
            return TerraformRegistry.this
                    .exchangeDownloadArtifact(version, filename, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /v1/providers/{namespace}/{provider_type}/versions}.
         *
         * @param namespace the {@code namespace} path parameter
         * @param providerType the {@code provider_type} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<VersionsResponse> listProviderVersions(
                final String namespace, final String providerType) {
            return listProviderVersions(namespace, providerType, RequestOptions.none());
        }

        /**
         * {@code GET /v1/providers/{namespace}/{provider_type}/versions}.
         *
         * @param namespace the {@code namespace} path parameter
         * @param providerType the {@code provider_type} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<VersionsResponse> listProviderVersions(
                final String namespace,
                final String providerType,
                final RequestOptions requestOptions) {
            return TerraformRegistry.this
                    .exchangeListProviderVersions(namespace, providerType, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /v1/providers/{namespace}/{provider_type}/{version}/download/{os}/{arch}}.
         *
         * @param namespace the {@code namespace} path parameter
         * @param providerType the {@code provider_type} path parameter
         * @param version the {@code version} path parameter
         * @param os the {@code os} path parameter
         * @param arch the {@code arch} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<DownloadResponse> download(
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
         * @return the status, headers and body
         */
        public ApiResponse<DownloadResponse> download(
                final String namespace,
                final String providerType,
                final String version,
                final String os,
                final String arch,
                final RequestOptions requestOptions) {
            return TerraformRegistry.this
                    .exchangeDownload(namespace, providerType, version, os, arch, requestOptions)
                    .sendRaw();
        }
    }
}
