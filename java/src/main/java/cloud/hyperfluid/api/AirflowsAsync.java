// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AirflowCrdSpecResponse;
import cloud.hyperfluid.models.AirflowResponse;
import cloud.hyperfluid.models.CreateAirflowCrdRequestBody;
import cloud.hyperfluid.models.PatchAirflowCrdRequestBody;
import cloud.hyperfluid.models.RefreshAirflowDagsResponse;
import cloud.hyperfluid.streaming.EventStream;
import cloud.hyperfluid.streaming.SseEvent;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code airflows} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class AirflowsAsync {
    private final Airflows sync;
    private final WithRawResponse withRawResponse;

    private final AirflowsPodsAsync pods;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public AirflowsAsync(Airflows sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.pods = new AirflowsPodsAsync(sync.pods());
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
     * The {@code pods} operations.
     *
     * @return the operations
     */
    public AirflowsPodsAsync pods() {
        return pods;
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/airflows/{instance_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<AirflowResponse> retrieve(
            final UUID organizationId, final UUID instanceId) {
        return retrieve(organizationId, instanceId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/airflows/{instance_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AirflowResponse> retrieve(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, instanceId, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<AirflowCrdSpecResponse> retrieveCrd(
            final UUID organizationId, final UUID instanceId) {
        return retrieveCrd(organizationId, instanceId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AirflowCrdSpecResponse> retrieveCrd(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveCrd(organizationId, instanceId, requestOptions).sendAsync();
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/airflows/{instance_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteCrd(final UUID organizationId, final UUID instanceId) {
        return deleteCrd(organizationId, instanceId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/airflows/{instance_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteCrd(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return sync.exchangeDeleteCrd(organizationId, instanceId, requestOptions).sendAsync();
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/airflows/{instance_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param patchAirflowCrdRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateCrd(
            final UUID organizationId,
            final UUID instanceId,
            final PatchAirflowCrdRequestBody patchAirflowCrdRequestBody) {
        return updateCrd(
                organizationId, instanceId, patchAirflowCrdRequestBody, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/airflows/{instance_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param patchAirflowCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateCrd(
            final UUID organizationId,
            final UUID instanceId,
            final PatchAirflowCrdRequestBody patchAirflowCrdRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateCrd(
                        organizationId, instanceId, patchAirflowCrdRequestBody, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/airflows/{instance_id}/dags/refresh}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<RefreshAirflowDagsResponse> refreshDags(
            final UUID organizationId, final UUID instanceId) {
        return refreshDags(organizationId, instanceId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/airflows/{instance_id}/dags/refresh}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RefreshAirflowDagsResponse> refreshDags(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return sync.exchangeRefreshDags(organizationId, instanceId, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<EventStream<SseEvent>> listLogs(
            final UUID organizationId, final UUID instanceId) {
        return listLogs(
                organizationId, instanceId, AirflowsListLogsOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<EventStream<SseEvent>> listLogs(
            final UUID organizationId,
            final UUID instanceId,
            final AirflowsListLogsOptions options) {
        return listLogs(organizationId, instanceId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<EventStream<SseEvent>> listLogs(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return listLogs(organizationId, instanceId, AirflowsListLogsOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<EventStream<SseEvent>> listLogs(
            final UUID organizationId,
            final UUID instanceId,
            final AirflowsListLogsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListLogs(organizationId, instanceId, options, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/airflows/{instance_id}/restart}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> restart(final UUID organizationId, final UUID instanceId) {
        return restart(organizationId, instanceId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/airflows/{instance_id}/restart}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> restart(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return sync.exchangeRestart(organizationId, instanceId, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/airflows}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<AirflowResponse>> list(
            final UUID organizationId, final UUID harborId) {
        return list(organizationId, harborId, AirflowsListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/airflows}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<AirflowResponse>> list(
            final UUID organizationId, final UUID harborId, final AirflowsListOptions options) {
        return list(organizationId, harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/airflows}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<AirflowResponse>> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return list(organizationId, harborId, AirflowsListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/airflows}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<AirflowResponse>> list(
            final UUID organizationId,
            final UUID harborId,
            final AirflowsListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, harborId, options, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/airflows/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createAirflowCrdRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<AirflowResponse> createCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateAirflowCrdRequestBody createAirflowCrdRequestBody) {
        return createCrd(
                organizationId, harborId, createAirflowCrdRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/airflows/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createAirflowCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AirflowResponse> createCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateAirflowCrdRequestBody createAirflowCrdRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateCrd(
                        organizationId, harborId, createAirflowCrdRequestBody, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code pods} operations.
         *
         * @return the operations
         */
        public AirflowsPodsAsync.WithRawResponse pods() {
            return AirflowsAsync.this.pods.withRawResponse();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/airflows/{instance_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AirflowResponse>> retrieve(
                final UUID organizationId, final UUID instanceId) {
            return retrieve(organizationId, instanceId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/airflows/{instance_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AirflowResponse>> retrieve(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, instanceId, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AirflowCrdSpecResponse>> retrieveCrd(
                final UUID organizationId, final UUID instanceId) {
            return retrieveCrd(organizationId, instanceId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AirflowCrdSpecResponse>> retrieveCrd(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveCrd(organizationId, instanceId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/airflows/{instance_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteCrd(
                final UUID organizationId, final UUID instanceId) {
            return deleteCrd(organizationId, instanceId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/airflows/{instance_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteCrd(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteCrd(organizationId, instanceId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/airflows/{instance_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param patchAirflowCrdRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateCrd(
                final UUID organizationId,
                final UUID instanceId,
                final PatchAirflowCrdRequestBody patchAirflowCrdRequestBody) {
            return updateCrd(
                    organizationId, instanceId, patchAirflowCrdRequestBody, RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/airflows/{instance_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param patchAirflowCrdRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateCrd(
                final UUID organizationId,
                final UUID instanceId,
                final PatchAirflowCrdRequestBody patchAirflowCrdRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateCrd(
                            organizationId, instanceId, patchAirflowCrdRequestBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/airflows/{instance_id}/dags/refresh}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RefreshAirflowDagsResponse>> refreshDags(
                final UUID organizationId, final UUID instanceId) {
            return refreshDags(organizationId, instanceId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/airflows/{instance_id}/dags/refresh}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RefreshAirflowDagsResponse>> refreshDags(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return sync.exchangeRefreshDags(organizationId, instanceId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EventStream<SseEvent>>> listLogs(
                final UUID organizationId, final UUID instanceId) {
            return listLogs(
                    organizationId,
                    instanceId,
                    AirflowsListLogsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EventStream<SseEvent>>> listLogs(
                final UUID organizationId,
                final UUID instanceId,
                final AirflowsListLogsOptions options) {
            return listLogs(organizationId, instanceId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EventStream<SseEvent>>> listLogs(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return listLogs(
                    organizationId, instanceId, AirflowsListLogsOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EventStream<SseEvent>>> listLogs(
                final UUID organizationId,
                final UUID instanceId,
                final AirflowsListLogsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListLogs(organizationId, instanceId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/airflows/{instance_id}/restart}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> restart(
                final UUID organizationId, final UUID instanceId) {
            return restart(organizationId, instanceId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/airflows/{instance_id}/restart}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> restart(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return sync.exchangeRestart(organizationId, instanceId, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/airflows}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<AirflowResponse>>> list(
                final UUID organizationId, final UUID harborId) {
            return list(
                    organizationId, harborId, AirflowsListOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/airflows}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<AirflowResponse>>> list(
                final UUID organizationId, final UUID harborId, final AirflowsListOptions options) {
            return list(organizationId, harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/airflows}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<AirflowResponse>>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return list(organizationId, harborId, AirflowsListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/airflows}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<AirflowResponse>>> list(
                final UUID organizationId,
                final UUID harborId,
                final AirflowsListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, harborId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/airflows/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createAirflowCrdRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AirflowResponse>> createCrd(
                final UUID organizationId,
                final UUID harborId,
                final CreateAirflowCrdRequestBody createAirflowCrdRequestBody) {
            return createCrd(
                    organizationId, harborId, createAirflowCrdRequestBody, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/airflows/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createAirflowCrdRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AirflowResponse>> createCrd(
                final UUID organizationId,
                final UUID harborId,
                final CreateAirflowCrdRequestBody createAirflowCrdRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateCrd(
                            organizationId, harborId, createAirflowCrdRequestBody, requestOptions)
                    .sendRawAsync();
        }
    }
}
