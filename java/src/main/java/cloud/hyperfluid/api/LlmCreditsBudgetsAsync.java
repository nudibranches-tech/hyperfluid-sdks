// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreditBudgetsResponse;
import cloud.hyperfluid.models.SetKeyBudgetBody;
import cloud.hyperfluid.models.SpendBudget;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code llm_credits.budgets} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class LlmCreditsBudgetsAsync {
    private final LlmCreditsBudgets sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public LlmCreditsBudgetsAsync(LlmCreditsBudgets sync) {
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
     * Every ceiling in force for this organization: its own, and its keys'.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<CreditBudgetsResponse> list(final UUID organizationId) {
        return list(organizationId, RequestOptions.none());
    }

    /**
     * Every ceiling in force for this organization: its own, and its keys'.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CreditBudgetsResponse> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, requestOptions).sendAsync();
    }

    /**
     * Set a ceiling on one API key.
     *
     * <p>Refused when it exceeds the organization's own ceiling for the same window: a key that
     * could out-spend its organization would make the platform's ceiling a suggestion. A ceiling
     * the platform set on the key is not the organization's to change: a higher one goes through an
     * access request.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param setKeyBudgetBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<SpendBudget> update(
            final UUID organizationId, final SetKeyBudgetBody setKeyBudgetBody) {
        return update(organizationId, setKeyBudgetBody, RequestOptions.none());
    }

    /**
     * Set a ceiling on one API key.
     *
     * <p>Refused when it exceeds the organization's own ceiling for the same window: a key that
     * could out-spend its organization would make the platform's ceiling a suggestion. A ceiling
     * the platform set on the key is not the organization's to change: a higher one goes through an
     * access request.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param setKeyBudgetBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SpendBudget> update(
            final UUID organizationId,
            final SetKeyBudgetBody setKeyBudgetBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(organizationId, setKeyBudgetBody, requestOptions).sendAsync();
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
    public CompletableFuture<Void> delete(final UUID organizationId, final UUID budgetId) {
        return delete(organizationId, budgetId, RequestOptions.none());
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
    public CompletableFuture<Void> delete(
            final UUID organizationId, final UUID budgetId, final RequestOptions requestOptions) {
        return sync.exchangeDelete(organizationId, budgetId, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Every ceiling in force for this organization: its own, and its keys'.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreditBudgetsResponse>> list(
                final UUID organizationId) {
            return list(organizationId, RequestOptions.none());
        }

        /**
         * Every ceiling in force for this organization: its own, and its keys'.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreditBudgetsResponse>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, requestOptions).sendRawAsync();
        }

        /**
         * Set a ceiling on one API key.
         *
         * <p>Refused when it exceeds the organization's own ceiling for the same window: a key that
         * could out-spend its organization would make the platform's ceiling a suggestion. A
         * ceiling the platform set on the key is not the organization's to change: a higher one
         * goes through an access request.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param setKeyBudgetBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SpendBudget>> update(
                final UUID organizationId, final SetKeyBudgetBody setKeyBudgetBody) {
            return update(organizationId, setKeyBudgetBody, RequestOptions.none());
        }

        /**
         * Set a ceiling on one API key.
         *
         * <p>Refused when it exceeds the organization's own ceiling for the same window: a key that
         * could out-spend its organization would make the platform's ceiling a suggestion. A
         * ceiling the platform set on the key is not the organization's to change: a higher one
         * goes through an access request.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param setKeyBudgetBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SpendBudget>> update(
                final UUID organizationId,
                final SetKeyBudgetBody setKeyBudgetBody,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(organizationId, setKeyBudgetBody, requestOptions)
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
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId, final UUID budgetId) {
            return delete(organizationId, budgetId, RequestOptions.none());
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
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId,
                final UUID budgetId,
                final RequestOptions requestOptions) {
            return sync.exchangeDelete(organizationId, budgetId, requestOptions).sendRawAsync();
        }
    }
}
