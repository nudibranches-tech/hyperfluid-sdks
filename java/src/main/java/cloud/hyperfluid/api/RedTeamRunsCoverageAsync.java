// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.RedTeamCoverageSummaryResponse;
import cloud.hyperfluid.models.RedTeamCoverageUnitResponse;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code red_team.runs.coverage} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class RedTeamRunsCoverageAsync {
    private final RedTeamRunsCoverage sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public RedTeamRunsCoverageAsync(RedTeamRunsCoverage sync) {
        this.sync = sync;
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
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/coverage}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<RedTeamCoverageUnitResponse>> list(
            final UUID organizationId, final UUID harborId, final UUID runId) {
        return list(organizationId, harborId, runId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/coverage}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<RedTeamCoverageUnitResponse>> list(
            final UUID organizationId,
            final UUID harborId,
            final UUID runId,
            final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, harborId, runId, requestOptions).sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/coverage/summary}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<RedTeamCoverageSummaryResponse> retrieveSummary(
            final UUID organizationId, final UUID harborId, final UUID runId) {
        return retrieveSummary(organizationId, harborId, runId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/coverage/summary}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RedTeamCoverageSummaryResponse> retrieveSummary(
            final UUID organizationId,
            final UUID harborId,
            final UUID runId,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveSummary(organizationId, harborId, runId, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/coverage}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<RedTeamCoverageUnitResponse>>> list(
                final UUID organizationId, final UUID harborId, final UUID runId) {
            return list(organizationId, harborId, runId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/coverage}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<RedTeamCoverageUnitResponse>>> list(
                final UUID organizationId,
                final UUID harborId,
                final UUID runId,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, harborId, runId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/coverage/summary}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RedTeamCoverageSummaryResponse>> retrieveSummary(
                final UUID organizationId, final UUID harborId, final UUID runId) {
            return retrieveSummary(organizationId, harborId, runId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/coverage/summary}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RedTeamCoverageSummaryResponse>> retrieveSummary(
                final UUID organizationId,
                final UUID harborId,
                final UUID runId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveSummary(organizationId, harborId, runId, requestOptions)
                    .sendRawAsync();
        }
    }
}
