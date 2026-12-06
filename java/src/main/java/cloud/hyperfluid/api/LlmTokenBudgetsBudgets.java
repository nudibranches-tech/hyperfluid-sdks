// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.BudgetsOverview;
import cloud.hyperfluid.models.SlotHistory;

import okhttp3.HttpUrl;

import java.time.OffsetDateTime;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code llm_token_budgets.budgets} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class LlmTokenBudgetsBudgets {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final LlmTokenBudgetsBudgetsLimits limits;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public LlmTokenBudgetsBudgets(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.limits = new LlmTokenBudgetsBudgetsLimits(client);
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
     * The {@code limits} operations.
     *
     * @return the operations
     */
    public LlmTokenBudgetsBudgetsLimits limits() {
        return limits;
    }

    /**
     * Limits, live counters, class per model and off-peak state.
     *
     * <p>One entry per budget that carries a limit (the plan's contract numbers, the platform's
     * caps, the organization's own), plus the organization's headline slot and month. <code>
     * limit_source</code> says who set the effective limit.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public BudgetsOverview retrieve(final UUID organizationId) {
        return retrieve(organizationId, RequestOptions.none());
    }

    /**
     * Limits, live counters, class per model and off-peak state.
     *
     * <p>One entry per budget that carries a limit (the plan's contract numbers, the platform's
     * caps, the organization's own), plus the organization's headline slot and month. <code>
     * limit_source</code> says who set the effective limit.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public BudgetsOverview retrieve(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<BudgetsOverview> exchangeRetrieve(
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
                        .addPathSegments("sapience/budgets")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(BudgetsOverview.class);
    }

    /**
     * Counted and consumed tokens per 2h slot, for the heatmap.
     *
     * <p>Oldest first, at most 31 days per read and 20 000 rows (<code>truncated</code> says when
     * the answer was cut; narrow it with <code>scope</code>).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param from the {@code from} required parameter
     * @param to the {@code to} required parameter
     * @return the response body
     */
    public SlotHistory listSlots(
            final UUID organizationId, final OffsetDateTime from, final OffsetDateTime to) {
        return listSlots(
                organizationId,
                from,
                to,
                LlmTokenBudgetsBudgetsListSlotsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Counted and consumed tokens per 2h slot, for the heatmap.
     *
     * <p>Oldest first, at most 31 days per read and 20 000 rows (<code>truncated</code> says when
     * the answer was cut; narrow it with <code>scope</code>).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param from the {@code from} required parameter
     * @param to the {@code to} required parameter
     * @param options the optional parameters
     * @return the response body
     */
    public SlotHistory listSlots(
            final UUID organizationId,
            final OffsetDateTime from,
            final OffsetDateTime to,
            final LlmTokenBudgetsBudgetsListSlotsOptions options) {
        return listSlots(organizationId, from, to, options, RequestOptions.none());
    }

    /**
     * Counted and consumed tokens per 2h slot, for the heatmap.
     *
     * <p>Oldest first, at most 31 days per read and 20 000 rows (<code>truncated</code> says when
     * the answer was cut; narrow it with <code>scope</code>).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param from the {@code from} required parameter
     * @param to the {@code to} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SlotHistory listSlots(
            final UUID organizationId,
            final OffsetDateTime from,
            final OffsetDateTime to,
            final RequestOptions requestOptions) {
        return listSlots(
                organizationId,
                from,
                to,
                LlmTokenBudgetsBudgetsListSlotsOptions.none(),
                requestOptions);
    }

    /**
     * Counted and consumed tokens per 2h slot, for the heatmap.
     *
     * <p>Oldest first, at most 31 days per read and 20 000 rows (<code>truncated</code> says when
     * the answer was cut; narrow it with <code>scope</code>).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param from the {@code from} required parameter
     * @param to the {@code to} required parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SlotHistory listSlots(
            final UUID organizationId,
            final OffsetDateTime from,
            final OffsetDateTime to,
            final LlmTokenBudgetsBudgetsListSlotsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListSlots(organizationId, from, to, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<SlotHistory> exchangeListSlots(
            final UUID organizationId,
            final OffsetDateTime from,
            final OffsetDateTime to,
            final LlmTokenBudgetsBudgetsListSlotsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(from, "from");
        Objects.requireNonNull(to, "to");
        Objects.requireNonNull(options, "options");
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
                        .addPathSegments("sapience/budgets/slots");
        url.addQueryParameter("from", Utils.serializeQueryParam(from));
        url.addQueryParameter("to", Utils.serializeQueryParam(to));
        String value3 = options.scope().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("scope", value3);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403")
                .options(requestOptions)
                .returning(SlotHistory.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code limits} operations.
         *
         * @return the operations
         */
        public LlmTokenBudgetsBudgetsLimits.WithRawResponse limits() {
            return LlmTokenBudgetsBudgets.this.limits.withRawResponse();
        }

        /**
         * Limits, live counters, class per model and off-peak state.
         *
         * <p>One entry per budget that carries a limit (the plan's contract numbers, the platform's
         * caps, the organization's own), plus the organization's headline slot and month. <code>
         * limit_source</code> says who set the effective limit.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<BudgetsOverview> retrieve(final UUID organizationId) {
            return retrieve(organizationId, RequestOptions.none());
        }

        /**
         * Limits, live counters, class per model and off-peak state.
         *
         * <p>One entry per budget that carries a limit (the plan's contract numbers, the platform's
         * caps, the organization's own), plus the organization's headline slot and month. <code>
         * limit_source</code> says who set the effective limit.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<BudgetsOverview> retrieve(
                final UUID organizationId, final RequestOptions requestOptions) {
            return LlmTokenBudgetsBudgets.this
                    .exchangeRetrieve(organizationId, requestOptions)
                    .sendRaw();
        }

        /**
         * Counted and consumed tokens per 2h slot, for the heatmap.
         *
         * <p>Oldest first, at most 31 days per read and 20 000 rows (<code>truncated</code> says
         * when the answer was cut; narrow it with <code>scope</code>).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param from the {@code from} required parameter
         * @param to the {@code to} required parameter
         * @return the status, headers and body
         */
        public ApiResponse<SlotHistory> listSlots(
                final UUID organizationId, final OffsetDateTime from, final OffsetDateTime to) {
            return listSlots(
                    organizationId,
                    from,
                    to,
                    LlmTokenBudgetsBudgetsListSlotsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Counted and consumed tokens per 2h slot, for the heatmap.
         *
         * <p>Oldest first, at most 31 days per read and 20 000 rows (<code>truncated</code> says
         * when the answer was cut; narrow it with <code>scope</code>).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param from the {@code from} required parameter
         * @param to the {@code to} required parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<SlotHistory> listSlots(
                final UUID organizationId,
                final OffsetDateTime from,
                final OffsetDateTime to,
                final LlmTokenBudgetsBudgetsListSlotsOptions options) {
            return listSlots(organizationId, from, to, options, RequestOptions.none());
        }

        /**
         * Counted and consumed tokens per 2h slot, for the heatmap.
         *
         * <p>Oldest first, at most 31 days per read and 20 000 rows (<code>truncated</code> says
         * when the answer was cut; narrow it with <code>scope</code>).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param from the {@code from} required parameter
         * @param to the {@code to} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SlotHistory> listSlots(
                final UUID organizationId,
                final OffsetDateTime from,
                final OffsetDateTime to,
                final RequestOptions requestOptions) {
            return listSlots(
                    organizationId,
                    from,
                    to,
                    LlmTokenBudgetsBudgetsListSlotsOptions.none(),
                    requestOptions);
        }

        /**
         * Counted and consumed tokens per 2h slot, for the heatmap.
         *
         * <p>Oldest first, at most 31 days per read and 20 000 rows (<code>truncated</code> says
         * when the answer was cut; narrow it with <code>scope</code>).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param from the {@code from} required parameter
         * @param to the {@code to} required parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SlotHistory> listSlots(
                final UUID organizationId,
                final OffsetDateTime from,
                final OffsetDateTime to,
                final LlmTokenBudgetsBudgetsListSlotsOptions options,
                final RequestOptions requestOptions) {
            return LlmTokenBudgetsBudgets.this
                    .exchangeListSlots(organizationId, from, to, options, requestOptions)
                    .sendRaw();
        }
    }
}
