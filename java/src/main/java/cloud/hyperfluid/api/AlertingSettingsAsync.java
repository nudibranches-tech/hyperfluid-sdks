// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AlertEventDto;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code alerting_settings} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class AlertingSettingsAsync {
    private final AlertingSettings sync;
    private final WithRawResponse withRawResponse;

    private final AlertingSettingsBindingsAsync bindings;

    private final AlertingSettingsChannelsAsync channels;

    private final AlertingSettingsThresholdsAsync thresholds;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public AlertingSettingsAsync(AlertingSettings sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.bindings = new AlertingSettingsBindingsAsync(sync.bindings());

        this.channels = new AlertingSettingsChannelsAsync(sync.channels());

        this.thresholds = new AlertingSettingsThresholdsAsync(sync.thresholds());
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
     * The {@code bindings} operations.
     *
     * @return the operations
     */
    public AlertingSettingsBindingsAsync bindings() {
        return bindings;
    }

    /**
     * The {@code channels} operations.
     *
     * @return the operations
     */
    public AlertingSettingsChannelsAsync channels() {
        return channels;
    }

    /**
     * The {@code thresholds} operations.
     *
     * @return the operations
     */
    public AlertingSettingsThresholdsAsync thresholds() {
        return thresholds;
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/alerting/events}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<AlertEventDto>> listOrganizationAlertingEvents(
            final UUID organizationId) {
        return listOrganizationAlertingEvents(
                organizationId,
                AlertingSettingsListOrganizationAlertingEventsOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/alerting/events}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<AlertEventDto>> listOrganizationAlertingEvents(
            final UUID organizationId,
            final AlertingSettingsListOrganizationAlertingEventsOptions options) {
        return listOrganizationAlertingEvents(organizationId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/alerting/events}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<AlertEventDto>> listOrganizationAlertingEvents(
            final UUID organizationId, final RequestOptions requestOptions) {
        return listOrganizationAlertingEvents(
                organizationId,
                AlertingSettingsListOrganizationAlertingEventsOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/alerting/events}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<AlertEventDto>> listOrganizationAlertingEvents(
            final UUID organizationId,
            final AlertingSettingsListOrganizationAlertingEventsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationAlertingEvents(organizationId, options, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code bindings} operations.
         *
         * @return the operations
         */
        public AlertingSettingsBindingsAsync.WithRawResponse bindings() {
            return AlertingSettingsAsync.this.bindings.withRawResponse();
        }

        /**
         * The {@code channels} operations.
         *
         * @return the operations
         */
        public AlertingSettingsChannelsAsync.WithRawResponse channels() {
            return AlertingSettingsAsync.this.channels.withRawResponse();
        }

        /**
         * The {@code thresholds} operations.
         *
         * @return the operations
         */
        public AlertingSettingsThresholdsAsync.WithRawResponse thresholds() {
            return AlertingSettingsAsync.this.thresholds.withRawResponse();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/events}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<AlertEventDto>>> listOrganizationAlertingEvents(
                final UUID organizationId) {
            return listOrganizationAlertingEvents(
                    organizationId,
                    AlertingSettingsListOrganizationAlertingEventsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/events}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<AlertEventDto>>> listOrganizationAlertingEvents(
                final UUID organizationId,
                final AlertingSettingsListOrganizationAlertingEventsOptions options) {
            return listOrganizationAlertingEvents(organizationId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/events}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<AlertEventDto>>> listOrganizationAlertingEvents(
                final UUID organizationId, final RequestOptions requestOptions) {
            return listOrganizationAlertingEvents(
                    organizationId,
                    AlertingSettingsListOrganizationAlertingEventsOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/events}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<AlertEventDto>>> listOrganizationAlertingEvents(
                final UUID organizationId,
                final AlertingSettingsListOrganizationAlertingEventsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationAlertingEvents(
                            organizationId, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
