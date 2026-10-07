// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AlertEventDto;
import cloud.hyperfluid.models.ChannelBody;
import cloud.hyperfluid.models.NotificationChannelDto;
import cloud.hyperfluid.models.SetBindingsBody;
import cloud.hyperfluid.models.SetThresholdsBody;
import cloud.hyperfluid.models.SignalBindingsDto;
import cloud.hyperfluid.models.SignalThresholdsDto;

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

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public AlertingSettingsAsync(AlertingSettings sync) {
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
     * {@code GET /api/v1/organizations/{organization_id}/alerting/bindings}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<SignalBindingsDto>> listOrganizationAlertingBindings(
            final UUID organizationId) {
        return listOrganizationAlertingBindings(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/alerting/bindings}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<SignalBindingsDto>> listOrganizationAlertingBindings(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationAlertingBindings(organizationId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/alerting/bindings/{signal}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param signal the {@code signal} path parameter
     * @param setBindingsBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateOrganizationAlertingBinding(
            final UUID organizationId, final String signal, final SetBindingsBody setBindingsBody) {
        return updateOrganizationAlertingBinding(
                organizationId, signal, setBindingsBody, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/alerting/bindings/{signal}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param signal the {@code signal} path parameter
     * @param setBindingsBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateOrganizationAlertingBinding(
            final UUID organizationId,
            final String signal,
            final SetBindingsBody setBindingsBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateOrganizationAlertingBinding(
                        organizationId, signal, setBindingsBody, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/alerting/channels}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<NotificationChannelDto>> listOrganizationAlertingChannels(
            final UUID organizationId) {
        return listOrganizationAlertingChannels(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/alerting/channels}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<NotificationChannelDto>> listOrganizationAlertingChannels(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationAlertingChannels(organizationId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/alerting/channels}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param channelBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<NotificationChannelDto> createOrganizationAlertingChannel(
            final UUID organizationId, final ChannelBody channelBody) {
        return createOrganizationAlertingChannel(
                organizationId, channelBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/alerting/channels}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param channelBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<NotificationChannelDto> createOrganizationAlertingChannel(
            final UUID organizationId,
            final ChannelBody channelBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateOrganizationAlertingChannel(
                        organizationId, channelBody, requestOptions)
                .sendAsync();
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param channelId the {@code channel_id} path parameter
     * @param channelBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<NotificationChannelDto> updateOrganizationAlertingChannel(
            final UUID organizationId, final UUID channelId, final ChannelBody channelBody) {
        return updateOrganizationAlertingChannel(
                organizationId, channelId, channelBody, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param channelId the {@code channel_id} path parameter
     * @param channelBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<NotificationChannelDto> updateOrganizationAlertingChannel(
            final UUID organizationId,
            final UUID channelId,
            final ChannelBody channelBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateOrganizationAlertingChannel(
                        organizationId, channelId, channelBody, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param channelId the {@code channel_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationAlertingChannel(
            final UUID organizationId, final UUID channelId) {
        return deleteOrganizationAlertingChannel(organizationId, channelId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param channelId the {@code channel_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationAlertingChannel(
            final UUID organizationId, final UUID channelId, final RequestOptions requestOptions) {
        return sync.exchangeDeleteOrganizationAlertingChannel(
                        organizationId, channelId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}/test}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param channelId the {@code channel_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> testOrganizationAlertingChannel(
            final UUID organizationId, final UUID channelId) {
        return testOrganizationAlertingChannel(organizationId, channelId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}/test}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param channelId the {@code channel_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> testOrganizationAlertingChannel(
            final UUID organizationId, final UUID channelId, final RequestOptions requestOptions) {
        return sync.exchangeTestOrganizationAlertingChannel(
                        organizationId, channelId, requestOptions)
                .sendAsync();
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

    /**
     * {@code GET /api/v1/organizations/{organization_id}/alerting/thresholds}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<SignalThresholdsDto>> listOrganizationAlertingThresholds(
            final UUID organizationId) {
        return listOrganizationAlertingThresholds(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/alerting/thresholds}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<SignalThresholdsDto>> listOrganizationAlertingThresholds(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationAlertingThresholds(organizationId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/alerting/thresholds/{signal}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param signal the {@code signal} path parameter
     * @param setThresholdsBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<SignalThresholdsDto> updateOrganizationAlertingThreshold(
            final UUID organizationId,
            final String signal,
            final SetThresholdsBody setThresholdsBody) {
        return updateOrganizationAlertingThreshold(
                organizationId, signal, setThresholdsBody, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/alerting/thresholds/{signal}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param signal the {@code signal} path parameter
     * @param setThresholdsBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SignalThresholdsDto> updateOrganizationAlertingThreshold(
            final UUID organizationId,
            final String signal,
            final SetThresholdsBody setThresholdsBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateOrganizationAlertingThreshold(
                        organizationId, signal, setThresholdsBody, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/alerting/thresholds/{signal}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param signal the {@code signal} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<SignalThresholdsDto> deleteOrganizationAlertingThreshold(
            final UUID organizationId, final String signal) {
        return deleteOrganizationAlertingThreshold(organizationId, signal, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/alerting/thresholds/{signal}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param signal the {@code signal} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<SignalThresholdsDto> deleteOrganizationAlertingThreshold(
            final UUID organizationId, final String signal, final RequestOptions requestOptions) {
        return sync.exchangeDeleteOrganizationAlertingThreshold(
                        organizationId, signal, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/bindings}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<SignalBindingsDto>>>
                listOrganizationAlertingBindings(final UUID organizationId) {
            return listOrganizationAlertingBindings(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/bindings}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<SignalBindingsDto>>>
                listOrganizationAlertingBindings(
                        final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationAlertingBindings(organizationId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/alerting/bindings/{signal}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param signal the {@code signal} path parameter
         * @param setBindingsBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateOrganizationAlertingBinding(
                final UUID organizationId,
                final String signal,
                final SetBindingsBody setBindingsBody) {
            return updateOrganizationAlertingBinding(
                    organizationId, signal, setBindingsBody, RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/alerting/bindings/{signal}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param signal the {@code signal} path parameter
         * @param setBindingsBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateOrganizationAlertingBinding(
                final UUID organizationId,
                final String signal,
                final SetBindingsBody setBindingsBody,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateOrganizationAlertingBinding(
                            organizationId, signal, setBindingsBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/channels}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<NotificationChannelDto>>>
                listOrganizationAlertingChannels(final UUID organizationId) {
            return listOrganizationAlertingChannels(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/channels}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<NotificationChannelDto>>>
                listOrganizationAlertingChannels(
                        final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationAlertingChannels(organizationId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/alerting/channels}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param channelBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<NotificationChannelDto>>
                createOrganizationAlertingChannel(
                        final UUID organizationId, final ChannelBody channelBody) {
            return createOrganizationAlertingChannel(
                    organizationId, channelBody, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/alerting/channels}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param channelBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<NotificationChannelDto>>
                createOrganizationAlertingChannel(
                        final UUID organizationId,
                        final ChannelBody channelBody,
                        final RequestOptions requestOptions) {
            return sync.exchangeCreateOrganizationAlertingChannel(
                            organizationId, channelBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param channelId the {@code channel_id} path parameter
         * @param channelBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<NotificationChannelDto>>
                updateOrganizationAlertingChannel(
                        final UUID organizationId,
                        final UUID channelId,
                        final ChannelBody channelBody) {
            return updateOrganizationAlertingChannel(
                    organizationId, channelId, channelBody, RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param channelId the {@code channel_id} path parameter
         * @param channelBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<NotificationChannelDto>>
                updateOrganizationAlertingChannel(
                        final UUID organizationId,
                        final UUID channelId,
                        final ChannelBody channelBody,
                        final RequestOptions requestOptions) {
            return sync.exchangeUpdateOrganizationAlertingChannel(
                            organizationId, channelId, channelBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param channelId the {@code channel_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationAlertingChannel(
                final UUID organizationId, final UUID channelId) {
            return deleteOrganizationAlertingChannel(
                    organizationId, channelId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param channelId the {@code channel_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationAlertingChannel(
                final UUID organizationId,
                final UUID channelId,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteOrganizationAlertingChannel(
                            organizationId, channelId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}/test}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param channelId the {@code channel_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> testOrganizationAlertingChannel(
                final UUID organizationId, final UUID channelId) {
            return testOrganizationAlertingChannel(
                    organizationId, channelId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}/test}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param channelId the {@code channel_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> testOrganizationAlertingChannel(
                final UUID organizationId,
                final UUID channelId,
                final RequestOptions requestOptions) {
            return sync.exchangeTestOrganizationAlertingChannel(
                            organizationId, channelId, requestOptions)
                    .sendRawAsync();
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

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/thresholds}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<SignalThresholdsDto>>>
                listOrganizationAlertingThresholds(final UUID organizationId) {
            return listOrganizationAlertingThresholds(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/thresholds}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<SignalThresholdsDto>>>
                listOrganizationAlertingThresholds(
                        final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationAlertingThresholds(organizationId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/alerting/thresholds/{signal}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param signal the {@code signal} path parameter
         * @param setThresholdsBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SignalThresholdsDto>>
                updateOrganizationAlertingThreshold(
                        final UUID organizationId,
                        final String signal,
                        final SetThresholdsBody setThresholdsBody) {
            return updateOrganizationAlertingThreshold(
                    organizationId, signal, setThresholdsBody, RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/alerting/thresholds/{signal}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param signal the {@code signal} path parameter
         * @param setThresholdsBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SignalThresholdsDto>>
                updateOrganizationAlertingThreshold(
                        final UUID organizationId,
                        final String signal,
                        final SetThresholdsBody setThresholdsBody,
                        final RequestOptions requestOptions) {
            return sync.exchangeUpdateOrganizationAlertingThreshold(
                            organizationId, signal, setThresholdsBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/alerting/thresholds/{signal}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param signal the {@code signal} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SignalThresholdsDto>>
                deleteOrganizationAlertingThreshold(
                        final UUID organizationId, final String signal) {
            return deleteOrganizationAlertingThreshold(
                    organizationId, signal, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/alerting/thresholds/{signal}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param signal the {@code signal} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<SignalThresholdsDto>>
                deleteOrganizationAlertingThreshold(
                        final UUID organizationId,
                        final String signal,
                        final RequestOptions requestOptions) {
            return sync.exchangeDeleteOrganizationAlertingThreshold(
                            organizationId, signal, requestOptions)
                    .sendRawAsync();
        }
    }
}
