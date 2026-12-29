// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.AlertEventDto;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code alerting_settings} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class AlertingSettings {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final AlertingSettingsBindings bindings;

    private final AlertingSettingsChannels channels;

    private final AlertingSettingsThresholds thresholds;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public AlertingSettings(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.bindings = new AlertingSettingsBindings(client);

        this.channels = new AlertingSettingsChannels(client);

        this.thresholds = new AlertingSettingsThresholds(client);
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
    public AlertingSettingsBindings bindings() {
        return bindings;
    }

    /**
     * The {@code channels} operations.
     *
     * @return the operations
     */
    public AlertingSettingsChannels channels() {
        return channels;
    }

    /**
     * The {@code thresholds} operations.
     *
     * @return the operations
     */
    public AlertingSettingsThresholds thresholds() {
        return thresholds;
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/alerting/events}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public List<AlertEventDto> listOrganizationAlertingEvents(final UUID organizationId) {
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
     * @return the response body
     */
    public List<AlertEventDto> listOrganizationAlertingEvents(
            final UUID organizationId,
            final AlertingSettingsListOrganizationAlertingEventsOptions options) {
        return listOrganizationAlertingEvents(organizationId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/alerting/events}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<AlertEventDto> listOrganizationAlertingEvents(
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
     * @return the response body
     */
    public List<AlertEventDto> listOrganizationAlertingEvents(
            final UUID organizationId,
            final AlertingSettingsListOrganizationAlertingEventsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListOrganizationAlertingEvents(organizationId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<List<AlertEventDto>> exchangeListOrganizationAlertingEvents(
            final UUID organizationId,
            final AlertingSettingsListOrganizationAlertingEventsOptions options,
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
                        .addPathSegments("alerting/events");
        Long value1 = options.limit().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value1));
        }
        UUID value2 = options.before().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("before", Utils.serializeQueryParam(value2));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<AlertEventDto>>() {});
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code bindings} operations.
         *
         * @return the operations
         */
        public AlertingSettingsBindings.WithRawResponse bindings() {
            return AlertingSettings.this.bindings.withRawResponse();
        }

        /**
         * The {@code channels} operations.
         *
         * @return the operations
         */
        public AlertingSettingsChannels.WithRawResponse channels() {
            return AlertingSettings.this.channels.withRawResponse();
        }

        /**
         * The {@code thresholds} operations.
         *
         * @return the operations
         */
        public AlertingSettingsThresholds.WithRawResponse thresholds() {
            return AlertingSettings.this.thresholds.withRawResponse();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/events}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<AlertEventDto>> listOrganizationAlertingEvents(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<AlertEventDto>> listOrganizationAlertingEvents(
                final UUID organizationId,
                final AlertingSettingsListOrganizationAlertingEventsOptions options) {
            return listOrganizationAlertingEvents(organizationId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/events}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<AlertEventDto>> listOrganizationAlertingEvents(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<AlertEventDto>> listOrganizationAlertingEvents(
                final UUID organizationId,
                final AlertingSettingsListOrganizationAlertingEventsOptions options,
                final RequestOptions requestOptions) {
            return AlertingSettings.this
                    .exchangeListOrganizationAlertingEvents(organizationId, options, requestOptions)
                    .sendRaw();
        }
    }
}
