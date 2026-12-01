// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreditBudgetsResponse;
import cloud.hyperfluid.models.SetKeyBudgetBody;
import cloud.hyperfluid.models.SpendBudget;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code llm_credits.budgets} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class LlmCreditsBudgets {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public LlmCreditsBudgets(HyperfluidHttpClient client) {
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
     * Every ceiling in force for this organization: its own, and its keys'.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public CreditBudgetsResponse list(final UUID organizationId) {
        return list(organizationId, RequestOptions.none());
    }

    /**
     * Every ceiling in force for this organization: its own, and its keys'.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CreditBudgetsResponse list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeList(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<CreditBudgetsResponse> exchangeList(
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
                        .addPathSegments("sapience/credits/budgets")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(CreditBudgetsResponse.class);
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
     * @return the response body
     */
    public SpendBudget update(final UUID organizationId, final SetKeyBudgetBody setKeyBudgetBody) {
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
     * @return the response body
     */
    public SpendBudget update(
            final UUID organizationId,
            final SetKeyBudgetBody setKeyBudgetBody,
            final RequestOptions requestOptions) {
        return exchangeUpdate(organizationId, setKeyBudgetBody, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<SpendBudget> exchangeUpdate(
            final UUID organizationId,
            final SetKeyBudgetBody setKeyBudgetBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(setKeyBudgetBody, "body");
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
                        .addPathSegments("sapience/credits/budgets")
                        .build();
        return client.call("PUT", url)
                .json(setKeyBudgetBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403")
                .options(requestOptions)
                .returning(SpendBudget.class);
    }

    /**
     * Remove a ceiling.
     *
     * <p>Only the organization's own rows: a platform-set ceiling bounds our exposure and is not
     * the tenant's to delete.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param budgetId the {@code budget_id} path parameter
     */
    public void delete(final UUID organizationId, final UUID budgetId) {
        delete(organizationId, budgetId, RequestOptions.none());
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
     */
    public void delete(
            final UUID organizationId, final UUID budgetId, final RequestOptions requestOptions) {
        exchangeDelete(organizationId, budgetId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID organizationId, final UUID budgetId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(budgetId, "budget_id");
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
                        .addPathSegments("sapience/credits/budgets")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "budget_id",
                                        Utils.encodePathParam(
                                                "budget_id", budgetId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Every ceiling in force for this organization: its own, and its keys'.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<CreditBudgetsResponse> list(final UUID organizationId) {
            return list(organizationId, RequestOptions.none());
        }

        /**
         * Every ceiling in force for this organization: its own, and its keys'.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CreditBudgetsResponse> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return LlmCreditsBudgets.this.exchangeList(organizationId, requestOptions).sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<SpendBudget> update(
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
         * @return the status, headers and body
         */
        public ApiResponse<SpendBudget> update(
                final UUID organizationId,
                final SetKeyBudgetBody setKeyBudgetBody,
                final RequestOptions requestOptions) {
            return LlmCreditsBudgets.this
                    .exchangeUpdate(organizationId, setKeyBudgetBody, requestOptions)
                    .sendRaw();
        }

        /**
         * Remove a ceiling.
         *
         * <p>Only the organization's own rows: a platform-set ceiling bounds our exposure and is
         * not the tenant's to delete.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param budgetId the {@code budget_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(final UUID organizationId, final UUID budgetId) {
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId,
                final UUID budgetId,
                final RequestOptions requestOptions) {
            return LlmCreditsBudgets.this
                    .exchangeDelete(organizationId, budgetId, requestOptions)
                    .sendRaw();
        }
    }
}
