// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreditBalance;
import cloud.hyperfluid.models.CreditLedgerLine;
import cloud.hyperfluid.models.CreditLedgerResponse;
import cloud.hyperfluid.models.CreditLedgerSort;
import cloud.hyperfluid.models.CreditSpendByModelResponse;
import cloud.hyperfluid.models.SortDir;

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

    private final LlmCreditsBudgets budgets;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public LlmCredits(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.budgets = new LlmCreditsBudgets(client);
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
    public LlmCreditsBudgets budgets() {
        return budgets;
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
     * The statement, newest first unless <code>sort</code> asks otherwise.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the page: the response body, its items and the way to the next pages
     */
    public LlmCreditsRetrieveOrganizationSapienceCreditsLedgerPage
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public LlmCreditsRetrieveOrganizationSapienceCreditsLedgerPage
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public LlmCreditsRetrieveOrganizationSapienceCreditsLedgerPage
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public LlmCreditsRetrieveOrganizationSapienceCreditsLedgerPage
            retrieveOrganizationSapienceCreditsLedger(
                    final UUID organizationId,
                    final LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions options,
                    final RequestOptions requestOptions) {
        return pageOfRetrieveOrganizationSapienceCreditsLedger(
                exchangeRetrieveOrganizationSapienceCreditsLedger(
                                organizationId, options, requestOptions)
                        .send(),
                organizationId,
                options,
                requestOptions);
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
        CreditLedgerSort value3 = options.sort().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("sort", Utils.serializeQueryParam(value3));
        }
        SortDir value4 = options.dir().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("dir", Utils.serializeQueryParam(value4));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(CreditLedgerResponse.class);
    }

    private LlmCreditsRetrieveOrganizationSapienceCreditsLedgerPage
            pageOfRetrieveOrganizationSapienceCreditsLedger(
                    CreditLedgerResponse response,
                    final UUID organizationId,
                    final LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions options,
                    final RequestOptions requestOptions) {
        List<CreditLedgerLine> items = itemsOfRetrieveOrganizationSapienceCreditsLedger(response);
        Long next =
                nextOfRetrieveOrganizationSapienceCreditsLedger(
                        response, items, options.offset().orElse(0L));
        return new LlmCreditsRetrieveOrganizationSapienceCreditsLedgerPage(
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
         * The {@code budgets} operations.
         *
         * @return the operations
         */
        public LlmCreditsBudgets.WithRawResponse budgets() {
            return LlmCredits.this.budgets.withRawResponse();
        }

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
         * The statement, newest first unless <code>sort</code> asks otherwise.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and page
         */
        public ApiResponse<LlmCreditsRetrieveOrganizationSapienceCreditsLedgerPage>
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
         * @return the status, headers and page
         */
        public ApiResponse<LlmCreditsRetrieveOrganizationSapienceCreditsLedgerPage>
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
         * @return the status, headers and page
         */
        public ApiResponse<LlmCreditsRetrieveOrganizationSapienceCreditsLedgerPage>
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
         * @return the status, headers and page
         */
        public ApiResponse<LlmCreditsRetrieveOrganizationSapienceCreditsLedgerPage>
                retrieveOrganizationSapienceCreditsLedger(
                        final UUID organizationId,
                        final LlmCreditsRetrieveOrganizationSapienceCreditsLedgerOptions options,
                        final RequestOptions requestOptions) {
            ApiResponse<CreditLedgerResponse> response =
                    exchangeRetrieveOrganizationSapienceCreditsLedger(
                                    organizationId, options, requestOptions)
                            .sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfRetrieveOrganizationSapienceCreditsLedger(
                            response.body(), organizationId, options, requestOptions));
        }
    }
}
