// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ListSecurityDecisionsResponse;
import cloud.hyperfluid.models.SecurityDecisionLogResponse;
import cloud.hyperfluid.models.SecuritySummaryResponse;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code audit_logs.security_decisions} operations, without blocking: each method returns a
 * {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class AuditLogsSecurityDecisionsAsync {
    private final AuditLogsSecurityDecisions sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public AuditLogsSecurityDecisionsAsync(AuditLogsSecurityDecisions sync) {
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
     * Query security decision audit logs.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the page, once received
     */
    public CompletableFuture<AuditLogsSecurityDecisionsListAsyncPage> list(
            final UUID organizationId) {
        return list(
                organizationId,
                AuditLogsSecurityDecisionsListOptions.none(),
                RequestOptions.none());
    }

    /**
     * Query security decision audit logs.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<AuditLogsSecurityDecisionsListAsyncPage> list(
            final UUID organizationId, final AuditLogsSecurityDecisionsListOptions options) {
        return list(organizationId, options, RequestOptions.none());
    }

    /**
     * Query security decision audit logs.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<AuditLogsSecurityDecisionsListAsyncPage> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return list(organizationId, AuditLogsSecurityDecisionsListOptions.none(), requestOptions);
    }

    /**
     * Query security decision audit logs.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<AuditLogsSecurityDecisionsListAsyncPage> list(
            final UUID organizationId,
            final AuditLogsSecurityDecisionsListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, options, requestOptions)
                .sendAsync()
                .thenApply(
                        response -> pageOfList(response, organizationId, options, requestOptions));
    }

    private AuditLogsSecurityDecisionsListAsyncPage pageOfList(
            ListSecurityDecisionsResponse response,
            final UUID organizationId,
            final AuditLogsSecurityDecisionsListOptions options,
            final RequestOptions requestOptions) {
        List<SecurityDecisionLogResponse> items = AuditLogsSecurityDecisions.itemsOfList(response);
        Long next =
                AuditLogsSecurityDecisions.nextOfList(response, items, options.offset().orElse(0L));
        return new AuditLogsSecurityDecisionsListAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                list(
                                        organizationId,
                                        options.toBuilder().offset(next).build(),
                                        requestOptions));
    }

    /**
     * Get security decision summary statistics.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param from the {@code from} required parameter
     * @param to the {@code to} required parameter
     * @return the response body, once received
     */
    public CompletableFuture<SecuritySummaryResponse> retrieveSummary(
            final UUID organizationId, final String from, final String to) {
        return retrieveSummary(organizationId, from, to, RequestOptions.none());
    }

    /**
     * Get security decision summary statistics.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param from the {@code from} required parameter
     * @param to the {@code to} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SecuritySummaryResponse> retrieveSummary(
            final UUID organizationId,
            final String from,
            final String to,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveSummary(organizationId, from, to, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Query security decision audit logs.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<AuditLogsSecurityDecisionsListAsyncPage>> list(
                final UUID organizationId) {
            return list(
                    organizationId,
                    AuditLogsSecurityDecisionsListOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Query security decision audit logs.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<AuditLogsSecurityDecisionsListAsyncPage>> list(
                final UUID organizationId, final AuditLogsSecurityDecisionsListOptions options) {
            return list(organizationId, options, RequestOptions.none());
        }

        /**
         * Query security decision audit logs.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<AuditLogsSecurityDecisionsListAsyncPage>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return list(
                    organizationId, AuditLogsSecurityDecisionsListOptions.none(), requestOptions);
        }

        /**
         * Query security decision audit logs.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<AuditLogsSecurityDecisionsListAsyncPage>> list(
                final UUID organizationId,
                final AuditLogsSecurityDecisionsListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, options, requestOptions)
                    .sendRawAsync()
                    .thenApply(
                            response ->
                                    new ApiResponse<>(
                                            response.statusCode(),
                                            response.headers(),
                                            pageOfList(
                                                    response.body(),
                                                    organizationId,
                                                    options,
                                                    requestOptions)));
        }

        /**
         * Get security decision summary statistics.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param from the {@code from} required parameter
         * @param to the {@code to} required parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SecuritySummaryResponse>> retrieveSummary(
                final UUID organizationId, final String from, final String to) {
            return retrieveSummary(organizationId, from, to, RequestOptions.none());
        }

        /**
         * Get security decision summary statistics.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param from the {@code from} required parameter
         * @param to the {@code to} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SecuritySummaryResponse>> retrieveSummary(
                final UUID organizationId,
                final String from,
                final String to,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveSummary(organizationId, from, to, requestOptions)
                    .sendRawAsync();
        }
    }
}
