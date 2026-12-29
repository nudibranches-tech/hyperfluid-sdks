// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateDataDockCatalogRequest;
import cloud.hyperfluid.models.CreateDataDockCatalogResponse;
import cloud.hyperfluid.models.DataDockCatalogInfo;
import cloud.hyperfluid.models.PatchDataDockCatalogRequest;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code super_catalog_handlers} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class SuperCatalogHandlers {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public SuperCatalogHandlers(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/data-docks/{data_dock_id}/catalogs}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @return the response body
     */
    public List<DataDockCatalogInfo> listDataDockCatalogs(final UUID dataDockId) {
        return listDataDockCatalogs(dataDockId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/data-docks/{data_dock_id}/catalogs}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<DataDockCatalogInfo> listDataDockCatalogs(
            final UUID dataDockId, final RequestOptions requestOptions) {
        return exchangeListDataDockCatalogs(dataDockId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<DataDockCatalogInfo>> exchangeListDataDockCatalogs(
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
                        .addPathSegments("catalogs")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<DataDockCatalogInfo>>() {});
    }

    /**
     * {@code POST /api/v1/data-docks/{data_dock_id}/catalogs}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param createDataDockCatalogRequest the request body
     * @return the response body
     */
    public CreateDataDockCatalogResponse createDataDockCatalog(
            final UUID dataDockId,
            final CreateDataDockCatalogRequest createDataDockCatalogRequest) {
        return createDataDockCatalog(
                dataDockId, createDataDockCatalogRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/data-docks/{data_dock_id}/catalogs}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param createDataDockCatalogRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CreateDataDockCatalogResponse createDataDockCatalog(
            final UUID dataDockId,
            final CreateDataDockCatalogRequest createDataDockCatalogRequest,
            final RequestOptions requestOptions) {
        return exchangeCreateDataDockCatalog(
                        dataDockId, createDataDockCatalogRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<CreateDataDockCatalogResponse> exchangeCreateDataDockCatalog(
            final UUID dataDockId,
            final CreateDataDockCatalogRequest createDataDockCatalogRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(dataDockId, "data_dock_id");
        Objects.requireNonNull(createDataDockCatalogRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/data-docks")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "data_dock_id",
                                        Utils.encodePathParam(
                                                "data_dock_id", dataDockId, "simple", false)))
                        .addPathSegments("catalogs")
                        .build();
        return client.call("POST", url)
                .json(createDataDockCatalogRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "500")
                .options(requestOptions)
                .returning(CreateDataDockCatalogResponse.class);
    }

    /**
     * {@code DELETE /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param catalogName the {@code catalog_name} path parameter
     */
    public void deleteDataDockCatalog(final UUID dataDockId, final String catalogName) {
        deleteDataDockCatalog(dataDockId, catalogName, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param catalogName the {@code catalog_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteDataDockCatalog(
            final UUID dataDockId, final String catalogName, final RequestOptions requestOptions) {
        exchangeDeleteDataDockCatalog(dataDockId, catalogName, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteDataDockCatalog(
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
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code PATCH /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param catalogName the {@code catalog_name} path parameter
     * @param patchDataDockCatalogRequest the request body
     * @return the response body
     */
    public DataDockCatalogInfo updateDataDockCatalog(
            final UUID dataDockId,
            final String catalogName,
            final PatchDataDockCatalogRequest patchDataDockCatalogRequest) {
        return updateDataDockCatalog(
                dataDockId, catalogName, patchDataDockCatalogRequest, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}}.
     *
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param catalogName the {@code catalog_name} path parameter
     * @param patchDataDockCatalogRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public DataDockCatalogInfo updateDataDockCatalog(
            final UUID dataDockId,
            final String catalogName,
            final PatchDataDockCatalogRequest patchDataDockCatalogRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdateDataDockCatalog(
                        dataDockId, catalogName, patchDataDockCatalogRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<DataDockCatalogInfo> exchangeUpdateDataDockCatalog(
            final UUID dataDockId,
            final String catalogName,
            final PatchDataDockCatalogRequest patchDataDockCatalogRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(dataDockId, "data_dock_id");
        Objects.requireNonNull(catalogName, "catalog_name");
        Objects.requireNonNull(patchDataDockCatalogRequest, "body");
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
                        .build();
        return client.call("PATCH", url)
                .json(patchDataDockCatalogRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "500")
                .options(requestOptions)
                .returning(DataDockCatalogInfo.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/data-docks/{data_dock_id}/catalogs}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<DataDockCatalogInfo>> listDataDockCatalogs(final UUID dataDockId) {
            return listDataDockCatalogs(dataDockId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/data-docks/{data_dock_id}/catalogs}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<DataDockCatalogInfo>> listDataDockCatalogs(
                final UUID dataDockId, final RequestOptions requestOptions) {
            return SuperCatalogHandlers.this
                    .exchangeListDataDockCatalogs(dataDockId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/data-docks/{data_dock_id}/catalogs}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param createDataDockCatalogRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<CreateDataDockCatalogResponse> createDataDockCatalog(
                final UUID dataDockId,
                final CreateDataDockCatalogRequest createDataDockCatalogRequest) {
            return createDataDockCatalog(
                    dataDockId, createDataDockCatalogRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/data-docks/{data_dock_id}/catalogs}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param createDataDockCatalogRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CreateDataDockCatalogResponse> createDataDockCatalog(
                final UUID dataDockId,
                final CreateDataDockCatalogRequest createDataDockCatalogRequest,
                final RequestOptions requestOptions) {
            return SuperCatalogHandlers.this
                    .exchangeCreateDataDockCatalog(
                            dataDockId, createDataDockCatalogRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param catalogName the {@code catalog_name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteDataDockCatalog(
                final UUID dataDockId, final String catalogName) {
            return deleteDataDockCatalog(dataDockId, catalogName, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param catalogName the {@code catalog_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteDataDockCatalog(
                final UUID dataDockId,
                final String catalogName,
                final RequestOptions requestOptions) {
            return SuperCatalogHandlers.this
                    .exchangeDeleteDataDockCatalog(dataDockId, catalogName, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PATCH /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param catalogName the {@code catalog_name} path parameter
         * @param patchDataDockCatalogRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<DataDockCatalogInfo> updateDataDockCatalog(
                final UUID dataDockId,
                final String catalogName,
                final PatchDataDockCatalogRequest patchDataDockCatalogRequest) {
            return updateDataDockCatalog(
                    dataDockId, catalogName, patchDataDockCatalogRequest, RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}}.
         *
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param catalogName the {@code catalog_name} path parameter
         * @param patchDataDockCatalogRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<DataDockCatalogInfo> updateDataDockCatalog(
                final UUID dataDockId,
                final String catalogName,
                final PatchDataDockCatalogRequest patchDataDockCatalogRequest,
                final RequestOptions requestOptions) {
            return SuperCatalogHandlers.this
                    .exchangeUpdateDataDockCatalog(
                            dataDockId, catalogName, patchDataDockCatalogRequest, requestOptions)
                    .sendRaw();
        }
    }
}
