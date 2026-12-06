// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.ListSecurityDecisionsResponse;
import cloud.hyperfluid.models.SecurityDecisionLogResponse;
import cloud.hyperfluid.models.SecuritySummaryResponse;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code audit_logs.security_decisions} operations, blocking. {@link #withRawResponse()} has
 * the same methods returning the status and headers along with the body.
 */
public final class AuditLogsSecurityDecisions {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public AuditLogsSecurityDecisions(HyperfluidHttpClient client) {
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
     * Query security decision audit logs.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the page: the response body, its items and the way to the next pages
     */
    public AuditLogsSecurityDecisionsListPage list(final UUID organizationId) {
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public AuditLogsSecurityDecisionsListPage list(
            final UUID organizationId, final AuditLogsSecurityDecisionsListOptions options) {
        return list(organizationId, options, RequestOptions.none());
    }

    /**
     * Query security decision audit logs.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public AuditLogsSecurityDecisionsListPage list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return list(organizationId, AuditLogsSecurityDecisionsListOptions.none(), requestOptions);
    }

    /**
     * Query security decision audit logs.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public AuditLogsSecurityDecisionsListPage list(
            final UUID organizationId,
            final AuditLogsSecurityDecisionsListOptions options,
            final RequestOptions requestOptions) {
        return pageOfList(
                exchangeList(organizationId, options, requestOptions).send(),
                organizationId,
                options,
                requestOptions);
    }

    HyperfluidHttpClient.Exchange<ListSecurityDecisionsResponse> exchangeList(
            final UUID organizationId,
            final AuditLogsSecurityDecisionsListOptions options,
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
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403")
                .options(requestOptions)
                .returning(ListSecurityDecisionsResponse.class);
    }

    private AuditLogsSecurityDecisionsListPage pageOfList(
            ListSecurityDecisionsResponse response,
            final UUID organizationId,
            final AuditLogsSecurityDecisionsListOptions options,
            final RequestOptions requestOptions) {
        List<SecurityDecisionLogResponse> items = itemsOfList(response);
        Long next = nextOfList(response, items, options.offset().orElse(0L));
        return new AuditLogsSecurityDecisionsListPage(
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

    static List<SecurityDecisionLogResponse> itemsOfList(ListSecurityDecisionsResponse response) {
        return Utils.optional(response.logs()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static Long nextOfList(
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
    public SecuritySummaryResponse retrieveSummary(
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
     * @return the response body
     */
    public SecuritySummaryResponse retrieveSummary(
            final UUID organizationId,
            final String from,
            final String to,
            final RequestOptions requestOptions) {
        return exchangeRetrieveSummary(organizationId, from, to, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<SecuritySummaryResponse> exchangeRetrieveSummary(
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
         * Query security decision audit logs.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and page
         */
        public ApiResponse<AuditLogsSecurityDecisionsListPage> list(final UUID organizationId) {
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
         * @return the status, headers and page
         */
        public ApiResponse<AuditLogsSecurityDecisionsListPage> list(
                final UUID organizationId, final AuditLogsSecurityDecisionsListOptions options) {
            return list(organizationId, options, RequestOptions.none());
        }

        /**
         * Query security decision audit logs.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<AuditLogsSecurityDecisionsListPage> list(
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
         * @return the status, headers and page
         */
        public ApiResponse<AuditLogsSecurityDecisionsListPage> list(
                final UUID organizationId,
                final AuditLogsSecurityDecisionsListOptions options,
                final RequestOptions requestOptions) {
            ApiResponse<ListSecurityDecisionsResponse> response =
                    exchangeList(organizationId, options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfList(response.body(), organizationId, options, requestOptions));
        }

        /**
         * Get security decision summary statistics.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param from the {@code from} required parameter
         * @param to the {@code to} required parameter
         * @return the status, headers and body
         */
        public ApiResponse<SecuritySummaryResponse> retrieveSummary(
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
         * @return the status, headers and body
         */
        public ApiResponse<SecuritySummaryResponse> retrieveSummary(
                final UUID organizationId,
                final String from,
                final String to,
                final RequestOptions requestOptions) {
            return AuditLogsSecurityDecisions.this
                    .exchangeRetrieveSummary(organizationId, from, to, requestOptions)
                    .sendRaw();
        }
    }
}
