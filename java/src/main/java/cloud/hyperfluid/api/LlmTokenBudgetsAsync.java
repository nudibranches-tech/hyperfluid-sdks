// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.Availability;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code llm_token_budgets} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class LlmTokenBudgetsAsync {
    private final LlmTokenBudgets sync;
    private final WithRawResponse withRawResponse;

    private final LlmTokenBudgetsBudgetsAsync budgets;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public LlmTokenBudgetsAsync(LlmTokenBudgets sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.budgets = new LlmTokenBudgetsBudgetsAsync(sync.budgets());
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
    public LlmTokenBudgetsBudgetsAsync budgets() {
        return budgets;
    }

    /**
     * Typical load of a model per hour of the week, off-peak windows, own use.
     *
     * <p>The load is in-flight over capacity of the gateway, over 28 days, with no trace of any
     * organization. A model with no bounded capacity answers <code>state: no_capacity_data</code>
     * and no chart. A model that is not a shared model or one of the organization's own servings is
     * a 404.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param model the {@code model} required parameter
     * @return the response body, once received
     */
    public CompletableFuture<Availability> retrieveOrganizationSapienceAvailability(
            final UUID organizationId, final String model) {
        return retrieveOrganizationSapienceAvailability(
                organizationId, model, RequestOptions.none());
    }

    /**
     * Typical load of a model per hour of the week, off-peak windows, own use.
     *
     * <p>The load is in-flight over capacity of the gateway, over 28 days, with no trace of any
     * organization. A model with no bounded capacity answers <code>state: no_capacity_data</code>
     * and no chart. A model that is not a shared model or one of the organization's own servings is
     * a 404.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param model the {@code model} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Availability> retrieveOrganizationSapienceAvailability(
            final UUID organizationId, final String model, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveOrganizationSapienceAvailability(
                        organizationId, model, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code budgets} operations.
         *
         * @return the operations
         */
        public LlmTokenBudgetsBudgetsAsync.WithRawResponse budgets() {
            return LlmTokenBudgetsAsync.this.budgets.withRawResponse();
        }

        /**
         * Typical load of a model per hour of the week, off-peak windows, own use.
         *
         * <p>The load is in-flight over capacity of the gateway, over 28 days, with no trace of any
         * organization. A model with no bounded capacity answers <code>state: no_capacity_data
         * </code> and no chart. A model that is not a shared model or one of the organization's own
         * servings is a 404.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param model the {@code model} required parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Availability>>
                retrieveOrganizationSapienceAvailability(
                        final UUID organizationId, final String model) {
            return retrieveOrganizationSapienceAvailability(
                    organizationId, model, RequestOptions.none());
        }

        /**
         * Typical load of a model per hour of the week, off-peak windows, own use.
         *
         * <p>The load is in-flight over capacity of the gateway, over 28 days, with no trace of any
         * organization. A model with no bounded capacity answers <code>state: no_capacity_data
         * </code> and no chart. A model that is not a shared model or one of the organization's own
         * servings is a 404.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param model the {@code model} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Availability>>
                retrieveOrganizationSapienceAvailability(
                        final UUID organizationId,
                        final String model,
                        final RequestOptions requestOptions) {
            return sync.exchangeRetrieveOrganizationSapienceAvailability(
                            organizationId, model, requestOptions)
                    .sendRawAsync();
        }
    }
}
