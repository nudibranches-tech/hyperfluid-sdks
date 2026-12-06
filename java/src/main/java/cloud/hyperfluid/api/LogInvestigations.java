// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateLogInvestigationRequest;
import cloud.hyperfluid.models.FollowUpLogInvestigationRequest;
import cloud.hyperfluid.models.LogInvestigationEvent;
import cloud.hyperfluid.models.LogInvestigationFeedbackRequest;
import cloud.hyperfluid.models.LogInvestigationResponse;
import cloud.hyperfluid.models.LogInvestigationSummary;
import cloud.hyperfluid.models.PurgeLogInvestigationsResponse;
import cloud.hyperfluid.models.SteerLogInvestigationRequest;
import cloud.hyperfluid.streaming.EventStream;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code log_investigations} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class LogInvestigations {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public LogInvestigations(HyperfluidHttpClient client) {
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
     * The caller's own runs, newest first. Someone else's runs are never listed.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public List<LogInvestigationSummary> list(final UUID organizationId) {
        return list(organizationId, LogInvestigationsListOptions.none(), RequestOptions.none());
    }

    /**
     * The caller's own runs, newest first. Someone else's runs are never listed.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public List<LogInvestigationSummary> list(
            final UUID organizationId, final LogInvestigationsListOptions options) {
        return list(organizationId, options, RequestOptions.none());
    }

    /**
     * The caller's own runs, newest first. Someone else's runs are never listed.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<LogInvestigationSummary> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return list(organizationId, LogInvestigationsListOptions.none(), requestOptions);
    }

    /**
     * The caller's own runs, newest first. Someone else's runs are never listed.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<LogInvestigationSummary> list(
            final UUID organizationId,
            final LogInvestigationsListOptions options,
            final RequestOptions requestOptions) {
        return exchangeList(organizationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<LogInvestigationSummary>> exchangeList(
            final UUID organizationId,
            final LogInvestigationsListOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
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
                        .addPathSegments("log-investigations");
        String value1 = options.subjectKind().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("subject_kind", value1);
        }
        String value2 = options.subjectId().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("subject_id", value2);
        }
        Long value3 = options.limit().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value3));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<LogInvestigationSummary>>() {});
    }

    /**
     * Starts an investigation from selected log lines.
     *
     * <p>The lines and the question are masked before they are stored. The caller needs the same
     * access as the subject's logs view plus the read permission of the resource itself. One run
     * per member and five per organization at a time.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createLogInvestigationRequest the request body
     * @return the response body
     */
    public LogInvestigationResponse create(
            final UUID organizationId,
            final CreateLogInvestigationRequest createLogInvestigationRequest) {
        return create(organizationId, createLogInvestigationRequest, RequestOptions.none());
    }

    /**
     * Starts an investigation from selected log lines.
     *
     * <p>The lines and the question are masked before they are stored. The caller needs the same
     * access as the subject's logs view plus the read permission of the resource itself. One run
     * per member and five per organization at a time.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createLogInvestigationRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public LogInvestigationResponse create(
            final UUID organizationId,
            final CreateLogInvestigationRequest createLogInvestigationRequest,
            final RequestOptions requestOptions) {
        return exchangeCreate(organizationId, createLogInvestigationRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<LogInvestigationResponse> exchangeCreate(
            final UUID organizationId,
            final CreateLogInvestigationRequest createLogInvestigationRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(createLogInvestigationRequest, "body");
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
                        .addPathSegments("log-investigations")
                        .build();
        return client.call("POST", url)
                .json(createLogInvestigationRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "402",
                        "403",
                        "404",
                        "409",
                        "422",
                        "503")
                .options(requestOptions)
                .returning(LogInvestigationResponse.class);
    }

    /**
     * Deletes members' runs without reading them (organization admins).
     *
     * <p>Optionally only one member's, and only those created before an instant. Audited with the
     * count. Available with the organization rule off.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public PurgeLogInvestigationsResponse deleteAll(final UUID organizationId) {
        return deleteAll(
                organizationId, LogInvestigationsDeleteAllOptions.none(), RequestOptions.none());
    }

    /**
     * Deletes members' runs without reading them (organization admins).
     *
     * <p>Optionally only one member's, and only those created before an instant. Audited with the
     * count. Available with the organization rule off.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public PurgeLogInvestigationsResponse deleteAll(
            final UUID organizationId, final LogInvestigationsDeleteAllOptions options) {
        return deleteAll(organizationId, options, RequestOptions.none());
    }

    /**
     * Deletes members' runs without reading them (organization admins).
     *
     * <p>Optionally only one member's, and only those created before an instant. Audited with the
     * count. Available with the organization rule off.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public PurgeLogInvestigationsResponse deleteAll(
            final UUID organizationId, final RequestOptions requestOptions) {
        return deleteAll(organizationId, LogInvestigationsDeleteAllOptions.none(), requestOptions);
    }

    /**
     * Deletes members' runs without reading them (organization admins).
     *
     * <p>Optionally only one member's, and only those created before an instant. Audited with the
     * count. Available with the organization rule off.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public PurgeLogInvestigationsResponse deleteAll(
            final UUID organizationId,
            final LogInvestigationsDeleteAllOptions options,
            final RequestOptions requestOptions) {
        return exchangeDeleteAll(organizationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<PurgeLogInvestigationsResponse> exchangeDeleteAll(
            final UUID organizationId,
            final LogInvestigationsDeleteAllOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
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
                        .addPathSegments("log-investigations");
        String value1 = options.ownerId().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("owner_id", value1);
        }
        OffsetDateTime value2 = options.before().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("before", Utils.serializeQueryParam(value2));
        }
        return client.call("DELETE", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(PurgeLogInvestigationsResponse.class);
    }

    /**
     * One of the caller's runs, with every event so far and its result.
     *
     * <p>Someone else's run, or one of another organization, is a 404. Available with the
     * organization rule off.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @return the response body
     */
    public LogInvestigationResponse retrieve(final UUID organizationId, final UUID runId) {
        return retrieve(organizationId, runId, RequestOptions.none());
    }

    /**
     * One of the caller's runs, with every event so far and its result.
     *
     * <p>Someone else's run, or one of another organization, is a 404. Available with the
     * organization rule off.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public LogInvestigationResponse retrieve(
            final UUID organizationId, final UUID runId, final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, runId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<LogInvestigationResponse> exchangeRetrieve(
            final UUID organizationId, final UUID runId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(runId, "run_id");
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
                        .addPathSegments("log-investigations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "run_id",
                                        Utils.encodePathParam("run_id", runId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(LogInvestigationResponse.class);
    }

    /**
     * Deletes one of the caller's runs, with its events and history. Available with the
     * organization rule off.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param runId the {@code run_id} path parameter
     */
    public void delete(final UUID organizationId, final UUID runId) {
        delete(organizationId, runId, RequestOptions.none());
    }

    /**
     * Deletes one of the caller's runs, with its events and history. Available with the
     * organization rule off.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(
            final UUID organizationId, final UUID runId, final RequestOptions requestOptions) {
        exchangeDelete(organizationId, runId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID organizationId, final UUID runId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(runId, "run_id");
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
                        .addPathSegments("log-investigations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "run_id",
                                        Utils.encodePathParam("run_id", runId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * Hands the request's own token to the run's worker, exactly as a stream connect does. The
     * console pushes it on every token renewal, so a run never waits for a session while the tab is
     * open.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param runId the {@code run_id} path parameter
     */
    public void credential(final UUID organizationId, final UUID runId) {
        credential(organizationId, runId, RequestOptions.none());
    }

    /**
     * Hands the request's own token to the run's worker, exactly as a stream connect does. The
     * console pushes it on every token renewal, so a run never waits for a session while the tab is
     * open.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void credential(
            final UUID organizationId, final UUID runId, final RequestOptions requestOptions) {
        exchangeCredential(organizationId, runId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeCredential(
            final UUID organizationId, final UUID runId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(runId, "run_id");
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
                        .addPathSegments("log-investigations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "run_id",
                                        Utils.encodePathParam("run_id", runId, "simple", false)))
                        .addPathSegments("credential")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * The events of a run as server-sent events, then live until it ends.
     *
     * <p>Each frame is <code>id: &lt;seq&gt;</code>, <code>event: &lt;kind&gt;</code>, <code>
     * data: &lt;json&gt;</code>; a keep-alive comment every 15 s. Resume with the <code>
     * Last-Event-ID</code> header or <code>?after_seq=</code>. The stream closes itself after its
     * lifetime with an <code>event: reconnect</code>, and at once on a finished run. A stream of
     * the owner's moves the run to this replica and keeps its token fresh.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @return the response body
     */
    public EventStream<LogInvestigationEvent> listEvents(
            final UUID organizationId, final UUID runId) {
        return listEvents(
                organizationId,
                runId,
                LogInvestigationsListEventsOptions.none(),
                RequestOptions.none());
    }

    /**
     * The events of a run as server-sent events, then live until it ends.
     *
     * <p>Each frame is <code>id: &lt;seq&gt;</code>, <code>event: &lt;kind&gt;</code>, <code>
     * data: &lt;json&gt;</code>; a keep-alive comment every 15 s. Resume with the <code>
     * Last-Event-ID</code> header or <code>?after_seq=</code>. The stream closes itself after its
     * lifetime with an <code>event: reconnect</code>, and at once on a finished run. A stream of
     * the owner's moves the run to this replica and keeps its token fresh.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public EventStream<LogInvestigationEvent> listEvents(
            final UUID organizationId,
            final UUID runId,
            final LogInvestigationsListEventsOptions options) {
        return listEvents(organizationId, runId, options, RequestOptions.none());
    }

    /**
     * The events of a run as server-sent events, then live until it ends.
     *
     * <p>Each frame is <code>id: &lt;seq&gt;</code>, <code>event: &lt;kind&gt;</code>, <code>
     * data: &lt;json&gt;</code>; a keep-alive comment every 15 s. Resume with the <code>
     * Last-Event-ID</code> header or <code>?after_seq=</code>. The stream closes itself after its
     * lifetime with an <code>event: reconnect</code>, and at once on a finished run. A stream of
     * the owner's moves the run to this replica and keeps its token fresh.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public EventStream<LogInvestigationEvent> listEvents(
            final UUID organizationId, final UUID runId, final RequestOptions requestOptions) {
        return listEvents(
                organizationId, runId, LogInvestigationsListEventsOptions.none(), requestOptions);
    }

    /**
     * The events of a run as server-sent events, then live until it ends.
     *
     * <p>Each frame is <code>id: &lt;seq&gt;</code>, <code>event: &lt;kind&gt;</code>, <code>
     * data: &lt;json&gt;</code>; a keep-alive comment every 15 s. Resume with the <code>
     * Last-Event-ID</code> header or <code>?after_seq=</code>. The stream closes itself after its
     * lifetime with an <code>event: reconnect</code>, and at once on a finished run. A stream of
     * the owner's moves the run to this replica and keeps its token fresh.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public EventStream<LogInvestigationEvent> listEvents(
            final UUID organizationId,
            final UUID runId,
            final LogInvestigationsListEventsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListEvents(organizationId, runId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<EventStream<LogInvestigationEvent>> exchangeListEvents(
            final UUID organizationId,
            final UUID runId,
            final LogInvestigationsListEventsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(runId, "run_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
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
                        .addPathSegments("log-investigations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "run_id",
                                        Utils.encodePathParam("run_id", runId, "simple", false)))
                        .addPathSegments("events");
        Long value1 = options.afterSeq().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("after_seq", Utils.serializeQueryParam(value1));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "429")
                .options(requestOptions)
                .returningEvents(LogInvestigationEvent.class);
    }

    /**
     * Was the result useful? Available with the rule off.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param logInvestigationFeedbackRequest the request body
     */
    public void feedback(
            final UUID organizationId,
            final UUID runId,
            final LogInvestigationFeedbackRequest logInvestigationFeedbackRequest) {
        feedback(organizationId, runId, logInvestigationFeedbackRequest, RequestOptions.none());
    }

    /**
     * Was the result useful? Available with the rule off.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param logInvestigationFeedbackRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void feedback(
            final UUID organizationId,
            final UUID runId,
            final LogInvestigationFeedbackRequest logInvestigationFeedbackRequest,
            final RequestOptions requestOptions) {
        exchangeFeedback(organizationId, runId, logInvestigationFeedbackRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeFeedback(
            final UUID organizationId,
            final UUID runId,
            final LogInvestigationFeedbackRequest logInvestigationFeedbackRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(runId, "run_id");
        Objects.requireNonNull(logInvestigationFeedbackRequest, "body");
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
                        .addPathSegments("log-investigations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "run_id",
                                        Utils.encodePathParam("run_id", runId, "simple", false)))
                        .addPathSegments("feedback")
                        .build();
        return client.call("POST", url)
                .json(logInvestigationFeedbackRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * Asks a follow-up on a finished run (a fresh budget for the turn, the history kept; at most
     * three), or resumes a paused one with no message.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param followUpLogInvestigationRequest the request body
     */
    public void createFollowUp(
            final UUID organizationId,
            final UUID runId,
            final FollowUpLogInvestigationRequest followUpLogInvestigationRequest) {
        createFollowUp(
                organizationId, runId, followUpLogInvestigationRequest, RequestOptions.none());
    }

    /**
     * Asks a follow-up on a finished run (a fresh budget for the turn, the history kept; at most
     * three), or resumes a paused one with no message.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param followUpLogInvestigationRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void createFollowUp(
            final UUID organizationId,
            final UUID runId,
            final FollowUpLogInvestigationRequest followUpLogInvestigationRequest,
            final RequestOptions requestOptions) {
        exchangeCreateFollowUp(
                        organizationId, runId, followUpLogInvestigationRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeCreateFollowUp(
            final UUID organizationId,
            final UUID runId,
            final FollowUpLogInvestigationRequest followUpLogInvestigationRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(runId, "run_id");
        Objects.requireNonNull(followUpLogInvestigationRequest, "body");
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
                        .addPathSegments("log-investigations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "run_id",
                                        Utils.encodePathParam("run_id", runId, "simple", false)))
                        .addPathSegments("follow-ups")
                        .build();
        return client.call("POST", url)
                .json(followUpLogInvestigationRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "402",
                        "403",
                        "404",
                        "409",
                        "422",
                        "503")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * Sends a message to the agent; it reads it at its next step.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param steerLogInvestigationRequest the request body
     */
    public void steer(
            final UUID organizationId,
            final UUID runId,
            final SteerLogInvestigationRequest steerLogInvestigationRequest) {
        steer(organizationId, runId, steerLogInvestigationRequest, RequestOptions.none());
    }

    /**
     * Sends a message to the agent; it reads it at its next step.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param steerLogInvestigationRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void steer(
            final UUID organizationId,
            final UUID runId,
            final SteerLogInvestigationRequest steerLogInvestigationRequest,
            final RequestOptions requestOptions) {
        exchangeSteer(organizationId, runId, steerLogInvestigationRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeSteer(
            final UUID organizationId,
            final UUID runId,
            final SteerLogInvestigationRequest steerLogInvestigationRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(runId, "run_id");
        Objects.requireNonNull(steerLogInvestigationRequest, "body");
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
                        .addPathSegments("log-investigations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "run_id",
                                        Utils.encodePathParam("run_id", runId, "simple", false)))
                        .addPathSegments("steer")
                        .build();
        return client.call("POST", url)
                .json(steerLogInvestigationRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "403",
                        "404",
                        "409",
                        "422",
                        "429")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * Stops a run. The worker sees it within a second, even during a model call; the result stays
     * as far as it got. Available with the rule off.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param runId the {@code run_id} path parameter
     */
    public void stop(final UUID organizationId, final UUID runId) {
        stop(organizationId, runId, RequestOptions.none());
    }

    /**
     * Stops a run. The worker sees it within a second, even during a model call; the result stays
     * as far as it got. Available with the rule off.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void stop(
            final UUID organizationId, final UUID runId, final RequestOptions requestOptions) {
        exchangeStop(organizationId, runId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeStop(
            final UUID organizationId, final UUID runId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(runId, "run_id");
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
                        .addPathSegments("log-investigations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "run_id",
                                        Utils.encodePathParam("run_id", runId, "simple", false)))
                        .addPathSegments("stop")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The caller's own runs, newest first. Someone else's runs are never listed.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<LogInvestigationSummary>> list(final UUID organizationId) {
            return list(organizationId, LogInvestigationsListOptions.none(), RequestOptions.none());
        }

        /**
         * The caller's own runs, newest first. Someone else's runs are never listed.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<List<LogInvestigationSummary>> list(
                final UUID organizationId, final LogInvestigationsListOptions options) {
            return list(organizationId, options, RequestOptions.none());
        }

        /**
         * The caller's own runs, newest first. Someone else's runs are never listed.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<LogInvestigationSummary>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return list(organizationId, LogInvestigationsListOptions.none(), requestOptions);
        }

        /**
         * The caller's own runs, newest first. Someone else's runs are never listed.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<LogInvestigationSummary>> list(
                final UUID organizationId,
                final LogInvestigationsListOptions options,
                final RequestOptions requestOptions) {
            return LogInvestigations.this
                    .exchangeList(organizationId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Starts an investigation from selected log lines.
         *
         * <p>The lines and the question are masked before they are stored. The caller needs the
         * same access as the subject's logs view plus the read permission of the resource itself.
         * One run per member and five per organization at a time.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createLogInvestigationRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<LogInvestigationResponse> create(
                final UUID organizationId,
                final CreateLogInvestigationRequest createLogInvestigationRequest) {
            return create(organizationId, createLogInvestigationRequest, RequestOptions.none());
        }

        /**
         * Starts an investigation from selected log lines.
         *
         * <p>The lines and the question are masked before they are stored. The caller needs the
         * same access as the subject's logs view plus the read permission of the resource itself.
         * One run per member and five per organization at a time.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createLogInvestigationRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<LogInvestigationResponse> create(
                final UUID organizationId,
                final CreateLogInvestigationRequest createLogInvestigationRequest,
                final RequestOptions requestOptions) {
            return LogInvestigations.this
                    .exchangeCreate(organizationId, createLogInvestigationRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * Deletes members' runs without reading them (organization admins).
         *
         * <p>Optionally only one member's, and only those created before an instant. Audited with
         * the count. Available with the organization rule off.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<PurgeLogInvestigationsResponse> deleteAll(final UUID organizationId) {
            return deleteAll(
                    organizationId,
                    LogInvestigationsDeleteAllOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Deletes members' runs without reading them (organization admins).
         *
         * <p>Optionally only one member's, and only those created before an instant. Audited with
         * the count. Available with the organization rule off.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<PurgeLogInvestigationsResponse> deleteAll(
                final UUID organizationId, final LogInvestigationsDeleteAllOptions options) {
            return deleteAll(organizationId, options, RequestOptions.none());
        }

        /**
         * Deletes members' runs without reading them (organization admins).
         *
         * <p>Optionally only one member's, and only those created before an instant. Audited with
         * the count. Available with the organization rule off.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<PurgeLogInvestigationsResponse> deleteAll(
                final UUID organizationId, final RequestOptions requestOptions) {
            return deleteAll(
                    organizationId, LogInvestigationsDeleteAllOptions.none(), requestOptions);
        }

        /**
         * Deletes members' runs without reading them (organization admins).
         *
         * <p>Optionally only one member's, and only those created before an instant. Audited with
         * the count. Available with the organization rule off.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<PurgeLogInvestigationsResponse> deleteAll(
                final UUID organizationId,
                final LogInvestigationsDeleteAllOptions options,
                final RequestOptions requestOptions) {
            return LogInvestigations.this
                    .exchangeDeleteAll(organizationId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * One of the caller's runs, with every event so far and its result.
         *
         * <p>Someone else's run, or one of another organization, is a 404. Available with the
         * organization rule off.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<LogInvestigationResponse> retrieve(
                final UUID organizationId, final UUID runId) {
            return retrieve(organizationId, runId, RequestOptions.none());
        }

        /**
         * One of the caller's runs, with every event so far and its result.
         *
         * <p>Someone else's run, or one of another organization, is a 404. Available with the
         * organization rule off.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<LogInvestigationResponse> retrieve(
                final UUID organizationId, final UUID runId, final RequestOptions requestOptions) {
            return LogInvestigations.this
                    .exchangeRetrieve(organizationId, runId, requestOptions)
                    .sendRaw();
        }

        /**
         * Deletes one of the caller's runs, with its events and history. Available with the
         * organization rule off.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(final UUID organizationId, final UUID runId) {
            return delete(organizationId, runId, RequestOptions.none());
        }

        /**
         * Deletes one of the caller's runs, with its events and history. Available with the
         * organization rule off.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId, final UUID runId, final RequestOptions requestOptions) {
            return LogInvestigations.this
                    .exchangeDelete(organizationId, runId, requestOptions)
                    .sendRaw();
        }

        /**
         * Hands the request's own token to the run's worker, exactly as a stream connect does. The
         * console pushes it on every token renewal, so a run never waits for a session while the
         * tab is open.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> credential(final UUID organizationId, final UUID runId) {
            return credential(organizationId, runId, RequestOptions.none());
        }

        /**
         * Hands the request's own token to the run's worker, exactly as a stream connect does. The
         * console pushes it on every token renewal, so a run never waits for a session while the
         * tab is open.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> credential(
                final UUID organizationId, final UUID runId, final RequestOptions requestOptions) {
            return LogInvestigations.this
                    .exchangeCredential(organizationId, runId, requestOptions)
                    .sendRaw();
        }

        /**
         * The events of a run as server-sent events, then live until it ends.
         *
         * <p>Each frame is <code>id: &lt;seq&gt;</code>, <code>event: &lt;kind&gt;</code>, <code>
         * data: &lt;json&gt;</code>; a keep-alive comment every 15 s. Resume with the <code>
         * Last-Event-ID</code> header or <code>?after_seq=</code>. The stream closes itself after
         * its lifetime with an <code>event: reconnect</code>, and at once on a finished run. A
         * stream of the owner's moves the run to this replica and keeps its token fresh.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<EventStream<LogInvestigationEvent>> listEvents(
                final UUID organizationId, final UUID runId) {
            return listEvents(
                    organizationId,
                    runId,
                    LogInvestigationsListEventsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * The events of a run as server-sent events, then live until it ends.
         *
         * <p>Each frame is <code>id: &lt;seq&gt;</code>, <code>event: &lt;kind&gt;</code>, <code>
         * data: &lt;json&gt;</code>; a keep-alive comment every 15 s. Resume with the <code>
         * Last-Event-ID</code> header or <code>?after_seq=</code>. The stream closes itself after
         * its lifetime with an <code>event: reconnect</code>, and at once on a finished run. A
         * stream of the owner's moves the run to this replica and keeps its token fresh.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<EventStream<LogInvestigationEvent>> listEvents(
                final UUID organizationId,
                final UUID runId,
                final LogInvestigationsListEventsOptions options) {
            return listEvents(organizationId, runId, options, RequestOptions.none());
        }

        /**
         * The events of a run as server-sent events, then live until it ends.
         *
         * <p>Each frame is <code>id: &lt;seq&gt;</code>, <code>event: &lt;kind&gt;</code>, <code>
         * data: &lt;json&gt;</code>; a keep-alive comment every 15 s. Resume with the <code>
         * Last-Event-ID</code> header or <code>?after_seq=</code>. The stream closes itself after
         * its lifetime with an <code>event: reconnect</code>, and at once on a finished run. A
         * stream of the owner's moves the run to this replica and keeps its token fresh.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<EventStream<LogInvestigationEvent>> listEvents(
                final UUID organizationId, final UUID runId, final RequestOptions requestOptions) {
            return listEvents(
                    organizationId,
                    runId,
                    LogInvestigationsListEventsOptions.none(),
                    requestOptions);
        }

        /**
         * The events of a run as server-sent events, then live until it ends.
         *
         * <p>Each frame is <code>id: &lt;seq&gt;</code>, <code>event: &lt;kind&gt;</code>, <code>
         * data: &lt;json&gt;</code>; a keep-alive comment every 15 s. Resume with the <code>
         * Last-Event-ID</code> header or <code>?after_seq=</code>. The stream closes itself after
         * its lifetime with an <code>event: reconnect</code>, and at once on a finished run. A
         * stream of the owner's moves the run to this replica and keeps its token fresh.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<EventStream<LogInvestigationEvent>> listEvents(
                final UUID organizationId,
                final UUID runId,
                final LogInvestigationsListEventsOptions options,
                final RequestOptions requestOptions) {
            return LogInvestigations.this
                    .exchangeListEvents(organizationId, runId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Was the result useful? Available with the rule off.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param logInvestigationFeedbackRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> feedback(
                final UUID organizationId,
                final UUID runId,
                final LogInvestigationFeedbackRequest logInvestigationFeedbackRequest) {
            return feedback(
                    organizationId, runId, logInvestigationFeedbackRequest, RequestOptions.none());
        }

        /**
         * Was the result useful? Available with the rule off.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param logInvestigationFeedbackRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> feedback(
                final UUID organizationId,
                final UUID runId,
                final LogInvestigationFeedbackRequest logInvestigationFeedbackRequest,
                final RequestOptions requestOptions) {
            return LogInvestigations.this
                    .exchangeFeedback(
                            organizationId, runId, logInvestigationFeedbackRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * Asks a follow-up on a finished run (a fresh budget for the turn, the history kept; at
         * most three), or resumes a paused one with no message.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param followUpLogInvestigationRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> createFollowUp(
                final UUID organizationId,
                final UUID runId,
                final FollowUpLogInvestigationRequest followUpLogInvestigationRequest) {
            return createFollowUp(
                    organizationId, runId, followUpLogInvestigationRequest, RequestOptions.none());
        }

        /**
         * Asks a follow-up on a finished run (a fresh budget for the turn, the history kept; at
         * most three), or resumes a paused one with no message.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param followUpLogInvestigationRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> createFollowUp(
                final UUID organizationId,
                final UUID runId,
                final FollowUpLogInvestigationRequest followUpLogInvestigationRequest,
                final RequestOptions requestOptions) {
            return LogInvestigations.this
                    .exchangeCreateFollowUp(
                            organizationId, runId, followUpLogInvestigationRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * Sends a message to the agent; it reads it at its next step.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param steerLogInvestigationRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> steer(
                final UUID organizationId,
                final UUID runId,
                final SteerLogInvestigationRequest steerLogInvestigationRequest) {
            return steer(
                    organizationId, runId, steerLogInvestigationRequest, RequestOptions.none());
        }

        /**
         * Sends a message to the agent; it reads it at its next step.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param steerLogInvestigationRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> steer(
                final UUID organizationId,
                final UUID runId,
                final SteerLogInvestigationRequest steerLogInvestigationRequest,
                final RequestOptions requestOptions) {
            return LogInvestigations.this
                    .exchangeSteer(
                            organizationId, runId, steerLogInvestigationRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * Stops a run. The worker sees it within a second, even during a model call; the result
         * stays as far as it got. Available with the rule off.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> stop(final UUID organizationId, final UUID runId) {
            return stop(organizationId, runId, RequestOptions.none());
        }

        /**
         * Stops a run. The worker sees it within a second, even during a model call; the result
         * stays as far as it got. Available with the rule off.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> stop(
                final UUID organizationId, final UUID runId, final RequestOptions requestOptions) {
            return LogInvestigations.this
                    .exchangeStop(organizationId, runId, requestOptions)
                    .sendRaw();
        }
    }
}
