// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.RedTeamEnvironmentOverview;
import cloud.hyperfluid.models.RedTeamOrganizationOverview;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code red_team} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class RedTeam {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final RedTeamFindings findings;

    private final RedTeamRepositories repositories;

    private final RedTeamRuns runs;

    private final RedTeamSchedules schedules;

    private final RedTeamSettings settings;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public RedTeam(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.findings = new RedTeamFindings(client);

        this.repositories = new RedTeamRepositories(client);

        this.runs = new RedTeamRuns(client);

        this.schedules = new RedTeamSchedules(client);

        this.settings = new RedTeamSettings(client);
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
     * The {@code findings} operations.
     *
     * @return the operations
     */
    public RedTeamFindings findings() {
        return findings;
    }

    /**
     * The {@code repositories} operations.
     *
     * @return the operations
     */
    public RedTeamRepositories repositories() {
        return repositories;
    }

    /**
     * The {@code runs} operations.
     *
     * @return the operations
     */
    public RedTeamRuns runs() {
        return runs;
    }

    /**
     * The {@code schedules} operations.
     *
     * @return the operations
     */
    public RedTeamSchedules schedules() {
        return schedules;
    }

    /**
     * The {@code settings} operations.
     *
     * @return the operations
     */
    public RedTeamSettings settings() {
        return settings;
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/overview}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public RedTeamEnvironmentOverview getRedTeamEnvironmentOverview(
            final UUID organizationId, final UUID harborId) {
        return getRedTeamEnvironmentOverview(organizationId, harborId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/overview}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public RedTeamEnvironmentOverview getRedTeamEnvironmentOverview(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeGetRedTeamEnvironmentOverview(organizationId, harborId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<RedTeamEnvironmentOverview> exchangeGetRedTeamEnvironmentOverview(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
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
                        .addPathSegments("red-team/overview")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(RedTeamEnvironmentOverview.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/red-team/overview}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public RedTeamOrganizationOverview getRedTeamOrganizationOverview(final UUID organizationId) {
        return getRedTeamOrganizationOverview(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/red-team/overview}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public RedTeamOrganizationOverview getRedTeamOrganizationOverview(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeGetRedTeamOrganizationOverview(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<RedTeamOrganizationOverview>
            exchangeGetRedTeamOrganizationOverview(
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
                        .addPathSegments("red-team/overview")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(RedTeamOrganizationOverview.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code findings} operations.
         *
         * @return the operations
         */
        public RedTeamFindings.WithRawResponse findings() {
            return RedTeam.this.findings.withRawResponse();
        }

        /**
         * The {@code repositories} operations.
         *
         * @return the operations
         */
        public RedTeamRepositories.WithRawResponse repositories() {
            return RedTeam.this.repositories.withRawResponse();
        }

        /**
         * The {@code runs} operations.
         *
         * @return the operations
         */
        public RedTeamRuns.WithRawResponse runs() {
            return RedTeam.this.runs.withRawResponse();
        }

        /**
         * The {@code schedules} operations.
         *
         * @return the operations
         */
        public RedTeamSchedules.WithRawResponse schedules() {
            return RedTeam.this.schedules.withRawResponse();
        }

        /**
         * The {@code settings} operations.
         *
         * @return the operations
         */
        public RedTeamSettings.WithRawResponse settings() {
            return RedTeam.this.settings.withRawResponse();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/overview}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<RedTeamEnvironmentOverview> getRedTeamEnvironmentOverview(
                final UUID organizationId, final UUID harborId) {
            return getRedTeamEnvironmentOverview(organizationId, harborId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/overview}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<RedTeamEnvironmentOverview> getRedTeamEnvironmentOverview(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return RedTeam.this
                    .exchangeGetRedTeamEnvironmentOverview(organizationId, harborId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/red-team/overview}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<RedTeamOrganizationOverview> getRedTeamOrganizationOverview(
                final UUID organizationId) {
            return getRedTeamOrganizationOverview(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/red-team/overview}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<RedTeamOrganizationOverview> getRedTeamOrganizationOverview(
                final UUID organizationId, final RequestOptions requestOptions) {
            return RedTeam.this
                    .exchangeGetRedTeamOrganizationOverview(organizationId, requestOptions)
                    .sendRaw();
        }
    }
}
