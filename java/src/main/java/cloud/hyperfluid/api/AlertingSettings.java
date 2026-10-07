// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.AlertEventDto;
import cloud.hyperfluid.models.ChannelBody;
import cloud.hyperfluid.models.NotificationChannelDto;
import cloud.hyperfluid.models.SetBindingsBody;
import cloud.hyperfluid.models.SetThresholdsBody;
import cloud.hyperfluid.models.SignalBindingsDto;
import cloud.hyperfluid.models.SignalThresholdsDto;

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

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public AlertingSettings(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/organizations/{organization_id}/alerting/bindings}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public List<SignalBindingsDto> listOrganizationAlertingBindings(final UUID organizationId) {
        return listOrganizationAlertingBindings(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/alerting/bindings}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<SignalBindingsDto> listOrganizationAlertingBindings(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeListOrganizationAlertingBindings(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<SignalBindingsDto>> exchangeListOrganizationAlertingBindings(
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
                        .addPathSegments("alerting/bindings")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<SignalBindingsDto>>() {});
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/alerting/bindings/{signal}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param signal the {@code signal} path parameter
     * @param setBindingsBody the request body
     */
    public void updateOrganizationAlertingBinding(
            final UUID organizationId, final String signal, final SetBindingsBody setBindingsBody) {
        updateOrganizationAlertingBinding(
                organizationId, signal, setBindingsBody, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/alerting/bindings/{signal}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param signal the {@code signal} path parameter
     * @param setBindingsBody the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void updateOrganizationAlertingBinding(
            final UUID organizationId,
            final String signal,
            final SetBindingsBody setBindingsBody,
            final RequestOptions requestOptions) {
        exchangeUpdateOrganizationAlertingBinding(
                        organizationId, signal, setBindingsBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeUpdateOrganizationAlertingBinding(
            final UUID organizationId,
            final String signal,
            final SetBindingsBody setBindingsBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(signal, "signal");
        Objects.requireNonNull(setBindingsBody, "body");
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
                        .addPathSegments("alerting/bindings")
                        .addPathSegment(Utils.pathSegment("signal", signal))
                        .build();
        return client.call("PUT", url)
                .json(setBindingsBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/alerting/channels}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public List<NotificationChannelDto> listOrganizationAlertingChannels(
            final UUID organizationId) {
        return listOrganizationAlertingChannels(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/alerting/channels}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<NotificationChannelDto> listOrganizationAlertingChannels(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeListOrganizationAlertingChannels(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<NotificationChannelDto>>
            exchangeListOrganizationAlertingChannels(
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
                        .addPathSegments("alerting/channels")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<NotificationChannelDto>>() {});
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/alerting/channels}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param channelBody the request body
     * @return the response body
     */
    public NotificationChannelDto createOrganizationAlertingChannel(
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
     * @return the response body
     */
    public NotificationChannelDto createOrganizationAlertingChannel(
            final UUID organizationId,
            final ChannelBody channelBody,
            final RequestOptions requestOptions) {
        return exchangeCreateOrganizationAlertingChannel(
                        organizationId, channelBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<NotificationChannelDto> exchangeCreateOrganizationAlertingChannel(
            final UUID organizationId,
            final ChannelBody channelBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(channelBody, "body");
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
                        .addPathSegments("alerting/channels")
                        .build();
        return client.call("POST", url)
                .json(channelBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "409")
                .options(requestOptions)
                .returning(NotificationChannelDto.class);
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param channelId the {@code channel_id} path parameter
     * @param channelBody the request body
     * @return the response body
     */
    public NotificationChannelDto updateOrganizationAlertingChannel(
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
     * @return the response body
     */
    public NotificationChannelDto updateOrganizationAlertingChannel(
            final UUID organizationId,
            final UUID channelId,
            final ChannelBody channelBody,
            final RequestOptions requestOptions) {
        return exchangeUpdateOrganizationAlertingChannel(
                        organizationId, channelId, channelBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<NotificationChannelDto> exchangeUpdateOrganizationAlertingChannel(
            final UUID organizationId,
            final UUID channelId,
            final ChannelBody channelBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(channelId, "channel_id");
        Objects.requireNonNull(channelBody, "body");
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
                        .addPathSegments("alerting/channels")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "channel_id",
                                        Utils.encodePathParam(
                                                "channel_id", channelId, "simple", false)))
                        .build();
        return client.call("PUT", url)
                .json(channelBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(NotificationChannelDto.class);
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param channelId the {@code channel_id} path parameter
     */
    public void deleteOrganizationAlertingChannel(final UUID organizationId, final UUID channelId) {
        deleteOrganizationAlertingChannel(organizationId, channelId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param channelId the {@code channel_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteOrganizationAlertingChannel(
            final UUID organizationId, final UUID channelId, final RequestOptions requestOptions) {
        exchangeDeleteOrganizationAlertingChannel(organizationId, channelId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteOrganizationAlertingChannel(
            final UUID organizationId, final UUID channelId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(channelId, "channel_id");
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
                        .addPathSegments("alerting/channels")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "channel_id",
                                        Utils.encodePathParam(
                                                "channel_id", channelId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}/test}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param channelId the {@code channel_id} path parameter
     */
    public void testOrganizationAlertingChannel(final UUID organizationId, final UUID channelId) {
        testOrganizationAlertingChannel(organizationId, channelId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}/test}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param channelId the {@code channel_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void testOrganizationAlertingChannel(
            final UUID organizationId, final UUID channelId, final RequestOptions requestOptions) {
        exchangeTestOrganizationAlertingChannel(organizationId, channelId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeTestOrganizationAlertingChannel(
            final UUID organizationId, final UUID channelId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(channelId, "channel_id");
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
                        .addPathSegments("alerting/channels")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "channel_id",
                                        Utils.encodePathParam(
                                                "channel_id", channelId, "simple", false)))
                        .addPathSegments("test")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403")
                .options(requestOptions)
                .returningNothing();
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
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<AlertEventDto>>() {});
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/alerting/thresholds}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public List<SignalThresholdsDto> listOrganizationAlertingThresholds(final UUID organizationId) {
        return listOrganizationAlertingThresholds(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/alerting/thresholds}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<SignalThresholdsDto> listOrganizationAlertingThresholds(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeListOrganizationAlertingThresholds(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<SignalThresholdsDto>>
            exchangeListOrganizationAlertingThresholds(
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
                        .addPathSegments("alerting/thresholds")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<SignalThresholdsDto>>() {});
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/alerting/thresholds/{signal}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param signal the {@code signal} path parameter
     * @param setThresholdsBody the request body
     * @return the response body
     */
    public SignalThresholdsDto updateOrganizationAlertingThreshold(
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
     * @return the response body
     */
    public SignalThresholdsDto updateOrganizationAlertingThreshold(
            final UUID organizationId,
            final String signal,
            final SetThresholdsBody setThresholdsBody,
            final RequestOptions requestOptions) {
        return exchangeUpdateOrganizationAlertingThreshold(
                        organizationId, signal, setThresholdsBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<SignalThresholdsDto> exchangeUpdateOrganizationAlertingThreshold(
            final UUID organizationId,
            final String signal,
            final SetThresholdsBody setThresholdsBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(signal, "signal");
        Objects.requireNonNull(setThresholdsBody, "body");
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
                        .addPathSegments("alerting/thresholds")
                        .addPathSegment(Utils.pathSegment("signal", signal))
                        .build();
        return client.call("PUT", url)
                .json(setThresholdsBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403")
                .options(requestOptions)
                .returning(SignalThresholdsDto.class);
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/alerting/thresholds/{signal}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param signal the {@code signal} path parameter
     * @return the response body
     */
    public SignalThresholdsDto deleteOrganizationAlertingThreshold(
            final UUID organizationId, final String signal) {
        return deleteOrganizationAlertingThreshold(organizationId, signal, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/alerting/thresholds/{signal}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param signal the {@code signal} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SignalThresholdsDto deleteOrganizationAlertingThreshold(
            final UUID organizationId, final String signal, final RequestOptions requestOptions) {
        return exchangeDeleteOrganizationAlertingThreshold(organizationId, signal, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<SignalThresholdsDto> exchangeDeleteOrganizationAlertingThreshold(
            final UUID organizationId, final String signal, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(signal, "signal");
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
                        .addPathSegments("alerting/thresholds")
                        .addPathSegment(Utils.pathSegment("signal", signal))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(SignalThresholdsDto.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/bindings}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<SignalBindingsDto>> listOrganizationAlertingBindings(
                final UUID organizationId) {
            return listOrganizationAlertingBindings(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/bindings}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<SignalBindingsDto>> listOrganizationAlertingBindings(
                final UUID organizationId, final RequestOptions requestOptions) {
            return AlertingSettings.this
                    .exchangeListOrganizationAlertingBindings(organizationId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/alerting/bindings/{signal}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param signal the {@code signal} path parameter
         * @param setBindingsBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateOrganizationAlertingBinding(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateOrganizationAlertingBinding(
                final UUID organizationId,
                final String signal,
                final SetBindingsBody setBindingsBody,
                final RequestOptions requestOptions) {
            return AlertingSettings.this
                    .exchangeUpdateOrganizationAlertingBinding(
                            organizationId, signal, setBindingsBody, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/channels}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<NotificationChannelDto>> listOrganizationAlertingChannels(
                final UUID organizationId) {
            return listOrganizationAlertingChannels(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/channels}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<NotificationChannelDto>> listOrganizationAlertingChannels(
                final UUID organizationId, final RequestOptions requestOptions) {
            return AlertingSettings.this
                    .exchangeListOrganizationAlertingChannels(organizationId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/alerting/channels}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param channelBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<NotificationChannelDto> createOrganizationAlertingChannel(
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
         * @return the status, headers and body
         */
        public ApiResponse<NotificationChannelDto> createOrganizationAlertingChannel(
                final UUID organizationId,
                final ChannelBody channelBody,
                final RequestOptions requestOptions) {
            return AlertingSettings.this
                    .exchangeCreateOrganizationAlertingChannel(
                            organizationId, channelBody, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param channelId the {@code channel_id} path parameter
         * @param channelBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<NotificationChannelDto> updateOrganizationAlertingChannel(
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
         * @return the status, headers and body
         */
        public ApiResponse<NotificationChannelDto> updateOrganizationAlertingChannel(
                final UUID organizationId,
                final UUID channelId,
                final ChannelBody channelBody,
                final RequestOptions requestOptions) {
            return AlertingSettings.this
                    .exchangeUpdateOrganizationAlertingChannel(
                            organizationId, channelId, channelBody, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param channelId the {@code channel_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationAlertingChannel(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationAlertingChannel(
                final UUID organizationId,
                final UUID channelId,
                final RequestOptions requestOptions) {
            return AlertingSettings.this
                    .exchangeDeleteOrganizationAlertingChannel(
                            organizationId, channelId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}/test}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param channelId the {@code channel_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> testOrganizationAlertingChannel(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> testOrganizationAlertingChannel(
                final UUID organizationId,
                final UUID channelId,
                final RequestOptions requestOptions) {
            return AlertingSettings.this
                    .exchangeTestOrganizationAlertingChannel(
                            organizationId, channelId, requestOptions)
                    .sendRaw();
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

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/thresholds}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<SignalThresholdsDto>> listOrganizationAlertingThresholds(
                final UUID organizationId) {
            return listOrganizationAlertingThresholds(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/thresholds}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<SignalThresholdsDto>> listOrganizationAlertingThresholds(
                final UUID organizationId, final RequestOptions requestOptions) {
            return AlertingSettings.this
                    .exchangeListOrganizationAlertingThresholds(organizationId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/alerting/thresholds/{signal}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param signal the {@code signal} path parameter
         * @param setThresholdsBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<SignalThresholdsDto> updateOrganizationAlertingThreshold(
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
         * @return the status, headers and body
         */
        public ApiResponse<SignalThresholdsDto> updateOrganizationAlertingThreshold(
                final UUID organizationId,
                final String signal,
                final SetThresholdsBody setThresholdsBody,
                final RequestOptions requestOptions) {
            return AlertingSettings.this
                    .exchangeUpdateOrganizationAlertingThreshold(
                            organizationId, signal, setThresholdsBody, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/alerting/thresholds/{signal}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param signal the {@code signal} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<SignalThresholdsDto> deleteOrganizationAlertingThreshold(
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
         * @return the status, headers and body
         */
        public ApiResponse<SignalThresholdsDto> deleteOrganizationAlertingThreshold(
                final UUID organizationId,
                final String signal,
                final RequestOptions requestOptions) {
            return AlertingSettings.this
                    .exchangeDeleteOrganizationAlertingThreshold(
                            organizationId, signal, requestOptions)
                    .sendRaw();
        }
    }
}
