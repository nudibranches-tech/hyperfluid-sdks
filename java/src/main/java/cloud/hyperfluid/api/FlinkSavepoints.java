// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.FlinkHfDeploymentResponse;
import cloud.hyperfluid.models.FlinkHfSavepointResponse;
import cloud.hyperfluid.models.FlinkHfSavepointsPage;
import cloud.hyperfluid.models.RestoreFlinkHfDeploymentRequest;
import cloud.hyperfluid.models.TriggerFlinkHfSavepointRequest;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code flink_savepoints} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class FlinkSavepoints {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public FlinkSavepoints(HyperfluidHttpClient client) {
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
     * {@code POST /api/v1/flink-deployments/{deployment_id}/restore}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param restoreFlinkHfDeploymentRequest the request body
     * @return the response body
     */
    public FlinkHfDeploymentResponse restoreFlinkDeployment(
            final UUID deploymentId,
            final RestoreFlinkHfDeploymentRequest restoreFlinkHfDeploymentRequest) {
        return restoreFlinkDeployment(
                deploymentId, restoreFlinkHfDeploymentRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/flink-deployments/{deployment_id}/restore}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param restoreFlinkHfDeploymentRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public FlinkHfDeploymentResponse restoreFlinkDeployment(
            final UUID deploymentId,
            final RestoreFlinkHfDeploymentRequest restoreFlinkHfDeploymentRequest,
            final RequestOptions requestOptions) {
        return exchangeRestoreFlinkDeployment(
                        deploymentId, restoreFlinkHfDeploymentRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<FlinkHfDeploymentResponse> exchangeRestoreFlinkDeployment(
            final UUID deploymentId,
            final RestoreFlinkHfDeploymentRequest restoreFlinkHfDeploymentRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(deploymentId, "deployment_id");
        Objects.requireNonNull(restoreFlinkHfDeploymentRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/flink-deployments")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "deployment_id",
                                        Utils.encodePathParam(
                                                "deployment_id", deploymentId, "simple", false)))
                        .addPathSegments("restore")
                        .build();
        return client.call("POST", url)
                .json(restoreFlinkHfDeploymentRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "422")
                .options(requestOptions)
                .returning(FlinkHfDeploymentResponse.class);
    }

    /**
     * {@code GET /api/v1/flink-deployments/{deployment_id}/savepoints}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @return the page: the response body, its items and the way to the next pages
     */
    public FlinkSavepointsListFlinkDeploymentSavepointsPage listFlinkDeploymentSavepoints(
            final UUID deploymentId) {
        return listFlinkDeploymentSavepoints(
                deploymentId,
                FlinkSavepointsListFlinkDeploymentSavepointsOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/flink-deployments/{deployment_id}/savepoints}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public FlinkSavepointsListFlinkDeploymentSavepointsPage listFlinkDeploymentSavepoints(
            final UUID deploymentId,
            final FlinkSavepointsListFlinkDeploymentSavepointsOptions options) {
        return listFlinkDeploymentSavepoints(deploymentId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/flink-deployments/{deployment_id}/savepoints}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public FlinkSavepointsListFlinkDeploymentSavepointsPage listFlinkDeploymentSavepoints(
            final UUID deploymentId, final RequestOptions requestOptions) {
        return listFlinkDeploymentSavepoints(
                deploymentId,
                FlinkSavepointsListFlinkDeploymentSavepointsOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET /api/v1/flink-deployments/{deployment_id}/savepoints}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public FlinkSavepointsListFlinkDeploymentSavepointsPage listFlinkDeploymentSavepoints(
            final UUID deploymentId,
            final FlinkSavepointsListFlinkDeploymentSavepointsOptions options,
            final RequestOptions requestOptions) {
        return pageOfListFlinkDeploymentSavepoints(
                exchangeListFlinkDeploymentSavepoints(deploymentId, options, requestOptions).send(),
                deploymentId,
                options,
                requestOptions);
    }

    HyperfluidHttpClient.Exchange<FlinkHfSavepointsPage> exchangeListFlinkDeploymentSavepoints(
            final UUID deploymentId,
            final FlinkSavepointsListFlinkDeploymentSavepointsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(deploymentId, "deployment_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/flink-deployments")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "deployment_id",
                                        Utils.encodePathParam(
                                                "deployment_id", deploymentId, "simple", false)))
                        .addPathSegments("savepoints");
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
                .returning(FlinkHfSavepointsPage.class);
    }

    private FlinkSavepointsListFlinkDeploymentSavepointsPage pageOfListFlinkDeploymentSavepoints(
            FlinkHfSavepointsPage response,
            final UUID deploymentId,
            final FlinkSavepointsListFlinkDeploymentSavepointsOptions options,
            final RequestOptions requestOptions) {
        List<FlinkHfSavepointResponse> items = itemsOfListFlinkDeploymentSavepoints(response);
        Long next = nextOfListFlinkDeploymentSavepoints(response, items, options.page().orElse(0L));
        return new FlinkSavepointsListFlinkDeploymentSavepointsPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                listFlinkDeploymentSavepoints(
                                        deploymentId,
                                        options.toBuilder().page(next).build(),
                                        requestOptions));
    }

    static List<FlinkHfSavepointResponse> itemsOfListFlinkDeploymentSavepoints(
            FlinkHfSavepointsPage response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static Long nextOfListFlinkDeploymentSavepoints(
            FlinkHfSavepointsPage response, List<FlinkHfSavepointResponse> items, Long current) {
        if (items.isEmpty()) {
            return null;
        }
        return current + 1;
    }

    /**
     * {@code POST /api/v1/flink-deployments/{deployment_id}/savepoints}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param triggerFlinkHfSavepointRequest the request body
     * @return the response body
     */
    public FlinkHfSavepointResponse createFlinkDeploymentSavepoint(
            final UUID deploymentId,
            final TriggerFlinkHfSavepointRequest triggerFlinkHfSavepointRequest) {
        return createFlinkDeploymentSavepoint(
                deploymentId, triggerFlinkHfSavepointRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/flink-deployments/{deployment_id}/savepoints}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param triggerFlinkHfSavepointRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public FlinkHfSavepointResponse createFlinkDeploymentSavepoint(
            final UUID deploymentId,
            final TriggerFlinkHfSavepointRequest triggerFlinkHfSavepointRequest,
            final RequestOptions requestOptions) {
        return exchangeCreateFlinkDeploymentSavepoint(
                        deploymentId, triggerFlinkHfSavepointRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<FlinkHfSavepointResponse> exchangeCreateFlinkDeploymentSavepoint(
            final UUID deploymentId,
            final TriggerFlinkHfSavepointRequest triggerFlinkHfSavepointRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(deploymentId, "deployment_id");
        Objects.requireNonNull(triggerFlinkHfSavepointRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/flink-deployments")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "deployment_id",
                                        Utils.encodePathParam(
                                                "deployment_id", deploymentId, "simple", false)))
                        .addPathSegments("savepoints")
                        .build();
        return client.call("POST", url)
                .json(triggerFlinkHfSavepointRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(FlinkHfSavepointResponse.class);
    }

    /**
     * {@code DELETE /api/v1/flink-savepoints/{savepoint_id}}.
     *
     * @param savepointId the {@code savepoint_id} path parameter
     */
    public void delete(final UUID savepointId) {
        delete(savepointId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/flink-savepoints/{savepoint_id}}.
     *
     * @param savepointId the {@code savepoint_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(final UUID savepointId, final RequestOptions requestOptions) {
        exchangeDelete(savepointId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID savepointId, final RequestOptions requestOptions) {
        Objects.requireNonNull(savepointId, "savepoint_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/flink-savepoints")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "savepoint_id",
                                        Utils.encodePathParam(
                                                "savepoint_id", savepointId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code POST /api/v1/flink-deployments/{deployment_id}/restore}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param restoreFlinkHfDeploymentRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<FlinkHfDeploymentResponse> restoreFlinkDeployment(
                final UUID deploymentId,
                final RestoreFlinkHfDeploymentRequest restoreFlinkHfDeploymentRequest) {
            return restoreFlinkDeployment(
                    deploymentId, restoreFlinkHfDeploymentRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/flink-deployments/{deployment_id}/restore}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param restoreFlinkHfDeploymentRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<FlinkHfDeploymentResponse> restoreFlinkDeployment(
                final UUID deploymentId,
                final RestoreFlinkHfDeploymentRequest restoreFlinkHfDeploymentRequest,
                final RequestOptions requestOptions) {
            return FlinkSavepoints.this
                    .exchangeRestoreFlinkDeployment(
                            deploymentId, restoreFlinkHfDeploymentRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/flink-deployments/{deployment_id}/savepoints}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @return the status, headers and page
         */
        public ApiResponse<FlinkSavepointsListFlinkDeploymentSavepointsPage>
                listFlinkDeploymentSavepoints(final UUID deploymentId) {
            return listFlinkDeploymentSavepoints(
                    deploymentId,
                    FlinkSavepointsListFlinkDeploymentSavepointsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/flink-deployments/{deployment_id}/savepoints}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page
         */
        public ApiResponse<FlinkSavepointsListFlinkDeploymentSavepointsPage>
                listFlinkDeploymentSavepoints(
                        final UUID deploymentId,
                        final FlinkSavepointsListFlinkDeploymentSavepointsOptions options) {
            return listFlinkDeploymentSavepoints(deploymentId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/flink-deployments/{deployment_id}/savepoints}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<FlinkSavepointsListFlinkDeploymentSavepointsPage>
                listFlinkDeploymentSavepoints(
                        final UUID deploymentId, final RequestOptions requestOptions) {
            return listFlinkDeploymentSavepoints(
                    deploymentId,
                    FlinkSavepointsListFlinkDeploymentSavepointsOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET /api/v1/flink-deployments/{deployment_id}/savepoints}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<FlinkSavepointsListFlinkDeploymentSavepointsPage>
                listFlinkDeploymentSavepoints(
                        final UUID deploymentId,
                        final FlinkSavepointsListFlinkDeploymentSavepointsOptions options,
                        final RequestOptions requestOptions) {
            ApiResponse<FlinkHfSavepointsPage> response =
                    exchangeListFlinkDeploymentSavepoints(deploymentId, options, requestOptions)
                            .sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfListFlinkDeploymentSavepoints(
                            response.body(), deploymentId, options, requestOptions));
        }

        /**
         * {@code POST /api/v1/flink-deployments/{deployment_id}/savepoints}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param triggerFlinkHfSavepointRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<FlinkHfSavepointResponse> createFlinkDeploymentSavepoint(
                final UUID deploymentId,
                final TriggerFlinkHfSavepointRequest triggerFlinkHfSavepointRequest) {
            return createFlinkDeploymentSavepoint(
                    deploymentId, triggerFlinkHfSavepointRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/flink-deployments/{deployment_id}/savepoints}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param triggerFlinkHfSavepointRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<FlinkHfSavepointResponse> createFlinkDeploymentSavepoint(
                final UUID deploymentId,
                final TriggerFlinkHfSavepointRequest triggerFlinkHfSavepointRequest,
                final RequestOptions requestOptions) {
            return FlinkSavepoints.this
                    .exchangeCreateFlinkDeploymentSavepoint(
                            deploymentId, triggerFlinkHfSavepointRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/flink-savepoints/{savepoint_id}}.
         *
         * @param savepointId the {@code savepoint_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(final UUID savepointId) {
            return delete(savepointId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/flink-savepoints/{savepoint_id}}.
         *
         * @param savepointId the {@code savepoint_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID savepointId, final RequestOptions requestOptions) {
            return FlinkSavepoints.this.exchangeDelete(savepointId, requestOptions).sendRaw();
        }
    }
}
