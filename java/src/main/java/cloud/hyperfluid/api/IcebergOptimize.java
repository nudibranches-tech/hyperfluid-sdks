// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.IcebergOptimizeConfig;
import cloud.hyperfluid.models.IcebergOptimizeRun;
import cloud.hyperfluid.models.IcebergOptimizeRunsPage;
import cloud.hyperfluid.models.IcebergOptimizeSummary;
import cloud.hyperfluid.models.UpsertOptimizeConfigRequest;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code iceberg_optimize} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class IcebergOptimize {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final IcebergOptimizeRuns runs;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public IcebergOptimize(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.runs = new IcebergOptimizeRuns(client);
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
     * The {@code runs} operations.
     *
     * @return the operations
     */
    public IcebergOptimizeRuns runs() {
        return runs;
    }

    /**
     * {@code GET /api/v1/data-containers/{data_container_id}/optimize}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @return the response body
     */
    public IcebergOptimizeConfig retrieveDataContainerOptimize(final UUID dataContainerId) {
        return retrieveDataContainerOptimize(dataContainerId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/data-containers/{data_container_id}/optimize}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public IcebergOptimizeConfig retrieveDataContainerOptimize(
            final UUID dataContainerId, final RequestOptions requestOptions) {
        return exchangeRetrieveDataContainerOptimize(dataContainerId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<IcebergOptimizeConfig> exchangeRetrieveDataContainerOptimize(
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
                        .addPathSegments("optimize")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(IcebergOptimizeConfig.class);
    }

    /**
     * {@code PUT /api/v1/data-containers/{data_container_id}/optimize}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param upsertOptimizeConfigRequest the request body
     * @return the response body
     */
    public IcebergOptimizeConfig updateDataContainerOptimize(
            final UUID dataContainerId,
            final UpsertOptimizeConfigRequest upsertOptimizeConfigRequest) {
        return updateDataContainerOptimize(
                dataContainerId, upsertOptimizeConfigRequest, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/data-containers/{data_container_id}/optimize}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param upsertOptimizeConfigRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public IcebergOptimizeConfig updateDataContainerOptimize(
            final UUID dataContainerId,
            final UpsertOptimizeConfigRequest upsertOptimizeConfigRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdateDataContainerOptimize(
                        dataContainerId, upsertOptimizeConfigRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<IcebergOptimizeConfig> exchangeUpdateDataContainerOptimize(
            final UUID dataContainerId,
            final UpsertOptimizeConfigRequest upsertOptimizeConfigRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(dataContainerId, "data_container_id");
        Objects.requireNonNull(upsertOptimizeConfigRequest, "body");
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
                        .addPathSegments("optimize")
                        .build();
        return client.call("PUT", url)
                .json(upsertOptimizeConfigRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "500")
                .options(requestOptions)
                .returning(IcebergOptimizeConfig.class);
    }

    /**
     * {@code DELETE /api/v1/data-containers/{data_container_id}/optimize}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     */
    public void deleteDataContainerOptimize(final UUID dataContainerId) {
        deleteDataContainerOptimize(dataContainerId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/data-containers/{data_container_id}/optimize}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteDataContainerOptimize(
            final UUID dataContainerId, final RequestOptions requestOptions) {
        exchangeDeleteDataContainerOptimize(dataContainerId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteDataContainerOptimize(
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
                        .addPathSegments("optimize")
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code GET /api/v1/data-containers/{data_container_id}/optimize/history}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @return the page: the response body, its items and the way to the next pages
     */
    public IcebergOptimizeListDataContainerOptimizeHistoryPage listDataContainerOptimizeHistory(
            final UUID dataContainerId) {
        return listDataContainerOptimizeHistory(
                dataContainerId,
                IcebergOptimizeListDataContainerOptimizeHistoryOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/data-containers/{data_container_id}/optimize/history}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public IcebergOptimizeListDataContainerOptimizeHistoryPage listDataContainerOptimizeHistory(
            final UUID dataContainerId,
            final IcebergOptimizeListDataContainerOptimizeHistoryOptions options) {
        return listDataContainerOptimizeHistory(dataContainerId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/data-containers/{data_container_id}/optimize/history}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public IcebergOptimizeListDataContainerOptimizeHistoryPage listDataContainerOptimizeHistory(
            final UUID dataContainerId, final RequestOptions requestOptions) {
        return listDataContainerOptimizeHistory(
                dataContainerId,
                IcebergOptimizeListDataContainerOptimizeHistoryOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET /api/v1/data-containers/{data_container_id}/optimize/history}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public IcebergOptimizeListDataContainerOptimizeHistoryPage listDataContainerOptimizeHistory(
            final UUID dataContainerId,
            final IcebergOptimizeListDataContainerOptimizeHistoryOptions options,
            final RequestOptions requestOptions) {
        return pageOfListDataContainerOptimizeHistory(
                exchangeListDataContainerOptimizeHistory(dataContainerId, options, requestOptions)
                        .send(),
                dataContainerId,
                options,
                requestOptions);
    }

    HyperfluidHttpClient.Exchange<IcebergOptimizeRunsPage> exchangeListDataContainerOptimizeHistory(
            final UUID dataContainerId,
            final IcebergOptimizeListDataContainerOptimizeHistoryOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(dataContainerId, "data_container_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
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
                        .addPathSegments("optimize/history");
        Long value1 = options.page().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("page", Utils.serializeQueryParam(value1));
        }
        Long value2 = options.limit().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value2));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(IcebergOptimizeRunsPage.class);
    }

    private IcebergOptimizeListDataContainerOptimizeHistoryPage
            pageOfListDataContainerOptimizeHistory(
                    IcebergOptimizeRunsPage response,
                    final UUID dataContainerId,
                    final IcebergOptimizeListDataContainerOptimizeHistoryOptions options,
                    final RequestOptions requestOptions) {
        List<IcebergOptimizeRun> items = itemsOfListDataContainerOptimizeHistory(response);
        Long next =
                nextOfListDataContainerOptimizeHistory(response, items, options.page().orElse(0L));
        return new IcebergOptimizeListDataContainerOptimizeHistoryPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                listDataContainerOptimizeHistory(
                                        dataContainerId,
                                        options.toBuilder().page(next).build(),
                                        requestOptions));
    }

    static List<IcebergOptimizeRun> itemsOfListDataContainerOptimizeHistory(
            IcebergOptimizeRunsPage response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static Long nextOfListDataContainerOptimizeHistory(
            IcebergOptimizeRunsPage response, List<IcebergOptimizeRun> items, Long current) {
        if (items.isEmpty()) {
            return null;
        }
        return current + 1;
    }

    /**
     * Rolling outcome of this catalog's maintenance.
     *
     * <p>Read from the runs the console recorded, not from the metrics store: the runner is a batch
     * pod that is gone by the time anyone looks, so what it did is reported to us and kept rather
     * than scraped.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @return the response body
     */
    public IcebergOptimizeSummary retrieveDataContainerOptimizeSummary(final UUID dataContainerId) {
        return retrieveDataContainerOptimizeSummary(dataContainerId, RequestOptions.none());
    }

    /**
     * Rolling outcome of this catalog's maintenance.
     *
     * <p>Read from the runs the console recorded, not from the metrics store: the runner is a batch
     * pod that is gone by the time anyone looks, so what it did is reported to us and kept rather
     * than scraped.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public IcebergOptimizeSummary retrieveDataContainerOptimizeSummary(
            final UUID dataContainerId, final RequestOptions requestOptions) {
        return exchangeRetrieveDataContainerOptimizeSummary(dataContainerId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<IcebergOptimizeSummary>
            exchangeRetrieveDataContainerOptimizeSummary(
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
                        .addPathSegments("optimize/summary")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(IcebergOptimizeSummary.class);
    }

    /**
     * {@code POST /api/v1/data-containers/{data_container_id}/optimize/trigger}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @return the response body
     */
    public IcebergOptimizeRun optimizeTriggerDataContainer(final UUID dataContainerId) {
        return optimizeTriggerDataContainer(dataContainerId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/data-containers/{data_container_id}/optimize/trigger}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public IcebergOptimizeRun optimizeTriggerDataContainer(
            final UUID dataContainerId, final RequestOptions requestOptions) {
        return exchangeOptimizeTriggerDataContainer(dataContainerId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<IcebergOptimizeRun> exchangeOptimizeTriggerDataContainer(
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
                        .addPathSegments("optimize/trigger")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(IcebergOptimizeRun.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code runs} operations.
         *
         * @return the operations
         */
        public IcebergOptimizeRuns.WithRawResponse runs() {
            return IcebergOptimize.this.runs.withRawResponse();
        }

        /**
         * {@code GET /api/v1/data-containers/{data_container_id}/optimize}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<IcebergOptimizeConfig> retrieveDataContainerOptimize(
                final UUID dataContainerId) {
            return retrieveDataContainerOptimize(dataContainerId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/data-containers/{data_container_id}/optimize}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<IcebergOptimizeConfig> retrieveDataContainerOptimize(
                final UUID dataContainerId, final RequestOptions requestOptions) {
            return IcebergOptimize.this
                    .exchangeRetrieveDataContainerOptimize(dataContainerId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PUT /api/v1/data-containers/{data_container_id}/optimize}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param upsertOptimizeConfigRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<IcebergOptimizeConfig> updateDataContainerOptimize(
                final UUID dataContainerId,
                final UpsertOptimizeConfigRequest upsertOptimizeConfigRequest) {
            return updateDataContainerOptimize(
                    dataContainerId, upsertOptimizeConfigRequest, RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/data-containers/{data_container_id}/optimize}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param upsertOptimizeConfigRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<IcebergOptimizeConfig> updateDataContainerOptimize(
                final UUID dataContainerId,
                final UpsertOptimizeConfigRequest upsertOptimizeConfigRequest,
                final RequestOptions requestOptions) {
            return IcebergOptimize.this
                    .exchangeUpdateDataContainerOptimize(
                            dataContainerId, upsertOptimizeConfigRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/data-containers/{data_container_id}/optimize}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteDataContainerOptimize(final UUID dataContainerId) {
            return deleteDataContainerOptimize(dataContainerId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/data-containers/{data_container_id}/optimize}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteDataContainerOptimize(
                final UUID dataContainerId, final RequestOptions requestOptions) {
            return IcebergOptimize.this
                    .exchangeDeleteDataContainerOptimize(dataContainerId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/data-containers/{data_container_id}/optimize/history}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @return the status, headers and page
         */
        public ApiResponse<IcebergOptimizeListDataContainerOptimizeHistoryPage>
                listDataContainerOptimizeHistory(final UUID dataContainerId) {
            return listDataContainerOptimizeHistory(
                    dataContainerId,
                    IcebergOptimizeListDataContainerOptimizeHistoryOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/data-containers/{data_container_id}/optimize/history}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page
         */
        public ApiResponse<IcebergOptimizeListDataContainerOptimizeHistoryPage>
                listDataContainerOptimizeHistory(
                        final UUID dataContainerId,
                        final IcebergOptimizeListDataContainerOptimizeHistoryOptions options) {
            return listDataContainerOptimizeHistory(
                    dataContainerId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/data-containers/{data_container_id}/optimize/history}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<IcebergOptimizeListDataContainerOptimizeHistoryPage>
                listDataContainerOptimizeHistory(
                        final UUID dataContainerId, final RequestOptions requestOptions) {
            return listDataContainerOptimizeHistory(
                    dataContainerId,
                    IcebergOptimizeListDataContainerOptimizeHistoryOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET /api/v1/data-containers/{data_container_id}/optimize/history}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<IcebergOptimizeListDataContainerOptimizeHistoryPage>
                listDataContainerOptimizeHistory(
                        final UUID dataContainerId,
                        final IcebergOptimizeListDataContainerOptimizeHistoryOptions options,
                        final RequestOptions requestOptions) {
            ApiResponse<IcebergOptimizeRunsPage> response =
                    exchangeListDataContainerOptimizeHistory(
                                    dataContainerId, options, requestOptions)
                            .sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfListDataContainerOptimizeHistory(
                            response.body(), dataContainerId, options, requestOptions));
        }

        /**
         * Rolling outcome of this catalog's maintenance.
         *
         * <p>Read from the runs the console recorded, not from the metrics store: the runner is a
         * batch pod that is gone by the time anyone looks, so what it did is reported to us and
         * kept rather than scraped.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<IcebergOptimizeSummary> retrieveDataContainerOptimizeSummary(
                final UUID dataContainerId) {
            return retrieveDataContainerOptimizeSummary(dataContainerId, RequestOptions.none());
        }

        /**
         * Rolling outcome of this catalog's maintenance.
         *
         * <p>Read from the runs the console recorded, not from the metrics store: the runner is a
         * batch pod that is gone by the time anyone looks, so what it did is reported to us and
         * kept rather than scraped.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<IcebergOptimizeSummary> retrieveDataContainerOptimizeSummary(
                final UUID dataContainerId, final RequestOptions requestOptions) {
            return IcebergOptimize.this
                    .exchangeRetrieveDataContainerOptimizeSummary(dataContainerId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/data-containers/{data_container_id}/optimize/trigger}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<IcebergOptimizeRun> optimizeTriggerDataContainer(
                final UUID dataContainerId) {
            return optimizeTriggerDataContainer(dataContainerId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/data-containers/{data_container_id}/optimize/trigger}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<IcebergOptimizeRun> optimizeTriggerDataContainer(
                final UUID dataContainerId, final RequestOptions requestOptions) {
            return IcebergOptimize.this
                    .exchangeOptimizeTriggerDataContainer(dataContainerId, requestOptions)
                    .sendRaw();
        }
    }
}
