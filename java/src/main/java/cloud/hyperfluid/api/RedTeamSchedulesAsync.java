// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateRedTeamScheduleRequest;
import cloud.hyperfluid.models.RedTeamScheduleResponse;
import cloud.hyperfluid.models.UpdateRedTeamScheduleRequest;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code red_team.schedules} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class RedTeamSchedulesAsync {
    private final RedTeamSchedules sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public RedTeamSchedulesAsync(RedTeamSchedules sync) {
        this.sync = sync;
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
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<RedTeamScheduleResponse>> list(
            final UUID organizationId, final UUID harborId) {
        return list(organizationId, harborId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<RedTeamScheduleResponse>> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, harborId, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createRedTeamScheduleRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<RedTeamScheduleResponse> create(
            final UUID organizationId,
            final UUID harborId,
            final CreateRedTeamScheduleRequest createRedTeamScheduleRequest) {
        return create(
                organizationId, harborId, createRedTeamScheduleRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createRedTeamScheduleRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RedTeamScheduleResponse> create(
            final UUID organizationId,
            final UUID harborId,
            final CreateRedTeamScheduleRequest createRedTeamScheduleRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(
                        organizationId, harborId, createRedTeamScheduleRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code PUT
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules/{schedule_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param scheduleId the {@code schedule_id} path parameter
     * @param updateRedTeamScheduleRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<RedTeamScheduleResponse> update(
            final UUID organizationId,
            final UUID harborId,
            final UUID scheduleId,
            final UpdateRedTeamScheduleRequest updateRedTeamScheduleRequest) {
        return update(
                organizationId,
                harborId,
                scheduleId,
                updateRedTeamScheduleRequest,
                RequestOptions.none());
    }

    /**
     * {@code PUT
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules/{schedule_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param scheduleId the {@code schedule_id} path parameter
     * @param updateRedTeamScheduleRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RedTeamScheduleResponse> update(
            final UUID organizationId,
            final UUID harborId,
            final UUID scheduleId,
            final UpdateRedTeamScheduleRequest updateRedTeamScheduleRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(
                        organizationId,
                        harborId,
                        scheduleId,
                        updateRedTeamScheduleRequest,
                        requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules/{schedule_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param scheduleId the {@code schedule_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId, final UUID harborId, final UUID scheduleId) {
        return delete(organizationId, harborId, scheduleId, RequestOptions.none());
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules/{schedule_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param scheduleId the {@code schedule_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId,
            final UUID harborId,
            final UUID scheduleId,
            final RequestOptions requestOptions) {
        return sync.exchangeDelete(organizationId, harborId, scheduleId, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<RedTeamScheduleResponse>>> list(
                final UUID organizationId, final UUID harborId) {
            return list(organizationId, harborId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<RedTeamScheduleResponse>>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, harborId, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createRedTeamScheduleRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RedTeamScheduleResponse>> create(
                final UUID organizationId,
                final UUID harborId,
                final CreateRedTeamScheduleRequest createRedTeamScheduleRequest) {
            return create(
                    organizationId, harborId, createRedTeamScheduleRequest, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createRedTeamScheduleRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RedTeamScheduleResponse>> create(
                final UUID organizationId,
                final UUID harborId,
                final CreateRedTeamScheduleRequest createRedTeamScheduleRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(
                            organizationId, harborId, createRedTeamScheduleRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PUT
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules/{schedule_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param scheduleId the {@code schedule_id} path parameter
         * @param updateRedTeamScheduleRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RedTeamScheduleResponse>> update(
                final UUID organizationId,
                final UUID harborId,
                final UUID scheduleId,
                final UpdateRedTeamScheduleRequest updateRedTeamScheduleRequest) {
            return update(
                    organizationId,
                    harborId,
                    scheduleId,
                    updateRedTeamScheduleRequest,
                    RequestOptions.none());
        }

        /**
         * {@code PUT
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules/{schedule_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param scheduleId the {@code schedule_id} path parameter
         * @param updateRedTeamScheduleRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RedTeamScheduleResponse>> update(
                final UUID organizationId,
                final UUID harborId,
                final UUID scheduleId,
                final UpdateRedTeamScheduleRequest updateRedTeamScheduleRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(
                            organizationId,
                            harborId,
                            scheduleId,
                            updateRedTeamScheduleRequest,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules/{schedule_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param scheduleId the {@code schedule_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId, final UUID harborId, final UUID scheduleId) {
            return delete(organizationId, harborId, scheduleId, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules/{schedule_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param scheduleId the {@code schedule_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId,
                final UUID harborId,
                final UUID scheduleId,
                final RequestOptions requestOptions) {
            return sync.exchangeDelete(organizationId, harborId, scheduleId, requestOptions)
                    .sendRawAsync();
        }
    }
}
