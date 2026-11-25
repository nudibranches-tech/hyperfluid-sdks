// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.ChannelBody;
import cloud.hyperfluid.models.NotificationChannelDto;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code alerting_settings.channels} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class AlertingSettingsChannels {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public AlertingSettingsChannels(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/organizations/{organization_id}/alerting/channels}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public List<NotificationChannelDto> list(final UUID organizationId) {
        return list(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/alerting/channels}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<NotificationChannelDto> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeList(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<NotificationChannelDto>> exchangeList(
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
    public NotificationChannelDto create(final UUID organizationId, final ChannelBody channelBody) {
        return create(organizationId, channelBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/alerting/channels}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param channelBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public NotificationChannelDto create(
            final UUID organizationId,
            final ChannelBody channelBody,
            final RequestOptions requestOptions) {
        return exchangeCreate(organizationId, channelBody, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<NotificationChannelDto> exchangeCreate(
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
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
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
    public NotificationChannelDto update(
            final UUID organizationId, final UUID channelId, final ChannelBody channelBody) {
        return update(organizationId, channelId, channelBody, RequestOptions.none());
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
    public NotificationChannelDto update(
            final UUID organizationId,
            final UUID channelId,
            final ChannelBody channelBody,
            final RequestOptions requestOptions) {
        return exchangeUpdate(organizationId, channelId, channelBody, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<NotificationChannelDto> exchangeUpdate(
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
    public void delete(final UUID organizationId, final UUID channelId) {
        delete(organizationId, channelId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param channelId the {@code channel_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(
            final UUID organizationId, final UUID channelId, final RequestOptions requestOptions) {
        exchangeDelete(organizationId, channelId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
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
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}/test}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param channelId the {@code channel_id} path parameter
     */
    public void test(final UUID organizationId, final UUID channelId) {
        test(organizationId, channelId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}/test}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param channelId the {@code channel_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void test(
            final UUID organizationId, final UUID channelId, final RequestOptions requestOptions) {
        exchangeTest(organizationId, channelId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeTest(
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

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/channels}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<NotificationChannelDto>> list(final UUID organizationId) {
            return list(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/channels}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<NotificationChannelDto>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return AlertingSettingsChannels.this
                    .exchangeList(organizationId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/alerting/channels}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param channelBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<NotificationChannelDto> create(
                final UUID organizationId, final ChannelBody channelBody) {
            return create(organizationId, channelBody, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/alerting/channels}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param channelBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<NotificationChannelDto> create(
                final UUID organizationId,
                final ChannelBody channelBody,
                final RequestOptions requestOptions) {
            return AlertingSettingsChannels.this
                    .exchangeCreate(organizationId, channelBody, requestOptions)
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
        public ApiResponse<NotificationChannelDto> update(
                final UUID organizationId, final UUID channelId, final ChannelBody channelBody) {
            return update(organizationId, channelId, channelBody, RequestOptions.none());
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
        public ApiResponse<NotificationChannelDto> update(
                final UUID organizationId,
                final UUID channelId,
                final ChannelBody channelBody,
                final RequestOptions requestOptions) {
            return AlertingSettingsChannels.this
                    .exchangeUpdate(organizationId, channelId, channelBody, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param channelId the {@code channel_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(final UUID organizationId, final UUID channelId) {
            return delete(organizationId, channelId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param channelId the {@code channel_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId,
                final UUID channelId,
                final RequestOptions requestOptions) {
            return AlertingSettingsChannels.this
                    .exchangeDelete(organizationId, channelId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}/test}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param channelId the {@code channel_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> test(final UUID organizationId, final UUID channelId) {
            return test(organizationId, channelId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}/test}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param channelId the {@code channel_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> test(
                final UUID organizationId,
                final UUID channelId,
                final RequestOptions requestOptions) {
            return AlertingSettingsChannels.this
                    .exchangeTest(organizationId, channelId, requestOptions)
                    .sendRaw();
        }
    }
}
