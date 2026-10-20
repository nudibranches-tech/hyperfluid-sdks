// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ChannelBody;
import cloud.hyperfluid.models.NotificationChannelDto;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code alerting_settings.channels} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class AlertingSettingsChannelsAsync {
    private final AlertingSettingsChannels sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public AlertingSettingsChannelsAsync(AlertingSettingsChannels sync) {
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
     * {@code GET /api/v1/organizations/{organization_id}/alerting/channels}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<NotificationChannelDto>> list(final UUID organizationId) {
        return list(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/alerting/channels}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<NotificationChannelDto>> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/alerting/channels}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param channelBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<NotificationChannelDto> create(
            final UUID organizationId, final ChannelBody channelBody) {
        return create(organizationId, channelBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/alerting/channels}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param channelBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<NotificationChannelDto> create(
            final UUID organizationId,
            final ChannelBody channelBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(organizationId, channelBody, requestOptions).sendAsync();
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param channelId the {@code channel_id} path parameter
     * @param channelBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<NotificationChannelDto> update(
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
     * @return the response body, once received
     */
    public CompletableFuture<NotificationChannelDto> update(
            final UUID organizationId,
            final UUID channelId,
            final ChannelBody channelBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(organizationId, channelId, channelBody, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param channelId the {@code channel_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(final UUID organizationId, final UUID channelId) {
        return delete(organizationId, channelId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param channelId the {@code channel_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId, final UUID channelId, final RequestOptions requestOptions) {
        return sync.exchangeDelete(organizationId, channelId, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}/test}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param channelId the {@code channel_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> test(final UUID organizationId, final UUID channelId) {
        return test(organizationId, channelId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}/test}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param channelId the {@code channel_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> test(
            final UUID organizationId, final UUID channelId, final RequestOptions requestOptions) {
        return sync.exchangeTest(organizationId, channelId, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/channels}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<NotificationChannelDto>>> list(
                final UUID organizationId) {
            return list(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/channels}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<NotificationChannelDto>>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/alerting/channels}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param channelBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<NotificationChannelDto>> create(
                final UUID organizationId, final ChannelBody channelBody) {
            return create(organizationId, channelBody, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/alerting/channels}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param channelBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<NotificationChannelDto>> create(
                final UUID organizationId,
                final ChannelBody channelBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(organizationId, channelBody, requestOptions).sendRawAsync();
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param channelId the {@code channel_id} path parameter
         * @param channelBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<NotificationChannelDto>> update(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<NotificationChannelDto>> update(
                final UUID organizationId,
                final UUID channelId,
                final ChannelBody channelBody,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(organizationId, channelId, channelBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param channelId the {@code channel_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId, final UUID channelId) {
            return delete(organizationId, channelId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param channelId the {@code channel_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId,
                final UUID channelId,
                final RequestOptions requestOptions) {
            return sync.exchangeDelete(organizationId, channelId, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}/test}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param channelId the {@code channel_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> test(
                final UUID organizationId, final UUID channelId) {
            return test(organizationId, channelId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}/test}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param channelId the {@code channel_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> test(
                final UUID organizationId,
                final UUID channelId,
                final RequestOptions requestOptions) {
            return sync.exchangeTest(organizationId, channelId, requestOptions).sendRawAsync();
        }
    }
}
