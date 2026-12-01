// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.NetworkDirection;
import cloud.hyperfluid.models.NetworkMapResponse;
import cloud.hyperfluid.models.NetworkVerdict;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code network_map} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class NetworkMap {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final NetworkMapEdges edges;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public NetworkMap(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.edges = new NetworkMapEdges(client);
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
     * The {@code edges} operations.
     *
     * @return the operations
     */
    public NetworkMapEdges edges() {
        return edges;
    }

    /**
     * The network map of an environment: what talks to what, in both directions, forwarded and
     * dropped, with the external network at the edge of it.
     *
     * <p>With <code>resource_kind</code> and <code>resource_name</code>, only the edges of that
     * resource. <code>collector</code> says whether the map can be trusted to be complete: an empty
     * map with an <code>unavailable</code> or <code>disabled</code> collector is an unobserved
     * network, not a quiet one.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public NetworkMapResponse retrieve(final UUID organizationId, final UUID harborId) {
        return retrieve(
                organizationId, harborId, NetworkMapRetrieveOptions.none(), RequestOptions.none());
    }

    /**
     * The network map of an environment: what talks to what, in both directions, forwarded and
     * dropped, with the external network at the edge of it.
     *
     * <p>With <code>resource_kind</code> and <code>resource_name</code>, only the edges of that
     * resource. <code>collector</code> says whether the map can be trusted to be complete: an empty
     * map with an <code>unavailable</code> or <code>disabled</code> collector is an unobserved
     * network, not a quiet one.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public NetworkMapResponse retrieve(
            final UUID organizationId,
            final UUID harborId,
            final NetworkMapRetrieveOptions options) {
        return retrieve(organizationId, harborId, options, RequestOptions.none());
    }

    /**
     * The network map of an environment: what talks to what, in both directions, forwarded and
     * dropped, with the external network at the edge of it.
     *
     * <p>With <code>resource_kind</code> and <code>resource_name</code>, only the edges of that
     * resource. <code>collector</code> says whether the map can be trusted to be complete: an empty
     * map with an <code>unavailable</code> or <code>disabled</code> collector is an unobserved
     * network, not a quiet one.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public NetworkMapResponse retrieve(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return retrieve(organizationId, harborId, NetworkMapRetrieveOptions.none(), requestOptions);
    }

    /**
     * The network map of an environment: what talks to what, in both directions, forwarded and
     * dropped, with the external network at the edge of it.
     *
     * <p>With <code>resource_kind</code> and <code>resource_name</code>, only the edges of that
     * resource. <code>collector</code> says whether the map can be trusted to be complete: an empty
     * map with an <code>unavailable</code> or <code>disabled</code> collector is an unobserved
     * network, not a quiet one.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public NetworkMapResponse retrieve(
            final UUID organizationId,
            final UUID harborId,
            final NetworkMapRetrieveOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, harborId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<NetworkMapResponse> exchangeRetrieve(
            final UUID organizationId,
            final UUID harborId,
            final NetworkMapRetrieveOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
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
                        .addPathSegments("network-map");
        Long value1 = options.sinceSecs().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("since_secs", Utils.serializeQueryParam(value1));
        }
        NetworkDirection value2 = options.direction().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("direction", Utils.serializeQueryParam(value2));
        }
        NetworkVerdict value3 = options.verdict().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("verdict", Utils.serializeQueryParam(value3));
        }
        Boolean value4 = options.externalOnly().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("external_only", Utils.serializeQueryParam(value4));
        }
        String value5 = options.resourceKind().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("resource_kind", value5);
        }
        String value6 = options.resourceName().orElse(null);
        if (value6 != null) {
            url.addQueryParameter("resource_name", value6);
        }
        Boolean value7 = options.includeDeclared().orElse(null);
        if (value7 != null) {
            url.addQueryParameter("include_declared", Utils.serializeQueryParam(value7));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returning(NetworkMapResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code edges} operations.
         *
         * @return the operations
         */
        public NetworkMapEdges.WithRawResponse edges() {
            return NetworkMap.this.edges.withRawResponse();
        }

        /**
         * The network map of an environment: what talks to what, in both directions, forwarded and
         * dropped, with the external network at the edge of it.
         *
         * <p>With <code>resource_kind</code> and <code>resource_name</code>, only the edges of that
         * resource. <code>collector</code> says whether the map can be trusted to be complete: an
         * empty map with an <code>unavailable</code> or <code>disabled</code> collector is an
         * unobserved network, not a quiet one.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<NetworkMapResponse> retrieve(
                final UUID organizationId, final UUID harborId) {
            return retrieve(
                    organizationId,
                    harborId,
                    NetworkMapRetrieveOptions.none(),
                    RequestOptions.none());
        }

        /**
         * The network map of an environment: what talks to what, in both directions, forwarded and
         * dropped, with the external network at the edge of it.
         *
         * <p>With <code>resource_kind</code> and <code>resource_name</code>, only the edges of that
         * resource. <code>collector</code> says whether the map can be trusted to be complete: an
         * empty map with an <code>unavailable</code> or <code>disabled</code> collector is an
         * unobserved network, not a quiet one.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<NetworkMapResponse> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final NetworkMapRetrieveOptions options) {
            return retrieve(organizationId, harborId, options, RequestOptions.none());
        }

        /**
         * The network map of an environment: what talks to what, in both directions, forwarded and
         * dropped, with the external network at the edge of it.
         *
         * <p>With <code>resource_kind</code> and <code>resource_name</code>, only the edges of that
         * resource. <code>collector</code> says whether the map can be trusted to be complete: an
         * empty map with an <code>unavailable</code> or <code>disabled</code> collector is an
         * unobserved network, not a quiet one.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<NetworkMapResponse> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return retrieve(
                    organizationId, harborId, NetworkMapRetrieveOptions.none(), requestOptions);
        }

        /**
         * The network map of an environment: what talks to what, in both directions, forwarded and
         * dropped, with the external network at the edge of it.
         *
         * <p>With <code>resource_kind</code> and <code>resource_name</code>, only the edges of that
         * resource. <code>collector</code> says whether the map can be trusted to be complete: an
         * empty map with an <code>unavailable</code> or <code>disabled</code> collector is an
         * unobserved network, not a quiet one.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<NetworkMapResponse> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final NetworkMapRetrieveOptions options,
                final RequestOptions requestOptions) {
            return NetworkMap.this
                    .exchangeRetrieve(organizationId, harborId, options, requestOptions)
                    .sendRaw();
        }
    }
}
