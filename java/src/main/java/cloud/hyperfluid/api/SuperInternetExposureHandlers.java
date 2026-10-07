// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.DataDockInternetExposureResponse;
import cloud.hyperfluid.models.UpdateDataDockInternetExposureRequestBody;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code super_internet_exposure_handlers} operations, blocking. {@link #withRawResponse()} has
 * the same methods returning the status and headers along with the body.
 */
public final class SuperInternetExposureHandlers {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public SuperInternetExposureHandlers(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/data-docks/{data_dock_id}/internet-exposure}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @return the response body
     */
    public DataDockInternetExposureResponse retrieveDataDockInternetExposure(
            final UUID dataDockId) {
        return retrieveDataDockInternetExposure(dataDockId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/data-docks/{data_dock_id}/internet-exposure}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public DataDockInternetExposureResponse retrieveDataDockInternetExposure(
            final UUID dataDockId, final RequestOptions requestOptions) {
        return exchangeRetrieveDataDockInternetExposure(dataDockId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<DataDockInternetExposureResponse>
            exchangeRetrieveDataDockInternetExposure(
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
                        .addPathSegments("internet-exposure")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(DataDockInternetExposureResponse.class);
    }

    /**
     * {@code PUT /api/v1/data-docks/{data_dock_id}/internet-exposure}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param updateDataDockInternetExposureRequestBody the request body
     */
    public void updateDataDockInternetExposure(
            final UUID dataDockId,
            final UpdateDataDockInternetExposureRequestBody
                    updateDataDockInternetExposureRequestBody) {
        updateDataDockInternetExposure(
                dataDockId, updateDataDockInternetExposureRequestBody, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/data-docks/{data_dock_id}/internet-exposure}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param updateDataDockInternetExposureRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void updateDataDockInternetExposure(
            final UUID dataDockId,
            final UpdateDataDockInternetExposureRequestBody
                    updateDataDockInternetExposureRequestBody,
            final RequestOptions requestOptions) {
        exchangeUpdateDataDockInternetExposure(
                        dataDockId, updateDataDockInternetExposureRequestBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeUpdateDataDockInternetExposure(
            final UUID dataDockId,
            final UpdateDataDockInternetExposureRequestBody
                    updateDataDockInternetExposureRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(dataDockId, "data_dock_id");
        Objects.requireNonNull(updateDataDockInternetExposureRequestBody, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/data-docks")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "data_dock_id",
                                        Utils.encodePathParam(
                                                "data_dock_id", dataDockId, "simple", false)))
                        .addPathSegments("internet-exposure")
                        .build();
        return client.call("PUT", url)
                .json(updateDataDockInternetExposureRequestBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/data-docks/{data_dock_id}/internet-exposure}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<DataDockInternetExposureResponse> retrieveDataDockInternetExposure(
                final UUID dataDockId) {
            return retrieveDataDockInternetExposure(dataDockId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/data-docks/{data_dock_id}/internet-exposure}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<DataDockInternetExposureResponse> retrieveDataDockInternetExposure(
                final UUID dataDockId, final RequestOptions requestOptions) {
            return SuperInternetExposureHandlers.this
                    .exchangeRetrieveDataDockInternetExposure(dataDockId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PUT /api/v1/data-docks/{data_dock_id}/internet-exposure}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param updateDataDockInternetExposureRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateDataDockInternetExposure(
                final UUID dataDockId,
                final UpdateDataDockInternetExposureRequestBody
                        updateDataDockInternetExposureRequestBody) {
            return updateDataDockInternetExposure(
                    dataDockId, updateDataDockInternetExposureRequestBody, RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/data-docks/{data_dock_id}/internet-exposure}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param updateDataDockInternetExposureRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateDataDockInternetExposure(
                final UUID dataDockId,
                final UpdateDataDockInternetExposureRequestBody
                        updateDataDockInternetExposureRequestBody,
                final RequestOptions requestOptions) {
            return SuperInternetExposureHandlers.this
                    .exchangeUpdateDataDockInternetExposure(
                            dataDockId, updateDataDockInternetExposureRequestBody, requestOptions)
                    .sendRaw();
        }
    }
}
