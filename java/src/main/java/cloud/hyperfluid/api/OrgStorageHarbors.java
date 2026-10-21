// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.HarborStorageBindingView;
import cloud.hyperfluid.models.PatchHarborStorageBindingRequest;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code org_storage.harbors} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class OrgStorageHarbors {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final OrgStorageHarborsZones zones;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public OrgStorageHarbors(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.zones = new OrgStorageHarborsZones(client);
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
     * The {@code zones} operations.
     *
     * @return the operations
     */
    public OrgStorageHarborsZones zones() {
        return zones;
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/storage/harbors}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public List<HarborStorageBindingView> list(final UUID organizationId) {
        return list(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/storage/harbors}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<HarborStorageBindingView> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeList(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<HarborStorageBindingView>> exchangeList(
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
                        .addPathSegments("storage/harbors")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<HarborStorageBindingView>>() {});
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborSlug the {@code harbor_slug} path parameter
     * @param patchHarborStorageBindingRequest the request body
     * @return the response body
     */
    public HarborStorageBindingView update(
            final UUID organizationId,
            final String harborSlug,
            final PatchHarborStorageBindingRequest patchHarborStorageBindingRequest) {
        return update(
                organizationId,
                harborSlug,
                patchHarborStorageBindingRequest,
                RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborSlug the {@code harbor_slug} path parameter
     * @param patchHarborStorageBindingRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public HarborStorageBindingView update(
            final UUID organizationId,
            final String harborSlug,
            final PatchHarborStorageBindingRequest patchHarborStorageBindingRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdate(
                        organizationId,
                        harborSlug,
                        patchHarborStorageBindingRequest,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<HarborStorageBindingView> exchangeUpdate(
            final UUID organizationId,
            final String harborSlug,
            final PatchHarborStorageBindingRequest patchHarborStorageBindingRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborSlug, "harbor_slug");
        Objects.requireNonNull(patchHarborStorageBindingRequest, "body");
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
                        .addPathSegments("storage/harbors")
                        .addPathSegment(Utils.pathSegment("harbor_slug", harborSlug))
                        .build();
        return client.call("PATCH", url)
                .json(patchHarborStorageBindingRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(HarborStorageBindingView.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code zones} operations.
         *
         * @return the operations
         */
        public OrgStorageHarborsZones.WithRawResponse zones() {
            return OrgStorageHarbors.this.zones.withRawResponse();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/storage/harbors}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<HarborStorageBindingView>> list(final UUID organizationId) {
            return list(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/storage/harbors}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<HarborStorageBindingView>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return OrgStorageHarbors.this.exchangeList(organizationId, requestOptions).sendRaw();
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborSlug the {@code harbor_slug} path parameter
         * @param patchHarborStorageBindingRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<HarborStorageBindingView> update(
                final UUID organizationId,
                final String harborSlug,
                final PatchHarborStorageBindingRequest patchHarborStorageBindingRequest) {
            return update(
                    organizationId,
                    harborSlug,
                    patchHarborStorageBindingRequest,
                    RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborSlug the {@code harbor_slug} path parameter
         * @param patchHarborStorageBindingRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<HarborStorageBindingView> update(
                final UUID organizationId,
                final String harborSlug,
                final PatchHarborStorageBindingRequest patchHarborStorageBindingRequest,
                final RequestOptions requestOptions) {
            return OrgStorageHarbors.this
                    .exchangeUpdate(
                            organizationId,
                            harborSlug,
                            patchHarborStorageBindingRequest,
                            requestOptions)
                    .sendRaw();
        }
    }
}
