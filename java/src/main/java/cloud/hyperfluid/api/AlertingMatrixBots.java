// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.MatrixBotBody;
import cloud.hyperfluid.models.MatrixBotDto;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code alerting_matrix_bots} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class AlertingMatrixBots {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public AlertingMatrixBots(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/organizations/{organization_id}/alerting/matrix-bots}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public List<MatrixBotDto> listOrganizationAlertingMatrixBots(final UUID organizationId) {
        return listOrganizationAlertingMatrixBots(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/alerting/matrix-bots}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<MatrixBotDto> listOrganizationAlertingMatrixBots(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeListOrganizationAlertingMatrixBots(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<MatrixBotDto>> exchangeListOrganizationAlertingMatrixBots(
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
                        .addPathSegments("alerting/matrix-bots")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<MatrixBotDto>>() {});
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/alerting/matrix-bots}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param matrixBotBody the request body
     * @return the response body
     */
    public MatrixBotDto createOrganizationAlertingMatrixBot(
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
     * @return the response body
     */
    public MatrixBotDto createOrganizationAlertingMatrixBot(
            final UUID organizationId,
            final MatrixBotBody matrixBotBody,
            final RequestOptions requestOptions) {
        return exchangeCreateOrganizationAlertingMatrixBot(
                        organizationId, matrixBotBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<MatrixBotDto> exchangeCreateOrganizationAlertingMatrixBot(
            final UUID organizationId,
            final MatrixBotBody matrixBotBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(matrixBotBody, "body");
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
                        .addPathSegments("alerting/matrix-bots")
                        .build();
        return client.call("POST", url)
                .json(matrixBotBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returning(MatrixBotDto.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param botId the {@code bot_id} path parameter
     * @return the response body
     */
    public MatrixBotDto retrieveOrganizationAlertingMatrixBot(
            final UUID organizationId, final UUID botId) {
        return retrieveOrganizationAlertingMatrixBot(organizationId, botId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param botId the {@code bot_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public MatrixBotDto retrieveOrganizationAlertingMatrixBot(
            final UUID organizationId, final UUID botId, final RequestOptions requestOptions) {
        return exchangeRetrieveOrganizationAlertingMatrixBot(organizationId, botId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<MatrixBotDto> exchangeRetrieveOrganizationAlertingMatrixBot(
            final UUID organizationId, final UUID botId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(botId, "bot_id");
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
                        .addPathSegments("alerting/matrix-bots")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "bot_id",
                                        Utils.encodePathParam("bot_id", botId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(MatrixBotDto.class);
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param botId the {@code bot_id} path parameter
     * @param matrixBotBody the request body
     * @return the response body
     */
    public MatrixBotDto updateOrganizationAlertingMatrixBot(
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
     * @return the response body
     */
    public MatrixBotDto updateOrganizationAlertingMatrixBot(
            final UUID organizationId,
            final UUID botId,
            final MatrixBotBody matrixBotBody,
            final RequestOptions requestOptions) {
        return exchangeUpdateOrganizationAlertingMatrixBot(
                        organizationId, botId, matrixBotBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<MatrixBotDto> exchangeUpdateOrganizationAlertingMatrixBot(
            final UUID organizationId,
            final UUID botId,
            final MatrixBotBody matrixBotBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(botId, "bot_id");
        Objects.requireNonNull(matrixBotBody, "body");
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
                        .addPathSegments("alerting/matrix-bots")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "bot_id",
                                        Utils.encodePathParam("bot_id", botId, "simple", false)))
                        .build();
        return client.call("PUT", url)
                .json(matrixBotBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(MatrixBotDto.class);
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param botId the {@code bot_id} path parameter
     */
    public void deleteOrganizationAlertingMatrixBot(final UUID organizationId, final UUID botId) {
        deleteOrganizationAlertingMatrixBot(organizationId, botId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param botId the {@code bot_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteOrganizationAlertingMatrixBot(
            final UUID organizationId, final UUID botId, final RequestOptions requestOptions) {
        exchangeDeleteOrganizationAlertingMatrixBot(organizationId, botId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteOrganizationAlertingMatrixBot(
            final UUID organizationId, final UUID botId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(botId, "bot_id");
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
                        .addPathSegments("alerting/matrix-bots")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "bot_id",
                                        Utils.encodePathParam("bot_id", botId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}/relogin}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param botId the {@code bot_id} path parameter
     * @return the response body
     */
    public MatrixBotDto reloginOrganizationAlertingMatrixBot(
            final UUID organizationId, final UUID botId) {
        return reloginOrganizationAlertingMatrixBot(organizationId, botId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}/relogin}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param botId the {@code bot_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public MatrixBotDto reloginOrganizationAlertingMatrixBot(
            final UUID organizationId, final UUID botId, final RequestOptions requestOptions) {
        return exchangeReloginOrganizationAlertingMatrixBot(organizationId, botId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<MatrixBotDto> exchangeReloginOrganizationAlertingMatrixBot(
            final UUID organizationId, final UUID botId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(botId, "bot_id");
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
                        .addPathSegments("alerting/matrix-bots")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "bot_id",
                                        Utils.encodePathParam("bot_id", botId, "simple", false)))
                        .addPathSegments("relogin")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(MatrixBotDto.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/matrix-bots}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<MatrixBotDto>> listOrganizationAlertingMatrixBots(
                final UUID organizationId) {
            return listOrganizationAlertingMatrixBots(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/matrix-bots}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<MatrixBotDto>> listOrganizationAlertingMatrixBots(
                final UUID organizationId, final RequestOptions requestOptions) {
            return AlertingMatrixBots.this
                    .exchangeListOrganizationAlertingMatrixBots(organizationId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/alerting/matrix-bots}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param matrixBotBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<MatrixBotDto> createOrganizationAlertingMatrixBot(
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
         * @return the status, headers and body
         */
        public ApiResponse<MatrixBotDto> createOrganizationAlertingMatrixBot(
                final UUID organizationId,
                final MatrixBotBody matrixBotBody,
                final RequestOptions requestOptions) {
            return AlertingMatrixBots.this
                    .exchangeCreateOrganizationAlertingMatrixBot(
                            organizationId, matrixBotBody, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param botId the {@code bot_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<MatrixBotDto> retrieveOrganizationAlertingMatrixBot(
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
         * @return the status, headers and body
         */
        public ApiResponse<MatrixBotDto> retrieveOrganizationAlertingMatrixBot(
                final UUID organizationId, final UUID botId, final RequestOptions requestOptions) {
            return AlertingMatrixBots.this
                    .exchangeRetrieveOrganizationAlertingMatrixBot(
                            organizationId, botId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PUT /api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param botId the {@code bot_id} path parameter
         * @param matrixBotBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<MatrixBotDto> updateOrganizationAlertingMatrixBot(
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
         * @return the status, headers and body
         */
        public ApiResponse<MatrixBotDto> updateOrganizationAlertingMatrixBot(
                final UUID organizationId,
                final UUID botId,
                final MatrixBotBody matrixBotBody,
                final RequestOptions requestOptions) {
            return AlertingMatrixBots.this
                    .exchangeUpdateOrganizationAlertingMatrixBot(
                            organizationId, botId, matrixBotBody, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param botId the {@code bot_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationAlertingMatrixBot(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteOrganizationAlertingMatrixBot(
                final UUID organizationId, final UUID botId, final RequestOptions requestOptions) {
            return AlertingMatrixBots.this
                    .exchangeDeleteOrganizationAlertingMatrixBot(
                            organizationId, botId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}/relogin}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param botId the {@code bot_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<MatrixBotDto> reloginOrganizationAlertingMatrixBot(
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
         * @return the status, headers and body
         */
        public ApiResponse<MatrixBotDto> reloginOrganizationAlertingMatrixBot(
                final UUID organizationId, final UUID botId, final RequestOptions requestOptions) {
            return AlertingMatrixBots.this
                    .exchangeReloginOrganizationAlertingMatrixBot(
                            organizationId, botId, requestOptions)
                    .sendRaw();
        }
    }
}
