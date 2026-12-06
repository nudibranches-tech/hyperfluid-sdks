// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.Availability;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code llm_token_budgets} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class LlmTokenBudgets {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final LlmTokenBudgetsBudgets budgets;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public LlmTokenBudgets(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.budgets = new LlmTokenBudgetsBudgets(client);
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
    public LlmTokenBudgetsBudgets budgets() {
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
     * @return the response body
     */
    public Availability retrieveOrganizationSapienceAvailability(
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
     * @return the response body
     */
    public Availability retrieveOrganizationSapienceAvailability(
            final UUID organizationId, final String model, final RequestOptions requestOptions) {
        return exchangeRetrieveOrganizationSapienceAvailability(
                        organizationId, model, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Availability> exchangeRetrieveOrganizationSapienceAvailability(
            final UUID organizationId, final String model, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(model, "model");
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
                        .addPathSegments("sapience/availability");
        url.addQueryParameter("model", model);
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "503")
                .options(requestOptions)
                .returning(Availability.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code budgets} operations.
         *
         * @return the operations
         */
        public LlmTokenBudgetsBudgets.WithRawResponse budgets() {
            return LlmTokenBudgets.this.budgets.withRawResponse();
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
         * @return the status, headers and body
         */
        public ApiResponse<Availability> retrieveOrganizationSapienceAvailability(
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
         * @return the status, headers and body
         */
        public ApiResponse<Availability> retrieveOrganizationSapienceAvailability(
                final UUID organizationId,
                final String model,
                final RequestOptions requestOptions) {
            return LlmTokenBudgets.this
                    .exchangeRetrieveOrganizationSapienceAvailability(
                            organizationId, model, requestOptions)
                    .sendRaw();
        }
    }
}
