// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.SetThresholdsBody;
import cloud.hyperfluid.models.SignalThresholdsDto;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code alerting_settings.thresholds} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class AlertingSettingsThresholds {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public AlertingSettingsThresholds(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/organizations/{organization_id}/alerting/thresholds}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public List<SignalThresholdsDto> list(final UUID organizationId) {
        return list(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/alerting/thresholds}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<SignalThresholdsDto> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeList(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<SignalThresholdsDto>> exchangeList(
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
    public SignalThresholdsDto update(
            final UUID organizationId,
            final String signal,
            final SetThresholdsBody setThresholdsBody) {
        return update(organizationId, signal, setThresholdsBody, RequestOptions.none());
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
    public SignalThresholdsDto update(
            final UUID organizationId,
            final String signal,
            final SetThresholdsBody setThresholdsBody,
            final RequestOptions requestOptions) {
        return exchangeUpdate(organizationId, signal, setThresholdsBody, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<SignalThresholdsDto> exchangeUpdate(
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
    public SignalThresholdsDto delete(final UUID organizationId, final String signal) {
        return delete(organizationId, signal, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/alerting/thresholds/{signal}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param signal the {@code signal} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SignalThresholdsDto delete(
            final UUID organizationId, final String signal, final RequestOptions requestOptions) {
        return exchangeDelete(organizationId, signal, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<SignalThresholdsDto> exchangeDelete(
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
         * {@code GET /api/v1/organizations/{organization_id}/alerting/thresholds}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<SignalThresholdsDto>> list(final UUID organizationId) {
            return list(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/thresholds}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<SignalThresholdsDto>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return AlertingSettingsThresholds.this
                    .exchangeList(organizationId, requestOptions)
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
        public ApiResponse<SignalThresholdsDto> update(
                final UUID organizationId,
                final String signal,
                final SetThresholdsBody setThresholdsBody) {
            return update(organizationId, signal, setThresholdsBody, RequestOptions.none());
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
        public ApiResponse<SignalThresholdsDto> update(
                final UUID organizationId,
                final String signal,
                final SetThresholdsBody setThresholdsBody,
                final RequestOptions requestOptions) {
            return AlertingSettingsThresholds.this
                    .exchangeUpdate(organizationId, signal, setThresholdsBody, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/alerting/thresholds/{signal}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param signal the {@code signal} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<SignalThresholdsDto> delete(
                final UUID organizationId, final String signal) {
            return delete(organizationId, signal, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/alerting/thresholds/{signal}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param signal the {@code signal} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SignalThresholdsDto> delete(
                final UUID organizationId,
                final String signal,
                final RequestOptions requestOptions) {
            return AlertingSettingsThresholds.this
                    .exchangeDelete(organizationId, signal, requestOptions)
                    .sendRaw();
        }
    }
}
