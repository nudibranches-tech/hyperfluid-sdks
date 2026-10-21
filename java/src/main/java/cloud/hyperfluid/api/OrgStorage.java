// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.OrgStorageView;
import cloud.hyperfluid.models.PatchOrgStorageRequest;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code org_storage} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class OrgStorage {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final OrgStorageHarbors harbors;

    private final OrgStorageZones zones;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public OrgStorage(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.harbors = new OrgStorageHarbors(client);

        this.zones = new OrgStorageZones(client);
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
     * The {@code harbors} operations.
     *
     * @return the operations
     */
    public OrgStorageHarbors harbors() {
        return harbors;
    }

    /**
     * The {@code zones} operations.
     *
     * @return the operations
     */
    public OrgStorageZones zones() {
        return zones;
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/storage}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public OrgStorageView retrieveOrganizationStorage(final UUID organizationId) {
        return retrieveOrganizationStorage(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/storage}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public OrgStorageView retrieveOrganizationStorage(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeRetrieveOrganizationStorage(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<OrgStorageView> exchangeRetrieveOrganizationStorage(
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
                        .addPathSegments("storage")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(OrgStorageView.class);
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/storage}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param patchOrgStorageRequest the request body
     * @return the response body
     */
    public OrgStorageView updateOrganizationStorage(
            final UUID organizationId, final PatchOrgStorageRequest patchOrgStorageRequest) {
        return updateOrganizationStorage(
                organizationId, patchOrgStorageRequest, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/storage}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param patchOrgStorageRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public OrgStorageView updateOrganizationStorage(
            final UUID organizationId,
            final PatchOrgStorageRequest patchOrgStorageRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdateOrganizationStorage(
                        organizationId, patchOrgStorageRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<OrgStorageView> exchangeUpdateOrganizationStorage(
            final UUID organizationId,
            final PatchOrgStorageRequest patchOrgStorageRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(patchOrgStorageRequest, "body");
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
                        .addPathSegments("storage")
                        .build();
        return client.call("PATCH", url)
                .json(patchOrgStorageRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(OrgStorageView.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code harbors} operations.
         *
         * @return the operations
         */
        public OrgStorageHarbors.WithRawResponse harbors() {
            return OrgStorage.this.harbors.withRawResponse();
        }

        /**
         * The {@code zones} operations.
         *
         * @return the operations
         */
        public OrgStorageZones.WithRawResponse zones() {
            return OrgStorage.this.zones.withRawResponse();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/storage}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<OrgStorageView> retrieveOrganizationStorage(final UUID organizationId) {
            return retrieveOrganizationStorage(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/storage}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<OrgStorageView> retrieveOrganizationStorage(
                final UUID organizationId, final RequestOptions requestOptions) {
            return OrgStorage.this
                    .exchangeRetrieveOrganizationStorage(organizationId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/storage}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param patchOrgStorageRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<OrgStorageView> updateOrganizationStorage(
                final UUID organizationId, final PatchOrgStorageRequest patchOrgStorageRequest) {
            return updateOrganizationStorage(
                    organizationId, patchOrgStorageRequest, RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/storage}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param patchOrgStorageRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<OrgStorageView> updateOrganizationStorage(
                final UUID organizationId,
                final PatchOrgStorageRequest patchOrgStorageRequest,
                final RequestOptions requestOptions) {
            return OrgStorage.this
                    .exchangeUpdateOrganizationStorage(
                            organizationId, patchOrgStorageRequest, requestOptions)
                    .sendRaw();
        }
    }
}
