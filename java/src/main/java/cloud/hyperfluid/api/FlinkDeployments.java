// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateFlinkHfDeploymentRequest;
import cloud.hyperfluid.models.FlinkDeploymentActionRequest;
import cloud.hyperfluid.models.FlinkHfDeploymentResponse;
import cloud.hyperfluid.models.FlinkHfDeploymentsPage;
import cloud.hyperfluid.models.UpdateFlinkHfDeploymentRequest;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code flink_deployments} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class FlinkDeployments {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public FlinkDeployments(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/flink-deployments/{deployment_id}}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @return the response body
     */
    public FlinkHfDeploymentResponse retrieve(final UUID deploymentId) {
        return retrieve(deploymentId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/flink-deployments/{deployment_id}}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public FlinkHfDeploymentResponse retrieve(
            final UUID deploymentId, final RequestOptions requestOptions) {
        return exchangeRetrieve(deploymentId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<FlinkHfDeploymentResponse> exchangeRetrieve(
            final UUID deploymentId, final RequestOptions requestOptions) {
        Objects.requireNonNull(deploymentId, "deployment_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/flink-deployments")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "deployment_id",
                                        Utils.encodePathParam(
                                                "deployment_id", deploymentId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(FlinkHfDeploymentResponse.class);
    }

    /**
     * {@code DELETE /api/v1/flink-deployments/{deployment_id}}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     */
    public void delete(final UUID deploymentId) {
        delete(deploymentId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/flink-deployments/{deployment_id}}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(final UUID deploymentId, final RequestOptions requestOptions) {
        exchangeDelete(deploymentId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID deploymentId, final RequestOptions requestOptions) {
        Objects.requireNonNull(deploymentId, "deployment_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/flink-deployments")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "deployment_id",
                                        Utils.encodePathParam(
                                                "deployment_id", deploymentId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code PATCH /api/v1/flink-deployments/{deployment_id}}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param updateFlinkHfDeploymentRequest the request body
     * @return the response body
     */
    public FlinkHfDeploymentResponse update(
            final UUID deploymentId,
            final UpdateFlinkHfDeploymentRequest updateFlinkHfDeploymentRequest) {
        return update(deploymentId, updateFlinkHfDeploymentRequest, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/flink-deployments/{deployment_id}}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param updateFlinkHfDeploymentRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public FlinkHfDeploymentResponse update(
            final UUID deploymentId,
            final UpdateFlinkHfDeploymentRequest updateFlinkHfDeploymentRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdate(deploymentId, updateFlinkHfDeploymentRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<FlinkHfDeploymentResponse> exchangeUpdate(
            final UUID deploymentId,
            final UpdateFlinkHfDeploymentRequest updateFlinkHfDeploymentRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(deploymentId, "deployment_id");
        Objects.requireNonNull(updateFlinkHfDeploymentRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/flink-deployments")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "deployment_id",
                                        Utils.encodePathParam(
                                                "deployment_id", deploymentId, "simple", false)))
                        .build();
        return client.call("PATCH", url)
                .json(updateFlinkHfDeploymentRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "422")
                .options(requestOptions)
                .returning(FlinkHfDeploymentResponse.class);
    }

    /**
     * {@code POST /api/v1/flink-deployments/{deployment_id}/actions}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param flinkDeploymentActionRequest the request body
     * @return the response body
     */
    public FlinkHfDeploymentResponse createAction(
            final UUID deploymentId,
            final FlinkDeploymentActionRequest flinkDeploymentActionRequest) {
        return createAction(deploymentId, flinkDeploymentActionRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/flink-deployments/{deployment_id}/actions}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param flinkDeploymentActionRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public FlinkHfDeploymentResponse createAction(
            final UUID deploymentId,
            final FlinkDeploymentActionRequest flinkDeploymentActionRequest,
            final RequestOptions requestOptions) {
        return exchangeCreateAction(deploymentId, flinkDeploymentActionRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<FlinkHfDeploymentResponse> exchangeCreateAction(
            final UUID deploymentId,
            final FlinkDeploymentActionRequest flinkDeploymentActionRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(deploymentId, "deployment_id");
        Objects.requireNonNull(flinkDeploymentActionRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/flink-deployments")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "deployment_id",
                                        Utils.encodePathParam(
                                                "deployment_id", deploymentId, "simple", false)))
                        .addPathSegments("actions")
                        .build();
        return client.call("POST", url)
                .json(flinkDeploymentActionRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(FlinkHfDeploymentResponse.class);
    }

    /**
     * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-deployments}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the page: the response body, its items and the way to the next pages
     */
    public FlinkDeploymentsListPage list(final UUID orgId, final UUID harborId) {
        return list(orgId, harborId, FlinkDeploymentsListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-deployments}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public FlinkDeploymentsListPage list(
            final UUID orgId, final UUID harborId, final FlinkDeploymentsListOptions options) {
        return list(orgId, harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-deployments}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public FlinkDeploymentsListPage list(
            final UUID orgId, final UUID harborId, final RequestOptions requestOptions) {
        return list(orgId, harborId, FlinkDeploymentsListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-deployments}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public FlinkDeploymentsListPage list(
            final UUID orgId,
            final UUID harborId,
            final FlinkDeploymentsListOptions options,
            final RequestOptions requestOptions) {
        return pageOfList(
                exchangeList(orgId, harborId, options, requestOptions).send(),
                orgId,
                harborId,
                options,
                requestOptions);
    }

    HyperfluidHttpClient.Exchange<FlinkHfDeploymentsPage> exchangeList(
            final UUID orgId,
            final UUID harborId,
            final FlinkDeploymentsListOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(orgId, "org_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "org_id",
                                        Utils.encodePathParam("org_id", orgId, "simple", false)))
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("flink-deployments");
        Long value1 = options.page().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("page", Utils.serializeQueryParam(value1));
        }
        Long value2 = options.limit().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value2));
        }
        String value3 = options.search().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("search", value3);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(FlinkHfDeploymentsPage.class);
    }

    private FlinkDeploymentsListPage pageOfList(
            FlinkHfDeploymentsPage response,
            final UUID orgId,
            final UUID harborId,
            final FlinkDeploymentsListOptions options,
            final RequestOptions requestOptions) {
        List<FlinkHfDeploymentResponse> items = itemsOfList(response);
        Long next = nextOfList(response, items, options.page().orElse(0L));
        return new FlinkDeploymentsListPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                list(
                                        orgId,
                                        harborId,
                                        options.toBuilder().page(next).build(),
                                        requestOptions));
    }

    static List<FlinkHfDeploymentResponse> itemsOfList(FlinkHfDeploymentsPage response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static Long nextOfList(
            FlinkHfDeploymentsPage response, List<FlinkHfDeploymentResponse> items, Long current) {
        if (items.isEmpty()) {
            return null;
        }
        return current + 1;
    }

    /**
     * {@code POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-deployments}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createFlinkHfDeploymentRequest the request body
     * @return the response body
     */
    public FlinkHfDeploymentResponse create(
            final UUID orgId,
            final UUID harborId,
            final CreateFlinkHfDeploymentRequest createFlinkHfDeploymentRequest) {
        return create(orgId, harborId, createFlinkHfDeploymentRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-deployments}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createFlinkHfDeploymentRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public FlinkHfDeploymentResponse create(
            final UUID orgId,
            final UUID harborId,
            final CreateFlinkHfDeploymentRequest createFlinkHfDeploymentRequest,
            final RequestOptions requestOptions) {
        return exchangeCreate(orgId, harborId, createFlinkHfDeploymentRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<FlinkHfDeploymentResponse> exchangeCreate(
            final UUID orgId,
            final UUID harborId,
            final CreateFlinkHfDeploymentRequest createFlinkHfDeploymentRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(orgId, "org_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(createFlinkHfDeploymentRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "org_id",
                                        Utils.encodePathParam("org_id", orgId, "simple", false)))
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("flink-deployments")
                        .build();
        return client.call("POST", url)
                .json(createFlinkHfDeploymentRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "422")
                .options(requestOptions)
                .returning(FlinkHfDeploymentResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/flink-deployments/{deployment_id}}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<FlinkHfDeploymentResponse> retrieve(final UUID deploymentId) {
            return retrieve(deploymentId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/flink-deployments/{deployment_id}}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<FlinkHfDeploymentResponse> retrieve(
                final UUID deploymentId, final RequestOptions requestOptions) {
            return FlinkDeployments.this.exchangeRetrieve(deploymentId, requestOptions).sendRaw();
        }

        /**
         * {@code DELETE /api/v1/flink-deployments/{deployment_id}}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(final UUID deploymentId) {
            return delete(deploymentId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/flink-deployments/{deployment_id}}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID deploymentId, final RequestOptions requestOptions) {
            return FlinkDeployments.this.exchangeDelete(deploymentId, requestOptions).sendRaw();
        }

        /**
         * {@code PATCH /api/v1/flink-deployments/{deployment_id}}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param updateFlinkHfDeploymentRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<FlinkHfDeploymentResponse> update(
                final UUID deploymentId,
                final UpdateFlinkHfDeploymentRequest updateFlinkHfDeploymentRequest) {
            return update(deploymentId, updateFlinkHfDeploymentRequest, RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/flink-deployments/{deployment_id}}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param updateFlinkHfDeploymentRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<FlinkHfDeploymentResponse> update(
                final UUID deploymentId,
                final UpdateFlinkHfDeploymentRequest updateFlinkHfDeploymentRequest,
                final RequestOptions requestOptions) {
            return FlinkDeployments.this
                    .exchangeUpdate(deploymentId, updateFlinkHfDeploymentRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/flink-deployments/{deployment_id}/actions}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param flinkDeploymentActionRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<FlinkHfDeploymentResponse> createAction(
                final UUID deploymentId,
                final FlinkDeploymentActionRequest flinkDeploymentActionRequest) {
            return createAction(deploymentId, flinkDeploymentActionRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/flink-deployments/{deployment_id}/actions}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param flinkDeploymentActionRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<FlinkHfDeploymentResponse> createAction(
                final UUID deploymentId,
                final FlinkDeploymentActionRequest flinkDeploymentActionRequest,
                final RequestOptions requestOptions) {
            return FlinkDeployments.this
                    .exchangeCreateAction(
                            deploymentId, flinkDeploymentActionRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-deployments}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and page
         */
        public ApiResponse<FlinkDeploymentsListPage> list(final UUID orgId, final UUID harborId) {
            return list(orgId, harborId, FlinkDeploymentsListOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-deployments}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page
         */
        public ApiResponse<FlinkDeploymentsListPage> list(
                final UUID orgId, final UUID harborId, final FlinkDeploymentsListOptions options) {
            return list(orgId, harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-deployments}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<FlinkDeploymentsListPage> list(
                final UUID orgId, final UUID harborId, final RequestOptions requestOptions) {
            return list(orgId, harborId, FlinkDeploymentsListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-deployments}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<FlinkDeploymentsListPage> list(
                final UUID orgId,
                final UUID harborId,
                final FlinkDeploymentsListOptions options,
                final RequestOptions requestOptions) {
            ApiResponse<FlinkHfDeploymentsPage> response =
                    exchangeList(orgId, harborId, options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfList(response.body(), orgId, harborId, options, requestOptions));
        }

        /**
         * {@code POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-deployments}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createFlinkHfDeploymentRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<FlinkHfDeploymentResponse> create(
                final UUID orgId,
                final UUID harborId,
                final CreateFlinkHfDeploymentRequest createFlinkHfDeploymentRequest) {
            return create(orgId, harborId, createFlinkHfDeploymentRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-deployments}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createFlinkHfDeploymentRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<FlinkHfDeploymentResponse> create(
                final UUID orgId,
                final UUID harborId,
                final CreateFlinkHfDeploymentRequest createFlinkHfDeploymentRequest,
                final RequestOptions requestOptions) {
            return FlinkDeployments.this
                    .exchangeCreate(orgId, harborId, createFlinkHfDeploymentRequest, requestOptions)
                    .sendRaw();
        }
    }
}
