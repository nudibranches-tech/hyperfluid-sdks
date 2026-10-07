// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.AsyncPage;
import cloud.hyperfluid.AsyncPaginator;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AuditLogFreshness;
import cloud.hyperfluid.models.ListSecurityDecisionsResponse;
import cloud.hyperfluid.models.LiveAuditLog;
import cloud.hyperfluid.models.PaginatedResponseAuditEntry;
import cloud.hyperfluid.models.PaginatedResponseAuditEntryDataItem;
import cloud.hyperfluid.models.PaginatedResponseListAuditLogItem;
import cloud.hyperfluid.models.PaginatedResponseListAuditLogItemDataItem;
import cloud.hyperfluid.models.SecurityDecisionLogResponse;
import cloud.hyperfluid.models.SecuritySummaryResponse;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code audit_logs} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class AuditLogsAsync {
    private final AuditLogs sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public AuditLogsAsync(AuditLogs sync) {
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
     * List audit-log entries for an organization.
     *
     * @param organizationId the {@code organization_id} required parameter
     * @return the response body, once received
     */
    public CompletableFuture<PaginatedResponseListAuditLogItem> getAuditLogsHandler(
            final UUID organizationId) {
        return getAuditLogsHandler(
                organizationId, AuditLogsGetAuditLogsHandlerOptions.none(), RequestOptions.none());
    }

    /**
     * List audit-log entries for an organization.
     *
     * @param organizationId the {@code organization_id} required parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<PaginatedResponseListAuditLogItem> getAuditLogsHandler(
            final UUID organizationId, final AuditLogsGetAuditLogsHandlerOptions options) {
        return getAuditLogsHandler(organizationId, options, RequestOptions.none());
    }

    /**
     * List audit-log entries for an organization.
     *
     * @param organizationId the {@code organization_id} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PaginatedResponseListAuditLogItem> getAuditLogsHandler(
            final UUID organizationId, final RequestOptions requestOptions) {
        return getAuditLogsHandler(
                organizationId, AuditLogsGetAuditLogsHandlerOptions.none(), requestOptions);
    }

    /**
     * List audit-log entries for an organization.
     *
     * @param organizationId the {@code organization_id} required parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PaginatedResponseListAuditLogItem> getAuditLogsHandler(
            final UUID organizationId,
            final AuditLogsGetAuditLogsHandlerOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeGetAuditLogsHandler(organizationId, options, requestOptions)
                .sendAsync();
    }

    /**
     * Iterates over every item of {@link #getAuditLogsHandler}, fetching further pages on demand.
     *
     * @param organizationId the {@code organization_id} required parameter
     * @return every item, across pages
     */
    public AsyncPaginator<PaginatedResponseListAuditLogItemDataItem> getAuditLogsHandlerIter(
            final UUID organizationId) {
        return getAuditLogsHandlerIter(
                organizationId, AuditLogsGetAuditLogsHandlerOptions.none(), RequestOptions.none());
    }

    /**
     * Iterates over every item of {@link #getAuditLogsHandler}, fetching further pages on demand.
     *
     * @param organizationId the {@code organization_id} required parameter
     * @param options the optional parameters, the first page's included
     * @return every item, across pages
     */
    public AsyncPaginator<PaginatedResponseListAuditLogItemDataItem> getAuditLogsHandlerIter(
            final UUID organizationId, final AuditLogsGetAuditLogsHandlerOptions options) {
        return getAuditLogsHandlerIter(organizationId, options, RequestOptions.none());
    }

    /**
     * Iterates over every item of {@link #getAuditLogsHandler}, fetching further pages on demand.
     *
     * @param organizationId the {@code organization_id} required parameter
     * @param requestOptions headers, timeout and retries of each call
     * @return every item, across pages
     */
    public AsyncPaginator<PaginatedResponseListAuditLogItemDataItem> getAuditLogsHandlerIter(
            final UUID organizationId, final RequestOptions requestOptions) {
        return getAuditLogsHandlerIter(
                organizationId, AuditLogsGetAuditLogsHandlerOptions.none(), requestOptions);
    }

    /**
     * Iterates over every item of {@link #getAuditLogsHandler}, fetching further pages on demand.
     *
     * @param organizationId the {@code organization_id} required parameter
     * @param options the optional parameters, the first page's included
     * @param requestOptions headers, timeout and retries of each call
     * @return every item, across pages
     */
    public AsyncPaginator<PaginatedResponseListAuditLogItemDataItem> getAuditLogsHandlerIter(
            final UUID organizationId,
            final AuditLogsGetAuditLogsHandlerOptions options,
            final RequestOptions requestOptions) {
        return new AsyncPaginator<>(
                () -> pageOfGetAuditLogsHandler(organizationId, options, requestOptions));
    }

    private CompletableFuture<AsyncPage<PaginatedResponseListAuditLogItemDataItem>>
            pageOfGetAuditLogsHandler(
                    final UUID organizationId,
                    final AuditLogsGetAuditLogsHandlerOptions options,
                    final RequestOptions requestOptions) {
        return getAuditLogsHandler(organizationId, options, requestOptions)
                .thenApply(
                        response -> {
                            List<PaginatedResponseListAuditLogItemDataItem> items =
                                    AuditLogs.itemsOfGetAuditLogsHandler(response);
                            Long next =
                                    AuditLogs.nextOfGetAuditLogsHandler(
                                            response, items, options.page().orElse(0L));
                            return AsyncPage.of(
                                    items,
                                    next == null
                                            ? null
                                            : () ->
                                                    pageOfGetAuditLogsHandler(
                                                            organizationId,
                                                            options.toBuilder().page(next).build(),
                                                            requestOptions));
                        });
    }

    /**
     * List the unified audit log for an organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<PaginatedResponseAuditEntry> getAuditLogHandler(
            final UUID organizationId) {
        return getAuditLogHandler(
                organizationId, AuditLogsGetAuditLogHandlerOptions.none(), RequestOptions.none());
    }

    /**
     * List the unified audit log for an organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<PaginatedResponseAuditEntry> getAuditLogHandler(
            final UUID organizationId, final AuditLogsGetAuditLogHandlerOptions options) {
        return getAuditLogHandler(organizationId, options, RequestOptions.none());
    }

    /**
     * List the unified audit log for an organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PaginatedResponseAuditEntry> getAuditLogHandler(
            final UUID organizationId, final RequestOptions requestOptions) {
        return getAuditLogHandler(
                organizationId, AuditLogsGetAuditLogHandlerOptions.none(), requestOptions);
    }

    /**
     * List the unified audit log for an organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PaginatedResponseAuditEntry> getAuditLogHandler(
            final UUID organizationId,
            final AuditLogsGetAuditLogHandlerOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeGetAuditLogHandler(organizationId, options, requestOptions).sendAsync();
    }

    /**
     * Iterates over every item of {@link #getAuditLogHandler}, fetching further pages on demand.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return every item, across pages
     */
    public AsyncPaginator<PaginatedResponseAuditEntryDataItem> getAuditLogHandlerIter(
            final UUID organizationId) {
        return getAuditLogHandlerIter(
                organizationId, AuditLogsGetAuditLogHandlerOptions.none(), RequestOptions.none());
    }

    /**
     * Iterates over every item of {@link #getAuditLogHandler}, fetching further pages on demand.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters, the first page's included
     * @return every item, across pages
     */
    public AsyncPaginator<PaginatedResponseAuditEntryDataItem> getAuditLogHandlerIter(
            final UUID organizationId, final AuditLogsGetAuditLogHandlerOptions options) {
        return getAuditLogHandlerIter(organizationId, options, RequestOptions.none());
    }

    /**
     * Iterates over every item of {@link #getAuditLogHandler}, fetching further pages on demand.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of each call
     * @return every item, across pages
     */
    public AsyncPaginator<PaginatedResponseAuditEntryDataItem> getAuditLogHandlerIter(
            final UUID organizationId, final RequestOptions requestOptions) {
        return getAuditLogHandlerIter(
                organizationId, AuditLogsGetAuditLogHandlerOptions.none(), requestOptions);
    }

    /**
     * Iterates over every item of {@link #getAuditLogHandler}, fetching further pages on demand.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters, the first page's included
     * @param requestOptions headers, timeout and retries of each call
     * @return every item, across pages
     */
    public AsyncPaginator<PaginatedResponseAuditEntryDataItem> getAuditLogHandlerIter(
            final UUID organizationId,
            final AuditLogsGetAuditLogHandlerOptions options,
            final RequestOptions requestOptions) {
        return new AsyncPaginator<>(
                () -> pageOfGetAuditLogHandler(organizationId, options, requestOptions));
    }

    private CompletableFuture<AsyncPage<PaginatedResponseAuditEntryDataItem>>
            pageOfGetAuditLogHandler(
                    final UUID organizationId,
                    final AuditLogsGetAuditLogHandlerOptions options,
                    final RequestOptions requestOptions) {
        return getAuditLogHandler(organizationId, options, requestOptions)
                .thenApply(
                        response -> {
                            List<PaginatedResponseAuditEntryDataItem> items =
                                    AuditLogs.itemsOfGetAuditLogHandler(response);
                            Long next =
                                    AuditLogs.nextOfGetAuditLogHandler(
                                            response, items, options.page().orElse(0L));
                            return AsyncPage.of(
                                    items,
                                    next == null
                                            ? null
                                            : () ->
                                                    pageOfGetAuditLogHandler(
                                                            organizationId,
                                                            options.toBuilder().page(next).build(),
                                                            requestOptions));
                        });
    }

    /**
     * How far the durable audit log has been rolled up.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<AuditLogFreshness> retrieveFreshness(final UUID organizationId) {
        return retrieveFreshness(organizationId, RequestOptions.none());
    }

    /**
     * How far the durable audit log has been rolled up.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AuditLogFreshness> retrieveFreshness(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveFreshness(organizationId, requestOptions).sendAsync();
    }

    /**
     * The live tail of the audit log: raw decisions not yet rolled up into the durable log.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<LiveAuditLog> retrieveLive(final UUID organizationId) {
        return retrieveLive(
                organizationId, AuditLogsRetrieveLiveOptions.none(), RequestOptions.none());
    }

    /**
     * The live tail of the audit log: raw decisions not yet rolled up into the durable log.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<LiveAuditLog> retrieveLive(
            final UUID organizationId, final AuditLogsRetrieveLiveOptions options) {
        return retrieveLive(organizationId, options, RequestOptions.none());
    }

    /**
     * The live tail of the audit log: raw decisions not yet rolled up into the durable log.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<LiveAuditLog> retrieveLive(
            final UUID organizationId, final RequestOptions requestOptions) {
        return retrieveLive(organizationId, AuditLogsRetrieveLiveOptions.none(), requestOptions);
    }

    /**
     * The live tail of the audit log: raw decisions not yet rolled up into the durable log.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<LiveAuditLog> retrieveLive(
            final UUID organizationId,
            final AuditLogsRetrieveLiveOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveLive(organizationId, options, requestOptions).sendAsync();
    }

    /**
     * Query security decision audit logs.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ListSecurityDecisionsResponse> listSecurityDecisions(
            final UUID organizationId) {
        return listSecurityDecisions(
                organizationId,
                AuditLogsListSecurityDecisionsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Query security decision audit logs.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ListSecurityDecisionsResponse> listSecurityDecisions(
            final UUID organizationId, final AuditLogsListSecurityDecisionsOptions options) {
        return listSecurityDecisions(organizationId, options, RequestOptions.none());
    }

    /**
     * Query security decision audit logs.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ListSecurityDecisionsResponse> listSecurityDecisions(
            final UUID organizationId, final RequestOptions requestOptions) {
        return listSecurityDecisions(
                organizationId, AuditLogsListSecurityDecisionsOptions.none(), requestOptions);
    }

    /**
     * Query security decision audit logs.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ListSecurityDecisionsResponse> listSecurityDecisions(
            final UUID organizationId,
            final AuditLogsListSecurityDecisionsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListSecurityDecisions(organizationId, options, requestOptions)
                .sendAsync();
    }

    /**
     * Iterates over every item of {@link #listSecurityDecisions}, fetching further pages on demand.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return every item, across pages
     */
    public AsyncPaginator<SecurityDecisionLogResponse> listSecurityDecisionsIter(
            final UUID organizationId) {
        return listSecurityDecisionsIter(
                organizationId,
                AuditLogsListSecurityDecisionsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Iterates over every item of {@link #listSecurityDecisions}, fetching further pages on demand.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters, the first page's included
     * @return every item, across pages
     */
    public AsyncPaginator<SecurityDecisionLogResponse> listSecurityDecisionsIter(
            final UUID organizationId, final AuditLogsListSecurityDecisionsOptions options) {
        return listSecurityDecisionsIter(organizationId, options, RequestOptions.none());
    }

    /**
     * Iterates over every item of {@link #listSecurityDecisions}, fetching further pages on demand.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of each call
     * @return every item, across pages
     */
    public AsyncPaginator<SecurityDecisionLogResponse> listSecurityDecisionsIter(
            final UUID organizationId, final RequestOptions requestOptions) {
        return listSecurityDecisionsIter(
                organizationId, AuditLogsListSecurityDecisionsOptions.none(), requestOptions);
    }

    /**
     * Iterates over every item of {@link #listSecurityDecisions}, fetching further pages on demand.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters, the first page's included
     * @param requestOptions headers, timeout and retries of each call
     * @return every item, across pages
     */
    public AsyncPaginator<SecurityDecisionLogResponse> listSecurityDecisionsIter(
            final UUID organizationId,
            final AuditLogsListSecurityDecisionsOptions options,
            final RequestOptions requestOptions) {
        return new AsyncPaginator<>(
                () -> pageOfListSecurityDecisions(organizationId, options, requestOptions));
    }

    private CompletableFuture<AsyncPage<SecurityDecisionLogResponse>> pageOfListSecurityDecisions(
            final UUID organizationId,
            final AuditLogsListSecurityDecisionsOptions options,
            final RequestOptions requestOptions) {
        return listSecurityDecisions(organizationId, options, requestOptions)
                .thenApply(
                        response -> {
                            List<SecurityDecisionLogResponse> items =
                                    AuditLogs.itemsOfListSecurityDecisions(response);
                            Long next =
                                    AuditLogs.nextOfListSecurityDecisions(
                                            response, items, options.offset().orElse(0L));
                            return AsyncPage.of(
                                    items,
                                    next == null
                                            ? null
                                            : () ->
                                                    pageOfListSecurityDecisions(
                                                            organizationId,
                                                            options.toBuilder()
                                                                    .offset(next)
                                                                    .build(),
                                                            requestOptions));
                        });
    }

    /**
     * Get security decision summary statistics.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param from the {@code from} required parameter
     * @param to the {@code to} required parameter
     * @return the response body, once received
     */
    public CompletableFuture<SecuritySummaryResponse> retrieveSecurityDecisionsSummary(
            final UUID organizationId, final String from, final String to) {
        return retrieveSecurityDecisionsSummary(organizationId, from, to, RequestOptions.none());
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
    public CompletableFuture<SecuritySummaryResponse> retrieveSecurityDecisionsSummary(
            final UUID organizationId,
            final String from,
            final String to,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveSecurityDecisionsSummary(
                        organizationId, from, to, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List audit-log entries for an organization.
         *
         * @param organizationId the {@code organization_id} required parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PaginatedResponseListAuditLogItem>>
                getAuditLogsHandler(final UUID organizationId) {
            return getAuditLogsHandler(
                    organizationId,
                    AuditLogsGetAuditLogsHandlerOptions.none(),
                    RequestOptions.none());
        }

        /**
         * List audit-log entries for an organization.
         *
         * @param organizationId the {@code organization_id} required parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PaginatedResponseListAuditLogItem>>
                getAuditLogsHandler(
                        final UUID organizationId,
                        final AuditLogsGetAuditLogsHandlerOptions options) {
            return getAuditLogsHandler(organizationId, options, RequestOptions.none());
        }

        /**
         * List audit-log entries for an organization.
         *
         * @param organizationId the {@code organization_id} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PaginatedResponseListAuditLogItem>>
                getAuditLogsHandler(
                        final UUID organizationId, final RequestOptions requestOptions) {
            return getAuditLogsHandler(
                    organizationId, AuditLogsGetAuditLogsHandlerOptions.none(), requestOptions);
        }

        /**
         * List audit-log entries for an organization.
         *
         * @param organizationId the {@code organization_id} required parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PaginatedResponseListAuditLogItem>>
                getAuditLogsHandler(
                        final UUID organizationId,
                        final AuditLogsGetAuditLogsHandlerOptions options,
                        final RequestOptions requestOptions) {
            return sync.exchangeGetAuditLogsHandler(organizationId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * List the unified audit log for an organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PaginatedResponseAuditEntry>> getAuditLogHandler(
                final UUID organizationId) {
            return getAuditLogHandler(
                    organizationId,
                    AuditLogsGetAuditLogHandlerOptions.none(),
                    RequestOptions.none());
        }

        /**
         * List the unified audit log for an organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PaginatedResponseAuditEntry>> getAuditLogHandler(
                final UUID organizationId, final AuditLogsGetAuditLogHandlerOptions options) {
            return getAuditLogHandler(organizationId, options, RequestOptions.none());
        }

        /**
         * List the unified audit log for an organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PaginatedResponseAuditEntry>> getAuditLogHandler(
                final UUID organizationId, final RequestOptions requestOptions) {
            return getAuditLogHandler(
                    organizationId, AuditLogsGetAuditLogHandlerOptions.none(), requestOptions);
        }

        /**
         * List the unified audit log for an organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PaginatedResponseAuditEntry>> getAuditLogHandler(
                final UUID organizationId,
                final AuditLogsGetAuditLogHandlerOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeGetAuditLogHandler(organizationId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * How far the durable audit log has been rolled up.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AuditLogFreshness>> retrieveFreshness(
                final UUID organizationId) {
            return retrieveFreshness(organizationId, RequestOptions.none());
        }

        /**
         * How far the durable audit log has been rolled up.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AuditLogFreshness>> retrieveFreshness(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveFreshness(organizationId, requestOptions).sendRawAsync();
        }

        /**
         * The live tail of the audit log: raw decisions not yet rolled up into the durable log.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<LiveAuditLog>> retrieveLive(
                final UUID organizationId) {
            return retrieveLive(
                    organizationId, AuditLogsRetrieveLiveOptions.none(), RequestOptions.none());
        }

        /**
         * The live tail of the audit log: raw decisions not yet rolled up into the durable log.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<LiveAuditLog>> retrieveLive(
                final UUID organizationId, final AuditLogsRetrieveLiveOptions options) {
            return retrieveLive(organizationId, options, RequestOptions.none());
        }

        /**
         * The live tail of the audit log: raw decisions not yet rolled up into the durable log.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<LiveAuditLog>> retrieveLive(
                final UUID organizationId, final RequestOptions requestOptions) {
            return retrieveLive(
                    organizationId, AuditLogsRetrieveLiveOptions.none(), requestOptions);
        }

        /**
         * The live tail of the audit log: raw decisions not yet rolled up into the durable log.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<LiveAuditLog>> retrieveLive(
                final UUID organizationId,
                final AuditLogsRetrieveLiveOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveLive(organizationId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Query security decision audit logs.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ListSecurityDecisionsResponse>> listSecurityDecisions(
                final UUID organizationId) {
            return listSecurityDecisions(
                    organizationId,
                    AuditLogsListSecurityDecisionsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Query security decision audit logs.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ListSecurityDecisionsResponse>> listSecurityDecisions(
                final UUID organizationId, final AuditLogsListSecurityDecisionsOptions options) {
            return listSecurityDecisions(organizationId, options, RequestOptions.none());
        }

        /**
         * Query security decision audit logs.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ListSecurityDecisionsResponse>> listSecurityDecisions(
                final UUID organizationId, final RequestOptions requestOptions) {
            return listSecurityDecisions(
                    organizationId, AuditLogsListSecurityDecisionsOptions.none(), requestOptions);
        }

        /**
         * Query security decision audit logs.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ListSecurityDecisionsResponse>> listSecurityDecisions(
                final UUID organizationId,
                final AuditLogsListSecurityDecisionsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListSecurityDecisions(organizationId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get security decision summary statistics.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param from the {@code from} required parameter
         * @param to the {@code to} required parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SecuritySummaryResponse>>
                retrieveSecurityDecisionsSummary(
                        final UUID organizationId, final String from, final String to) {
            return retrieveSecurityDecisionsSummary(
                    organizationId, from, to, RequestOptions.none());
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
        public CompletableFuture<ApiResponse<SecuritySummaryResponse>>
                retrieveSecurityDecisionsSummary(
                        final UUID organizationId,
                        final String from,
                        final String to,
                        final RequestOptions requestOptions) {
            return sync.exchangeRetrieveSecurityDecisionsSummary(
                            organizationId, from, to, requestOptions)
                    .sendRawAsync();
        }
    }
}
