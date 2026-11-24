// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateRedTeamScheduleRequest;
import cloud.hyperfluid.models.RedTeamScheduleResponse;
import cloud.hyperfluid.models.UpdateRedTeamScheduleRequest;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code red_team.schedules} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class RedTeamSchedules {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public RedTeamSchedules(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body
     */
    public List<RedTeamScheduleResponse> list(final UUID organizationId, final UUID harborId) {
        return list(organizationId, harborId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<RedTeamScheduleResponse> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return exchangeList(organizationId, harborId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<RedTeamScheduleResponse>> exchangeList(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("red-team/schedules")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<RedTeamScheduleResponse>>() {});
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createRedTeamScheduleRequest the request body
     * @return the response body
     */
    public RedTeamScheduleResponse create(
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
     * @return the response body
     */
    public RedTeamScheduleResponse create(
            final UUID organizationId,
            final UUID harborId,
            final CreateRedTeamScheduleRequest createRedTeamScheduleRequest,
            final RequestOptions requestOptions) {
        return exchangeCreate(
                        organizationId, harborId, createRedTeamScheduleRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<RedTeamScheduleResponse> exchangeCreate(
            final UUID organizationId,
            final UUID harborId,
            final CreateRedTeamScheduleRequest createRedTeamScheduleRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(createRedTeamScheduleRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("red-team/schedules")
                        .build();
        return client.call("POST", url)
                .json(createRedTeamScheduleRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returning(RedTeamScheduleResponse.class);
    }

    /**
     * {@code PUT
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules/{schedule_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param scheduleId the {@code schedule_id} path parameter
     * @param updateRedTeamScheduleRequest the request body
     * @return the response body
     */
    public RedTeamScheduleResponse update(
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
     * @return the response body
     */
    public RedTeamScheduleResponse update(
            final UUID organizationId,
            final UUID harborId,
            final UUID scheduleId,
            final UpdateRedTeamScheduleRequest updateRedTeamScheduleRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdate(
                        organizationId,
                        harborId,
                        scheduleId,
                        updateRedTeamScheduleRequest,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<RedTeamScheduleResponse> exchangeUpdate(
            final UUID organizationId,
            final UUID harborId,
            final UUID scheduleId,
            final UpdateRedTeamScheduleRequest updateRedTeamScheduleRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(scheduleId, "schedule_id");
        Objects.requireNonNull(updateRedTeamScheduleRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("red-team/schedules")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "schedule_id",
                                        Utils.encodePathParam(
                                                "schedule_id", scheduleId, "simple", false)))
                        .build();
        return client.call("PUT", url)
                .json(updateRedTeamScheduleRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returning(RedTeamScheduleResponse.class);
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules/{schedule_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param scheduleId the {@code schedule_id} path parameter
     */
    public void delete(final UUID organizationId, final UUID harborId, final UUID scheduleId) {
        delete(organizationId, harborId, scheduleId, RequestOptions.none());
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules/{schedule_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param scheduleId the {@code schedule_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(
            final UUID organizationId,
            final UUID harborId,
            final UUID scheduleId,
            final RequestOptions requestOptions) {
        exchangeDelete(organizationId, harborId, scheduleId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID organizationId,
            final UUID harborId,
            final UUID scheduleId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(scheduleId, "schedule_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("red-team/schedules")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "schedule_id",
                                        Utils.encodePathParam(
                                                "schedule_id", scheduleId, "simple", false)))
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
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<RedTeamScheduleResponse>> list(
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
         * @return the status, headers and body
         */
        public ApiResponse<List<RedTeamScheduleResponse>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return RedTeamSchedules.this
                    .exchangeList(organizationId, harborId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createRedTeamScheduleRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<RedTeamScheduleResponse> create(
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
         * @return the status, headers and body
         */
        public ApiResponse<RedTeamScheduleResponse> create(
                final UUID organizationId,
                final UUID harborId,
                final CreateRedTeamScheduleRequest createRedTeamScheduleRequest,
                final RequestOptions requestOptions) {
            return RedTeamSchedules.this
                    .exchangeCreate(
                            organizationId, harborId, createRedTeamScheduleRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PUT
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules/{schedule_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param scheduleId the {@code schedule_id} path parameter
         * @param updateRedTeamScheduleRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<RedTeamScheduleResponse> update(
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
         * @return the status, headers and body
         */
        public ApiResponse<RedTeamScheduleResponse> update(
                final UUID organizationId,
                final UUID harborId,
                final UUID scheduleId,
                final UpdateRedTeamScheduleRequest updateRedTeamScheduleRequest,
                final RequestOptions requestOptions) {
            return RedTeamSchedules.this
                    .exchangeUpdate(
                            organizationId,
                            harborId,
                            scheduleId,
                            updateRedTeamScheduleRequest,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules/{schedule_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param scheduleId the {@code schedule_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId,
                final UUID harborId,
                final UUID scheduleId,
                final RequestOptions requestOptions) {
            return RedTeamSchedules.this
                    .exchangeDelete(organizationId, harborId, scheduleId, requestOptions)
                    .sendRaw();
        }
    }
}
