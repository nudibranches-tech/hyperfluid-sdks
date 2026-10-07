// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.PreviewPortsResponse;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code dev_workstations_preview_ports} operations, blocking. {@link #withRawResponse()} has
 * the same methods returning the status and headers along with the body.
 */
public final class DevWorkstationsPreviewPorts {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public DevWorkstationsPreviewPorts(HyperfluidHttpClient client) {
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
     * {@code GET /api/dev/workstations/{id}/ports}.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public PreviewPortsResponse listDevWorkstationPorts(final UUID id) {
        return listDevWorkstationPorts(id, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/ports}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public PreviewPortsResponse listDevWorkstationPorts(
            final UUID id, final RequestOptions requestOptions) {
        return exchangeListDevWorkstationPorts(id, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<PreviewPortsResponse> exchangeListDevWorkstationPorts(
            final UUID id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("ports")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(PreviewPortsResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/dev/workstations/{id}/ports}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<PreviewPortsResponse> listDevWorkstationPorts(final UUID id) {
            return listDevWorkstationPorts(id, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/ports}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<PreviewPortsResponse> listDevWorkstationPorts(
                final UUID id, final RequestOptions requestOptions) {
            return DevWorkstationsPreviewPorts.this
                    .exchangeListDevWorkstationPorts(id, requestOptions)
                    .sendRaw();
        }
    }
}
