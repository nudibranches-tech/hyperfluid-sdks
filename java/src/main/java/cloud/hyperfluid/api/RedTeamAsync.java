// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.RedTeamEnvironmentOverview;
import cloud.hyperfluid.models.RedTeamOrganizationOverview;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code red_team} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class RedTeamAsync {
    private final RedTeam sync;
    private final WithRawResponse withRawResponse;

    private final RedTeamFindingsAsync findings;

    private final RedTeamRepositoriesAsync repositories;

    private final RedTeamRunsAsync runs;

    private final RedTeamSchedulesAsync schedules;

    private final RedTeamSettingsAsync settings;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public RedTeamAsync(RedTeam sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.findings = new RedTeamFindingsAsync(sync.findings());

        this.repositories = new RedTeamRepositoriesAsync(sync.repositories());

        this.runs = new RedTeamRunsAsync(sync.runs());

        this.schedules = new RedTeamSchedulesAsync(sync.schedules());

        this.settings = new RedTeamSettingsAsync(sync.settings());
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
    public RedTeamFindingsAsync findings() {
        return findings;
    }

    /**
     * The {@code repositories} operations.
     *
     * @return the operations
     */
    public RedTeamRepositoriesAsync repositories() {
        return repositories;
    }

    /**
     * The {@code runs} operations.
     *
     * @return the operations
     */
    public RedTeamRunsAsync runs() {
        return runs;
    }

    /**
     * The {@code schedules} operations.
     *
     * @return the operations
     */
    public RedTeamSchedulesAsync schedules() {
        return schedules;
    }

    /**
     * The {@code settings} operations.
     *
     * @return the operations
     */
    public RedTeamSettingsAsync settings() {
        return settings;
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/overview}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<RedTeamEnvironmentOverview> getRedTeamEnvironmentOverview(
            final UUID organizationId, final UUID harborId) {
        return getRedTeamEnvironmentOverview(organizationId, harborId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/overview}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RedTeamEnvironmentOverview> getRedTeamEnvironmentOverview(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeGetRedTeamEnvironmentOverview(organizationId, harborId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/red-team/overview}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<RedTeamOrganizationOverview> getRedTeamOrganizationOverview(
            final UUID organizationId) {
        return getRedTeamOrganizationOverview(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/red-team/overview}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RedTeamOrganizationOverview> getRedTeamOrganizationOverview(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeGetRedTeamOrganizationOverview(organizationId, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code findings} operations.
         *
         * @return the operations
         */
        public RedTeamFindingsAsync.WithRawResponse findings() {
            return RedTeamAsync.this.findings.withRawResponse();
        }

        /**
         * The {@code repositories} operations.
         *
         * @return the operations
         */
        public RedTeamRepositoriesAsync.WithRawResponse repositories() {
            return RedTeamAsync.this.repositories.withRawResponse();
        }

        /**
         * The {@code runs} operations.
         *
         * @return the operations
         */
        public RedTeamRunsAsync.WithRawResponse runs() {
            return RedTeamAsync.this.runs.withRawResponse();
        }

        /**
         * The {@code schedules} operations.
         *
         * @return the operations
         */
        public RedTeamSchedulesAsync.WithRawResponse schedules() {
            return RedTeamAsync.this.schedules.withRawResponse();
        }

        /**
         * The {@code settings} operations.
         *
         * @return the operations
         */
        public RedTeamSettingsAsync.WithRawResponse settings() {
            return RedTeamAsync.this.settings.withRawResponse();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/overview}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RedTeamEnvironmentOverview>>
                getRedTeamEnvironmentOverview(final UUID organizationId, final UUID harborId) {
            return getRedTeamEnvironmentOverview(organizationId, harborId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/overview}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RedTeamEnvironmentOverview>>
                getRedTeamEnvironmentOverview(
                        final UUID organizationId,
                        final UUID harborId,
                        final RequestOptions requestOptions) {
            return sync.exchangeGetRedTeamEnvironmentOverview(
                            organizationId, harborId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/red-team/overview}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RedTeamOrganizationOverview>>
                getRedTeamOrganizationOverview(final UUID organizationId) {
            return getRedTeamOrganizationOverview(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/red-team/overview}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RedTeamOrganizationOverview>>
                getRedTeamOrganizationOverview(
                        final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeGetRedTeamOrganizationOverview(organizationId, requestOptions)
                    .sendRawAsync();
        }
    }
}
