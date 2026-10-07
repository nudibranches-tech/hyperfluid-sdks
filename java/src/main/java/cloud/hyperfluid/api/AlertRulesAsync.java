// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AlertRuleBody;
import cloud.hyperfluid.models.AlertRuleDto;
import cloud.hyperfluid.models.AlertablePanelDto;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code alert_rules} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class AlertRulesAsync {
    private final AlertRules sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public AlertRulesAsync(AlertRules sync) {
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
     * {@code GET /api/v1/organizations/{organization_id}/alerting/alertable-panels}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<AlertablePanelDto>> listOrganizationAlertingAlertablePanels(
            final UUID organizationId) {
        return listOrganizationAlertingAlertablePanels(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/alerting/alertable-panels}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<AlertablePanelDto>> listOrganizationAlertingAlertablePanels(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationAlertingAlertablePanels(organizationId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/alerting/rules}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<AlertRuleDto>> listOrganizationAlertingRules(
            final UUID organizationId) {
        return listOrganizationAlertingRules(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/alerting/rules}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<AlertRuleDto>> listOrganizationAlertingRules(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationAlertingRules(organizationId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/alerting/rules}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param alertRuleBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<AlertRuleDto> createOrganizationAlertingRule(
            final UUID organizationId, final AlertRuleBody alertRuleBody) {
        return createOrganizationAlertingRule(organizationId, alertRuleBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/alerting/rules}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param alertRuleBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AlertRuleDto> createOrganizationAlertingRule(
            final UUID organizationId,
            final AlertRuleBody alertRuleBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateOrganizationAlertingRule(
                        organizationId, alertRuleBody, requestOptions)
                .sendAsync();
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/alerting/rules/{rule_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param ruleId the {@code rule_id} path parameter
     * @param alertRuleBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<AlertRuleDto> updateOrganizationAlertingRule(
            final UUID organizationId, final UUID ruleId, final AlertRuleBody alertRuleBody) {
        return updateOrganizationAlertingRule(
                organizationId, ruleId, alertRuleBody, RequestOptions.none());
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
    public CompletableFuture<AlertRuleDto> updateOrganizationAlertingRule(
            final UUID organizationId,
            final UUID ruleId,
            final AlertRuleBody alertRuleBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateOrganizationAlertingRule(
                        organizationId, ruleId, alertRuleBody, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/alerting/rules/{rule_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param ruleId the {@code rule_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationAlertingRule(
            final UUID organizationId, final UUID ruleId) {
        return deleteOrganizationAlertingRule(organizationId, ruleId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/alerting/rules/{rule_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param ruleId the {@code rule_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationAlertingRule(
            final UUID organizationId, final UUID ruleId, final RequestOptions requestOptions) {
        return sync.exchangeDeleteOrganizationAlertingRule(organizationId, ruleId, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/alertable-panels}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<AlertablePanelDto>>>
                listOrganizationAlertingAlertablePanels(final UUID organizationId) {
            return listOrganizationAlertingAlertablePanels(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/alertable-panels}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<AlertablePanelDto>>>
                listOrganizationAlertingAlertablePanels(
                        final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationAlertingAlertablePanels(
                            organizationId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/rules}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<AlertRuleDto>>> listOrganizationAlertingRules(
                final UUID organizationId) {
            return listOrganizationAlertingRules(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/rules}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<AlertRuleDto>>> listOrganizationAlertingRules(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationAlertingRules(organizationId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/alerting/rules}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param alertRuleBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AlertRuleDto>> createOrganizationAlertingRule(
                final UUID organizationId, final AlertRuleBody alertRuleBody) {
            return createOrganizationAlertingRule(
                    organizationId, alertRuleBody, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/alerting/rules}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param alertRuleBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AlertRuleDto>> createOrganizationAlertingRule(
                final UUID organizationId,
                final AlertRuleBody alertRuleBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateOrganizationAlertingRule(
                            organizationId, alertRuleBody, requestOptions)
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
        public CompletableFuture<ApiResponse<AlertRuleDto>> updateOrganizationAlertingRule(
                final UUID organizationId, final UUID ruleId, final AlertRuleBody alertRuleBody) {
            return updateOrganizationAlertingRule(
                    organizationId, ruleId, alertRuleBody, RequestOptions.none());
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
        public CompletableFuture<ApiResponse<AlertRuleDto>> updateOrganizationAlertingRule(
                final UUID organizationId,
                final UUID ruleId,
                final AlertRuleBody alertRuleBody,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateOrganizationAlertingRule(
                            organizationId, ruleId, alertRuleBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/alerting/rules/{rule_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ruleId the {@code rule_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationAlertingRule(
                final UUID organizationId, final UUID ruleId) {
            return deleteOrganizationAlertingRule(organizationId, ruleId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/alerting/rules/{rule_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param ruleId the {@code rule_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationAlertingRule(
                final UUID organizationId, final UUID ruleId, final RequestOptions requestOptions) {
            return sync.exchangeDeleteOrganizationAlertingRule(
                            organizationId, ruleId, requestOptions)
                    .sendRawAsync();
        }
    }
}
