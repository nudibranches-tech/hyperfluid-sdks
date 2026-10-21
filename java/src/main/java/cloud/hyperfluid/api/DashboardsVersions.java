// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.Dashboard;
import cloud.hyperfluid.models.DashboardVersionSummary;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code dashboards.versions} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class DashboardsVersions {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public DashboardsVersions(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param dashboardId the {@code dashboard_id} path parameter
     * @return the response body
     */
    public List<DashboardVersionSummary> list(final UUID harborId, final UUID dashboardId) {
        return list(harborId, dashboardId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param dashboardId the {@code dashboard_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<DashboardVersionSummary> list(
            final UUID harborId, final UUID dashboardId, final RequestOptions requestOptions) {
        return exchangeList(harborId, dashboardId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<DashboardVersionSummary>> exchangeList(
            final UUID harborId, final UUID dashboardId, final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(dashboardId, "dashboard_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("dashboards")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "dashboard_id",
                                        Utils.encodePathParam(
                                                "dashboard_id", dashboardId, "simple", false)))
                        .addPathSegments("versions")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<DashboardVersionSummary>>() {});
    }

    /**
     * {@code POST
     * /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions/{version_no}/restore}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param dashboardId the {@code dashboard_id} path parameter
     * @param versionNo the {@code version_no} path parameter
     * @return the response body
     */
    public Dashboard restore(final UUID harborId, final UUID dashboardId, final Integer versionNo) {
        return restore(harborId, dashboardId, versionNo, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions/{version_no}/restore}.
     *
     * @param harborId the {@code harbor_id} path parameter
     * @param dashboardId the {@code dashboard_id} path parameter
     * @param versionNo the {@code version_no} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Dashboard restore(
            final UUID harborId,
            final UUID dashboardId,
            final Integer versionNo,
            final RequestOptions requestOptions) {
        return exchangeRestore(harborId, dashboardId, versionNo, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Dashboard> exchangeRestore(
            final UUID harborId,
            final UUID dashboardId,
            final Integer versionNo,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(dashboardId, "dashboard_id");
        Objects.requireNonNull(versionNo, "version_no");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("dashboards")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "dashboard_id",
                                        Utils.encodePathParam(
                                                "dashboard_id", dashboardId, "simple", false)))
                        .addPathSegments("versions")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "version_no",
                                        Utils.encodePathParam(
                                                "version_no", versionNo, "simple", false)))
                        .addPathSegments("restore")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(Dashboard.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param dashboardId the {@code dashboard_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<DashboardVersionSummary>> list(
                final UUID harborId, final UUID dashboardId) {
            return list(harborId, dashboardId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param dashboardId the {@code dashboard_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<DashboardVersionSummary>> list(
                final UUID harborId, final UUID dashboardId, final RequestOptions requestOptions) {
            return DashboardsVersions.this
                    .exchangeList(harborId, dashboardId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions/{version_no}/restore}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param dashboardId the {@code dashboard_id} path parameter
         * @param versionNo the {@code version_no} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Dashboard> restore(
                final UUID harborId, final UUID dashboardId, final Integer versionNo) {
            return restore(harborId, dashboardId, versionNo, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions/{version_no}/restore}.
         *
         * @param harborId the {@code harbor_id} path parameter
         * @param dashboardId the {@code dashboard_id} path parameter
         * @param versionNo the {@code version_no} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Dashboard> restore(
                final UUID harborId,
                final UUID dashboardId,
                final Integer versionNo,
                final RequestOptions requestOptions) {
            return DashboardsVersions.this
                    .exchangeRestore(harborId, dashboardId, versionNo, requestOptions)
                    .sendRaw();
        }
    }
}
