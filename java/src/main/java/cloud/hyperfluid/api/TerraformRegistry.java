// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.VersionsResponse;

import okhttp3.HttpUrl;

import java.util.List;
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
        return client.withSecurity(List.of())
                .call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(VersionsResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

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
    }
}
