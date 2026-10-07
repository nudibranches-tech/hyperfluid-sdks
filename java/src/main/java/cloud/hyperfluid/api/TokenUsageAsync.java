// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ModelUsage;
import cloud.hyperfluid.models.ModelUsageTimePoint;
import cloud.hyperfluid.models.PrincipalUsage;
import cloud.hyperfluid.models.PrincipalUsageTimePoint;
import cloud.hyperfluid.models.UsageSummary;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code token_usage} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class TokenUsageAsync {
    private final TokenUsage sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public TokenUsageAsync(TokenUsage sync) {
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
     * Token totals broken down by model.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<ModelUsage>> listByModel(final UUID organizationId) {
        return listByModel(
                organizationId, TokenUsageListByModelOptions.none(), RequestOptions.none());
    }

    /**
     * Token totals broken down by model.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<ModelUsage>> listByModel(
            final UUID organizationId, final TokenUsageListByModelOptions options) {
        return listByModel(organizationId, options, RequestOptions.none());
    }

    /**
     * Token totals broken down by model.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<ModelUsage>> listByModel(
            final UUID organizationId, final RequestOptions requestOptions) {
        return listByModel(organizationId, TokenUsageListByModelOptions.none(), requestOptions);
    }

    /**
     * Token totals broken down by model.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<ModelUsage>> listByModel(
            final UUID organizationId,
            final TokenUsageListByModelOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListByModel(organizationId, options, requestOptions).sendAsync();
    }

    /**
     * Token totals broken down by principal (api key / service account / user).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<PrincipalUsage>> listByPrincipal(final UUID organizationId) {
        return listByPrincipal(
                organizationId, TokenUsageListByPrincipalOptions.none(), RequestOptions.none());
    }

    /**
     * Token totals broken down by principal (api key / service account / user).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<PrincipalUsage>> listByPrincipal(
            final UUID organizationId, final TokenUsageListByPrincipalOptions options) {
        return listByPrincipal(organizationId, options, RequestOptions.none());
    }

    /**
     * Token totals broken down by principal (api key / service account / user).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<PrincipalUsage>> listByPrincipal(
            final UUID organizationId, final RequestOptions requestOptions) {
        return listByPrincipal(
                organizationId, TokenUsageListByPrincipalOptions.none(), requestOptions);
    }

    /**
     * Token totals broken down by principal (api key / service account / user).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<PrincipalUsage>> listByPrincipal(
            final UUID organizationId,
            final TokenUsageListByPrincipalOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListByPrincipal(organizationId, options, requestOptions).sendAsync();
    }

    /**
     * Accounting report as a downloadable PDF (totals + by-model + by-principal tables) for the
     * range.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<byte[]> retrieveReport(final UUID organizationId) {
        return retrieveReport(
                organizationId, TokenUsageRetrieveReportOptions.none(), RequestOptions.none());
    }

    /**
     * Accounting report as a downloadable PDF (totals + by-model + by-principal tables) for the
     * range.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<byte[]> retrieveReport(
            final UUID organizationId, final TokenUsageRetrieveReportOptions options) {
        return retrieveReport(organizationId, options, RequestOptions.none());
    }

    /**
     * Accounting report as a downloadable PDF (totals + by-model + by-principal tables) for the
     * range.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<byte[]> retrieveReport(
            final UUID organizationId, final RequestOptions requestOptions) {
        return retrieveReport(
                organizationId, TokenUsageRetrieveReportOptions.none(), requestOptions);
    }

    /**
     * Accounting report as a downloadable PDF (totals + by-model + by-principal tables) for the
     * range.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<byte[]> retrieveReport(
            final UUID organizationId,
            final TokenUsageRetrieveReportOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveReport(organizationId, options, requestOptions).sendAsync();
    }

    /**
     * Org-wide token totals for the range.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<UsageSummary> retrieveSummary(final UUID organizationId) {
        return retrieveSummary(
                organizationId, TokenUsageRetrieveSummaryOptions.none(), RequestOptions.none());
    }

    /**
     * Org-wide token totals for the range.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<UsageSummary> retrieveSummary(
            final UUID organizationId, final TokenUsageRetrieveSummaryOptions options) {
        return retrieveSummary(organizationId, options, RequestOptions.none());
    }

    /**
     * Org-wide token totals for the range.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<UsageSummary> retrieveSummary(
            final UUID organizationId, final RequestOptions requestOptions) {
        return retrieveSummary(
                organizationId, TokenUsageRetrieveSummaryOptions.none(), requestOptions);
    }

    /**
     * Org-wide token totals for the range.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<UsageSummary> retrieveSummary(
            final UUID organizationId,
            final TokenUsageRetrieveSummaryOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveSummary(organizationId, options, requestOptions).sendAsync();
    }

    /**
     * Token consumption over the range, one point per (bucket, model) — the trend chart draws a
     * series per model.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<ModelUsageTimePoint>> listTimeseriesByModel(
            final UUID organizationId) {
        return listTimeseriesByModel(
                organizationId,
                TokenUsageListTimeseriesByModelOptions.none(),
                RequestOptions.none());
    }

    /**
     * Token consumption over the range, one point per (bucket, model) — the trend chart draws a
     * series per model.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<ModelUsageTimePoint>> listTimeseriesByModel(
            final UUID organizationId, final TokenUsageListTimeseriesByModelOptions options) {
        return listTimeseriesByModel(organizationId, options, RequestOptions.none());
    }

    /**
     * Token consumption over the range, one point per (bucket, model) — the trend chart draws a
     * series per model.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<ModelUsageTimePoint>> listTimeseriesByModel(
            final UUID organizationId, final RequestOptions requestOptions) {
        return listTimeseriesByModel(
                organizationId, TokenUsageListTimeseriesByModelOptions.none(), requestOptions);
    }

    /**
     * Token consumption over the range, one point per (bucket, model) — the trend chart draws a
     * series per model.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<ModelUsageTimePoint>> listTimeseriesByModel(
            final UUID organizationId,
            final TokenUsageListTimeseriesByModelOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListTimeseriesByModel(organizationId, options, requestOptions)
                .sendAsync();
    }

    /**
     * Token consumption over the range, one point per (bucket, principal) — the trend chart draws a
     * series per api key / service account / user.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<PrincipalUsageTimePoint>> listTimeseriesByPrincipal(
            final UUID organizationId) {
        return listTimeseriesByPrincipal(
                organizationId,
                TokenUsageListTimeseriesByPrincipalOptions.none(),
                RequestOptions.none());
    }

    /**
     * Token consumption over the range, one point per (bucket, principal) — the trend chart draws a
     * series per api key / service account / user.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<PrincipalUsageTimePoint>> listTimeseriesByPrincipal(
            final UUID organizationId, final TokenUsageListTimeseriesByPrincipalOptions options) {
        return listTimeseriesByPrincipal(organizationId, options, RequestOptions.none());
    }

    /**
     * Token consumption over the range, one point per (bucket, principal) — the trend chart draws a
     * series per api key / service account / user.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<PrincipalUsageTimePoint>> listTimeseriesByPrincipal(
            final UUID organizationId, final RequestOptions requestOptions) {
        return listTimeseriesByPrincipal(
                organizationId, TokenUsageListTimeseriesByPrincipalOptions.none(), requestOptions);
    }

    /**
     * Token consumption over the range, one point per (bucket, principal) — the trend chart draws a
     * series per api key / service account / user.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<PrincipalUsageTimePoint>> listTimeseriesByPrincipal(
            final UUID organizationId,
            final TokenUsageListTimeseriesByPrincipalOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListTimeseriesByPrincipal(organizationId, options, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Token totals broken down by model.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ModelUsage>>> listByModel(
                final UUID organizationId) {
            return listByModel(
                    organizationId, TokenUsageListByModelOptions.none(), RequestOptions.none());
        }

        /**
         * Token totals broken down by model.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ModelUsage>>> listByModel(
                final UUID organizationId, final TokenUsageListByModelOptions options) {
            return listByModel(organizationId, options, RequestOptions.none());
        }

        /**
         * Token totals broken down by model.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ModelUsage>>> listByModel(
                final UUID organizationId, final RequestOptions requestOptions) {
            return listByModel(organizationId, TokenUsageListByModelOptions.none(), requestOptions);
        }

        /**
         * Token totals broken down by model.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ModelUsage>>> listByModel(
                final UUID organizationId,
                final TokenUsageListByModelOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListByModel(organizationId, options, requestOptions).sendRawAsync();
        }

        /**
         * Token totals broken down by principal (api key / service account / user).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<PrincipalUsage>>> listByPrincipal(
                final UUID organizationId) {
            return listByPrincipal(
                    organizationId, TokenUsageListByPrincipalOptions.none(), RequestOptions.none());
        }

        /**
         * Token totals broken down by principal (api key / service account / user).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<PrincipalUsage>>> listByPrincipal(
                final UUID organizationId, final TokenUsageListByPrincipalOptions options) {
            return listByPrincipal(organizationId, options, RequestOptions.none());
        }

        /**
         * Token totals broken down by principal (api key / service account / user).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<PrincipalUsage>>> listByPrincipal(
                final UUID organizationId, final RequestOptions requestOptions) {
            return listByPrincipal(
                    organizationId, TokenUsageListByPrincipalOptions.none(), requestOptions);
        }

        /**
         * Token totals broken down by principal (api key / service account / user).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<PrincipalUsage>>> listByPrincipal(
                final UUID organizationId,
                final TokenUsageListByPrincipalOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListByPrincipal(organizationId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Accounting report as a downloadable PDF (totals + by-model + by-principal tables) for the
         * range.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<byte[]>> retrieveReport(final UUID organizationId) {
            return retrieveReport(
                    organizationId, TokenUsageRetrieveReportOptions.none(), RequestOptions.none());
        }

        /**
         * Accounting report as a downloadable PDF (totals + by-model + by-principal tables) for the
         * range.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<byte[]>> retrieveReport(
                final UUID organizationId, final TokenUsageRetrieveReportOptions options) {
            return retrieveReport(organizationId, options, RequestOptions.none());
        }

        /**
         * Accounting report as a downloadable PDF (totals + by-model + by-principal tables) for the
         * range.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<byte[]>> retrieveReport(
                final UUID organizationId, final RequestOptions requestOptions) {
            return retrieveReport(
                    organizationId, TokenUsageRetrieveReportOptions.none(), requestOptions);
        }

        /**
         * Accounting report as a downloadable PDF (totals + by-model + by-principal tables) for the
         * range.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<byte[]>> retrieveReport(
                final UUID organizationId,
                final TokenUsageRetrieveReportOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveReport(organizationId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Org-wide token totals for the range.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UsageSummary>> retrieveSummary(
                final UUID organizationId) {
            return retrieveSummary(
                    organizationId, TokenUsageRetrieveSummaryOptions.none(), RequestOptions.none());
        }

        /**
         * Org-wide token totals for the range.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UsageSummary>> retrieveSummary(
                final UUID organizationId, final TokenUsageRetrieveSummaryOptions options) {
            return retrieveSummary(organizationId, options, RequestOptions.none());
        }

        /**
         * Org-wide token totals for the range.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UsageSummary>> retrieveSummary(
                final UUID organizationId, final RequestOptions requestOptions) {
            return retrieveSummary(
                    organizationId, TokenUsageRetrieveSummaryOptions.none(), requestOptions);
        }

        /**
         * Org-wide token totals for the range.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<UsageSummary>> retrieveSummary(
                final UUID organizationId,
                final TokenUsageRetrieveSummaryOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveSummary(organizationId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Token consumption over the range, one point per (bucket, model) — the trend chart draws a
         * series per model.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ModelUsageTimePoint>>> listTimeseriesByModel(
                final UUID organizationId) {
            return listTimeseriesByModel(
                    organizationId,
                    TokenUsageListTimeseriesByModelOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Token consumption over the range, one point per (bucket, model) — the trend chart draws a
         * series per model.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ModelUsageTimePoint>>> listTimeseriesByModel(
                final UUID organizationId, final TokenUsageListTimeseriesByModelOptions options) {
            return listTimeseriesByModel(organizationId, options, RequestOptions.none());
        }

        /**
         * Token consumption over the range, one point per (bucket, model) — the trend chart draws a
         * series per model.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ModelUsageTimePoint>>> listTimeseriesByModel(
                final UUID organizationId, final RequestOptions requestOptions) {
            return listTimeseriesByModel(
                    organizationId, TokenUsageListTimeseriesByModelOptions.none(), requestOptions);
        }

        /**
         * Token consumption over the range, one point per (bucket, model) — the trend chart draws a
         * series per model.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<ModelUsageTimePoint>>> listTimeseriesByModel(
                final UUID organizationId,
                final TokenUsageListTimeseriesByModelOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListTimeseriesByModel(organizationId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Token consumption over the range, one point per (bucket, principal) — the trend chart
         * draws a series per api key / service account / user.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<PrincipalUsageTimePoint>>>
                listTimeseriesByPrincipal(final UUID organizationId) {
            return listTimeseriesByPrincipal(
                    organizationId,
                    TokenUsageListTimeseriesByPrincipalOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Token consumption over the range, one point per (bucket, principal) — the trend chart
         * draws a series per api key / service account / user.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<PrincipalUsageTimePoint>>>
                listTimeseriesByPrincipal(
                        final UUID organizationId,
                        final TokenUsageListTimeseriesByPrincipalOptions options) {
            return listTimeseriesByPrincipal(organizationId, options, RequestOptions.none());
        }

        /**
         * Token consumption over the range, one point per (bucket, principal) — the trend chart
         * draws a series per api key / service account / user.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<PrincipalUsageTimePoint>>>
                listTimeseriesByPrincipal(
                        final UUID organizationId, final RequestOptions requestOptions) {
            return listTimeseriesByPrincipal(
                    organizationId,
                    TokenUsageListTimeseriesByPrincipalOptions.none(),
                    requestOptions);
        }

        /**
         * Token consumption over the range, one point per (bucket, principal) — the trend chart
         * draws a series per api key / service account / user.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<PrincipalUsageTimePoint>>>
                listTimeseriesByPrincipal(
                        final UUID organizationId,
                        final TokenUsageListTimeseriesByPrincipalOptions options,
                        final RequestOptions requestOptions) {
            return sync.exchangeListTimeseriesByPrincipal(organizationId, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
