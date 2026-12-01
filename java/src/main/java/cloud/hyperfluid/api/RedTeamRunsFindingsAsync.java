// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.RedTeamCodeHandoffResponse;
import cloud.hyperfluid.models.RedTeamFindingResponse;
import cloud.hyperfluid.models.RedTeamHandoffPromptResponse;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code red_team.runs.findings} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class RedTeamRunsFindingsAsync {
    private final RedTeamRunsFindings sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public RedTeamRunsFindingsAsync(RedTeamRunsFindings sync) {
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
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/findings}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<RedTeamFindingResponse>> list(
            final UUID organizationId, final UUID harborId, final UUID runId) {
        return list(organizationId, harborId, runId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/findings}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<RedTeamFindingResponse>> list(
            final UUID organizationId,
            final UUID harborId,
            final UUID runId,
            final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, harborId, runId, requestOptions).sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/findings/{finding_id}/code-handoff}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param findingId the {@code finding_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<RedTeamCodeHandoffResponse> retrieveCodeHandoff(
            final UUID organizationId,
            final UUID harborId,
            final UUID runId,
            final UUID findingId) {
        return retrieveCodeHandoff(
                organizationId, harborId, runId, findingId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/findings/{finding_id}/code-handoff}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param findingId the {@code finding_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RedTeamCodeHandoffResponse> retrieveCodeHandoff(
            final UUID organizationId,
            final UUID harborId,
            final UUID runId,
            final UUID findingId,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveCodeHandoff(
                        organizationId, harborId, runId, findingId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/findings/{finding_id}/handoff-prompt}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param findingId the {@code finding_id} path parameter
     * @param workstationId the {@code workstation_id} required parameter
     * @return the response body, once received
     */
    public CompletableFuture<RedTeamHandoffPromptResponse> retrieveHandoffPrompt(
            final UUID organizationId,
            final UUID harborId,
            final UUID runId,
            final UUID findingId,
            final UUID workstationId) {
        return retrieveHandoffPrompt(
                organizationId, harborId, runId, findingId, workstationId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/findings/{finding_id}/handoff-prompt}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param findingId the {@code finding_id} path parameter
     * @param workstationId the {@code workstation_id} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RedTeamHandoffPromptResponse> retrieveHandoffPrompt(
            final UUID organizationId,
            final UUID harborId,
            final UUID runId,
            final UUID findingId,
            final UUID workstationId,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveHandoffPrompt(
                        organizationId, harborId, runId, findingId, workstationId, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/findings}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<RedTeamFindingResponse>>> list(
                final UUID organizationId, final UUID harborId, final UUID runId) {
            return list(organizationId, harborId, runId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/findings}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<RedTeamFindingResponse>>> list(
                final UUID organizationId,
                final UUID harborId,
                final UUID runId,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, harborId, runId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/findings/{finding_id}/code-handoff}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param findingId the {@code finding_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RedTeamCodeHandoffResponse>> retrieveCodeHandoff(
                final UUID organizationId,
                final UUID harborId,
                final UUID runId,
                final UUID findingId) {
            return retrieveCodeHandoff(
                    organizationId, harborId, runId, findingId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/findings/{finding_id}/code-handoff}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param findingId the {@code finding_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RedTeamCodeHandoffResponse>> retrieveCodeHandoff(
                final UUID organizationId,
                final UUID harborId,
                final UUID runId,
                final UUID findingId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveCodeHandoff(
                            organizationId, harborId, runId, findingId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/findings/{finding_id}/handoff-prompt}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param findingId the {@code finding_id} path parameter
         * @param workstationId the {@code workstation_id} required parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RedTeamHandoffPromptResponse>> retrieveHandoffPrompt(
                final UUID organizationId,
                final UUID harborId,
                final UUID runId,
                final UUID findingId,
                final UUID workstationId) {
            return retrieveHandoffPrompt(
                    organizationId,
                    harborId,
                    runId,
                    findingId,
                    workstationId,
                    RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/findings/{finding_id}/handoff-prompt}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param findingId the {@code finding_id} path parameter
         * @param workstationId the {@code workstation_id} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RedTeamHandoffPromptResponse>> retrieveHandoffPrompt(
                final UUID organizationId,
                final UUID harborId,
                final UUID runId,
                final UUID findingId,
                final UUID workstationId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveHandoffPrompt(
                            organizationId,
                            harborId,
                            runId,
                            findingId,
                            workstationId,
                            requestOptions)
                    .sendRawAsync();
        }
    }
}
