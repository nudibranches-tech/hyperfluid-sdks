// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.OrgStorageView;
import cloud.hyperfluid.models.StorageZoneView;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code org_storage.zones} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class OrgStorageZones {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public OrgStorageZones(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/organizations/{organization_id}/storage/zones}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public List<StorageZoneView> list(final UUID organizationId) {
        return list(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/storage/zones}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<StorageZoneView> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeList(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<StorageZoneView>> exchangeList(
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
                        .addPathSegments("storage/zones")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<StorageZoneView>>() {});
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/storage/zones/{zone_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param zoneId the {@code zone_id} path parameter
     * @return the response body
     */
    public OrgStorageView enable(final UUID organizationId, final String zoneId) {
        return enable(organizationId, zoneId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/storage/zones/{zone_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param zoneId the {@code zone_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public OrgStorageView enable(
            final UUID organizationId, final String zoneId, final RequestOptions requestOptions) {
        return exchangeEnable(organizationId, zoneId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<OrgStorageView> exchangeEnable(
            final UUID organizationId, final String zoneId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(zoneId, "zone_id");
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
                        .addPathSegments("storage/zones")
                        .addPathSegment(Utils.pathSegment("zone_id", zoneId))
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returning(OrgStorageView.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/storage/zones}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<StorageZoneView>> list(final UUID organizationId) {
            return list(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/storage/zones}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<StorageZoneView>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return OrgStorageZones.this.exchangeList(organizationId, requestOptions).sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/storage/zones/{zone_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param zoneId the {@code zone_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<OrgStorageView> enable(final UUID organizationId, final String zoneId) {
            return enable(organizationId, zoneId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/storage/zones/{zone_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param zoneId the {@code zone_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<OrgStorageView> enable(
                final UUID organizationId,
                final String zoneId,
                final RequestOptions requestOptions) {
            return OrgStorageZones.this
                    .exchangeEnable(organizationId, zoneId, requestOptions)
                    .sendRaw();
        }
    }
}
