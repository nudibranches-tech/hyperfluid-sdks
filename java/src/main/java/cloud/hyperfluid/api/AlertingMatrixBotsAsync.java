// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.MatrixBotBody;
import cloud.hyperfluid.models.MatrixBotDto;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code alerting_matrix_bots} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class AlertingMatrixBotsAsync {
    private final AlertingMatrixBots sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public AlertingMatrixBotsAsync(AlertingMatrixBots sync) {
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
     * {@code GET /api/v1/organizations/{organization_id}/alerting/matrix-bots}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<MatrixBotDto>> listOrganizationAlertingMatrixBots(
            final UUID organizationId) {
        return listOrganizationAlertingMatrixBots(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/alerting/matrix-bots}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<MatrixBotDto>> listOrganizationAlertingMatrixBots(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeListOrganizationAlertingMatrixBots(organizationId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/alerting/matrix-bots}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param matrixBotBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<MatrixBotDto> createOrganizationAlertingMatrixBot(
            final UUID organizationId, final MatrixBotBody matrixBotBody) {
        return createOrganizationAlertingMatrixBot(
                organizationId, matrixBotBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/alerting/matrix-bots}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param matrixBotBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<MatrixBotDto> createOrganizationAlertingMatrixBot(
            final UUID organizationId,
            final MatrixBotBody matrixBotBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateOrganizationAlertingMatrixBot(
                        organizationId, matrixBotBody, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param botId the {@code bot_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<MatrixBotDto> retrieveOrganizationAlertingMatrixBot(
            final UUID organizationId, final UUID botId) {
        return retrieveOrganizationAlertingMatrixBot(organizationId, botId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param botId the {@code bot_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<MatrixBotDto> retrieveOrganizationAlertingMatrixBot(
            final UUID organizationId, final UUID botId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveOrganizationAlertingMatrixBot(
                        organizationId, botId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param botId the {@code bot_id} path parameter
     * @param matrixBotBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<MatrixBotDto> updateOrganizationAlertingMatrixBot(
            final UUID organizationId, final UUID botId, final MatrixBotBody matrixBotBody) {
        return updateOrganizationAlertingMatrixBot(
                organizationId, botId, matrixBotBody, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param botId the {@code bot_id} path parameter
     * @param matrixBotBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<MatrixBotDto> updateOrganizationAlertingMatrixBot(
            final UUID organizationId,
            final UUID botId,
            final MatrixBotBody matrixBotBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateOrganizationAlertingMatrixBot(
                        organizationId, botId, matrixBotBody, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param botId the {@code bot_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationAlertingMatrixBot(
            final UUID organizationId, final UUID botId) {
        return deleteOrganizationAlertingMatrixBot(organizationId, botId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param botId the {@code bot_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteOrganizationAlertingMatrixBot(
            final UUID organizationId, final UUID botId, final RequestOptions requestOptions) {
        return sync.exchangeDeleteOrganizationAlertingMatrixBot(
                        organizationId, botId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}/relogin}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param botId the {@code bot_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<MatrixBotDto> reloginOrganizationAlertingMatrixBot(
            final UUID organizationId, final UUID botId) {
        return reloginOrganizationAlertingMatrixBot(organizationId, botId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}/relogin}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param botId the {@code bot_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<MatrixBotDto> reloginOrganizationAlertingMatrixBot(
            final UUID organizationId, final UUID botId, final RequestOptions requestOptions) {
        return sync.exchangeReloginOrganizationAlertingMatrixBot(
                        organizationId, botId, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/matrix-bots}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<MatrixBotDto>>>
                listOrganizationAlertingMatrixBots(final UUID organizationId) {
            return listOrganizationAlertingMatrixBots(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/matrix-bots}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<MatrixBotDto>>>
                listOrganizationAlertingMatrixBots(
                        final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeListOrganizationAlertingMatrixBots(organizationId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/alerting/matrix-bots}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param matrixBotBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<MatrixBotDto>> createOrganizationAlertingMatrixBot(
                final UUID organizationId, final MatrixBotBody matrixBotBody) {
            return createOrganizationAlertingMatrixBot(
                    organizationId, matrixBotBody, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/alerting/matrix-bots}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param matrixBotBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<MatrixBotDto>> createOrganizationAlertingMatrixBot(
                final UUID organizationId,
                final MatrixBotBody matrixBotBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateOrganizationAlertingMatrixBot(
                            organizationId, matrixBotBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param botId the {@code bot_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<MatrixBotDto>> retrieveOrganizationAlertingMatrixBot(
                final UUID organizationId, final UUID botId) {
            return retrieveOrganizationAlertingMatrixBot(
                    organizationId, botId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param botId the {@code bot_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<MatrixBotDto>> retrieveOrganizationAlertingMatrixBot(
                final UUID organizationId, final UUID botId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveOrganizationAlertingMatrixBot(
                            organizationId, botId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param botId the {@code bot_id} path parameter
         * @param matrixBotBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<MatrixBotDto>> updateOrganizationAlertingMatrixBot(
                final UUID organizationId, final UUID botId, final MatrixBotBody matrixBotBody) {
            return updateOrganizationAlertingMatrixBot(
                    organizationId, botId, matrixBotBody, RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param botId the {@code bot_id} path parameter
         * @param matrixBotBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<MatrixBotDto>> updateOrganizationAlertingMatrixBot(
                final UUID organizationId,
                final UUID botId,
                final MatrixBotBody matrixBotBody,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateOrganizationAlertingMatrixBot(
                            organizationId, botId, matrixBotBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param botId the {@code bot_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationAlertingMatrixBot(
                final UUID organizationId, final UUID botId) {
            return deleteOrganizationAlertingMatrixBot(
                    organizationId, botId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param botId the {@code bot_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteOrganizationAlertingMatrixBot(
                final UUID organizationId, final UUID botId, final RequestOptions requestOptions) {
            return sync.exchangeDeleteOrganizationAlertingMatrixBot(
                            organizationId, botId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}/relogin}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param botId the {@code bot_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<MatrixBotDto>> reloginOrganizationAlertingMatrixBot(
                final UUID organizationId, final UUID botId) {
            return reloginOrganizationAlertingMatrixBot(
                    organizationId, botId, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}/relogin}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param botId the {@code bot_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<MatrixBotDto>> reloginOrganizationAlertingMatrixBot(
                final UUID organizationId, final UUID botId, final RequestOptions requestOptions) {
            return sync.exchangeReloginOrganizationAlertingMatrixBot(
                            organizationId, botId, requestOptions)
                    .sendRawAsync();
        }
    }
}
