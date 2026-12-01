// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.PlacementDefaults;
import cloud.hyperfluid.models.SetPlacementDefaultRequest;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code placement_groups.defaults} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class PlacementGroupsDefaults {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public PlacementGroupsDefaults(HyperfluidHttpClient client) {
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
     * The defaults the organization has set itself, per product, at organization level and per
     * harbor.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public PlacementDefaults list(final UUID organizationId) {
        return list(organizationId, RequestOptions.none());
    }

    /**
     * The defaults the organization has set itself, per product, at organization level and per
     * harbor.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public PlacementDefaults list(final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeList(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<PlacementDefaults> exchangeList(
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
                        .addPathSegments("placement-groups/defaults")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(PlacementDefaults.class);
    }

    /**
     * Set, or clear, the organization's default placement for one product at organization level or
     * in one harbor.
     *
     * <p>The group must already be usable by the organization: a default never gives access. The
     * default applies to the next workload created without a choice; nothing running moves or
     * restarts.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param setPlacementDefaultRequest the request body
     */
    public void update(
            final UUID organizationId,
            final SetPlacementDefaultRequest setPlacementDefaultRequest) {
        update(organizationId, setPlacementDefaultRequest, RequestOptions.none());
    }

    /**
     * Set, or clear, the organization's default placement for one product at organization level or
     * in one harbor.
     *
     * <p>The group must already be usable by the organization: a default never gives access. The
     * default applies to the next workload created without a choice; nothing running moves or
     * restarts.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param setPlacementDefaultRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void update(
            final UUID organizationId,
            final SetPlacementDefaultRequest setPlacementDefaultRequest,
            final RequestOptions requestOptions) {
        exchangeUpdate(organizationId, setPlacementDefaultRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeUpdate(
            final UUID organizationId,
            final SetPlacementDefaultRequest setPlacementDefaultRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(setPlacementDefaultRequest, "body");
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
                        .addPathSegments("placement-groups/defaults")
                        .build();
        return client.call("PUT", url)
                .json(setPlacementDefaultRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "403",
                        "404",
                        "409",
                        "422",
                        "500")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The defaults the organization has set itself, per product, at organization level and per
         * harbor.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<PlacementDefaults> list(final UUID organizationId) {
            return list(organizationId, RequestOptions.none());
        }

        /**
         * The defaults the organization has set itself, per product, at organization level and per
         * harbor.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<PlacementDefaults> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return PlacementGroupsDefaults.this
                    .exchangeList(organizationId, requestOptions)
                    .sendRaw();
        }

        /**
         * Set, or clear, the organization's default placement for one product at organization level
         * or in one harbor.
         *
         * <p>The group must already be usable by the organization: a default never gives access.
         * The default applies to the next workload created without a choice; nothing running moves
         * or restarts.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param setPlacementDefaultRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> update(
                final UUID organizationId,
                final SetPlacementDefaultRequest setPlacementDefaultRequest) {
            return update(organizationId, setPlacementDefaultRequest, RequestOptions.none());
        }

        /**
         * Set, or clear, the organization's default placement for one product at organization level
         * or in one harbor.
         *
         * <p>The group must already be usable by the organization: a default never gives access.
         * The default applies to the next workload created without a choice; nothing running moves
         * or restarts.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param setPlacementDefaultRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> update(
                final UUID organizationId,
                final SetPlacementDefaultRequest setPlacementDefaultRequest,
                final RequestOptions requestOptions) {
            return PlacementGroupsDefaults.this
                    .exchangeUpdate(organizationId, setPlacementDefaultRequest, requestOptions)
                    .sendRaw();
        }
    }
}
