// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AlertRuleBody;
import cloud.hyperfluid.models.AlertRuleDto;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code alert_rules.rules} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class AlertRulesRulesAsync {
    private final AlertRulesRules sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public AlertRulesRulesAsync(AlertRulesRules sync) {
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
     * {@code GET /api/v1/organizations/{organization_id}/alerting/rules}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<AlertRuleDto>> list(final UUID organizationId) {
        return list(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/alerting/rules}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<AlertRuleDto>> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/alerting/rules}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param alertRuleBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<AlertRuleDto> create(
            final UUID organizationId, final AlertRuleBody alertRuleBody) {
        return create(organizationId, alertRuleBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/alerting/rules}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param alertRuleBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AlertRuleDto> create(
            final UUID organizationId,
            final AlertRuleBody alertRuleBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(organizationId, alertRuleBody, requestOptions).sendAsync();
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/alerting/rules/{rule_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param ruleId the {@code rule_id} path parameter
     * @param alertRuleBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<AlertRuleDto> update(
            final UUID organizationId, final UUID ruleId, final AlertRuleBody alertRuleBody) {
        return update(organizationId, ruleId, alertRuleBody, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/alerting/rules/{rule_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param ruleId the {@code rule_id} path parameter
     * @param alertRuleBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AlertRuleDto> update(
            final UUID organizationId,
            final UUID ruleId,
            final AlertRuleBody alertRuleBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(organizationId, ruleId, alertRuleBody, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/alerting/rules/{rule_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param ruleId the {@code rule_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(final UUID organizationId, final UUID ruleId) {
        return delete(organizationId, ruleId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/alerting/rules/{rule_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param ruleId the {@code rule_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId, final UUID ruleId, final RequestOptions requestOptions) {
        return sync.exchangeDelete(organizationId, ruleId, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/rules}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<AlertRuleDto>>> list(final UUID organizationId) {
            return list(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/rules}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<AlertRuleDto>>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/alerting/rules}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param alertRuleBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AlertRuleDto>> create(
                final UUID organizationId, final AlertRuleBody alertRuleBody) {
            return create(organizationId, alertRuleBody, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/alerting/rules}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param alertRuleBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AlertRuleDto>> create(
                final UUID organizationId,
                final AlertRuleBody alertRuleBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(organizationId, alertRuleBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/alerting/rules/{rule_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ruleId the {@code rule_id} path parameter
         * @param alertRuleBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AlertRuleDto>> update(
                final UUID organizationId, final UUID ruleId, final AlertRuleBody alertRuleBody) {
            return update(organizationId, ruleId, alertRuleBody, RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/alerting/rules/{rule_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ruleId the {@code rule_id} path parameter
         * @param alertRuleBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AlertRuleDto>> update(
                final UUID organizationId,
                final UUID ruleId,
                final AlertRuleBody alertRuleBody,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(organizationId, ruleId, alertRuleBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/alerting/rules/{rule_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ruleId the {@code rule_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId, final UUID ruleId) {
            return delete(organizationId, ruleId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/alerting/rules/{rule_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ruleId the {@code rule_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId, final UUID ruleId, final RequestOptions requestOptions) {
            return sync.exchangeDelete(organizationId, ruleId, requestOptions).sendRawAsync();
        }
    }
}
