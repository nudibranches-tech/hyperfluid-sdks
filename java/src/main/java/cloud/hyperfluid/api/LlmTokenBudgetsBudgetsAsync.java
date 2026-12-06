// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.BudgetsOverview;
import cloud.hyperfluid.models.SlotHistory;

import java.time.OffsetDateTime;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code llm_token_budgets.budgets} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class LlmTokenBudgetsBudgetsAsync {
    private final LlmTokenBudgetsBudgets sync;
    private final WithRawResponse withRawResponse;

    private final LlmTokenBudgetsBudgetsLimitsAsync limits;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public LlmTokenBudgetsBudgetsAsync(LlmTokenBudgetsBudgets sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.limits = new LlmTokenBudgetsBudgetsLimitsAsync(sync.limits());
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
    public LlmTokenBudgetsBudgetsLimitsAsync limits() {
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
     * @return the response body, once received
     */
    public CompletableFuture<BudgetsOverview> retrieve(final UUID organizationId) {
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
     * @return the response body, once received
     */
    public CompletableFuture<BudgetsOverview> retrieve(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, requestOptions).sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<SlotHistory> listSlots(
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
     * @return the response body, once received
     */
    public CompletableFuture<SlotHistory> listSlots(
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
     * @return the response body, once received
     */
    public CompletableFuture<SlotHistory> listSlots(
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
     * @return the response body, once received
     */
    public CompletableFuture<SlotHistory> listSlots(
            final UUID organizationId,
            final OffsetDateTime from,
            final OffsetDateTime to,
            final LlmTokenBudgetsBudgetsListSlotsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListSlots(organizationId, from, to, options, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code limits} operations.
         *
         * @return the operations
         */
        public LlmTokenBudgetsBudgetsLimitsAsync.WithRawResponse limits() {
            return LlmTokenBudgetsBudgetsAsync.this.limits.withRawResponse();
        }

        /**
         * Limits, live counters, class per model and off-peak state.
         *
         * <p>One entry per budget that carries a limit (the plan's contract numbers, the platform's
         * caps, the organization's own), plus the organization's headline slot and month. <code>
         * limit_source</code> says who set the effective limit.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BudgetsOverview>> retrieve(final UUID organizationId) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BudgetsOverview>> retrieve(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, requestOptions).sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SlotHistory>> listSlots(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SlotHistory>> listSlots(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SlotHistory>> listSlots(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SlotHistory>> listSlots(
                final UUID organizationId,
                final OffsetDateTime from,
                final OffsetDateTime to,
                final LlmTokenBudgetsBudgetsListSlotsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListSlots(organizationId, from, to, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
