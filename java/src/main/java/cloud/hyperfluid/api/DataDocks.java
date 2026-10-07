// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateDataDockRequestBody;
import cloud.hyperfluid.models.DataDockExternalResponseData;
import cloud.hyperfluid.models.TrinoMetadata;
import cloud.hyperfluid.models.UpdateDataDockRequest;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code data_docks} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class DataDocks {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public DataDocks(HyperfluidHttpClient client) {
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
     * {@code POST /api/v1/data-docks/crd}.
     *
     * @param createDataDockRequestBody the request body
     * @return the response body
     */
    public DataDockExternalResponseData createCrd(
            final CreateDataDockRequestBody createDataDockRequestBody) {
        return createCrd(createDataDockRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/data-docks/crd}.
     *
     * @param createDataDockRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public DataDockExternalResponseData createCrd(
            final CreateDataDockRequestBody createDataDockRequestBody,
            final RequestOptions requestOptions) {
        return exchangeCreateCrd(createDataDockRequestBody, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<DataDockExternalResponseData> exchangeCreateCrd(
            final CreateDataDockRequestBody createDataDockRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(createDataDockRequestBody, "body");
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v1/data-docks/crd").build();
        return client.call("POST", url)
                .json(createDataDockRequestBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(DataDockExternalResponseData.class);
    }

    /**
     * {@code PATCH /api/v1/data-docks/{data_dock_id}}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param updateDataDockRequest the request body
     * @return the response body
     */
    public DataDockExternalResponseData update(
            final UUID dataDockId, final UpdateDataDockRequest updateDataDockRequest) {
        return update(dataDockId, updateDataDockRequest, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/data-docks/{data_dock_id}}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param updateDataDockRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public DataDockExternalResponseData update(
            final UUID dataDockId,
            final UpdateDataDockRequest updateDataDockRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdate(dataDockId, updateDataDockRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<DataDockExternalResponseData> exchangeUpdate(
            final UUID dataDockId,
            final UpdateDataDockRequest updateDataDockRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(dataDockId, "data_dock_id");
        Objects.requireNonNull(updateDataDockRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/data-docks")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "data_dock_id",
                                        Utils.encodePathParam(
                                                "data_dock_id", dataDockId, "simple", false)))
                        .build();
        return client.call("PATCH", url)
                .json(updateDataDockRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "500")
                .options(requestOptions)
                .returning(DataDockExternalResponseData.class);
    }

    /**
     * {@code GET /api/v1/data-docks/{data_dock_id}/catalog}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @return the response body
     */
    public TrinoMetadata retrieveCatalog(final UUID dataDockId) {
        return retrieveCatalog(dataDockId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/data-docks/{data_dock_id}/catalog}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public TrinoMetadata retrieveCatalog(
            final UUID dataDockId, final RequestOptions requestOptions) {
        return exchangeRetrieveCatalog(dataDockId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<TrinoMetadata> exchangeRetrieveCatalog(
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
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(TrinoMetadata.class);
    }

    /**
     * {@code POST /api/v1/data-docks/{data_dock_id}/catalog/refresh}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     */
    public void refreshCatalog(final UUID dataDockId) {
        refreshCatalog(dataDockId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/data-docks/{data_dock_id}/catalog/refresh}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void refreshCatalog(final UUID dataDockId, final RequestOptions requestOptions) {
        exchangeRefreshCatalog(dataDockId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeRefreshCatalog(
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

    /**
     * {@code DELETE /api/v1/data-docks/{data_dock_id}/crd}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     */
    public void deleteCrd(final UUID dataDockId) {
        deleteCrd(dataDockId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/data-docks/{data_dock_id}/crd}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteCrd(final UUID dataDockId, final RequestOptions requestOptions) {
        exchangeDeleteCrd(dataDockId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteCrd(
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
                        .addPathSegments("crd")
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code POST /api/v1/data-docks/{data_dock_id}/sleep}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     */
    public void sleep(final UUID dataDockId) {
        sleep(dataDockId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/data-docks/{data_dock_id}/sleep}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void sleep(final UUID dataDockId, final RequestOptions requestOptions) {
        exchangeSleep(dataDockId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeSleep(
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
                        .addPathSegments("sleep")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code POST /api/v1/data-docks/{data_dock_id}/wake-up}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     */
    public void wakeUp(final UUID dataDockId) {
        wakeUp(dataDockId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/data-docks/{data_dock_id}/wake-up}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void wakeUp(final UUID dataDockId, final RequestOptions requestOptions) {
        exchangeWakeUp(dataDockId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeWakeUp(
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
                        .addPathSegments("wake-up")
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
         * {@code POST /api/v1/data-docks/crd}.
         *
         * @param createDataDockRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<DataDockExternalResponseData> createCrd(
                final CreateDataDockRequestBody createDataDockRequestBody) {
            return createCrd(createDataDockRequestBody, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/data-docks/crd}.
         *
         * @param createDataDockRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<DataDockExternalResponseData> createCrd(
                final CreateDataDockRequestBody createDataDockRequestBody,
                final RequestOptions requestOptions) {
            return DataDocks.this
                    .exchangeCreateCrd(createDataDockRequestBody, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PATCH /api/v1/data-docks/{data_dock_id}}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param updateDataDockRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<DataDockExternalResponseData> update(
                final UUID dataDockId, final UpdateDataDockRequest updateDataDockRequest) {
            return update(dataDockId, updateDataDockRequest, RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/data-docks/{data_dock_id}}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param updateDataDockRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<DataDockExternalResponseData> update(
                final UUID dataDockId,
                final UpdateDataDockRequest updateDataDockRequest,
                final RequestOptions requestOptions) {
            return DataDocks.this
                    .exchangeUpdate(dataDockId, updateDataDockRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/data-docks/{data_dock_id}/catalog}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<TrinoMetadata> retrieveCatalog(final UUID dataDockId) {
            return retrieveCatalog(dataDockId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/data-docks/{data_dock_id}/catalog}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<TrinoMetadata> retrieveCatalog(
                final UUID dataDockId, final RequestOptions requestOptions) {
            return DataDocks.this.exchangeRetrieveCatalog(dataDockId, requestOptions).sendRaw();
        }

        /**
         * {@code POST /api/v1/data-docks/{data_dock_id}/catalog/refresh}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> refreshCatalog(final UUID dataDockId) {
            return refreshCatalog(dataDockId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/data-docks/{data_dock_id}/catalog/refresh}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> refreshCatalog(
                final UUID dataDockId, final RequestOptions requestOptions) {
            return DataDocks.this.exchangeRefreshCatalog(dataDockId, requestOptions).sendRaw();
        }

        /**
         * {@code DELETE /api/v1/data-docks/{data_dock_id}/crd}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteCrd(final UUID dataDockId) {
            return deleteCrd(dataDockId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/data-docks/{data_dock_id}/crd}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteCrd(
                final UUID dataDockId, final RequestOptions requestOptions) {
            return DataDocks.this.exchangeDeleteCrd(dataDockId, requestOptions).sendRaw();
        }

        /**
         * {@code POST /api/v1/data-docks/{data_dock_id}/sleep}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> sleep(final UUID dataDockId) {
            return sleep(dataDockId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/data-docks/{data_dock_id}/sleep}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> sleep(final UUID dataDockId, final RequestOptions requestOptions) {
            return DataDocks.this.exchangeSleep(dataDockId, requestOptions).sendRaw();
        }

        /**
         * {@code POST /api/v1/data-docks/{data_dock_id}/wake-up}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> wakeUp(final UUID dataDockId) {
            return wakeUp(dataDockId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/data-docks/{data_dock_id}/wake-up}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> wakeUp(
                final UUID dataDockId, final RequestOptions requestOptions) {
            return DataDocks.this.exchangeWakeUp(dataDockId, requestOptions).sendRaw();
        }
    }
}
