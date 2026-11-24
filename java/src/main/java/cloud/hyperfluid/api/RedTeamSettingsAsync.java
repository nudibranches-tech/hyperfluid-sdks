// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.RedTeamSettingsResponse;
import cloud.hyperfluid.models.UpdateRedTeamSettingsRequest;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code red_team.settings} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class RedTeamSettingsAsync {
    private final RedTeamSettings sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public RedTeamSettingsAsync(RedTeamSettings sync) {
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
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/settings}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<RedTeamSettingsResponse> list(
            final UUID organizationId, final UUID harborId) {
        return list(organizationId, harborId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/settings}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RedTeamSettingsResponse> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, harborId, requestOptions).sendAsync();
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/settings}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param updateRedTeamSettingsRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<RedTeamSettingsResponse> update(
            final UUID organizationId,
            final UUID harborId,
            final UpdateRedTeamSettingsRequest updateRedTeamSettingsRequest) {
        return update(
                organizationId, harborId, updateRedTeamSettingsRequest, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/settings}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param updateRedTeamSettingsRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RedTeamSettingsResponse> update(
            final UUID organizationId,
            final UUID harborId,
            final UpdateRedTeamSettingsRequest updateRedTeamSettingsRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(
                        organizationId, harborId, updateRedTeamSettingsRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/settings}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RedTeamSettingsResponse>> list(
                final UUID organizationId, final UUID harborId) {
            return list(organizationId, harborId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/settings}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RedTeamSettingsResponse>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, harborId, requestOptions).sendRawAsync();
        }

        /**
         * {@code PUT
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/settings}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param updateRedTeamSettingsRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RedTeamSettingsResponse>> update(
                final UUID organizationId,
                final UUID harborId,
                final UpdateRedTeamSettingsRequest updateRedTeamSettingsRequest) {
            return update(
                    organizationId, harborId, updateRedTeamSettingsRequest, RequestOptions.none());
        }

        /**
         * {@code PUT
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/settings}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param updateRedTeamSettingsRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RedTeamSettingsResponse>> update(
                final UUID organizationId,
                final UUID harborId,
                final UpdateRedTeamSettingsRequest updateRedTeamSettingsRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(
                            organizationId, harborId, updateRedTeamSettingsRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
