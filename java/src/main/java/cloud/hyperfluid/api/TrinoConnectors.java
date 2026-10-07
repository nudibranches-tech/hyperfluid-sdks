// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.TrinoConnectorDescriptorResponse;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code trino_connectors} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class TrinoConnectors {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public TrinoConnectors(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/organizations/{organization_id}/trino/connectors}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public List<TrinoConnectorDescriptorResponse> listOrganizationTrinoConnectors(
            final UUID organizationId) {
        return listOrganizationTrinoConnectors(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/trino/connectors}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<TrinoConnectorDescriptorResponse> listOrganizationTrinoConnectors(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeListOrganizationTrinoConnectors(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<TrinoConnectorDescriptorResponse>>
            exchangeListOrganizationTrinoConnectors(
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
                        .addPathSegments("trino/connectors")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<TrinoConnectorDescriptorResponse>>() {});
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/trino/connectors}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<TrinoConnectorDescriptorResponse>> listOrganizationTrinoConnectors(
                final UUID organizationId) {
            return listOrganizationTrinoConnectors(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/trino/connectors}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<TrinoConnectorDescriptorResponse>> listOrganizationTrinoConnectors(
                final UUID organizationId, final RequestOptions requestOptions) {
            return TrinoConnectors.this
                    .exchangeListOrganizationTrinoConnectors(organizationId, requestOptions)
                    .sendRaw();
        }
    }
}
