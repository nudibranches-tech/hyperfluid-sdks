// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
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

    private final AlertRulesRulesAsync rules;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public AlertRulesAsync(AlertRules sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.rules = new AlertRulesRulesAsync(sync.rules());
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
     * The {@code rules} operations.
     *
     * @return the operations
     */
    public AlertRulesRulesAsync rules() {
        return rules;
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

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code rules} operations.
         *
         * @return the operations
         */
        public AlertRulesRulesAsync.WithRawResponse rules() {
            return AlertRulesAsync.this.rules.withRawResponse();
        }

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
    }
}
