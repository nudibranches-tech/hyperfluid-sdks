// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateLogInvestigationRequest;
import cloud.hyperfluid.models.FollowUpLogInvestigationRequest;
import cloud.hyperfluid.models.LogInvestigationEvent;
import cloud.hyperfluid.models.LogInvestigationFeedbackRequest;
import cloud.hyperfluid.models.LogInvestigationResponse;
import cloud.hyperfluid.models.LogInvestigationSummary;
import cloud.hyperfluid.models.PurgeLogInvestigationsResponse;
import cloud.hyperfluid.models.SteerLogInvestigationRequest;
import cloud.hyperfluid.streaming.EventStream;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code log_investigations} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class LogInvestigationsAsync {
    private final LogInvestigations sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public LogInvestigationsAsync(LogInvestigations sync) {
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
     * The caller's own runs, newest first. Someone else's runs are never listed.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<LogInvestigationSummary>> list(final UUID organizationId) {
        return list(organizationId, LogInvestigationsListOptions.none(), RequestOptions.none());
    }

    /**
     * The caller's own runs, newest first. Someone else's runs are never listed.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<LogInvestigationSummary>> list(
            final UUID organizationId, final LogInvestigationsListOptions options) {
        return list(organizationId, options, RequestOptions.none());
    }

    /**
     * The caller's own runs, newest first. Someone else's runs are never listed.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<LogInvestigationSummary>> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return list(organizationId, LogInvestigationsListOptions.none(), requestOptions);
    }

    /**
     * The caller's own runs, newest first. Someone else's runs are never listed.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<LogInvestigationSummary>> list(
            final UUID organizationId,
            final LogInvestigationsListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, options, requestOptions).sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<LogInvestigationResponse> create(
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
     * @return the response body, once received
     */
    public CompletableFuture<LogInvestigationResponse> create(
            final UUID organizationId,
            final CreateLogInvestigationRequest createLogInvestigationRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(organizationId, createLogInvestigationRequest, requestOptions)
                .sendAsync();
    }

    /**
     * Deletes members' runs without reading them (organization admins).
     *
     * <p>Optionally only one member's, and only those created before an instant. Audited with the
     * count. Available with the organization rule off.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<PurgeLogInvestigationsResponse> deleteAll(final UUID organizationId) {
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
     * @return the response body, once received
     */
    public CompletableFuture<PurgeLogInvestigationsResponse> deleteAll(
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
     * @return the response body, once received
     */
    public CompletableFuture<PurgeLogInvestigationsResponse> deleteAll(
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
     * @return the response body, once received
     */
    public CompletableFuture<PurgeLogInvestigationsResponse> deleteAll(
            final UUID organizationId,
            final LogInvestigationsDeleteAllOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeDeleteAll(organizationId, options, requestOptions).sendAsync();
    }

    /**
     * One of the caller's runs, with every event so far and its result.
     *
     * <p>Someone else's run, or one of another organization, is a 404. Available with the
     * organization rule off.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<LogInvestigationResponse> retrieve(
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
     * @return the response body, once received
     */
    public CompletableFuture<LogInvestigationResponse> retrieve(
            final UUID organizationId, final UUID runId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, runId, requestOptions).sendAsync();
    }

    /**
     * Deletes one of the caller's runs, with its events and history. Available with the
     * organization rule off.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(final UUID organizationId, final UUID runId) {
        return delete(organizationId, runId, RequestOptions.none());
    }

    /**
     * Deletes one of the caller's runs, with its events and history. Available with the
     * organization rule off.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId, final UUID runId, final RequestOptions requestOptions) {
        return sync.exchangeDelete(organizationId, runId, requestOptions).sendAsync();
    }

    /**
     * Hands the request's own token to the run's worker, exactly as a stream connect does. The
     * console pushes it on every token renewal, so a run never waits for a session while the tab is
     * open.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> credential(final UUID organizationId, final UUID runId) {
        return credential(organizationId, runId, RequestOptions.none());
    }

    /**
     * Hands the request's own token to the run's worker, exactly as a stream connect does. The
     * console pushes it on every token renewal, so a run never waits for a session while the tab is
     * open.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> credential(
            final UUID organizationId, final UUID runId, final RequestOptions requestOptions) {
        return sync.exchangeCredential(organizationId, runId, requestOptions).sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<EventStream<LogInvestigationEvent>> listEvents(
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
     * @return the response body, once received
     */
    public CompletableFuture<EventStream<LogInvestigationEvent>> listEvents(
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
     * @return the response body, once received
     */
    public CompletableFuture<EventStream<LogInvestigationEvent>> listEvents(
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
     * @return the response body, once received
     */
    public CompletableFuture<EventStream<LogInvestigationEvent>> listEvents(
            final UUID organizationId,
            final UUID runId,
            final LogInvestigationsListEventsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListEvents(organizationId, runId, options, requestOptions).sendAsync();
    }

    /**
     * Was the result useful? Available with the rule off.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param logInvestigationFeedbackRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> feedback(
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> feedback(
            final UUID organizationId,
            final UUID runId,
            final LogInvestigationFeedbackRequest logInvestigationFeedbackRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeFeedback(
                        organizationId, runId, logInvestigationFeedbackRequest, requestOptions)
                .sendAsync();
    }

    /**
     * Asks a follow-up on a finished run (a fresh budget for the turn, the history kept; at most
     * three), or resumes a paused one with no message.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param followUpLogInvestigationRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> createFollowUp(
            final UUID organizationId,
            final UUID runId,
            final FollowUpLogInvestigationRequest followUpLogInvestigationRequest) {
        return createFollowUp(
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> createFollowUp(
            final UUID organizationId,
            final UUID runId,
            final FollowUpLogInvestigationRequest followUpLogInvestigationRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateFollowUp(
                        organizationId, runId, followUpLogInvestigationRequest, requestOptions)
                .sendAsync();
    }

    /**
     * Sends a message to the agent; it reads it at its next step.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param steerLogInvestigationRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> steer(
            final UUID organizationId,
            final UUID runId,
            final SteerLogInvestigationRequest steerLogInvestigationRequest) {
        return steer(organizationId, runId, steerLogInvestigationRequest, RequestOptions.none());
    }

    /**
     * Sends a message to the agent; it reads it at its next step.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param steerLogInvestigationRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> steer(
            final UUID organizationId,
            final UUID runId,
            final SteerLogInvestigationRequest steerLogInvestigationRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeSteer(
                        organizationId, runId, steerLogInvestigationRequest, requestOptions)
                .sendAsync();
    }

    /**
     * Stops a run. The worker sees it within a second, even during a model call; the result stays
     * as far as it got. Available with the rule off.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> stop(final UUID organizationId, final UUID runId) {
        return stop(organizationId, runId, RequestOptions.none());
    }

    /**
     * Stops a run. The worker sees it within a second, even during a model call; the result stays
     * as far as it got. Available with the rule off.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> stop(
            final UUID organizationId, final UUID runId, final RequestOptions requestOptions) {
        return sync.exchangeStop(organizationId, runId, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The caller's own runs, newest first. Someone else's runs are never listed.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<LogInvestigationSummary>>> list(
                final UUID organizationId) {
            return list(organizationId, LogInvestigationsListOptions.none(), RequestOptions.none());
        }

        /**
         * The caller's own runs, newest first. Someone else's runs are never listed.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<LogInvestigationSummary>>> list(
                final UUID organizationId, final LogInvestigationsListOptions options) {
            return list(organizationId, options, RequestOptions.none());
        }

        /**
         * The caller's own runs, newest first. Someone else's runs are never listed.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<LogInvestigationSummary>>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return list(organizationId, LogInvestigationsListOptions.none(), requestOptions);
        }

        /**
         * The caller's own runs, newest first. Someone else's runs are never listed.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<LogInvestigationSummary>>> list(
                final UUID organizationId,
                final LogInvestigationsListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, options, requestOptions).sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<LogInvestigationResponse>> create(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<LogInvestigationResponse>> create(
                final UUID organizationId,
                final CreateLogInvestigationRequest createLogInvestigationRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(
                            organizationId, createLogInvestigationRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Deletes members' runs without reading them (organization admins).
         *
         * <p>Optionally only one member's, and only those created before an instant. Audited with
         * the count. Available with the organization rule off.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PurgeLogInvestigationsResponse>> deleteAll(
                final UUID organizationId) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PurgeLogInvestigationsResponse>> deleteAll(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PurgeLogInvestigationsResponse>> deleteAll(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PurgeLogInvestigationsResponse>> deleteAll(
                final UUID organizationId,
                final LogInvestigationsDeleteAllOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteAll(organizationId, options, requestOptions).sendRawAsync();
        }

        /**
         * One of the caller's runs, with every event so far and its result.
         *
         * <p>Someone else's run, or one of another organization, is a 404. Available with the
         * organization rule off.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<LogInvestigationResponse>> retrieve(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<LogInvestigationResponse>> retrieve(
                final UUID organizationId, final UUID runId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, runId, requestOptions).sendRawAsync();
        }

        /**
         * Deletes one of the caller's runs, with its events and history. Available with the
         * organization rule off.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId, final UUID runId) {
            return delete(organizationId, runId, RequestOptions.none());
        }

        /**
         * Deletes one of the caller's runs, with its events and history. Available with the
         * organization rule off.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId, final UUID runId, final RequestOptions requestOptions) {
            return sync.exchangeDelete(organizationId, runId, requestOptions).sendRawAsync();
        }

        /**
         * Hands the request's own token to the run's worker, exactly as a stream connect does. The
         * console pushes it on every token renewal, so a run never waits for a session while the
         * tab is open.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> credential(
                final UUID organizationId, final UUID runId) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> credential(
                final UUID organizationId, final UUID runId, final RequestOptions requestOptions) {
            return sync.exchangeCredential(organizationId, runId, requestOptions).sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EventStream<LogInvestigationEvent>>> listEvents(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EventStream<LogInvestigationEvent>>> listEvents(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EventStream<LogInvestigationEvent>>> listEvents(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EventStream<LogInvestigationEvent>>> listEvents(
                final UUID organizationId,
                final UUID runId,
                final LogInvestigationsListEventsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListEvents(organizationId, runId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Was the result useful? Available with the rule off.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param logInvestigationFeedbackRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> feedback(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> feedback(
                final UUID organizationId,
                final UUID runId,
                final LogInvestigationFeedbackRequest logInvestigationFeedbackRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeFeedback(
                            organizationId, runId, logInvestigationFeedbackRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Asks a follow-up on a finished run (a fresh budget for the turn, the history kept; at
         * most three), or resumes a paused one with no message.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param followUpLogInvestigationRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> createFollowUp(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> createFollowUp(
                final UUID organizationId,
                final UUID runId,
                final FollowUpLogInvestigationRequest followUpLogInvestigationRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateFollowUp(
                            organizationId, runId, followUpLogInvestigationRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Sends a message to the agent; it reads it at its next step.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param steerLogInvestigationRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> steer(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> steer(
                final UUID organizationId,
                final UUID runId,
                final SteerLogInvestigationRequest steerLogInvestigationRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeSteer(
                            organizationId, runId, steerLogInvestigationRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Stops a run. The worker sees it within a second, even during a model call; the result
         * stays as far as it got. Available with the rule off.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> stop(
                final UUID organizationId, final UUID runId) {
            return stop(organizationId, runId, RequestOptions.none());
        }

        /**
         * Stops a run. The worker sees it within a second, even during a model call; the result
         * stays as far as it got. Available with the rule off.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> stop(
                final UUID organizationId, final UUID runId, final RequestOptions requestOptions) {
            return sync.exchangeStop(organizationId, runId, requestOptions).sendRawAsync();
        }
    }
}
