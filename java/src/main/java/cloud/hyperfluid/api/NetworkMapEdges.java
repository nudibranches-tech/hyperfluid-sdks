// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.EdgeActionBody;
import cloud.hyperfluid.models.EdgeActionResponse;
import cloud.hyperfluid.models.EdgeTrafficResponse;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code network_map.edges} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class NetworkMapEdges {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public NetworkMapEdges(HyperfluidHttpClient client) {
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
     * Cut an edge: revoke the access it represents.
     *
     * <p>Writes the cut on the Hyperfluid object that declares the access (a <code>ContainerApp
     * </code>'s public ingress or internet egress, a <code>ServiceLink</code>); the operator
     * reconciles it. Needs the write permission on that resource.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param edgeId the {@code edge_id} path parameter
     * @param edgeActionBody the request body
     * @return the response body
     */
    public EdgeActionResponse cut(
            final UUID organizationId,
            final UUID harborId,
            final UUID edgeId,
            final EdgeActionBody edgeActionBody) {
        return cut(organizationId, harborId, edgeId, edgeActionBody, RequestOptions.none());
    }

    /**
     * Cut an edge: revoke the access it represents.
     *
     * <p>Writes the cut on the Hyperfluid object that declares the access (a <code>ContainerApp
     * </code>'s public ingress or internet egress, a <code>ServiceLink</code>); the operator
     * reconciles it. Needs the write permission on that resource.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param edgeId the {@code edge_id} path parameter
     * @param edgeActionBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public EdgeActionResponse cut(
            final UUID organizationId,
            final UUID harborId,
            final UUID edgeId,
            final EdgeActionBody edgeActionBody,
            final RequestOptions requestOptions) {
        return exchangeCut(organizationId, harborId, edgeId, edgeActionBody, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<EdgeActionResponse> exchangeCut(
            final UUID organizationId,
            final UUID harborId,
            final UUID edgeId,
            final EdgeActionBody edgeActionBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(edgeId, "edge_id");
        Objects.requireNonNull(edgeActionBody, "body");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("network-map/edges")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "edge_id",
                                        Utils.encodePathParam("edge_id", edgeId, "simple", false)))
                        .addPathSegments("cut")
                        .build();
        return client.call("POST", url)
                .json(edgeActionBody)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "503")
                .options(requestOptions)
                .returning(EdgeActionResponse.class);
    }

    /**
     * Restore a cut edge: bring the access back.
     *
     * <p>A cut a platform administrator made cannot be restored by the organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param edgeId the {@code edge_id} path parameter
     * @param edgeActionBody the request body
     * @return the response body
     */
    public EdgeActionResponse restore(
            final UUID organizationId,
            final UUID harborId,
            final UUID edgeId,
            final EdgeActionBody edgeActionBody) {
        return restore(organizationId, harborId, edgeId, edgeActionBody, RequestOptions.none());
    }

    /**
     * Restore a cut edge: bring the access back.
     *
     * <p>A cut a platform administrator made cannot be restored by the organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param edgeId the {@code edge_id} path parameter
     * @param edgeActionBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public EdgeActionResponse restore(
            final UUID organizationId,
            final UUID harborId,
            final UUID edgeId,
            final EdgeActionBody edgeActionBody,
            final RequestOptions requestOptions) {
        return exchangeRestore(organizationId, harborId, edgeId, edgeActionBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<EdgeActionResponse> exchangeRestore(
            final UUID organizationId,
            final UUID harborId,
            final UUID edgeId,
            final EdgeActionBody edgeActionBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(edgeId, "edge_id");
        Objects.requireNonNull(edgeActionBody, "body");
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("network-map/edges")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "edge_id",
                                        Utils.encodePathParam("edge_id", edgeId, "simple", false)))
                        .addPathSegments("restore")
                        .build();
        return client.call("POST", url)
                .json(edgeActionBody)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "503")
                .options(requestOptions)
                .returning(EdgeActionResponse.class);
    }

    /**
     * The traffic of one edge over a window: forwarded and dropped flows a second, their totals,
     * and why flows were dropped. <code>scope</code> says what the series count: <code>pair</code>
     * when both ends are workloads, <code>source_to_world</code> for an app's flows to the
     * internet, and <code>unsupported</code> (an empty series) when an end cannot be named to the
     * caller. <code>available: false</code> means the metrics store did not answer, which is not
     * the same as no traffic.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param edgeId the {@code edge_id} path parameter
     * @return the response body
     */
    public EdgeTrafficResponse retrieveTraffic(
            final UUID organizationId, final UUID harborId, final UUID edgeId) {
        return retrieveTraffic(
                organizationId,
                harborId,
                edgeId,
                NetworkMapEdgesRetrieveTrafficOptions.none(),
                RequestOptions.none());
    }

    /**
     * The traffic of one edge over a window: forwarded and dropped flows a second, their totals,
     * and why flows were dropped. <code>scope</code> says what the series count: <code>pair</code>
     * when both ends are workloads, <code>source_to_world</code> for an app's flows to the
     * internet, and <code>unsupported</code> (an empty series) when an end cannot be named to the
     * caller. <code>available: false</code> means the metrics store did not answer, which is not
     * the same as no traffic.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param edgeId the {@code edge_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public EdgeTrafficResponse retrieveTraffic(
            final UUID organizationId,
            final UUID harborId,
            final UUID edgeId,
            final NetworkMapEdgesRetrieveTrafficOptions options) {
        return retrieveTraffic(organizationId, harborId, edgeId, options, RequestOptions.none());
    }

    /**
     * The traffic of one edge over a window: forwarded and dropped flows a second, their totals,
     * and why flows were dropped. <code>scope</code> says what the series count: <code>pair</code>
     * when both ends are workloads, <code>source_to_world</code> for an app's flows to the
     * internet, and <code>unsupported</code> (an empty series) when an end cannot be named to the
     * caller. <code>available: false</code> means the metrics store did not answer, which is not
     * the same as no traffic.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param edgeId the {@code edge_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public EdgeTrafficResponse retrieveTraffic(
            final UUID organizationId,
            final UUID harborId,
            final UUID edgeId,
            final RequestOptions requestOptions) {
        return retrieveTraffic(
                organizationId,
                harborId,
                edgeId,
                NetworkMapEdgesRetrieveTrafficOptions.none(),
                requestOptions);
    }

    /**
     * The traffic of one edge over a window: forwarded and dropped flows a second, their totals,
     * and why flows were dropped. <code>scope</code> says what the series count: <code>pair</code>
     * when both ends are workloads, <code>source_to_world</code> for an app's flows to the
     * internet, and <code>unsupported</code> (an empty series) when an end cannot be named to the
     * caller. <code>available: false</code> means the metrics store did not answer, which is not
     * the same as no traffic.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param edgeId the {@code edge_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public EdgeTrafficResponse retrieveTraffic(
            final UUID organizationId,
            final UUID harborId,
            final UUID edgeId,
            final NetworkMapEdgesRetrieveTrafficOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieveTraffic(organizationId, harborId, edgeId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<EdgeTrafficResponse> exchangeRetrieveTraffic(
            final UUID organizationId,
            final UUID harborId,
            final UUID edgeId,
            final NetworkMapEdgesRetrieveTrafficOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(edgeId, "edge_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("network-map/edges")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "edge_id",
                                        Utils.encodePathParam("edge_id", edgeId, "simple", false)))
                        .addPathSegments("traffic");
        Long value1 = options.sinceSecs().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("since_secs", Utils.serializeQueryParam(value1));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returning(EdgeTrafficResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Cut an edge: revoke the access it represents.
         *
         * <p>Writes the cut on the Hyperfluid object that declares the access (a <code>ContainerApp
         * </code>'s public ingress or internet egress, a <code>ServiceLink</code>); the operator
         * reconciles it. Needs the write permission on that resource.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param edgeId the {@code edge_id} path parameter
         * @param edgeActionBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<EdgeActionResponse> cut(
                final UUID organizationId,
                final UUID harborId,
                final UUID edgeId,
                final EdgeActionBody edgeActionBody) {
            return cut(organizationId, harborId, edgeId, edgeActionBody, RequestOptions.none());
        }

        /**
         * Cut an edge: revoke the access it represents.
         *
         * <p>Writes the cut on the Hyperfluid object that declares the access (a <code>ContainerApp
         * </code>'s public ingress or internet egress, a <code>ServiceLink</code>); the operator
         * reconciles it. Needs the write permission on that resource.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param edgeId the {@code edge_id} path parameter
         * @param edgeActionBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<EdgeActionResponse> cut(
                final UUID organizationId,
                final UUID harborId,
                final UUID edgeId,
                final EdgeActionBody edgeActionBody,
                final RequestOptions requestOptions) {
            return NetworkMapEdges.this
                    .exchangeCut(organizationId, harborId, edgeId, edgeActionBody, requestOptions)
                    .sendRaw();
        }

        /**
         * Restore a cut edge: bring the access back.
         *
         * <p>A cut a platform administrator made cannot be restored by the organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param edgeId the {@code edge_id} path parameter
         * @param edgeActionBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<EdgeActionResponse> restore(
                final UUID organizationId,
                final UUID harborId,
                final UUID edgeId,
                final EdgeActionBody edgeActionBody) {
            return restore(organizationId, harborId, edgeId, edgeActionBody, RequestOptions.none());
        }

        /**
         * Restore a cut edge: bring the access back.
         *
         * <p>A cut a platform administrator made cannot be restored by the organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param edgeId the {@code edge_id} path parameter
         * @param edgeActionBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<EdgeActionResponse> restore(
                final UUID organizationId,
                final UUID harborId,
                final UUID edgeId,
                final EdgeActionBody edgeActionBody,
                final RequestOptions requestOptions) {
            return NetworkMapEdges.this
                    .exchangeRestore(
                            organizationId, harborId, edgeId, edgeActionBody, requestOptions)
                    .sendRaw();
        }

        /**
         * The traffic of one edge over a window: forwarded and dropped flows a second, their
         * totals, and why flows were dropped. <code>scope</code> says what the series count: <code>
         * pair</code> when both ends are workloads, <code>source_to_world</code> for an app's flows
         * to the internet, and <code>unsupported</code> (an empty series) when an end cannot be
         * named to the caller. <code>available: false</code> means the metrics store did not
         * answer, which is not the same as no traffic.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param edgeId the {@code edge_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<EdgeTrafficResponse> retrieveTraffic(
                final UUID organizationId, final UUID harborId, final UUID edgeId) {
            return retrieveTraffic(
                    organizationId,
                    harborId,
                    edgeId,
                    NetworkMapEdgesRetrieveTrafficOptions.none(),
                    RequestOptions.none());
        }

        /**
         * The traffic of one edge over a window: forwarded and dropped flows a second, their
         * totals, and why flows were dropped. <code>scope</code> says what the series count: <code>
         * pair</code> when both ends are workloads, <code>source_to_world</code> for an app's flows
         * to the internet, and <code>unsupported</code> (an empty series) when an end cannot be
         * named to the caller. <code>available: false</code> means the metrics store did not
         * answer, which is not the same as no traffic.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param edgeId the {@code edge_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<EdgeTrafficResponse> retrieveTraffic(
                final UUID organizationId,
                final UUID harborId,
                final UUID edgeId,
                final NetworkMapEdgesRetrieveTrafficOptions options) {
            return retrieveTraffic(
                    organizationId, harborId, edgeId, options, RequestOptions.none());
        }

        /**
         * The traffic of one edge over a window: forwarded and dropped flows a second, their
         * totals, and why flows were dropped. <code>scope</code> says what the series count: <code>
         * pair</code> when both ends are workloads, <code>source_to_world</code> for an app's flows
         * to the internet, and <code>unsupported</code> (an empty series) when an end cannot be
         * named to the caller. <code>available: false</code> means the metrics store did not
         * answer, which is not the same as no traffic.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param edgeId the {@code edge_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<EdgeTrafficResponse> retrieveTraffic(
                final UUID organizationId,
                final UUID harborId,
                final UUID edgeId,
                final RequestOptions requestOptions) {
            return retrieveTraffic(
                    organizationId,
                    harborId,
                    edgeId,
                    NetworkMapEdgesRetrieveTrafficOptions.none(),
                    requestOptions);
        }

        /**
         * The traffic of one edge over a window: forwarded and dropped flows a second, their
         * totals, and why flows were dropped. <code>scope</code> says what the series count: <code>
         * pair</code> when both ends are workloads, <code>source_to_world</code> for an app's flows
         * to the internet, and <code>unsupported</code> (an empty series) when an end cannot be
         * named to the caller. <code>available: false</code> means the metrics store did not
         * answer, which is not the same as no traffic.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param edgeId the {@code edge_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<EdgeTrafficResponse> retrieveTraffic(
                final UUID organizationId,
                final UUID harborId,
                final UUID edgeId,
                final NetworkMapEdgesRetrieveTrafficOptions options,
                final RequestOptions requestOptions) {
            return NetworkMapEdges.this
                    .exchangeRetrieveTraffic(
                            organizationId, harborId, edgeId, options, requestOptions)
                    .sendRaw();
        }
    }
}
