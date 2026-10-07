// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.DevWorkstationEgressFlowsResponse;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code dev_workstations_egress_flows} operations, blocking. {@link #withRawResponse()} has
 * the same methods returning the status and headers along with the body.
 */
public final class DevWorkstationsEgressFlows {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public DevWorkstationsEgressFlows(HyperfluidHttpClient client) {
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
     * {@code GET /api/dev/workstations/{id}/egress/flows}.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public DevWorkstationEgressFlowsResponse listDevWorkstationEgressFlows(final UUID id) {
        return listDevWorkstationEgressFlows(
                id,
                DevWorkstationsEgressFlowsListDevWorkstationEgressFlowsOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/egress/flows}.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public DevWorkstationEgressFlowsResponse listDevWorkstationEgressFlows(
            final UUID id,
            final DevWorkstationsEgressFlowsListDevWorkstationEgressFlowsOptions options) {
        return listDevWorkstationEgressFlows(id, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/egress/flows}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public DevWorkstationEgressFlowsResponse listDevWorkstationEgressFlows(
            final UUID id, final RequestOptions requestOptions) {
        return listDevWorkstationEgressFlows(
                id,
                DevWorkstationsEgressFlowsListDevWorkstationEgressFlowsOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET /api/dev/workstations/{id}/egress/flows}.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public DevWorkstationEgressFlowsResponse listDevWorkstationEgressFlows(
            final UUID id,
            final DevWorkstationsEgressFlowsListDevWorkstationEgressFlowsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListDevWorkstationEgressFlows(id, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<DevWorkstationEgressFlowsResponse>
            exchangeListDevWorkstationEgressFlows(
                    final UUID id,
                    final DevWorkstationsEgressFlowsListDevWorkstationEgressFlowsOptions options,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("egress/flows");
        Long value1 = options.sinceSecs().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("since_secs", Utils.serializeQueryParam(value1));
        }
        String value2 = options.verdict().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("verdict", value2);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returning(DevWorkstationEgressFlowsResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/dev/workstations/{id}/egress/flows}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<DevWorkstationEgressFlowsResponse> listDevWorkstationEgressFlows(
                final UUID id) {
            return listDevWorkstationEgressFlows(
                    id,
                    DevWorkstationsEgressFlowsListDevWorkstationEgressFlowsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/egress/flows}.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<DevWorkstationEgressFlowsResponse> listDevWorkstationEgressFlows(
                final UUID id,
                final DevWorkstationsEgressFlowsListDevWorkstationEgressFlowsOptions options) {
            return listDevWorkstationEgressFlows(id, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/egress/flows}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<DevWorkstationEgressFlowsResponse> listDevWorkstationEgressFlows(
                final UUID id, final RequestOptions requestOptions) {
            return listDevWorkstationEgressFlows(
                    id,
                    DevWorkstationsEgressFlowsListDevWorkstationEgressFlowsOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET /api/dev/workstations/{id}/egress/flows}.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<DevWorkstationEgressFlowsResponse> listDevWorkstationEgressFlows(
                final UUID id,
                final DevWorkstationsEgressFlowsListDevWorkstationEgressFlowsOptions options,
                final RequestOptions requestOptions) {
            return DevWorkstationsEgressFlows.this
                    .exchangeListDevWorkstationEgressFlows(id, options, requestOptions)
                    .sendRaw();
        }
    }
}
