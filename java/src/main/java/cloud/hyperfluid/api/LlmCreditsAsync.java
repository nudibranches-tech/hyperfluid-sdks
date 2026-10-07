// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.AsyncPage;
import cloud.hyperfluid.AsyncPaginator;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreditBalance;
import cloud.hyperfluid.models.CreditBudgetsResponse;
import cloud.hyperfluid.models.CreditLedgerLine;
import cloud.hyperfluid.models.CreditLedgerResponse;
import cloud.hyperfluid.models.CreditSpendByModelResponse;
import cloud.hyperfluid.models.SetKeyBudgetBody;
import cloud.hyperfluid.models.SpendBudget;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code llm_credits} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class LlmCreditsAsync {
    private final LlmCredits sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public LlmCreditsAsync(LlmCredits sync) {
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
     * What the organization holds.
     *
     * <p>An organization that has never been granted anything gets a zero balance rather than a
     * 404: holding nothing is a state, not an absence.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<CreditBalance> listOrganizationSapienceCredits(
            final UUID organizationId) {
        return listOrganizationSapienceCredits(organizationId, RequestOptions.none());
    }

    /**
     * What the organization holds.
     *
     * <p>An organization that has never been granted anything gets a zero balance rather than a
     * 404: holding nothing is a state, not an absence.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CreditBalance> listOrganizationSapienceCredits(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationSapienceCredits(organizationId, requestOptions)
                .sendAsync();
    }

    /**
     * Every ceiling in force for this organization: its own, and its keys'.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<CreditBudgetsResponse> listOrganizationSapienceCreditsBudgets(
            final UUID organizationId) {
        return listOrganizationSapienceCreditsBudgets(organizationId, RequestOptions.none());
    }

    /**
     * Every ceiling in force for this organization: its own, and its keys'.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CreditBudgetsResponse> listOrganizationSapienceCreditsBudgets(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationSapienceCreditsBudgets(organizationId, requestOptions)
                .sendAsync();
    }

    /**
     * Set a ceiling on one API key.
     *
     * <p>Refused when it exceeds the organization's own ceiling for the same window: a key that
     * could out-spend its organization would make the platform's ceiling a suggestion.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param setKeyBudgetBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<SpendBudget> updateOrganizationSapienceCreditsBudgets(
            final UUID organizationId, final SetKeyBudgetBody setKeyBudgetBody) {
        return updateOrganizationSapienceCreditsBudgets(
                organizationId, setKeyBudgetBody, RequestOptions.none());
    }

    /**
     * Set a ceiling on one API key.
     *
     * <p>Refused when it exceeds the organization's own ceiling for the same window: a key that
     * could out-spend its organization would make the platform's ceiling a suggestion.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param setKeyBudgetBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SpendBudget> updateOrganizationSapienceCreditsBudgets(
            final UUID organizationId,
            final SetKeyBudgetBody setKeyBudgetBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateOrganizationSapienceCreditsBudgets(
                        organizationId, setKeyBudgetBody, requestOptions)
                .sendAsync();
    }

    /**
     * Remove a ceiling.
     *
     * <p>Only the organization's own rows: a platform-set ceiling bounds our exposure and is not
     * the tenant's to delete.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param budgetId the {@code budget_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationSapienceCreditBudget(
            final UUID organizationId, final UUID budgetId) {
        return deleteOrganizationSapienceCreditBudget(
                organizationId, budgetId, RequestOptions.none());
    }

    /**
     * Remove a ceiling.
     *
     * <p>Only the organization's own rows: a platform-set ceiling bounds our exposure and is not
     * the tenant's to delete.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param budgetId the {@code budget_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationSapienceCreditBudget(
            final UUID organizationId, final UUID budgetId, final RequestOptions requestOptions) {
        return sync.exchangeDeleteOrganizationSapienceCreditBudget(
                        organizationId, budgetId, requestOptions)
                .sendAsync();
    }

    /**
     * Where the credits went, by model.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<CreditSpendByModelResponse> retrieveOrganizationSapienceCreditsByModel(
            final UUID organizationId) {
        return retrieveOrganizationSapienceCreditsByModel(organizationId, RequestOptions.none());
    }

    /**
     * Where the credits went, by model.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CreditSpendByModelResponse> retrieveOrganizationSapienceCreditsByModel(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveOrganizationSapienceCreditsByModel(
                        organizationId, requestOptions)
                .sendAsync();
    }

    /**
     * The statement, newest first.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<CreditLedgerResponse> retrieveOrganizationSapienceCreditsLedger(
            final UUID organizationId) {
        return retrieveOrganizationSapienceCreditsLedger(
                organizationId,
                LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions.none(),
                RequestOptions.none());
    }

    /**
     * The statement, newest first.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<CreditLedgerResponse> retrieveOrganizationSapienceCreditsLedger(
            final UUID organizationId,
            final LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions options) {
        return retrieveOrganizationSapienceCreditsLedger(
                organizationId, options, RequestOptions.none());
    }

    /**
     * The statement, newest first.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CreditLedgerResponse> retrieveOrganizationSapienceCreditsLedger(
            final UUID organizationId, final RequestOptions requestOptions) {
        return retrieveOrganizationSapienceCreditsLedger(
                organizationId,
                LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions.none(),
                requestOptions);
    }

    /**
     * The statement, newest first.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CreditLedgerResponse> retrieveOrganizationSapienceCreditsLedger(
            final UUID organizationId,
            final LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveOrganizationSapienceCreditsLedger(
                        organizationId, options, requestOptions)
                .sendAsync();
    }

    /**
     * Iterates over every item of {@link #retrieveOrganizationSapienceCreditsLedger}, fetching
     * further pages on demand.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return every item, across pages
     */
    public AsyncPaginator<CreditLedgerLine> retrieveOrganizationSapienceCreditsLedgerIter(
            final UUID organizationId) {
        return retrieveOrganizationSapienceCreditsLedgerIter(
                organizationId,
                LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions.none(),
                RequestOptions.none());
    }

    /**
     * Iterates over every item of {@link #retrieveOrganizationSapienceCreditsLedger}, fetching
     * further pages on demand.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters, the first page's included
     * @return every item, across pages
     */
    public AsyncPaginator<CreditLedgerLine> retrieveOrganizationSapienceCreditsLedgerIter(
            final UUID organizationId,
            final LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions options) {
        return retrieveOrganizationSapienceCreditsLedgerIter(
                organizationId, options, RequestOptions.none());
    }

    /**
     * Iterates over every item of {@link #retrieveOrganizationSapienceCreditsLedger}, fetching
     * further pages on demand.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of each call
     * @return every item, across pages
     */
    public AsyncPaginator<CreditLedgerLine> retrieveOrganizationSapienceCreditsLedgerIter(
            final UUID organizationId, final RequestOptions requestOptions) {
        return retrieveOrganizationSapienceCreditsLedgerIter(
                organizationId,
                LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions.none(),
                requestOptions);
    }

    /**
     * Iterates over every item of {@link #retrieveOrganizationSapienceCreditsLedger}, fetching
     * further pages on demand.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters, the first page's included
     * @param requestOptions headers, timeout and retries of each call
     * @return every item, across pages
     */
    public AsyncPaginator<CreditLedgerLine> retrieveOrganizationSapienceCreditsLedgerIter(
            final UUID organizationId,
            final LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions options,
            final RequestOptions requestOptions) {
        return new AsyncPaginator<>(
                () ->
                        pageOfRetrieveOrganizationSapienceCreditsLedger(
                                organizationId, options, requestOptions));
    }

    private CompletableFuture<AsyncPage<CreditLedgerLine>>
            pageOfRetrieveOrganizationSapienceCreditsLedger(
                    final UUID organizationId,
                    final LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions options,
                    final RequestOptions requestOptions) {
        return retrieveOrganizationSapienceCreditsLedger(organizationId, options, requestOptions)
                .thenApply(
                        response -> {
                            List<CreditLedgerLine> items =
                                    LlmCredits.itemsOfRetrieveOrganizationSapienceCreditsLedger(
                                            response);
                            Long next =
                                    LlmCredits.nextOfRetrieveOrganizationSapienceCreditsLedger(
                                            response, items, options.offset().orElse(0L));
                            return AsyncPage.of(
                                    items,
                                    next == null
                                            ? null
                                            : () ->
                                                    pageOfRetrieveOrganizationSapienceCreditsLedger(
                                                            organizationId,
                                                            options.toBuilder()
                                                                    .offset(next)
                                                                    .build(),
                                                            requestOptions));
                        });
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * What the organization holds.
         *
         * <p>An organization that has never been granted anything gets a zero balance rather than a
         * 404: holding nothing is a state, not an absence.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreditBalance>> listOrganizationSapienceCredits(
                final UUID organizationId) {
            return listOrganizationSapienceCredits(organizationId, RequestOptions.none());
        }

        /**
         * What the organization holds.
         *
         * <p>An organization that has never been granted anything gets a zero balance rather than a
         * 404: holding nothing is a state, not an absence.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreditBalance>> listOrganizationSapienceCredits(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationSapienceCredits(organizationId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Every ceiling in force for this organization: its own, and its keys'.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreditBudgetsResponse>>
                listOrganizationSapienceCreditsBudgets(final UUID organizationId) {
            return listOrganizationSapienceCreditsBudgets(organizationId, RequestOptions.none());
        }

        /**
         * Every ceiling in force for this organization: its own, and its keys'.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreditBudgetsResponse>>
                listOrganizationSapienceCreditsBudgets(
                        final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationSapienceCreditsBudgets(
                            organizationId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Set a ceiling on one API key.
         *
         * <p>Refused when it exceeds the organization's own ceiling for the same window: a key that
         * could out-spend its organization would make the platform's ceiling a suggestion.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param setKeyBudgetBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SpendBudget>> updateOrganizationSapienceCreditsBudgets(
                final UUID organizationId, final SetKeyBudgetBody setKeyBudgetBody) {
            return updateOrganizationSapienceCreditsBudgets(
                    organizationId, setKeyBudgetBody, RequestOptions.none());
        }

        /**
         * Set a ceiling on one API key.
         *
         * <p>Refused when it exceeds the organization's own ceiling for the same window: a key that
         * could out-spend its organization would make the platform's ceiling a suggestion.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param setKeyBudgetBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SpendBudget>> updateOrganizationSapienceCreditsBudgets(
                final UUID organizationId,
                final SetKeyBudgetBody setKeyBudgetBody,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateOrganizationSapienceCreditsBudgets(
                            organizationId, setKeyBudgetBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Remove a ceiling.
         *
         * <p>Only the organization's own rows: a platform-set ceiling bounds our exposure and is
         * not the tenant's to delete.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param budgetId the {@code budget_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationSapienceCreditBudget(
                final UUID organizationId, final UUID budgetId) {
            return deleteOrganizationSapienceCreditBudget(
                    organizationId, budgetId, RequestOptions.none());
        }

        /**
         * Remove a ceiling.
         *
         * <p>Only the organization's own rows: a platform-set ceiling bounds our exposure and is
         * not the tenant's to delete.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param budgetId the {@code budget_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationSapienceCreditBudget(
                final UUID organizationId,
                final UUID budgetId,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteOrganizationSapienceCreditBudget(
                            organizationId, budgetId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Where the credits went, by model.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreditSpendByModelResponse>>
                retrieveOrganizationSapienceCreditsByModel(final UUID organizationId) {
            return retrieveOrganizationSapienceCreditsByModel(
                    organizationId, RequestOptions.none());
        }

        /**
         * Where the credits went, by model.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreditSpendByModelResponse>>
                retrieveOrganizationSapienceCreditsByModel(
                        final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveOrganizationSapienceCreditsByModel(
                            organizationId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * The statement, newest first.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreditLedgerResponse>>
                retrieveOrganizationSapienceCreditsLedger(final UUID organizationId) {
            return retrieveOrganizationSapienceCreditsLedger(
                    organizationId,
                    LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions.none(),
                    RequestOptions.none());
        }

        /**
         * The statement, newest first.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreditLedgerResponse>>
                retrieveOrganizationSapienceCreditsLedger(
                        final UUID organizationId,
                        final LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions options) {
            return retrieveOrganizationSapienceCreditsLedger(
                    organizationId, options, RequestOptions.none());
        }

        /**
         * The statement, newest first.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreditLedgerResponse>>
                retrieveOrganizationSapienceCreditsLedger(
                        final UUID organizationId, final RequestOptions requestOptions) {
            return retrieveOrganizationSapienceCreditsLedger(
                    organizationId,
                    LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions.none(),
                    requestOptions);
        }

        /**
         * The statement, newest first.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreditLedgerResponse>>
                retrieveOrganizationSapienceCreditsLedger(
                        final UUID organizationId,
                        final LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions options,
                        final RequestOptions requestOptions) {
            return sync.exchangeRetrieveOrganizationSapienceCreditsLedger(
                            organizationId, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
