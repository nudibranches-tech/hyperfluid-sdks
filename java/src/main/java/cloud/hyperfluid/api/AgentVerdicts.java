// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.AgentVerdictDto;
import cloud.hyperfluid.models.LiftAgentVerdictBody;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code agent_verdicts} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class AgentVerdicts {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public AgentVerdicts(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/organizations/{organization_id}/agent-verdicts}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public List<AgentVerdictDto> list(final UUID organizationId) {
        return list(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/agent-verdicts}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<AgentVerdictDto> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeList(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<AgentVerdictDto>> exchangeList(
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
                        .addPathSegments("agent-verdicts")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<AgentVerdictDto>>() {});
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/agent-verdicts/{verdict_id}/lift}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param verdictId the {@code verdict_id} path parameter
     * @param liftAgentVerdictBody the request body
     * @return the response body
     */
    public AgentVerdictDto lift(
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
     * @return the response body
     */
    public AgentVerdictDto lift(
            final UUID organizationId,
            final UUID verdictId,
            final LiftAgentVerdictBody liftAgentVerdictBody,
            final RequestOptions requestOptions) {
        return exchangeLift(organizationId, verdictId, liftAgentVerdictBody, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<AgentVerdictDto> exchangeLift(
            final UUID organizationId,
            final UUID verdictId,
            final LiftAgentVerdictBody liftAgentVerdictBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(verdictId, "verdict_id");
        Objects.requireNonNull(liftAgentVerdictBody, "body");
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
                        .addPathSegments("agent-verdicts")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "verdict_id",
                                        Utils.encodePathParam(
                                                "verdict_id", verdictId, "simple", false)))
                        .addPathSegments("lift")
                        .build();
        return client.call("POST", url)
                .json(liftAgentVerdictBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404")
                .options(requestOptions)
                .returning(AgentVerdictDto.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/agent-verdicts}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<AgentVerdictDto>> list(final UUID organizationId) {
            return list(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/agent-verdicts}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<AgentVerdictDto>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return AgentVerdicts.this.exchangeList(organizationId, requestOptions).sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/agent-verdicts/{verdict_id}/lift}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param verdictId the {@code verdict_id} path parameter
         * @param liftAgentVerdictBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<AgentVerdictDto> lift(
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
         * @return the status, headers and body
         */
        public ApiResponse<AgentVerdictDto> lift(
                final UUID organizationId,
                final UUID verdictId,
                final LiftAgentVerdictBody liftAgentVerdictBody,
                final RequestOptions requestOptions) {
            return AgentVerdicts.this
                    .exchangeLift(organizationId, verdictId, liftAgentVerdictBody, requestOptions)
                    .sendRaw();
        }
    }
}
