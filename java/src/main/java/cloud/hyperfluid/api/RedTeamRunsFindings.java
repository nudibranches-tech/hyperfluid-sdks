// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.RedTeamCodeHandoffResponse;
import cloud.hyperfluid.models.RedTeamFindingResponse;
import cloud.hyperfluid.models.RedTeamHandoffPromptResponse;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code red_team.runs.findings} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class RedTeamRunsFindings {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public RedTeamRunsFindings(HyperfluidHttpClient client) {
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
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/findings}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @return the response body
     */
    public List<RedTeamFindingResponse> list(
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
     * @return the response body
     */
    public List<RedTeamFindingResponse> list(
            final UUID organizationId,
            final UUID harborId,
            final UUID runId,
            final RequestOptions requestOptions) {
        return exchangeList(organizationId, harborId, runId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<RedTeamFindingResponse>> exchangeList(
            final UUID organizationId,
            final UUID harborId,
            final UUID runId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(runId, "run_id");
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
                        .addPathSegments("red-team/runs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "run_id",
                                        Utils.encodePathParam("run_id", runId, "simple", false)))
                        .addPathSegments("findings")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(new TypeReference<List<RedTeamFindingResponse>>() {});
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/findings/{finding_id}/code-handoff}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param findingId the {@code finding_id} path parameter
     * @return the response body
     */
    public RedTeamCodeHandoffResponse retrieveCodeHandoff(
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
     * @return the response body
     */
    public RedTeamCodeHandoffResponse retrieveCodeHandoff(
            final UUID organizationId,
            final UUID harborId,
            final UUID runId,
            final UUID findingId,
            final RequestOptions requestOptions) {
        return exchangeRetrieveCodeHandoff(
                        organizationId, harborId, runId, findingId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<RedTeamCodeHandoffResponse> exchangeRetrieveCodeHandoff(
            final UUID organizationId,
            final UUID harborId,
            final UUID runId,
            final UUID findingId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(runId, "run_id");
        Objects.requireNonNull(findingId, "finding_id");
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
                        .addPathSegments("red-team/runs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "run_id",
                                        Utils.encodePathParam("run_id", runId, "simple", false)))
                        .addPathSegments("findings")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "finding_id",
                                        Utils.encodePathParam(
                                                "finding_id", findingId, "simple", false)))
                        .addPathSegments("code-handoff")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(RedTeamCodeHandoffResponse.class);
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
     * @return the response body
     */
    public RedTeamHandoffPromptResponse retrieveHandoffPrompt(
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
     * @return the response body
     */
    public RedTeamHandoffPromptResponse retrieveHandoffPrompt(
            final UUID organizationId,
            final UUID harborId,
            final UUID runId,
            final UUID findingId,
            final UUID workstationId,
            final RequestOptions requestOptions) {
        return exchangeRetrieveHandoffPrompt(
                        organizationId, harborId, runId, findingId, workstationId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<RedTeamHandoffPromptResponse> exchangeRetrieveHandoffPrompt(
            final UUID organizationId,
            final UUID harborId,
            final UUID runId,
            final UUID findingId,
            final UUID workstationId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(runId, "run_id");
        Objects.requireNonNull(findingId, "finding_id");
        Objects.requireNonNull(workstationId, "workstation_id");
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
                        .addPathSegments("red-team/runs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "run_id",
                                        Utils.encodePathParam("run_id", runId, "simple", false)))
                        .addPathSegments("findings")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "finding_id",
                                        Utils.encodePathParam(
                                                "finding_id", findingId, "simple", false)))
                        .addPathSegments("handoff-prompt");
        url.addQueryParameter("workstation_id", Utils.serializeQueryParam(workstationId));
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returning(RedTeamHandoffPromptResponse.class);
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
         * @return the status, headers and body
         */
        public ApiResponse<List<RedTeamFindingResponse>> list(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<RedTeamFindingResponse>> list(
                final UUID organizationId,
                final UUID harborId,
                final UUID runId,
                final RequestOptions requestOptions) {
            return RedTeamRunsFindings.this
                    .exchangeList(organizationId, harborId, runId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/findings/{finding_id}/code-handoff}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param findingId the {@code finding_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<RedTeamCodeHandoffResponse> retrieveCodeHandoff(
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
         * @return the status, headers and body
         */
        public ApiResponse<RedTeamCodeHandoffResponse> retrieveCodeHandoff(
                final UUID organizationId,
                final UUID harborId,
                final UUID runId,
                final UUID findingId,
                final RequestOptions requestOptions) {
            return RedTeamRunsFindings.this
                    .exchangeRetrieveCodeHandoff(
                            organizationId, harborId, runId, findingId, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<RedTeamHandoffPromptResponse> retrieveHandoffPrompt(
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
         * @return the status, headers and body
         */
        public ApiResponse<RedTeamHandoffPromptResponse> retrieveHandoffPrompt(
                final UUID organizationId,
                final UUID harborId,
                final UUID runId,
                final UUID findingId,
                final UUID workstationId,
                final RequestOptions requestOptions) {
            return RedTeamRunsFindings.this
                    .exchangeRetrieveHandoffPrompt(
                            organizationId,
                            harborId,
                            runId,
                            findingId,
                            workstationId,
                            requestOptions)
                    .sendRaw();
        }
    }
}
