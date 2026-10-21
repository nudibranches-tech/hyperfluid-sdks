// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AuditLogFreshness;
import cloud.hyperfluid.models.AuditLogPageAuditEntry;
import cloud.hyperfluid.models.AuditLogPageAuditEntryDataItem;
import cloud.hyperfluid.models.AuditLogPageListAuditLogItem;
import cloud.hyperfluid.models.AuditLogPageListAuditLogItemDataItem;
import cloud.hyperfluid.models.LiveAuditLog;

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

    private final AuditLogsSecurityDecisionsAsync securityDecisions;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public AuditLogsAsync(AuditLogs sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.securityDecisions = new AuditLogsSecurityDecisionsAsync(sync.securityDecisions());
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
     * The {@code security_decisions} operations.
     *
     * @return the operations
     */
    public AuditLogsSecurityDecisionsAsync securityDecisions() {
        return securityDecisions;
    }

    /**
     * List audit-log entries for an organization.
     *
     * @param organizationId the {@code organization_id} required parameter
     * @return the page, once received
     */
    public CompletableFuture<AuditLogsGetAuditLogsHandlerAsyncPage> getAuditLogsHandler(
            final UUID organizationId) {
        return getAuditLogsHandler(
                organizationId, AuditLogsGetAuditLogsHandlerOptions.none(), RequestOptions.none());
    }

    /**
     * List audit-log entries for an organization.
     *
     * @param organizationId the {@code organization_id} required parameter
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<AuditLogsGetAuditLogsHandlerAsyncPage> getAuditLogsHandler(
            final UUID organizationId, final AuditLogsGetAuditLogsHandlerOptions options) {
        return getAuditLogsHandler(organizationId, options, RequestOptions.none());
    }

    /**
     * List audit-log entries for an organization.
     *
     * @param organizationId the {@code organization_id} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<AuditLogsGetAuditLogsHandlerAsyncPage> getAuditLogsHandler(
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
     * @return the page, once received
     */
    public CompletableFuture<AuditLogsGetAuditLogsHandlerAsyncPage> getAuditLogsHandler(
            final UUID organizationId,
            final AuditLogsGetAuditLogsHandlerOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeGetAuditLogsHandler(organizationId, options, requestOptions)
                .sendAsync()
                .thenApply(
                        response ->
                                pageOfGetAuditLogsHandler(
                                        response, organizationId, options, requestOptions));
    }

    private AuditLogsGetAuditLogsHandlerAsyncPage pageOfGetAuditLogsHandler(
            AuditLogPageListAuditLogItem response,
            final UUID organizationId,
            final AuditLogsGetAuditLogsHandlerOptions options,
            final RequestOptions requestOptions) {
        List<AuditLogPageListAuditLogItemDataItem> items =
                AuditLogs.itemsOfGetAuditLogsHandler(response);
        String next =
                AuditLogs.nextOfGetAuditLogsHandler(response, items, options.cursor().orElse(null));
        return new AuditLogsGetAuditLogsHandlerAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                getAuditLogsHandler(
                                        organizationId,
                                        options.toBuilder().cursor(next).build(),
                                        requestOptions));
    }

    /**
     * List the unified audit log for an organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the page, once received
     */
    public CompletableFuture<AuditLogsGetAuditLogHandlerAsyncPage> getAuditLogHandler(
            final UUID organizationId) {
        return getAuditLogHandler(
                organizationId, AuditLogsGetAuditLogHandlerOptions.none(), RequestOptions.none());
    }

    /**
     * List the unified audit log for an organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<AuditLogsGetAuditLogHandlerAsyncPage> getAuditLogHandler(
            final UUID organizationId, final AuditLogsGetAuditLogHandlerOptions options) {
        return getAuditLogHandler(organizationId, options, RequestOptions.none());
    }

    /**
     * List the unified audit log for an organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<AuditLogsGetAuditLogHandlerAsyncPage> getAuditLogHandler(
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
     * @return the page, once received
     */
    public CompletableFuture<AuditLogsGetAuditLogHandlerAsyncPage> getAuditLogHandler(
            final UUID organizationId,
            final AuditLogsGetAuditLogHandlerOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeGetAuditLogHandler(organizationId, options, requestOptions)
                .sendAsync()
                .thenApply(
                        response ->
                                pageOfGetAuditLogHandler(
                                        response, organizationId, options, requestOptions));
    }

    private AuditLogsGetAuditLogHandlerAsyncPage pageOfGetAuditLogHandler(
            AuditLogPageAuditEntry response,
            final UUID organizationId,
            final AuditLogsGetAuditLogHandlerOptions options,
            final RequestOptions requestOptions) {
        List<AuditLogPageAuditEntryDataItem> items = AuditLogs.itemsOfGetAuditLogHandler(response);
        String next =
                AuditLogs.nextOfGetAuditLogHandler(response, items, options.cursor().orElse(null));
        return new AuditLogsGetAuditLogHandlerAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                getAuditLogHandler(
                                        organizationId,
                                        options.toBuilder().cursor(next).build(),
                                        requestOptions));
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

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code security_decisions} operations.
         *
         * @return the operations
         */
        public AuditLogsSecurityDecisionsAsync.WithRawResponse securityDecisions() {
            return AuditLogsAsync.this.securityDecisions.withRawResponse();
        }

        /**
         * List audit-log entries for an organization.
         *
         * @param organizationId the {@code organization_id} required parameter
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<AuditLogsGetAuditLogsHandlerAsyncPage>>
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<AuditLogsGetAuditLogsHandlerAsyncPage>>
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<AuditLogsGetAuditLogsHandlerAsyncPage>>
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<AuditLogsGetAuditLogsHandlerAsyncPage>>
                getAuditLogsHandler(
                        final UUID organizationId,
                        final AuditLogsGetAuditLogsHandlerOptions options,
                        final RequestOptions requestOptions) {
            return sync.exchangeGetAuditLogsHandler(organizationId, options, requestOptions)
                    .sendRawAsync()
                    .thenApply(
                            response ->
                                    new ApiResponse<>(
                                            response.statusCode(),
                                            response.headers(),
                                            pageOfGetAuditLogsHandler(
                                                    response.body(),
                                                    organizationId,
                                                    options,
                                                    requestOptions)));
        }

        /**
         * List the unified audit log for an organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<AuditLogsGetAuditLogHandlerAsyncPage>>
                getAuditLogHandler(final UUID organizationId) {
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<AuditLogsGetAuditLogHandlerAsyncPage>>
                getAuditLogHandler(
                        final UUID organizationId,
                        final AuditLogsGetAuditLogHandlerOptions options) {
            return getAuditLogHandler(organizationId, options, RequestOptions.none());
        }

        /**
         * List the unified audit log for an organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<AuditLogsGetAuditLogHandlerAsyncPage>>
                getAuditLogHandler(final UUID organizationId, final RequestOptions requestOptions) {
            return getAuditLogHandler(
                    organizationId, AuditLogsGetAuditLogHandlerOptions.none(), requestOptions);
        }

        /**
         * List the unified audit log for an organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<AuditLogsGetAuditLogHandlerAsyncPage>>
                getAuditLogHandler(
                        final UUID organizationId,
                        final AuditLogsGetAuditLogHandlerOptions options,
                        final RequestOptions requestOptions) {
            return sync.exchangeGetAuditLogHandler(organizationId, options, requestOptions)
                    .sendRawAsync()
                    .thenApply(
                            response ->
                                    new ApiResponse<>(
                                            response.statusCode(),
                                            response.headers(),
                                            pageOfGetAuditLogHandler(
                                                    response.body(),
                                                    organizationId,
                                                    options,
                                                    requestOptions)));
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
    }
}
