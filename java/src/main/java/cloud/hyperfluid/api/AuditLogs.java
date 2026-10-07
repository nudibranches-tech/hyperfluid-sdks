// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.Page;
import cloud.hyperfluid.Paginator;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.AuditLogEventType;
import cloud.hyperfluid.models.AuditLogFreshness;
import cloud.hyperfluid.models.DataDockType;
import cloud.hyperfluid.models.ListSecurityDecisionsResponse;
import cloud.hyperfluid.models.LiveAuditLog;
import cloud.hyperfluid.models.PaginatedResponseAuditEntry;
import cloud.hyperfluid.models.PaginatedResponseAuditEntryDataItem;
import cloud.hyperfluid.models.PaginatedResponseListAuditLogItem;
import cloud.hyperfluid.models.PaginatedResponseListAuditLogItemDataItem;
import cloud.hyperfluid.models.SecurityDecisionLogResponse;
import cloud.hyperfluid.models.SecuritySummaryResponse;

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

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public AuditLogs(HyperfluidHttpClient client) {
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
     * List audit-log entries for an organization.
     *
     * @param organizationId the {@code organization_id} required parameter
     * @return the response body
     */
    public PaginatedResponseListAuditLogItem getAuditLogsHandler(final UUID organizationId) {
        return getAuditLogsHandler(
                organizationId, AuditLogsGetAuditLogsHandlerOptions.none(), RequestOptions.none());
    }

    /**
     * List audit-log entries for an organization.
     *
     * @param organizationId the {@code organization_id} required parameter
     * @param options the optional parameters
     * @return the response body
     */
    public PaginatedResponseListAuditLogItem getAuditLogsHandler(
            final UUID organizationId, final AuditLogsGetAuditLogsHandlerOptions options) {
        return getAuditLogsHandler(organizationId, options, RequestOptions.none());
    }

    /**
     * List audit-log entries for an organization.
     *
     * @param organizationId the {@code organization_id} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public PaginatedResponseListAuditLogItem getAuditLogsHandler(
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
     * @return the response body
     */
    public PaginatedResponseListAuditLogItem getAuditLogsHandler(
            final UUID organizationId,
            final AuditLogsGetAuditLogsHandlerOptions options,
            final RequestOptions requestOptions) {
        return exchangeGetAuditLogsHandler(organizationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<PaginatedResponseListAuditLogItem> exchangeGetAuditLogsHandler(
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
        Long value10 = options.page().orElse(null);
        if (value10 != null) {
            url.addQueryParameter("page", Utils.serializeQueryParam(value10));
        }
        Long value11 = options.limit().orElse(null);
        if (value11 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value11));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(PaginatedResponseListAuditLogItem.class);
    }

    /**
     * Iterates over every item of {@link #getAuditLogsHandler}, fetching further pages on demand.
     *
     * @param organizationId the {@code organization_id} required parameter
     * @return every item, across pages
     */
    public Paginator<PaginatedResponseListAuditLogItemDataItem> getAuditLogsHandlerIter(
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
    public Paginator<PaginatedResponseListAuditLogItemDataItem> getAuditLogsHandlerIter(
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
    public Paginator<PaginatedResponseListAuditLogItemDataItem> getAuditLogsHandlerIter(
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
    public Paginator<PaginatedResponseListAuditLogItemDataItem> getAuditLogsHandlerIter(
            final UUID organizationId,
            final AuditLogsGetAuditLogsHandlerOptions options,
            final RequestOptions requestOptions) {
        return new Paginator<>(
                () -> pageOfGetAuditLogsHandler(organizationId, options, requestOptions));
    }

    private Page<PaginatedResponseListAuditLogItemDataItem> pageOfGetAuditLogsHandler(
            final UUID organizationId,
            final AuditLogsGetAuditLogsHandlerOptions options,
            final RequestOptions requestOptions) {
        PaginatedResponseListAuditLogItem response =
                getAuditLogsHandler(organizationId, options, requestOptions);
        List<PaginatedResponseListAuditLogItemDataItem> items =
                itemsOfGetAuditLogsHandler(response);
        Long next = nextOfGetAuditLogsHandler(response, items, options.page().orElse(0L));
        return Page.of(
                items,
                next == null
                        ? null
                        : () ->
                                pageOfGetAuditLogsHandler(
                                        organizationId,
                                        options.toBuilder().page(next).build(),
                                        requestOptions));
    }

    static List<PaginatedResponseListAuditLogItemDataItem> itemsOfGetAuditLogsHandler(
            PaginatedResponseListAuditLogItem response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static Long nextOfGetAuditLogsHandler(
            PaginatedResponseListAuditLogItem response,
            List<PaginatedResponseListAuditLogItemDataItem> items,
            Long current) {
        if (items.isEmpty()) {
            return null;
        }
        return current + 1;
    }

    /**
     * List the unified audit log for an organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public PaginatedResponseAuditEntry getAuditLogHandler(final UUID organizationId) {
        return getAuditLogHandler(
                organizationId, AuditLogsGetAuditLogHandlerOptions.none(), RequestOptions.none());
    }

    /**
     * List the unified audit log for an organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public PaginatedResponseAuditEntry getAuditLogHandler(
            final UUID organizationId, final AuditLogsGetAuditLogHandlerOptions options) {
        return getAuditLogHandler(organizationId, options, RequestOptions.none());
    }

    /**
     * List the unified audit log for an organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public PaginatedResponseAuditEntry getAuditLogHandler(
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
     * @return the response body
     */
    public PaginatedResponseAuditEntry getAuditLogHandler(
            final UUID organizationId,
            final AuditLogsGetAuditLogHandlerOptions options,
            final RequestOptions requestOptions) {
        return exchangeGetAuditLogHandler(organizationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<PaginatedResponseAuditEntry> exchangeGetAuditLogHandler(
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
        String value6 = options.from().orElse(null);
        if (value6 != null) {
            url.addQueryParameter("from", value6);
        }
        String value7 = options.to().orElse(null);
        if (value7 != null) {
            url.addQueryParameter("to", value7);
        }
        Long value8 = options.page().orElse(null);
        if (value8 != null) {
            url.addQueryParameter("page", Utils.serializeQueryParam(value8));
        }
        Long value9 = options.limit().orElse(null);
        if (value9 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value9));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403")
                .options(requestOptions)
                .returning(PaginatedResponseAuditEntry.class);
    }

    /**
     * Iterates over every item of {@link #getAuditLogHandler}, fetching further pages on demand.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return every item, across pages
     */
    public Paginator<PaginatedResponseAuditEntryDataItem> getAuditLogHandlerIter(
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
    public Paginator<PaginatedResponseAuditEntryDataItem> getAuditLogHandlerIter(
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
    public Paginator<PaginatedResponseAuditEntryDataItem> getAuditLogHandlerIter(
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
    public Paginator<PaginatedResponseAuditEntryDataItem> getAuditLogHandlerIter(
            final UUID organizationId,
            final AuditLogsGetAuditLogHandlerOptions options,
            final RequestOptions requestOptions) {
        return new Paginator<>(
                () -> pageOfGetAuditLogHandler(organizationId, options, requestOptions));
    }

    private Page<PaginatedResponseAuditEntryDataItem> pageOfGetAuditLogHandler(
            final UUID organizationId,
            final AuditLogsGetAuditLogHandlerOptions options,
            final RequestOptions requestOptions) {
        PaginatedResponseAuditEntry response =
                getAuditLogHandler(organizationId, options, requestOptions);
        List<PaginatedResponseAuditEntryDataItem> items = itemsOfGetAuditLogHandler(response);
        Long next = nextOfGetAuditLogHandler(response, items, options.page().orElse(0L));
        return Page.of(
                items,
                next == null
                        ? null
                        : () ->
                                pageOfGetAuditLogHandler(
                                        organizationId,
                                        options.toBuilder().page(next).build(),
                                        requestOptions));
    }

    static List<PaginatedResponseAuditEntryDataItem> itemsOfGetAuditLogHandler(
            PaginatedResponseAuditEntry response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static Long nextOfGetAuditLogHandler(
            PaginatedResponseAuditEntry response,
            List<PaginatedResponseAuditEntryDataItem> items,
            Long current) {
        if (items.isEmpty()) {
            return null;
        }
        return current + 1;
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

    /**
     * Query security decision audit logs.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public ListSecurityDecisionsResponse listSecurityDecisions(final UUID organizationId) {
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
     * @return the response body
     */
    public ListSecurityDecisionsResponse listSecurityDecisions(
            final UUID organizationId, final AuditLogsListSecurityDecisionsOptions options) {
        return listSecurityDecisions(organizationId, options, RequestOptions.none());
    }

    /**
     * Query security decision audit logs.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ListSecurityDecisionsResponse listSecurityDecisions(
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
     * @return the response body
     */
    public ListSecurityDecisionsResponse listSecurityDecisions(
            final UUID organizationId,
            final AuditLogsListSecurityDecisionsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListSecurityDecisions(organizationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ListSecurityDecisionsResponse> exchangeListSecurityDecisions(
            final UUID organizationId,
            final AuditLogsListSecurityDecisionsOptions options,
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
                        .addPathSegments("audit-logs/security-decisions");
        String value1 = options.userId().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("user_id", value1);
        }
        UUID value2 = options.dataDockId().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("data_dock_id", Utils.serializeQueryParam(value2));
        }
        String value3 = options.resourcePath().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("resource_path", value3);
        }
        String value4 = options.decision().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("decision", value4);
        }
        String value5 = options.from().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("from", value5);
        }
        String value6 = options.to().orElse(null);
        if (value6 != null) {
            url.addQueryParameter("to", value6);
        }
        Long value7 = options.limit().orElse(null);
        if (value7 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value7));
        }
        Long value8 = options.offset().orElse(null);
        if (value8 != null) {
            url.addQueryParameter("offset", Utils.serializeQueryParam(value8));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(ListSecurityDecisionsResponse.class);
    }

    /**
     * Iterates over every item of {@link #listSecurityDecisions}, fetching further pages on demand.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return every item, across pages
     */
    public Paginator<SecurityDecisionLogResponse> listSecurityDecisionsIter(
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
    public Paginator<SecurityDecisionLogResponse> listSecurityDecisionsIter(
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
    public Paginator<SecurityDecisionLogResponse> listSecurityDecisionsIter(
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
    public Paginator<SecurityDecisionLogResponse> listSecurityDecisionsIter(
            final UUID organizationId,
            final AuditLogsListSecurityDecisionsOptions options,
            final RequestOptions requestOptions) {
        return new Paginator<>(
                () -> pageOfListSecurityDecisions(organizationId, options, requestOptions));
    }

    private Page<SecurityDecisionLogResponse> pageOfListSecurityDecisions(
            final UUID organizationId,
            final AuditLogsListSecurityDecisionsOptions options,
            final RequestOptions requestOptions) {
        ListSecurityDecisionsResponse response =
                listSecurityDecisions(organizationId, options, requestOptions);
        List<SecurityDecisionLogResponse> items = itemsOfListSecurityDecisions(response);
        Long next = nextOfListSecurityDecisions(response, items, options.offset().orElse(0L));
        return Page.of(
                items,
                next == null
                        ? null
                        : () ->
                                pageOfListSecurityDecisions(
                                        organizationId,
                                        options.toBuilder().offset(next).build(),
                                        requestOptions));
    }

    static List<SecurityDecisionLogResponse> itemsOfListSecurityDecisions(
            ListSecurityDecisionsResponse response) {
        return Utils.optional(response.logs()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static Long nextOfListSecurityDecisions(
            ListSecurityDecisionsResponse response,
            List<SecurityDecisionLogResponse> items,
            Long current) {
        if (items.isEmpty()) {
            return null;
        }
        Long next = current + items.size();
        return next;
    }

    /**
     * Get security decision summary statistics.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param from the {@code from} required parameter
     * @param to the {@code to} required parameter
     * @return the response body
     */
    public SecuritySummaryResponse retrieveSecurityDecisionsSummary(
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
     * @return the response body
     */
    public SecuritySummaryResponse retrieveSecurityDecisionsSummary(
            final UUID organizationId,
            final String from,
            final String to,
            final RequestOptions requestOptions) {
        return exchangeRetrieveSecurityDecisionsSummary(organizationId, from, to, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<SecuritySummaryResponse> exchangeRetrieveSecurityDecisionsSummary(
            final UUID organizationId,
            final String from,
            final String to,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(from, "from");
        Objects.requireNonNull(to, "to");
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
                        .addPathSegments("audit-logs/security-decisions/summary");
        url.addQueryParameter("from", from);
        url.addQueryParameter("to", to);
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(SecuritySummaryResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List audit-log entries for an organization.
         *
         * @param organizationId the {@code organization_id} required parameter
         * @return the status, headers and body
         */
        public ApiResponse<PaginatedResponseListAuditLogItem> getAuditLogsHandler(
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
         * @return the status, headers and body
         */
        public ApiResponse<PaginatedResponseListAuditLogItem> getAuditLogsHandler(
                final UUID organizationId, final AuditLogsGetAuditLogsHandlerOptions options) {
            return getAuditLogsHandler(organizationId, options, RequestOptions.none());
        }

        /**
         * List audit-log entries for an organization.
         *
         * @param organizationId the {@code organization_id} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<PaginatedResponseListAuditLogItem> getAuditLogsHandler(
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
         * @return the status, headers and body
         */
        public ApiResponse<PaginatedResponseListAuditLogItem> getAuditLogsHandler(
                final UUID organizationId,
                final AuditLogsGetAuditLogsHandlerOptions options,
                final RequestOptions requestOptions) {
            return AuditLogs.this
                    .exchangeGetAuditLogsHandler(organizationId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * List the unified audit log for an organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<PaginatedResponseAuditEntry> getAuditLogHandler(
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
         * @return the status, headers and body
         */
        public ApiResponse<PaginatedResponseAuditEntry> getAuditLogHandler(
                final UUID organizationId, final AuditLogsGetAuditLogHandlerOptions options) {
            return getAuditLogHandler(organizationId, options, RequestOptions.none());
        }

        /**
         * List the unified audit log for an organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<PaginatedResponseAuditEntry> getAuditLogHandler(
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
         * @return the status, headers and body
         */
        public ApiResponse<PaginatedResponseAuditEntry> getAuditLogHandler(
                final UUID organizationId,
                final AuditLogsGetAuditLogHandlerOptions options,
                final RequestOptions requestOptions) {
            return AuditLogs.this
                    .exchangeGetAuditLogHandler(organizationId, options, requestOptions)
                    .sendRaw();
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

        /**
         * Query security decision audit logs.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ListSecurityDecisionsResponse> listSecurityDecisions(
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
         * @return the status, headers and body
         */
        public ApiResponse<ListSecurityDecisionsResponse> listSecurityDecisions(
                final UUID organizationId, final AuditLogsListSecurityDecisionsOptions options) {
            return listSecurityDecisions(organizationId, options, RequestOptions.none());
        }

        /**
         * Query security decision audit logs.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ListSecurityDecisionsResponse> listSecurityDecisions(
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
         * @return the status, headers and body
         */
        public ApiResponse<ListSecurityDecisionsResponse> listSecurityDecisions(
                final UUID organizationId,
                final AuditLogsListSecurityDecisionsOptions options,
                final RequestOptions requestOptions) {
            return AuditLogs.this
                    .exchangeListSecurityDecisions(organizationId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Get security decision summary statistics.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param from the {@code from} required parameter
         * @param to the {@code to} required parameter
         * @return the status, headers and body
         */
        public ApiResponse<SecuritySummaryResponse> retrieveSecurityDecisionsSummary(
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
         * @return the status, headers and body
         */
        public ApiResponse<SecuritySummaryResponse> retrieveSecurityDecisionsSummary(
                final UUID organizationId,
                final String from,
                final String to,
                final RequestOptions requestOptions) {
            return AuditLogs.this
                    .exchangeRetrieveSecurityDecisionsSummary(
                            organizationId, from, to, requestOptions)
                    .sendRaw();
        }
    }
}
