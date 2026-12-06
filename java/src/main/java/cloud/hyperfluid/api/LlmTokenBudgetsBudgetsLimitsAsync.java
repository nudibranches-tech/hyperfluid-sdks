// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.SelfLimits;
import cloud.hyperfluid.models.SetSelfLimitsRequest;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code llm_token_budgets.budgets.limits} operations, without blocking: each method returns a
 * {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class LlmTokenBudgetsBudgetsLimitsAsync {
    private final LlmTokenBudgetsBudgetsLimits sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public LlmTokenBudgetsBudgetsLimitsAsync(LlmTokenBudgetsBudgetsLimits sync) {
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
     * The limits the organization set on itself.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<SelfLimits> retrieve(final UUID organizationId) {
        return retrieve(organizationId, RequestOptions.none());
    }

    /**
     * The limits the organization set on itself.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SelfLimits> retrieve(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, requestOptions).sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<SelfLimits> update(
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
     * @return the response body, once received
     */
    public CompletableFuture<SelfLimits> update(
            final UUID organizationId,
            final SetSelfLimitsRequest setSelfLimitsRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(organizationId, setSelfLimitsRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The limits the organization set on itself.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SelfLimits>> retrieve(final UUID organizationId) {
            return retrieve(organizationId, RequestOptions.none());
        }

        /**
         * The limits the organization set on itself.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SelfLimits>> retrieve(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, requestOptions).sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SelfLimits>> update(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SelfLimits>> update(
                final UUID organizationId,
                final SetSelfLimitsRequest setSelfLimitsRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(organizationId, setSelfLimitsRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
