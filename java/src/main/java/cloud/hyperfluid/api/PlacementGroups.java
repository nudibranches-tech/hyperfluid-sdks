// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.PlacementGroupListing;
import cloud.hyperfluid.models.PlacementProduct;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code placement_groups} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class PlacementGroups {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final PlacementGroupsDefaults defaults;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public PlacementGroups(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.defaults = new PlacementGroupsDefaults(client);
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
     * The {@code defaults} operations.
     *
     * @return the operations
     */
    public PlacementGroupsDefaults defaults() {
        return defaults;
    }

    /**
     * The placements the organization may choose.
     *
     * <p>The shared pool is always first. Each option carries its machine and zone counts, never a
     * machine name. A create or an edit naming any other group is refused with 422 <code>
     * PLACEMENT_GROUP_NOT_USABLE</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public PlacementGroupListing list(final UUID organizationId) {
        return list(organizationId, PlacementGroupsListOptions.none(), RequestOptions.none());
    }

    /**
     * The placements the organization may choose.
     *
     * <p>The shared pool is always first. Each option carries its machine and zone counts, never a
     * machine name. A create or an edit naming any other group is refused with 422 <code>
     * PLACEMENT_GROUP_NOT_USABLE</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public PlacementGroupListing list(
            final UUID organizationId, final PlacementGroupsListOptions options) {
        return list(organizationId, options, RequestOptions.none());
    }

    /**
     * The placements the organization may choose.
     *
     * <p>The shared pool is always first. Each option carries its machine and zone counts, never a
     * machine name. A create or an edit naming any other group is refused with 422 <code>
     * PLACEMENT_GROUP_NOT_USABLE</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public PlacementGroupListing list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return list(organizationId, PlacementGroupsListOptions.none(), requestOptions);
    }

    /**
     * The placements the organization may choose.
     *
     * <p>The shared pool is always first. Each option carries its machine and zone counts, never a
     * machine name. A create or an edit naming any other group is refused with 422 <code>
     * PLACEMENT_GROUP_NOT_USABLE</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public PlacementGroupListing list(
            final UUID organizationId,
            final PlacementGroupsListOptions options,
            final RequestOptions requestOptions) {
        return exchangeList(organizationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<PlacementGroupListing> exchangeList(
            final UUID organizationId,
            final PlacementGroupsListOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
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
                        .addPathSegments("placement-groups");
        UUID value1 = options.harbor().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("harbor", Utils.serializeQueryParam(value1));
        }
        PlacementProduct value2 = options.product().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("product", Utils.serializeQueryParam(value2));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(PlacementGroupListing.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code defaults} operations.
         *
         * @return the operations
         */
        public PlacementGroupsDefaults.WithRawResponse defaults() {
            return PlacementGroups.this.defaults.withRawResponse();
        }

        /**
         * The placements the organization may choose.
         *
         * <p>The shared pool is always first. Each option carries its machine and zone counts,
         * never a machine name. A create or an edit naming any other group is refused with 422
         * <code>PLACEMENT_GROUP_NOT_USABLE</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<PlacementGroupListing> list(final UUID organizationId) {
            return list(organizationId, PlacementGroupsListOptions.none(), RequestOptions.none());
        }

        /**
         * The placements the organization may choose.
         *
         * <p>The shared pool is always first. Each option carries its machine and zone counts,
         * never a machine name. A create or an edit naming any other group is refused with 422
         * <code>PLACEMENT_GROUP_NOT_USABLE</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<PlacementGroupListing> list(
                final UUID organizationId, final PlacementGroupsListOptions options) {
            return list(organizationId, options, RequestOptions.none());
        }

        /**
         * The placements the organization may choose.
         *
         * <p>The shared pool is always first. Each option carries its machine and zone counts,
         * never a machine name. A create or an edit naming any other group is refused with 422
         * <code>PLACEMENT_GROUP_NOT_USABLE</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<PlacementGroupListing> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return list(organizationId, PlacementGroupsListOptions.none(), requestOptions);
        }

        /**
         * The placements the organization may choose.
         *
         * <p>The shared pool is always first. Each option carries its machine and zone counts,
         * never a machine name. A create or an edit naming any other group is refused with 422
         * <code>PLACEMENT_GROUP_NOT_USABLE</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<PlacementGroupListing> list(
                final UUID organizationId,
                final PlacementGroupsListOptions options,
                final RequestOptions requestOptions) {
            return PlacementGroups.this
                    .exchangeList(organizationId, options, requestOptions)
                    .sendRaw();
        }
    }
}
