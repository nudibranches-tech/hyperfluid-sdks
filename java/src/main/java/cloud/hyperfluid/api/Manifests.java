// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.ApplyManifestsRequest;
import cloud.hyperfluid.models.ApplyManifestsResponse;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code manifests} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Manifests {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Manifests(HyperfluidHttpClient client) {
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
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/manifests/apply}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param applyManifestsRequest the request body
     * @return the response body
     */
    public ApplyManifestsResponse apply(
            final UUID organizationId,
            final UUID harborId,
            final ApplyManifestsRequest applyManifestsRequest) {
        return apply(
                organizationId,
                harborId,
                applyManifestsRequest,
                ManifestsApplyOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/manifests/apply}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param applyManifestsRequest the request body
     * @param options the optional parameters
     * @return the response body
     */
    public ApplyManifestsResponse apply(
            final UUID organizationId,
            final UUID harborId,
            final ApplyManifestsRequest applyManifestsRequest,
            final ManifestsApplyOptions options) {
        return apply(
                organizationId, harborId, applyManifestsRequest, options, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/manifests/apply}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param applyManifestsRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ApplyManifestsResponse apply(
            final UUID organizationId,
            final UUID harborId,
            final ApplyManifestsRequest applyManifestsRequest,
            final RequestOptions requestOptions) {
        return apply(
                organizationId,
                harborId,
                applyManifestsRequest,
                ManifestsApplyOptions.none(),
                requestOptions);
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/manifests/apply}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param applyManifestsRequest the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ApplyManifestsResponse apply(
            final UUID organizationId,
            final UUID harborId,
            final ApplyManifestsRequest applyManifestsRequest,
            final ManifestsApplyOptions options,
            final RequestOptions requestOptions) {
        return exchangeApply(
                        organizationId, harborId, applyManifestsRequest, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ApplyManifestsResponse> exchangeApply(
            final UUID organizationId,
            final UUID harborId,
            final ApplyManifestsRequest applyManifestsRequest,
            final ManifestsApplyOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(applyManifestsRequest, "body");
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
                        .addPathSegments("manifests/apply");
        Boolean value1 = options.dryRun().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("dry_run", Utils.serializeQueryParam(value1));
        }
        return client.call("POST", url.build())
                .json(applyManifestsRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "413",
                        "500")
                .options(requestOptions)
                .returning(ApplyManifestsResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/manifests/apply}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param applyManifestsRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<ApplyManifestsResponse> apply(
                final UUID organizationId,
                final UUID harborId,
                final ApplyManifestsRequest applyManifestsRequest) {
            return apply(
                    organizationId,
                    harborId,
                    applyManifestsRequest,
                    ManifestsApplyOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/manifests/apply}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param applyManifestsRequest the request body
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<ApplyManifestsResponse> apply(
                final UUID organizationId,
                final UUID harborId,
                final ApplyManifestsRequest applyManifestsRequest,
                final ManifestsApplyOptions options) {
            return apply(
                    organizationId,
                    harborId,
                    applyManifestsRequest,
                    options,
                    RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/manifests/apply}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param applyManifestsRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ApplyManifestsResponse> apply(
                final UUID organizationId,
                final UUID harborId,
                final ApplyManifestsRequest applyManifestsRequest,
                final RequestOptions requestOptions) {
            return apply(
                    organizationId,
                    harborId,
                    applyManifestsRequest,
                    ManifestsApplyOptions.none(),
                    requestOptions);
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/manifests/apply}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param applyManifestsRequest the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ApplyManifestsResponse> apply(
                final UUID organizationId,
                final UUID harborId,
                final ApplyManifestsRequest applyManifestsRequest,
                final ManifestsApplyOptions options,
                final RequestOptions requestOptions) {
            return Manifests.this
                    .exchangeApply(
                            organizationId,
                            harborId,
                            applyManifestsRequest,
                            options,
                            requestOptions)
                    .sendRaw();
        }
    }
}
