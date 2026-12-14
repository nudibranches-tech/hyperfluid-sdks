// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreditBalance;
import cloud.hyperfluid.models.CreditLedgerLine;
import cloud.hyperfluid.models.CreditLedgerResponse;
import cloud.hyperfluid.models.CreditSpendByModelResponse;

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

    private final LlmCreditsBudgetsAsync budgets;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public LlmCreditsAsync(LlmCredits sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.budgets = new LlmCreditsBudgetsAsync(sync.budgets());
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
     * The {@code budgets} operations.
     *
     * @return the operations
     */
    public LlmCreditsBudgetsAsync budgets() {
        return budgets;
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
     * The statement, newest first unless <code>sort</code> asks otherwise.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the page, once received
     */
    public CompletableFuture<LlmCreditsRetrieveOrganizationSapienceCreditsLedgerAsyncPage>
            retrieveOrganizationSapienceCreditsLedger(final UUID organizationId) {
        return retrieveOrganizationSapienceCreditsLedger(
                organizationId,
                LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions.none(),
                RequestOptions.none());
    }

    /**
     * The statement, newest first unless <code>sort</code> asks otherwise.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<LlmCreditsRetrieveOrganizationSapienceCreditsLedgerAsyncPage>
            retrieveOrganizationSapienceCreditsLedger(
                    final UUID organizationId,
                    final LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions options) {
        return retrieveOrganizationSapienceCreditsLedger(
                organizationId, options, RequestOptions.none());
    }

    /**
     * The statement, newest first unless <code>sort</code> asks otherwise.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<LlmCreditsRetrieveOrganizationSapienceCreditsLedgerAsyncPage>
            retrieveOrganizationSapienceCreditsLedger(
                    final UUID organizationId, final RequestOptions requestOptions) {
        return retrieveOrganizationSapienceCreditsLedger(
                organizationId,
                LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions.none(),
                requestOptions);
    }

    /**
     * The statement, newest first unless <code>sort</code> asks otherwise.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<LlmCreditsRetrieveOrganizationSapienceCreditsLedgerAsyncPage>
            retrieveOrganizationSapienceCreditsLedger(
                    final UUID organizationId,
                    final LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions options,
                    final RequestOptions requestOptions) {
        return sync.exchangeRetrieveOrganizationSapienceCreditsLedger(
                        organizationId, options, requestOptions)
                .sendAsync()
                .thenApply(
                        response ->
                                pageOfRetrieveOrganizationSapienceCreditsLedger(
                                        response, organizationId, options, requestOptions));
    }

    private LlmCreditsRetrieveOrganizationSapienceCreditsLedgerAsyncPage
            pageOfRetrieveOrganizationSapienceCreditsLedger(
                    CreditLedgerResponse response,
                    final UUID organizationId,
                    final LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions options,
                    final RequestOptions requestOptions) {
        List<CreditLedgerLine> items =
                LlmCredits.itemsOfRetrieveOrganizationSapienceCreditsLedger(response);
        Long next =
                LlmCredits.nextOfRetrieveOrganizationSapienceCreditsLedger(
                        response, items, options.offset().orElse(0L));
        return new LlmCreditsRetrieveOrganizationSapienceCreditsLedgerAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                retrieveOrganizationSapienceCreditsLedger(
                                        organizationId,
                                        options.toBuilder().offset(next).build(),
                                        requestOptions));
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code budgets} operations.
         *
         * @return the operations
         */
        public LlmCreditsBudgetsAsync.WithRawResponse budgets() {
            return LlmCreditsAsync.this.budgets.withRawResponse();
        }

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
         * The statement, newest first unless <code>sort</code> asks otherwise.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and page, once received
         */
        public CompletableFuture<
                        ApiResponse<LlmCreditsRetrieveOrganizationSapienceCreditsLedgerAsyncPage>>
                retrieveOrganizationSapienceCreditsLedger(final UUID organizationId) {
            return retrieveOrganizationSapienceCreditsLedger(
                    organizationId,
                    LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions.none(),
                    RequestOptions.none());
        }

        /**
         * The statement, newest first unless <code>sort</code> asks otherwise.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<
                        ApiResponse<LlmCreditsRetrieveOrganizationSapienceCreditsLedgerAsyncPage>>
                retrieveOrganizationSapienceCreditsLedger(
                        final UUID organizationId,
                        final LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions options) {
            return retrieveOrganizationSapienceCreditsLedger(
                    organizationId, options, RequestOptions.none());
        }

        /**
         * The statement, newest first unless <code>sort</code> asks otherwise.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<
                        ApiResponse<LlmCreditsRetrieveOrganizationSapienceCreditsLedgerAsyncPage>>
                retrieveOrganizationSapienceCreditsLedger(
                        final UUID organizationId, final RequestOptions requestOptions) {
            return retrieveOrganizationSapienceCreditsLedger(
                    organizationId,
                    LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions.none(),
                    requestOptions);
        }

        /**
         * The statement, newest first unless <code>sort</code> asks otherwise.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<
                        ApiResponse<LlmCreditsRetrieveOrganizationSapienceCreditsLedgerAsyncPage>>
                retrieveOrganizationSapienceCreditsLedger(
                        final UUID organizationId,
                        final LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions options,
                        final RequestOptions requestOptions) {
            return sync.exchangeRetrieveOrganizationSapienceCreditsLedger(
                            organizationId, options, requestOptions)
                    .sendRawAsync()
                    .thenApply(
                            response ->
                                    new ApiResponse<>(
                                            response.statusCode(),
                                            response.headers(),
                                            pageOfRetrieveOrganizationSapienceCreditsLedger(
                                                    response.body(),
                                                    organizationId,
                                                    options,
                                                    requestOptions)));
        }
    }
}
