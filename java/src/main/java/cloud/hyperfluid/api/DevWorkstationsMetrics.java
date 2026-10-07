// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.DevWorkstationMetrics;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code dev_workstations_metrics} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class DevWorkstationsMetrics {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public DevWorkstationsMetrics(HyperfluidHttpClient client) {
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
     * {@code GET /api/dev/workstations/{id}/metrics}.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public DevWorkstationMetrics listDevWorkstationMetrics(final UUID id) {
        return listDevWorkstationMetrics(id, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/metrics}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public DevWorkstationMetrics listDevWorkstationMetrics(
            final UUID id, final RequestOptions requestOptions) {
        return exchangeListDevWorkstationMetrics(id, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<DevWorkstationMetrics> exchangeListDevWorkstationMetrics(
            final UUID id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("metrics")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(DevWorkstationMetrics.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/dev/workstations/{id}/metrics}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<DevWorkstationMetrics> listDevWorkstationMetrics(final UUID id) {
            return listDevWorkstationMetrics(id, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/metrics}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<DevWorkstationMetrics> listDevWorkstationMetrics(
                final UUID id, final RequestOptions requestOptions) {
            return DevWorkstationsMetrics.this
                    .exchangeListDevWorkstationMetrics(id, requestOptions)
                    .sendRaw();
        }
    }
}
