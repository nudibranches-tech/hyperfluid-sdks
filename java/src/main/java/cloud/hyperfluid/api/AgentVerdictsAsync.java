// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AgentVerdictDto;
import cloud.hyperfluid.models.LiftAgentVerdictBody;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code agent_verdicts} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class AgentVerdictsAsync {
    private final AgentVerdicts sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public AgentVerdictsAsync(AgentVerdicts sync) {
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
     * {@code GET /api/v1/organizations/{organization_id}/agent-verdicts}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<AgentVerdictDto>> list(final UUID organizationId) {
        return list(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/agent-verdicts}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<AgentVerdictDto>> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/agent-verdicts/{verdict_id}/lift}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param verdictId the {@code verdict_id} path parameter
     * @param liftAgentVerdictBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<AgentVerdictDto> lift(
            final UUID organizationId,
            final UUID verdictId,
            final LiftAgentVerdictBody liftAgentVerdictBody) {
        return lift(organizationId, verdictId, liftAgentVerdictBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/agent-verdicts/{verdict_id}/lift}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param verdictId the {@code verdict_id} path parameter
     * @param liftAgentVerdictBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AgentVerdictDto> lift(
            final UUID organizationId,
            final UUID verdictId,
            final LiftAgentVerdictBody liftAgentVerdictBody,
            final RequestOptions requestOptions) {
        return sync.exchangeLift(organizationId, verdictId, liftAgentVerdictBody, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/agent-verdicts}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<AgentVerdictDto>>> list(
                final UUID organizationId) {
            return list(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/agent-verdicts}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<AgentVerdictDto>>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/agent-verdicts/{verdict_id}/lift}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param verdictId the {@code verdict_id} path parameter
         * @param liftAgentVerdictBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AgentVerdictDto>> lift(
                final UUID organizationId,
                final UUID verdictId,
                final LiftAgentVerdictBody liftAgentVerdictBody) {
            return lift(organizationId, verdictId, liftAgentVerdictBody, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/agent-verdicts/{verdict_id}/lift}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param verdictId the {@code verdict_id} path parameter
         * @param liftAgentVerdictBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AgentVerdictDto>> lift(
                final UUID organizationId,
                final UUID verdictId,
                final LiftAgentVerdictBody liftAgentVerdictBody,
                final RequestOptions requestOptions) {
            return sync.exchangeLift(
                            organizationId, verdictId, liftAgentVerdictBody, requestOptions)
                    .sendRawAsync();
        }
    }
}
