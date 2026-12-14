// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.ForeignAirflowConnectionsResponse;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code airflow_connections} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class AirflowConnections {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final AirflowConnectionsConnections connections;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public AirflowConnections(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.connections = new AirflowConnectionsConnections(client);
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
     * The {@code connections} operations.
     *
     * @return the operations
     */
    public AirflowConnectionsConnections connections() {
        return connections;
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/airflows/{instance_id}/foreign-connections}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body
     */
    public ForeignAirflowConnectionsResponse listOrganizationAirflowForeignConnections(
            final UUID organizationId, final UUID instanceId) {
        return listOrganizationAirflowForeignConnections(
                organizationId, instanceId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/airflows/{instance_id}/foreign-connections}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ForeignAirflowConnectionsResponse listOrganizationAirflowForeignConnections(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return exchangeListOrganizationAirflowForeignConnections(
                        organizationId, instanceId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ForeignAirflowConnectionsResponse>
            exchangeListOrganizationAirflowForeignConnections(
                    final UUID organizationId,
                    final UUID instanceId,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(instanceId, "instance_id");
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
                        .addPathSegments("airflows")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "instance_id",
                                        Utils.encodePathParam(
                                                "instance_id", instanceId, "simple", false)))
                        .addPathSegments("foreign-connections")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(ForeignAirflowConnectionsResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code connections} operations.
         *
         * @return the operations
         */
        public AirflowConnectionsConnections.WithRawResponse connections() {
            return AirflowConnections.this.connections.withRawResponse();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/airflows/{instance_id}/foreign-connections}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ForeignAirflowConnectionsResponse>
                listOrganizationAirflowForeignConnections(
                        final UUID organizationId, final UUID instanceId) {
            return listOrganizationAirflowForeignConnections(
                    organizationId, instanceId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/airflows/{instance_id}/foreign-connections}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ForeignAirflowConnectionsResponse>
                listOrganizationAirflowForeignConnections(
                        final UUID organizationId,
                        final UUID instanceId,
                        final RequestOptions requestOptions) {
            return AirflowConnections.this
                    .exchangeListOrganizationAirflowForeignConnections(
                            organizationId, instanceId, requestOptions)
                    .sendRaw();
        }
    }
}
