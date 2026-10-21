// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.SetBindingsBody;
import cloud.hyperfluid.models.SignalBindingsDto;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code alerting_settings.bindings} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class AlertingSettingsBindings {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public AlertingSettingsBindings(HyperfluidHttpClient client) {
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
    public List<SignalBindingsDto> list(final UUID organizationId) {
        return list(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/alerting/bindings}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<SignalBindingsDto> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeList(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<SignalBindingsDto>> exchangeList(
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
    public void update(
            final UUID organizationId, final String signal, final SetBindingsBody setBindingsBody) {
        update(organizationId, signal, setBindingsBody, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/organizations/{organization_id}/alerting/bindings/{signal}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param signal the {@code signal} path parameter
     * @param setBindingsBody the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void update(
            final UUID organizationId,
            final String signal,
            final SetBindingsBody setBindingsBody,
            final RequestOptions requestOptions) {
        exchangeUpdate(organizationId, signal, setBindingsBody, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeUpdate(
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

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/bindings}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<SignalBindingsDto>> list(final UUID organizationId) {
            return list(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/alerting/bindings}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<SignalBindingsDto>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return AlertingSettingsBindings.this
                    .exchangeList(organizationId, requestOptions)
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
        public ApiResponse<Void> update(
                final UUID organizationId,
                final String signal,
                final SetBindingsBody setBindingsBody) {
            return update(organizationId, signal, setBindingsBody, RequestOptions.none());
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
        public ApiResponse<Void> update(
                final UUID organizationId,
                final String signal,
                final SetBindingsBody setBindingsBody,
                final RequestOptions requestOptions) {
            return AlertingSettingsBindings.this
                    .exchangeUpdate(organizationId, signal, setBindingsBody, requestOptions)
                    .sendRaw();
        }
    }
}
