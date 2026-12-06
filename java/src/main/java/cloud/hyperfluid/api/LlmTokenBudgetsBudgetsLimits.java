// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.SelfLimits;
import cloud.hyperfluid.models.SetSelfLimitsRequest;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code llm_token_budgets.budgets.limits} operations, blocking. {@link #withRawResponse()} has
 * the same methods returning the status and headers along with the body.
 */
public final class LlmTokenBudgetsBudgetsLimits {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public LlmTokenBudgetsBudgetsLimits(HyperfluidHttpClient client) {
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
     * The limits the organization set on itself.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public SelfLimits retrieve(final UUID organizationId) {
        return retrieve(organizationId, RequestOptions.none());
    }

    /**
     * The limits the organization set on itself.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SelfLimits retrieve(final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<SelfLimits> exchangeRetrieve(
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
                        .addPathSegments("sapience/budgets/limits")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(SelfLimits.class);
    }

    /**
     * Replace the limits the organization set on itself.
     *
     * <p>The body is the WHOLE list: a row absent from it is lifted, and sending the same list
     * twice changes nothing. A limit can only tighten what the contract gives: above the contract's
     * value for the same target, or zero, it is refused with 422. The platform's own rows are never
     * touched. Requires <code>organization:update</code>. <code>api_key</code> rows are refused
     * with 422 and never deleted by this write: a key's budget is set on <code>
     * PUT .../api-keys/{key_id}/rate-limits</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param setSelfLimitsRequest the request body
     * @return the response body
     */
    public SelfLimits update(
            final UUID organizationId, final SetSelfLimitsRequest setSelfLimitsRequest) {
        return update(organizationId, setSelfLimitsRequest, RequestOptions.none());
    }

    /**
     * Replace the limits the organization set on itself.
     *
     * <p>The body is the WHOLE list: a row absent from it is lifted, and sending the same list
     * twice changes nothing. A limit can only tighten what the contract gives: above the contract's
     * value for the same target, or zero, it is refused with 422. The platform's own rows are never
     * touched. Requires <code>organization:update</code>. <code>api_key</code> rows are refused
     * with 422 and never deleted by this write: a key's budget is set on <code>
     * PUT .../api-keys/{key_id}/rate-limits</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param setSelfLimitsRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SelfLimits update(
            final UUID organizationId,
            final SetSelfLimitsRequest setSelfLimitsRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdate(organizationId, setSelfLimitsRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<SelfLimits> exchangeUpdate(
            final UUID organizationId,
            final SetSelfLimitsRequest setSelfLimitsRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(setSelfLimitsRequest, "body");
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
                        .addPathSegments("sapience/budgets/limits")
                        .build();
        return client.call("PUT", url)
                .json(setSelfLimitsRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "422")
                .options(requestOptions)
                .returning(SelfLimits.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The limits the organization set on itself.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<SelfLimits> retrieve(final UUID organizationId) {
            return retrieve(organizationId, RequestOptions.none());
        }

        /**
         * The limits the organization set on itself.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SelfLimits> retrieve(
                final UUID organizationId, final RequestOptions requestOptions) {
            return LlmTokenBudgetsBudgetsLimits.this
                    .exchangeRetrieve(organizationId, requestOptions)
                    .sendRaw();
        }

        /**
         * Replace the limits the organization set on itself.
         *
         * <p>The body is the WHOLE list: a row absent from it is lifted, and sending the same list
         * twice changes nothing. A limit can only tighten what the contract gives: above the
         * contract's value for the same target, or zero, it is refused with 422. The platform's own
         * rows are never touched. Requires <code>organization:update</code>. <code>api_key</code>
         * rows are refused with 422 and never deleted by this write: a key's budget is set on
         * <code>PUT .../api-keys/{key_id}/rate-limits</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param setSelfLimitsRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<SelfLimits> update(
                final UUID organizationId, final SetSelfLimitsRequest setSelfLimitsRequest) {
            return update(organizationId, setSelfLimitsRequest, RequestOptions.none());
        }

        /**
         * Replace the limits the organization set on itself.
         *
         * <p>The body is the WHOLE list: a row absent from it is lifted, and sending the same list
         * twice changes nothing. A limit can only tighten what the contract gives: above the
         * contract's value for the same target, or zero, it is refused with 422. The platform's own
         * rows are never touched. Requires <code>organization:update</code>. <code>api_key</code>
         * rows are refused with 422 and never deleted by this write: a key's budget is set on
         * <code>PUT .../api-keys/{key_id}/rate-limits</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param setSelfLimitsRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SelfLimits> update(
                final UUID organizationId,
                final SetSelfLimitsRequest setSelfLimitsRequest,
                final RequestOptions requestOptions) {
            return LlmTokenBudgetsBudgetsLimits.this
                    .exchangeUpdate(organizationId, setSelfLimitsRequest, requestOptions)
                    .sendRaw();
        }
    }
}
