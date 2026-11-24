// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.RedTeamDocumentResponse;
import cloud.hyperfluid.models.RedTeamFindingsExport;
import cloud.hyperfluid.models.RedTeamRunResponse;
import cloud.hyperfluid.models.RedTeamValidationErrorsResponse;
import cloud.hyperfluid.models.StartRedTeamRunRequest;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code red_team.runs} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class RedTeamRunsAsync {
    private final RedTeamRuns sync;
    private final WithRawResponse withRawResponse;

    private final RedTeamRunsCoverageAsync coverage;

    private final RedTeamRunsFindingsAsync findings;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public RedTeamRunsAsync(RedTeamRuns sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.coverage = new RedTeamRunsCoverageAsync(sync.coverage());

        this.findings = new RedTeamRunsFindingsAsync(sync.findings());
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
     * The {@code coverage} operations.
     *
     * @return the operations
     */
    public RedTeamRunsCoverageAsync coverage() {
        return coverage;
    }

    /**
     * The {@code findings} operations.
     *
     * @return the operations
     */
    public RedTeamRunsFindingsAsync findings() {
        return findings;
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<RedTeamRunResponse>> list(
            final UUID organizationId, final UUID harborId) {
        return list(organizationId, harborId, RedTeamRunsListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<RedTeamRunResponse>> list(
            final UUID organizationId, final UUID harborId, final RedTeamRunsListOptions options) {
        return list(organizationId, harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<RedTeamRunResponse>> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return list(organizationId, harborId, RedTeamRunsListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<RedTeamRunResponse>> list(
            final UUID organizationId,
            final UUID harborId,
            final RedTeamRunsListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, harborId, options, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param startRedTeamRunRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<RedTeamRunResponse> create(
            final UUID organizationId,
            final UUID harborId,
            final StartRedTeamRunRequest startRedTeamRunRequest) {
        return create(organizationId, harborId, startRedTeamRunRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param startRedTeamRunRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RedTeamRunResponse> create(
            final UUID organizationId,
            final UUID harborId,
            final StartRedTeamRunRequest startRedTeamRunRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(organizationId, harborId, startRedTeamRunRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<RedTeamRunResponse> retrieve(
            final UUID organizationId, final UUID harborId, final UUID runId) {
        return retrieve(organizationId, harborId, runId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RedTeamRunResponse> retrieve(
            final UUID organizationId,
            final UUID harborId,
            final UUID runId,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, harborId, runId, requestOptions).sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/cancel}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<RedTeamRunResponse> cancel(
            final UUID organizationId, final UUID harborId, final UUID runId) {
        return cancel(organizationId, harborId, runId, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/cancel}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RedTeamRunResponse> cancel(
            final UUID organizationId,
            final UUID harborId,
            final UUID runId,
            final RequestOptions requestOptions) {
        return sync.exchangeCancel(organizationId, harborId, runId, requestOptions).sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/documents/{kind}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param kind the {@code kind} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<RedTeamDocumentResponse> retrieveDocument(
            final UUID organizationId, final UUID harborId, final UUID runId, final String kind) {
        return retrieveDocument(organizationId, harborId, runId, kind, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/documents/{kind}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param kind the {@code kind} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RedTeamDocumentResponse> retrieveDocument(
            final UUID organizationId,
            final UUID harborId,
            final UUID runId,
            final String kind,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveDocument(organizationId, harborId, runId, kind, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/export/findings}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<RedTeamFindingsExport> exportFindings(
            final UUID organizationId, final UUID harborId, final UUID runId) {
        return exportFindings(organizationId, harborId, runId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/export/findings}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RedTeamFindingsExport> exportFindings(
            final UUID organizationId,
            final UUID harborId,
            final UUID runId,
            final RequestOptions requestOptions) {
        return sync.exchangeExportFindings(organizationId, harborId, runId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/export/sarif}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Object> exportSarif(
            final UUID organizationId, final UUID harborId, final UUID runId) {
        return exportSarif(organizationId, harborId, runId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/export/sarif}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Object> exportSarif(
            final UUID organizationId,
            final UUID harborId,
            final UUID runId,
            final RequestOptions requestOptions) {
        return sync.exchangeExportSarif(organizationId, harborId, runId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/validation-errors}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<RedTeamValidationErrorsResponse> listValidationErrors(
            final UUID organizationId, final UUID harborId, final UUID runId) {
        return listValidationErrors(organizationId, harborId, runId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/validation-errors}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RedTeamValidationErrorsResponse> listValidationErrors(
            final UUID organizationId,
            final UUID harborId,
            final UUID runId,
            final RequestOptions requestOptions) {
        return sync.exchangeListValidationErrors(organizationId, harborId, runId, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code coverage} operations.
         *
         * @return the operations
         */
        public RedTeamRunsCoverageAsync.WithRawResponse coverage() {
            return RedTeamRunsAsync.this.coverage.withRawResponse();
        }

        /**
         * The {@code findings} operations.
         *
         * @return the operations
         */
        public RedTeamRunsFindingsAsync.WithRawResponse findings() {
            return RedTeamRunsAsync.this.findings.withRawResponse();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<RedTeamRunResponse>>> list(
                final UUID organizationId, final UUID harborId) {
            return list(
                    organizationId, harborId, RedTeamRunsListOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<RedTeamRunResponse>>> list(
                final UUID organizationId,
                final UUID harborId,
                final RedTeamRunsListOptions options) {
            return list(organizationId, harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<RedTeamRunResponse>>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return list(organizationId, harborId, RedTeamRunsListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<RedTeamRunResponse>>> list(
                final UUID organizationId,
                final UUID harborId,
                final RedTeamRunsListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, harborId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param startRedTeamRunRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RedTeamRunResponse>> create(
                final UUID organizationId,
                final UUID harborId,
                final StartRedTeamRunRequest startRedTeamRunRequest) {
            return create(organizationId, harborId, startRedTeamRunRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param startRedTeamRunRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RedTeamRunResponse>> create(
                final UUID organizationId,
                final UUID harborId,
                final StartRedTeamRunRequest startRedTeamRunRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(
                            organizationId, harborId, startRedTeamRunRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RedTeamRunResponse>> retrieve(
                final UUID organizationId, final UUID harborId, final UUID runId) {
            return retrieve(organizationId, harborId, runId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RedTeamRunResponse>> retrieve(
                final UUID organizationId,
                final UUID harborId,
                final UUID runId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, harborId, runId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/cancel}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RedTeamRunResponse>> cancel(
                final UUID organizationId, final UUID harborId, final UUID runId) {
            return cancel(organizationId, harborId, runId, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/cancel}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RedTeamRunResponse>> cancel(
                final UUID organizationId,
                final UUID harborId,
                final UUID runId,
                final RequestOptions requestOptions) {
            return sync.exchangeCancel(organizationId, harborId, runId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/documents/{kind}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param kind the {@code kind} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RedTeamDocumentResponse>> retrieveDocument(
                final UUID organizationId,
                final UUID harborId,
                final UUID runId,
                final String kind) {
            return retrieveDocument(organizationId, harborId, runId, kind, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/documents/{kind}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param kind the {@code kind} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RedTeamDocumentResponse>> retrieveDocument(
                final UUID organizationId,
                final UUID harborId,
                final UUID runId,
                final String kind,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveDocument(
                            organizationId, harborId, runId, kind, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/export/findings}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RedTeamFindingsExport>> exportFindings(
                final UUID organizationId, final UUID harborId, final UUID runId) {
            return exportFindings(organizationId, harborId, runId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/export/findings}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RedTeamFindingsExport>> exportFindings(
                final UUID organizationId,
                final UUID harborId,
                final UUID runId,
                final RequestOptions requestOptions) {
            return sync.exchangeExportFindings(organizationId, harborId, runId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/export/sarif}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Object>> exportSarif(
                final UUID organizationId, final UUID harborId, final UUID runId) {
            return exportSarif(organizationId, harborId, runId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/export/sarif}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Object>> exportSarif(
                final UUID organizationId,
                final UUID harborId,
                final UUID runId,
                final RequestOptions requestOptions) {
            return sync.exchangeExportSarif(organizationId, harborId, runId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/validation-errors}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RedTeamValidationErrorsResponse>> listValidationErrors(
                final UUID organizationId, final UUID harborId, final UUID runId) {
            return listValidationErrors(organizationId, harborId, runId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/validation-errors}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RedTeamValidationErrorsResponse>> listValidationErrors(
                final UUID organizationId,
                final UUID harborId,
                final UUID runId,
                final RequestOptions requestOptions) {
            return sync.exchangeListValidationErrors(
                            organizationId, harborId, runId, requestOptions)
                    .sendRawAsync();
        }
    }
}
