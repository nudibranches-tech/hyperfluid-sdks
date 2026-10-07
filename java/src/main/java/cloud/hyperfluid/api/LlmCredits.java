// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.Page;
import cloud.hyperfluid.Paginator;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreditBalance;
import cloud.hyperfluid.models.CreditBudgetsResponse;
import cloud.hyperfluid.models.CreditLedgerLine;
import cloud.hyperfluid.models.CreditLedgerResponse;
import cloud.hyperfluid.models.CreditSpendByModelResponse;
import cloud.hyperfluid.models.SetKeyBudgetBody;
import cloud.hyperfluid.models.SpendBudget;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code llm_credits} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class LlmCredits {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public LlmCredits(HyperfluidHttpClient client) {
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
     * What the organization holds.
     *
     * <p>An organization that has never been granted anything gets a zero balance rather than a
     * 404: holding nothing is a state, not an absence.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public CreditBalance listOrganizationSapienceCredits(final UUID organizationId) {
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
     * @return the response body
     */
    public CreditBalance listOrganizationSapienceCredits(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeListOrganizationSapienceCredits(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<CreditBalance> exchangeListOrganizationSapienceCredits(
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
                        .addPathSegments("sapience/credits")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(CreditBalance.class);
    }

    /**
     * Every ceiling in force for this organization: its own, and its keys'.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public CreditBudgetsResponse listOrganizationSapienceCreditsBudgets(final UUID organizationId) {
        return listOrganizationSapienceCreditsBudgets(organizationId, RequestOptions.none());
    }

    /**
     * Every ceiling in force for this organization: its own, and its keys'.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CreditBudgetsResponse listOrganizationSapienceCreditsBudgets(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeListOrganizationSapienceCreditsBudgets(organizationId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<CreditBudgetsResponse>
            exchangeListOrganizationSapienceCreditsBudgets(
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
     * could out-spend its organization would make the platform's ceiling a suggestion.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param setKeyBudgetBody the request body
     * @return the response body
     */
    public SpendBudget updateOrganizationSapienceCreditsBudgets(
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
     * @return the response body
     */
    public SpendBudget updateOrganizationSapienceCreditsBudgets(
            final UUID organizationId,
            final SetKeyBudgetBody setKeyBudgetBody,
            final RequestOptions requestOptions) {
        return exchangeUpdateOrganizationSapienceCreditsBudgets(
                        organizationId, setKeyBudgetBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<SpendBudget> exchangeUpdateOrganizationSapienceCreditsBudgets(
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
    public void deleteOrganizationSapienceCreditBudget(
            final UUID organizationId, final UUID budgetId) {
        deleteOrganizationSapienceCreditBudget(organizationId, budgetId, RequestOptions.none());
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
    public void deleteOrganizationSapienceCreditBudget(
            final UUID organizationId, final UUID budgetId, final RequestOptions requestOptions) {
        exchangeDeleteOrganizationSapienceCreditBudget(organizationId, budgetId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteOrganizationSapienceCreditBudget(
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

    /**
     * Where the credits went, by model.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public CreditSpendByModelResponse retrieveOrganizationSapienceCreditsByModel(
            final UUID organizationId) {
        return retrieveOrganizationSapienceCreditsByModel(organizationId, RequestOptions.none());
    }

    /**
     * Where the credits went, by model.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CreditSpendByModelResponse retrieveOrganizationSapienceCreditsByModel(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeRetrieveOrganizationSapienceCreditsByModel(organizationId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<CreditSpendByModelResponse>
            exchangeRetrieveOrganizationSapienceCreditsByModel(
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
                        .addPathSegments("sapience/credits/by-model")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(CreditSpendByModelResponse.class);
    }

    /**
     * The statement, newest first.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public CreditLedgerResponse retrieveOrganizationSapienceCreditsLedger(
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
     * @return the response body
     */
    public CreditLedgerResponse retrieveOrganizationSapienceCreditsLedger(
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
     * @return the response body
     */
    public CreditLedgerResponse retrieveOrganizationSapienceCreditsLedger(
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
     * @return the response body
     */
    public CreditLedgerResponse retrieveOrganizationSapienceCreditsLedger(
            final UUID organizationId,
            final LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieveOrganizationSapienceCreditsLedger(
                        organizationId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<CreditLedgerResponse>
            exchangeRetrieveOrganizationSapienceCreditsLedger(
                    final UUID organizationId,
                    final LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions options,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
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
                        .addPathSegments("sapience/credits/ledger");
        Long value1 = options.limit().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value1));
        }
        Long value2 = options.offset().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("offset", Utils.serializeQueryParam(value2));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(CreditLedgerResponse.class);
    }

    /**
     * Iterates over every item of {@link #retrieveOrganizationSapienceCreditsLedger}, fetching
     * further pages on demand.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return every item, across pages
     */
    public Paginator<CreditLedgerLine> retrieveOrganizationSapienceCreditsLedgerIter(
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
    public Paginator<CreditLedgerLine> retrieveOrganizationSapienceCreditsLedgerIter(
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
    public Paginator<CreditLedgerLine> retrieveOrganizationSapienceCreditsLedgerIter(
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
    public Paginator<CreditLedgerLine> retrieveOrganizationSapienceCreditsLedgerIter(
            final UUID organizationId,
            final LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions options,
            final RequestOptions requestOptions) {
        return new Paginator<>(
                () ->
                        pageOfRetrieveOrganizationSapienceCreditsLedger(
                                organizationId, options, requestOptions));
    }

    private Page<CreditLedgerLine> pageOfRetrieveOrganizationSapienceCreditsLedger(
            final UUID organizationId,
            final LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions options,
            final RequestOptions requestOptions) {
        CreditLedgerResponse response =
                retrieveOrganizationSapienceCreditsLedger(organizationId, options, requestOptions);
        List<CreditLedgerLine> items = itemsOfRetrieveOrganizationSapienceCreditsLedger(response);
        Long next =
                nextOfRetrieveOrganizationSapienceCreditsLedger(
                        response, items, options.offset().orElse(0L));
        return Page.of(
                items,
                next == null
                        ? null
                        : () ->
                                pageOfRetrieveOrganizationSapienceCreditsLedger(
                                        organizationId,
                                        options.toBuilder().offset(next).build(),
                                        requestOptions));
    }

    static List<CreditLedgerLine> itemsOfRetrieveOrganizationSapienceCreditsLedger(
            CreditLedgerResponse response) {
        return Utils.optional(response.lines()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static Long nextOfRetrieveOrganizationSapienceCreditsLedger(
            CreditLedgerResponse response, List<CreditLedgerLine> items, Long current) {
        if (items.isEmpty()) {
            return null;
        }
        Long next = current + items.size();
        long total = Utils.optional(response.total()).map(Number::longValue).orElse(Long.MAX_VALUE);
        if (next >= total) {
            return null;
        }
        return next;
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
         * @return the status, headers and body
         */
        public ApiResponse<CreditBalance> listOrganizationSapienceCredits(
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
         * @return the status, headers and body
         */
        public ApiResponse<CreditBalance> listOrganizationSapienceCredits(
                final UUID organizationId, final RequestOptions requestOptions) {
            return LlmCredits.this
                    .exchangeListOrganizationSapienceCredits(organizationId, requestOptions)
                    .sendRaw();
        }

        /**
         * Every ceiling in force for this organization: its own, and its keys'.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<CreditBudgetsResponse> listOrganizationSapienceCreditsBudgets(
                final UUID organizationId) {
            return listOrganizationSapienceCreditsBudgets(organizationId, RequestOptions.none());
        }

        /**
         * Every ceiling in force for this organization: its own, and its keys'.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CreditBudgetsResponse> listOrganizationSapienceCreditsBudgets(
                final UUID organizationId, final RequestOptions requestOptions) {
            return LlmCredits.this
                    .exchangeListOrganizationSapienceCreditsBudgets(organizationId, requestOptions)
                    .sendRaw();
        }

        /**
         * Set a ceiling on one API key.
         *
         * <p>Refused when it exceeds the organization's own ceiling for the same window: a key that
         * could out-spend its organization would make the platform's ceiling a suggestion.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param setKeyBudgetBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<SpendBudget> updateOrganizationSapienceCreditsBudgets(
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
         * @return the status, headers and body
         */
        public ApiResponse<SpendBudget> updateOrganizationSapienceCreditsBudgets(
                final UUID organizationId,
                final SetKeyBudgetBody setKeyBudgetBody,
                final RequestOptions requestOptions) {
            return LlmCredits.this
                    .exchangeUpdateOrganizationSapienceCreditsBudgets(
                            organizationId, setKeyBudgetBody, requestOptions)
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
        public ApiResponse<Void> deleteOrganizationSapienceCreditBudget(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationSapienceCreditBudget(
                final UUID organizationId,
                final UUID budgetId,
                final RequestOptions requestOptions) {
            return LlmCredits.this
                    .exchangeDeleteOrganizationSapienceCreditBudget(
                            organizationId, budgetId, requestOptions)
                    .sendRaw();
        }

        /**
         * Where the credits went, by model.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<CreditSpendByModelResponse> retrieveOrganizationSapienceCreditsByModel(
                final UUID organizationId) {
            return retrieveOrganizationSapienceCreditsByModel(
                    organizationId, RequestOptions.none());
        }

        /**
         * Where the credits went, by model.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CreditSpendByModelResponse> retrieveOrganizationSapienceCreditsByModel(
                final UUID organizationId, final RequestOptions requestOptions) {
            return LlmCredits.this
                    .exchangeRetrieveOrganizationSapienceCreditsByModel(
                            organizationId, requestOptions)
                    .sendRaw();
        }

        /**
         * The statement, newest first.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<CreditLedgerResponse> retrieveOrganizationSapienceCreditsLedger(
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
         * @return the status, headers and body
         */
        public ApiResponse<CreditLedgerResponse> retrieveOrganizationSapienceCreditsLedger(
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
         * @return the status, headers and body
         */
        public ApiResponse<CreditLedgerResponse> retrieveOrganizationSapienceCreditsLedger(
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
         * @return the status, headers and body
         */
        public ApiResponse<CreditLedgerResponse> retrieveOrganizationSapienceCreditsLedger(
                final UUID organizationId,
                final LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions options,
                final RequestOptions requestOptions) {
            return LlmCredits.this
                    .exchangeRetrieveOrganizationSapienceCreditsLedger(
                            organizationId, options, requestOptions)
                    .sendRaw();
        }
    }
}
