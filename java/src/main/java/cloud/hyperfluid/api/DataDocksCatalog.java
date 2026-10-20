// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.TrinoMetadata;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code data_docks.catalog} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class DataDocksCatalog {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public DataDocksCatalog(HyperfluidHttpClient client) {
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
     * The part of the stored catalog the caller may see on the dock.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @return the response body
     */
    public TrinoMetadata retrieve(final UUID dataDockId) {
        return retrieve(dataDockId, RequestOptions.none());
    }

    /**
     * The part of the stored catalog the caller may see on the dock.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public TrinoMetadata retrieve(final UUID dataDockId, final RequestOptions requestOptions) {
        return exchangeRetrieve(dataDockId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<TrinoMetadata> exchangeRetrieve(
            final UUID dataDockId, final RequestOptions requestOptions) {
        Objects.requireNonNull(dataDockId, "data_dock_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/data-docks")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "data_dock_id",
                                        Utils.encodePathParam(
                                                "data_dock_id", dataDockId, "simple", false)))
                        .addPathSegments("catalog")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500", "503")
                .options(requestOptions)
                .returning(TrinoMetadata.class);
    }

    /**
     * {@code POST /api/v1/data-docks/{data_dock_id}/catalog/refresh}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     */
    public void refresh(final UUID dataDockId) {
        refresh(dataDockId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/data-docks/{data_dock_id}/catalog/refresh}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void refresh(final UUID dataDockId, final RequestOptions requestOptions) {
        exchangeRefresh(dataDockId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeRefresh(
            final UUID dataDockId, final RequestOptions requestOptions) {
        Objects.requireNonNull(dataDockId, "data_dock_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/data-docks")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "data_dock_id",
                                        Utils.encodePathParam(
                                                "data_dock_id", dataDockId, "simple", false)))
                        .addPathSegments("catalog/refresh")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The part of the stored catalog the caller may see on the dock.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<TrinoMetadata> retrieve(final UUID dataDockId) {
            return retrieve(dataDockId, RequestOptions.none());
        }

        /**
         * The part of the stored catalog the caller may see on the dock.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<TrinoMetadata> retrieve(
                final UUID dataDockId, final RequestOptions requestOptions) {
            return DataDocksCatalog.this.exchangeRetrieve(dataDockId, requestOptions).sendRaw();
        }

        /**
         * {@code POST /api/v1/data-docks/{data_dock_id}/catalog/refresh}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> refresh(final UUID dataDockId) {
            return refresh(dataDockId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/data-docks/{data_dock_id}/catalog/refresh}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> refresh(
                final UUID dataDockId, final RequestOptions requestOptions) {
            return DataDocksCatalog.this.exchangeRefresh(dataDockId, requestOptions).sendRaw();
        }
    }
}
