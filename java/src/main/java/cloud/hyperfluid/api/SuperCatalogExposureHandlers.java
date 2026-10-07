// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CatalogExposureResponse;
import cloud.hyperfluid.models.UpdateCatalogExposureRequestBody;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code super_catalog_exposure_handlers} operations, blocking. {@link #withRawResponse()} has
 * the same methods returning the status and headers along with the body.
 */
public final class SuperCatalogExposureHandlers {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public SuperCatalogExposureHandlers(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}/exposure}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param catalogName the {@code catalog_name} path parameter
     * @return the response body
     */
    public CatalogExposureResponse retrieveDataDockCatalogExposure(
            final UUID dataDockId, final String catalogName) {
        return retrieveDataDockCatalogExposure(dataDockId, catalogName, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}/exposure}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param catalogName the {@code catalog_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CatalogExposureResponse retrieveDataDockCatalogExposure(
            final UUID dataDockId, final String catalogName, final RequestOptions requestOptions) {
        return exchangeRetrieveDataDockCatalogExposure(dataDockId, catalogName, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<CatalogExposureResponse> exchangeRetrieveDataDockCatalogExposure(
            final UUID dataDockId, final String catalogName, final RequestOptions requestOptions) {
        Objects.requireNonNull(dataDockId, "data_dock_id");
        Objects.requireNonNull(catalogName, "catalog_name");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/data-docks")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "data_dock_id",
                                        Utils.encodePathParam(
                                                "data_dock_id", dataDockId, "simple", false)))
                        .addPathSegments("catalogs")
                        .addPathSegment(Utils.pathSegment("catalog_name", catalogName))
                        .addPathSegments("exposure")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(CatalogExposureResponse.class);
    }

    /**
     * {@code PUT /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}/exposure}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param catalogName the {@code catalog_name} path parameter
     * @param updateCatalogExposureRequestBody the request body
     */
    public void updateDataDockCatalogExposure(
            final UUID dataDockId,
            final String catalogName,
            final UpdateCatalogExposureRequestBody updateCatalogExposureRequestBody) {
        updateDataDockCatalogExposure(
                dataDockId, catalogName, updateCatalogExposureRequestBody, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}/exposure}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param catalogName the {@code catalog_name} path parameter
     * @param updateCatalogExposureRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void updateDataDockCatalogExposure(
            final UUID dataDockId,
            final String catalogName,
            final UpdateCatalogExposureRequestBody updateCatalogExposureRequestBody,
            final RequestOptions requestOptions) {
        exchangeUpdateDataDockCatalogExposure(
                        dataDockId, catalogName, updateCatalogExposureRequestBody, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeUpdateDataDockCatalogExposure(
            final UUID dataDockId,
            final String catalogName,
            final UpdateCatalogExposureRequestBody updateCatalogExposureRequestBody,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(dataDockId, "data_dock_id");
        Objects.requireNonNull(catalogName, "catalog_name");
        Objects.requireNonNull(updateCatalogExposureRequestBody, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/data-docks")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "data_dock_id",
                                        Utils.encodePathParam(
                                                "data_dock_id", dataDockId, "simple", false)))
                        .addPathSegments("catalogs")
                        .addPathSegment(Utils.pathSegment("catalog_name", catalogName))
                        .addPathSegments("exposure")
                        .build();
        return client.call("PUT", url)
                .json(updateCatalogExposureRequestBody)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}/exposure}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param catalogName the {@code catalog_name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<CatalogExposureResponse> retrieveDataDockCatalogExposure(
                final UUID dataDockId, final String catalogName) {
            return retrieveDataDockCatalogExposure(dataDockId, catalogName, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}/exposure}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param catalogName the {@code catalog_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CatalogExposureResponse> retrieveDataDockCatalogExposure(
                final UUID dataDockId,
                final String catalogName,
                final RequestOptions requestOptions) {
            return SuperCatalogExposureHandlers.this
                    .exchangeRetrieveDataDockCatalogExposure(
                            dataDockId, catalogName, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PUT /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}/exposure}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param catalogName the {@code catalog_name} path parameter
         * @param updateCatalogExposureRequestBody the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateDataDockCatalogExposure(
                final UUID dataDockId,
                final String catalogName,
                final UpdateCatalogExposureRequestBody updateCatalogExposureRequestBody) {
            return updateDataDockCatalogExposure(
                    dataDockId,
                    catalogName,
                    updateCatalogExposureRequestBody,
                    RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}/exposure}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param catalogName the {@code catalog_name} path parameter
         * @param updateCatalogExposureRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> updateDataDockCatalogExposure(
                final UUID dataDockId,
                final String catalogName,
                final UpdateCatalogExposureRequestBody updateCatalogExposureRequestBody,
                final RequestOptions requestOptions) {
            return SuperCatalogExposureHandlers.this
                    .exchangeUpdateDataDockCatalogExposure(
                            dataDockId,
                            catalogName,
                            updateCatalogExposureRequestBody,
                            requestOptions)
                    .sendRaw();
        }
    }
}
