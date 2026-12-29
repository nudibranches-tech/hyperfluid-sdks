// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.IcebergHealthScan;
import cloud.hyperfluid.models.StartHealthScanResponse;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * The {@code iceberg_health.scan} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class IcebergHealthScanApi {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public IcebergHealthScanApi(HyperfluidHttpClient client) {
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
     * Measure every table in the catalog, now.
     *
     * <p>Returns as soon as the scan is recorded: a catalog of a few thousand tables takes minutes.
     * Poll <code>GET …/health/scan</code> for progress.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @return the response body
     */
    public StartHealthScanResponse create(final UUID dataContainerId) {
        return create(dataContainerId, RequestOptions.none());
    }

    /**
     * Measure every table in the catalog, now.
     *
     * <p>Returns as soon as the scan is recorded: a catalog of a few thousand tables takes minutes.
     * Poll <code>GET …/health/scan</code> for progress.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public StartHealthScanResponse create(
            final UUID dataContainerId, final RequestOptions requestOptions) {
        return exchangeCreate(dataContainerId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<StartHealthScanResponse> exchangeCreate(
            final UUID dataContainerId, final RequestOptions requestOptions) {
        Objects.requireNonNull(dataContainerId, "data_container_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/data-containers")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "data_container_id",
                                        Utils.encodePathParam(
                                                "data_container_id",
                                                dataContainerId,
                                                "simple",
                                                false)))
                        .addPathSegments("health/scan")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(StartHealthScanResponse.class);
    }

    /**
     * The catalog's most recent sweep, running or finished.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @return the response body, empty when the response has none
     */
    public Optional<IcebergHealthScan> retrieveLatest(final UUID dataContainerId) {
        return retrieveLatest(dataContainerId, RequestOptions.none());
    }

    /**
     * The catalog's most recent sweep, running or finished.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, empty when the response has none
     */
    public Optional<IcebergHealthScan> retrieveLatest(
            final UUID dataContainerId, final RequestOptions requestOptions) {
        return exchangeRetrieveLatest(dataContainerId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Optional<IcebergHealthScan>> exchangeRetrieveLatest(
            final UUID dataContainerId, final RequestOptions requestOptions) {
        Objects.requireNonNull(dataContainerId, "data_container_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/data-containers")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "data_container_id",
                                        Utils.encodePathParam(
                                                "data_container_id",
                                                dataContainerId,
                                                "simple",
                                                false)))
                        .addPathSegments("health/scan/latest")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningOptional(IcebergHealthScan.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Measure every table in the catalog, now.
         *
         * <p>Returns as soon as the scan is recorded: a catalog of a few thousand tables takes
         * minutes. Poll <code>GET …/health/scan</code> for progress.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<StartHealthScanResponse> create(final UUID dataContainerId) {
            return create(dataContainerId, RequestOptions.none());
        }

        /**
         * Measure every table in the catalog, now.
         *
         * <p>Returns as soon as the scan is recorded: a catalog of a few thousand tables takes
         * minutes. Poll <code>GET …/health/scan</code> for progress.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<StartHealthScanResponse> create(
                final UUID dataContainerId, final RequestOptions requestOptions) {
            return IcebergHealthScanApi.this
                    .exchangeCreate(dataContainerId, requestOptions)
                    .sendRaw();
        }

        /**
         * The catalog's most recent sweep, running or finished.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Optional<IcebergHealthScan>> retrieveLatest(final UUID dataContainerId) {
            return retrieveLatest(dataContainerId, RequestOptions.none());
        }

        /**
         * The catalog's most recent sweep, running or finished.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Optional<IcebergHealthScan>> retrieveLatest(
                final UUID dataContainerId, final RequestOptions requestOptions) {
            return IcebergHealthScanApi.this
                    .exchangeRetrieveLatest(dataContainerId, requestOptions)
                    .sendRaw();
        }
    }
}
