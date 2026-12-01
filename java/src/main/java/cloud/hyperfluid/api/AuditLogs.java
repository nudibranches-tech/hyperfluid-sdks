// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.AuditLogEventType;
import cloud.hyperfluid.models.AuditLogFreshness;
import cloud.hyperfluid.models.AuditLogPageAuditEntry;
import cloud.hyperfluid.models.AuditLogPageAuditEntryDataItem;
import cloud.hyperfluid.models.AuditLogPageListAuditLogItem;
import cloud.hyperfluid.models.AuditLogPageListAuditLogItemDataItem;
import cloud.hyperfluid.models.AuditLogProtocol;
import cloud.hyperfluid.models.DataDockType;
import cloud.hyperfluid.models.LiveAuditLog;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code audit_logs} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class AuditLogs {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final AuditLogsSecurityDecisions securityDecisions;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public AuditLogs(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.securityDecisions = new AuditLogsSecurityDecisions(client);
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
    public AuditLogsSecurityDecisions securityDecisions() {
        return securityDecisions;
    }

    /**
     * List audit-log entries for an organization.
     *
     * @param organizationId the {@code organization_id} required parameter
     * @return the page: the response body, its items and the way to the next pages
     */
    public AuditLogsGetAuditLogsHandlerPage getAuditLogsHandler(final UUID organizationId) {
        return getAuditLogsHandler(
                organizationId, AuditLogsGetAuditLogsHandlerOptions.none(), RequestOptions.none());
    }

    /**
     * List audit-log entries for an organization.
     *
     * @param organizationId the {@code organization_id} required parameter
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public AuditLogsGetAuditLogsHandlerPage getAuditLogsHandler(
            final UUID organizationId, final AuditLogsGetAuditLogsHandlerOptions options) {
        return getAuditLogsHandler(organizationId, options, RequestOptions.none());
    }

    /**
     * List audit-log entries for an organization.
     *
     * @param organizationId the {@code organization_id} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public AuditLogsGetAuditLogsHandlerPage getAuditLogsHandler(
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public AuditLogsGetAuditLogsHandlerPage getAuditLogsHandler(
            final UUID organizationId,
            final AuditLogsGetAuditLogsHandlerOptions options,
            final RequestOptions requestOptions) {
        return pageOfGetAuditLogsHandler(
                exchangeGetAuditLogsHandler(organizationId, options, requestOptions).send(),
                organizationId,
                options,
                requestOptions);
    }

    HyperfluidHttpClient.Exchange<AuditLogPageListAuditLogItem> exchangeGetAuditLogsHandler(
            final UUID organizationId,
            final AuditLogsGetAuditLogsHandlerOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url = client.newUrlBuilder().addPathSegments("api/v1/audit-logs");
        url.addQueryParameter("organization_id", Utils.serializeQueryParam(organizationId));
        AuditLogEventType value2 = options.eventType().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("event_type", Utils.serializeQueryParam(value2));
        }
        DataDockType value3 = options.dataDockType().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("data_dock_type", Utils.serializeQueryParam(value3));
        }
        UUID value4 = options.dataDockId().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("data_dock_id", Utils.serializeQueryParam(value4));
        }
        UUID value5 = options.userId().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("user_id", Utils.serializeQueryParam(value5));
        }
        String value6 = options.startDate().orElse(null);
        if (value6 != null) {
            url.addQueryParameter("start_date", value6);
        }
        String value7 = options.endDate().orElse(null);
        if (value7 != null) {
            url.addQueryParameter("end_date", value7);
        }
        String value8 = options.resourceId().orElse(null);
        if (value8 != null) {
            url.addQueryParameter("resource_id", value8);
        }
        String value9 = options.queryId().orElse(null);
        if (value9 != null) {
            url.addQueryParameter("query_id", value9);
        }
        String value10 = options.cursor().orElse(null);
        if (value10 != null) {
            url.addQueryParameter("cursor", value10);
        }
        Long value11 = options.limit().orElse(null);
        if (value11 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value11));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403")
                .options(requestOptions)
                .returning(AuditLogPageListAuditLogItem.class);
    }

    private AuditLogsGetAuditLogsHandlerPage pageOfGetAuditLogsHandler(
            AuditLogPageListAuditLogItem response,
            final UUID organizationId,
            final AuditLogsGetAuditLogsHandlerOptions options,
            final RequestOptions requestOptions) {
        List<AuditLogPageListAuditLogItemDataItem> items = itemsOfGetAuditLogsHandler(response);
        String next = nextOfGetAuditLogsHandler(response, items, options.cursor().orElse(null));
        return new AuditLogsGetAuditLogsHandlerPage(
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

    static List<AuditLogPageListAuditLogItemDataItem> itemsOfGetAuditLogsHandler(
            AuditLogPageListAuditLogItem response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfGetAuditLogsHandler(
            AuditLogPageListAuditLogItem response,
            List<AuditLogPageListAuditLogItemDataItem> items,
            String current) {
        if (items.isEmpty()) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
    }

    /**
     * List the unified audit log for an organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the page: the response body, its items and the way to the next pages
     */
    public AuditLogsGetAuditLogHandlerPage getAuditLogHandler(final UUID organizationId) {
        return getAuditLogHandler(
                organizationId, AuditLogsGetAuditLogHandlerOptions.none(), RequestOptions.none());
    }

    /**
     * List the unified audit log for an organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public AuditLogsGetAuditLogHandlerPage getAuditLogHandler(
            final UUID organizationId, final AuditLogsGetAuditLogHandlerOptions options) {
        return getAuditLogHandler(organizationId, options, RequestOptions.none());
    }

    /**
     * List the unified audit log for an organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public AuditLogsGetAuditLogHandlerPage getAuditLogHandler(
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public AuditLogsGetAuditLogHandlerPage getAuditLogHandler(
            final UUID organizationId,
            final AuditLogsGetAuditLogHandlerOptions options,
            final RequestOptions requestOptions) {
        return pageOfGetAuditLogHandler(
                exchangeGetAuditLogHandler(organizationId, options, requestOptions).send(),
                organizationId,
                options,
                requestOptions);
    }

    HyperfluidHttpClient.Exchange<AuditLogPageAuditEntry> exchangeGetAuditLogHandler(
            final UUID organizationId,
            final AuditLogsGetAuditLogHandlerOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/orgs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("audit-log");
        String value1 = options.kind().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("kind", value1);
        }
        String value2 = options.source().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("source", value2);
        }
        UUID value3 = options.userId().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("user_id", Utils.serializeQueryParam(value3));
        }
        UUID value4 = options.serviceAccountId().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("service_account_id", Utils.serializeQueryParam(value4));
        }
        Boolean value5 = options.platform().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("platform", Utils.serializeQueryParam(value5));
        }
        AuditLogEventType value6 = options.eventType().orElse(null);
        if (value6 != null) {
            url.addQueryParameter("event_type", Utils.serializeQueryParam(value6));
        }
        AuditLogProtocol value7 = options.protocol().orElse(null);
        if (value7 != null) {
            url.addQueryParameter("protocol", Utils.serializeQueryParam(value7));
        }
        String value8 = options.login().orElse(null);
        if (value8 != null) {
            url.addQueryParameter("login", value8);
        }
        String value9 = options.sessionId().orElse(null);
        if (value9 != null) {
            url.addQueryParameter("session_id", value9);
        }
        String value10 = options.from().orElse(null);
        if (value10 != null) {
            url.addQueryParameter("from", value10);
        }
        String value11 = options.to().orElse(null);
        if (value11 != null) {
            url.addQueryParameter("to", value11);
        }
        String value12 = options.cursor().orElse(null);
        if (value12 != null) {
            url.addQueryParameter("cursor", value12);
        }
        Long value13 = options.limit().orElse(null);
        if (value13 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value13));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403")
                .options(requestOptions)
                .returning(AuditLogPageAuditEntry.class);
    }

    private AuditLogsGetAuditLogHandlerPage pageOfGetAuditLogHandler(
            AuditLogPageAuditEntry response,
            final UUID organizationId,
            final AuditLogsGetAuditLogHandlerOptions options,
            final RequestOptions requestOptions) {
        List<AuditLogPageAuditEntryDataItem> items = itemsOfGetAuditLogHandler(response);
        String next = nextOfGetAuditLogHandler(response, items, options.cursor().orElse(null));
        return new AuditLogsGetAuditLogHandlerPage(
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

    static List<AuditLogPageAuditEntryDataItem> itemsOfGetAuditLogHandler(
            AuditLogPageAuditEntry response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfGetAuditLogHandler(
            AuditLogPageAuditEntry response,
            List<AuditLogPageAuditEntryDataItem> items,
            String current) {
        if (items.isEmpty()) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
    }

    /**
     * How far the durable audit log has been rolled up.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public AuditLogFreshness retrieveFreshness(final UUID organizationId) {
        return retrieveFreshness(organizationId, RequestOptions.none());
    }

    /**
     * How far the durable audit log has been rolled up.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AuditLogFreshness retrieveFreshness(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeRetrieveFreshness(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<AuditLogFreshness> exchangeRetrieveFreshness(
            final UUID organizationId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/orgs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("audit-log/freshness")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(AuditLogFreshness.class);
    }

    /**
     * The live tail of the audit log: raw decisions not yet rolled up into the durable log.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public LiveAuditLog retrieveLive(final UUID organizationId) {
        return retrieveLive(
                organizationId, AuditLogsRetrieveLiveOptions.none(), RequestOptions.none());
    }

    /**
     * The live tail of the audit log: raw decisions not yet rolled up into the durable log.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public LiveAuditLog retrieveLive(
            final UUID organizationId, final AuditLogsRetrieveLiveOptions options) {
        return retrieveLive(organizationId, options, RequestOptions.none());
    }

    /**
     * The live tail of the audit log: raw decisions not yet rolled up into the durable log.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public LiveAuditLog retrieveLive(
            final UUID organizationId, final RequestOptions requestOptions) {
        return retrieveLive(organizationId, AuditLogsRetrieveLiveOptions.none(), requestOptions);
    }

    /**
     * The live tail of the audit log: raw decisions not yet rolled up into the durable log.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public LiveAuditLog retrieveLive(
            final UUID organizationId,
            final AuditLogsRetrieveLiveOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieveLive(organizationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<LiveAuditLog> exchangeRetrieveLive(
            final UUID organizationId,
            final AuditLogsRetrieveLiveOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/orgs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("audit-log/live");
        String value1 = options.source().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("source", value1);
        }
        UUID value2 = options.userId().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("user_id", Utils.serializeQueryParam(value2));
        }
        UUID value3 = options.serviceAccountId().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("service_account_id", Utils.serializeQueryParam(value3));
        }
        Boolean value4 = options.platform().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("platform", Utils.serializeQueryParam(value4));
        }
        Long value5 = options.limit().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value5));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403")
                .options(requestOptions)
                .returning(LiveAuditLog.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code security_decisions} operations.
         *
         * @return the operations
         */
        public AuditLogsSecurityDecisions.WithRawResponse securityDecisions() {
            return AuditLogs.this.securityDecisions.withRawResponse();
        }

        /**
         * List audit-log entries for an organization.
         *
         * @param organizationId the {@code organization_id} required parameter
         * @return the status, headers and page
         */
        public ApiResponse<AuditLogsGetAuditLogsHandlerPage> getAuditLogsHandler(
                final UUID organizationId) {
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
         * @return the status, headers and page
         */
        public ApiResponse<AuditLogsGetAuditLogsHandlerPage> getAuditLogsHandler(
                final UUID organizationId, final AuditLogsGetAuditLogsHandlerOptions options) {
            return getAuditLogsHandler(organizationId, options, RequestOptions.none());
        }

        /**
         * List audit-log entries for an organization.
         *
         * @param organizationId the {@code organization_id} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<AuditLogsGetAuditLogsHandlerPage> getAuditLogsHandler(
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
         * @return the status, headers and page
         */
        public ApiResponse<AuditLogsGetAuditLogsHandlerPage> getAuditLogsHandler(
                final UUID organizationId,
                final AuditLogsGetAuditLogsHandlerOptions options,
                final RequestOptions requestOptions) {
            ApiResponse<AuditLogPageListAuditLogItem> response =
                    exchangeGetAuditLogsHandler(organizationId, options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfGetAuditLogsHandler(
                            response.body(), organizationId, options, requestOptions));
        }

        /**
         * List the unified audit log for an organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and page
         */
        public ApiResponse<AuditLogsGetAuditLogHandlerPage> getAuditLogHandler(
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
         * @return the status, headers and page
         */
        public ApiResponse<AuditLogsGetAuditLogHandlerPage> getAuditLogHandler(
                final UUID organizationId, final AuditLogsGetAuditLogHandlerOptions options) {
            return getAuditLogHandler(organizationId, options, RequestOptions.none());
        }

        /**
         * List the unified audit log for an organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<AuditLogsGetAuditLogHandlerPage> getAuditLogHandler(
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
         * @return the status, headers and page
         */
        public ApiResponse<AuditLogsGetAuditLogHandlerPage> getAuditLogHandler(
                final UUID organizationId,
                final AuditLogsGetAuditLogHandlerOptions options,
                final RequestOptions requestOptions) {
            ApiResponse<AuditLogPageAuditEntry> response =
                    exchangeGetAuditLogHandler(organizationId, options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfGetAuditLogHandler(
                            response.body(), organizationId, options, requestOptions));
        }

        /**
         * How far the durable audit log has been rolled up.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<AuditLogFreshness> retrieveFreshness(final UUID organizationId) {
            return retrieveFreshness(organizationId, RequestOptions.none());
        }

        /**
         * How far the durable audit log has been rolled up.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AuditLogFreshness> retrieveFreshness(
                final UUID organizationId, final RequestOptions requestOptions) {
            return AuditLogs.this
                    .exchangeRetrieveFreshness(organizationId, requestOptions)
                    .sendRaw();
        }

        /**
         * The live tail of the audit log: raw decisions not yet rolled up into the durable log.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<LiveAuditLog> retrieveLive(final UUID organizationId) {
            return retrieveLive(
                    organizationId, AuditLogsRetrieveLiveOptions.none(), RequestOptions.none());
        }

        /**
         * The live tail of the audit log: raw decisions not yet rolled up into the durable log.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<LiveAuditLog> retrieveLive(
                final UUID organizationId, final AuditLogsRetrieveLiveOptions options) {
            return retrieveLive(organizationId, options, RequestOptions.none());
        }

        /**
         * The live tail of the audit log: raw decisions not yet rolled up into the durable log.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<LiveAuditLog> retrieveLive(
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
         * @return the status, headers and body
         */
        public ApiResponse<LiveAuditLog> retrieveLive(
                final UUID organizationId,
                final AuditLogsRetrieveLiveOptions options,
                final RequestOptions requestOptions) {
            return AuditLogs.this
                    .exchangeRetrieveLive(organizationId, options, requestOptions)
                    .sendRaw();
        }
    }
}
