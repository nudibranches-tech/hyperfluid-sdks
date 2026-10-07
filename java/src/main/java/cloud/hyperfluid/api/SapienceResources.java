// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.GpuResourcesResponse;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code sapience_resources} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class SapienceResources {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public SapienceResources(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/organizations/{organization_id}/sapience/gpu-resources}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public GpuResourcesResponse listOrganizationSapienceGpuResources(final UUID organizationId) {
        return listOrganizationSapienceGpuResources(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/sapience/gpu-resources}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public GpuResourcesResponse listOrganizationSapienceGpuResources(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeListOrganizationSapienceGpuResources(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<GpuResourcesResponse>
            exchangeListOrganizationSapienceGpuResources(
                    final UUID organizationId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        HttpUrl url =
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
                        .addPathSegments("sapience/gpu-resources")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "401", "403", "404", "500")
                .options(requestOptions)
                .returning(GpuResourcesResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/sapience/gpu-resources}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<GpuResourcesResponse> listOrganizationSapienceGpuResources(
                final UUID organizationId) {
            return listOrganizationSapienceGpuResources(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/sapience/gpu-resources}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<GpuResourcesResponse> listOrganizationSapienceGpuResources(
                final UUID organizationId, final RequestOptions requestOptions) {
            return SapienceResources.this
                    .exchangeListOrganizationSapienceGpuResources(organizationId, requestOptions)
                    .sendRaw();
        }
    }
}
