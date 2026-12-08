// this file is @generated

import {
  type CreateLogInvestigationRequest,
  CreateLogInvestigationRequestSerializer,
} from "../models/createLogInvestigationRequest.js";
import {
  type FollowUpLogInvestigationRequest,
  FollowUpLogInvestigationRequestSerializer,
} from "../models/followUpLogInvestigationRequest.js";
import {
  type LogInvestigationEvent,
  LogInvestigationEventSerializer,
} from "../models/logInvestigationEvent.js";
import {
  type LogInvestigationFeedbackRequest,
  LogInvestigationFeedbackRequestSerializer,
} from "../models/logInvestigationFeedbackRequest.js";
import {
  type LogInvestigationResponse,
  LogInvestigationResponseSerializer,
} from "../models/logInvestigationResponse.js";
import {
  type LogInvestigationSummary,
  LogInvestigationSummarySerializer,
} from "../models/logInvestigationSummary.js";
import {
  type PurgeLogInvestigationsResponse,
  PurgeLogInvestigationsResponseSerializer,
} from "../models/purgeLogInvestigationsResponse.js";
import {
  type SteerLogInvestigationRequest,
  SteerLogInvestigationRequestSerializer,
} from "../models/steerLogInvestigationRequest.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";
import type { Stream } from "../streaming.js";

/** The query and header parameters of `list`. */
export interface LogInvestigationsListOptions {
  /** `container_app`, `managed_postgresql` or `organization`. */
  subjectKind?: string | undefined;
  subjectId?: string | undefined;
  /** At most 20 (the default). */
  limit?: number | undefined;
}

/** The query and header parameters of `deleteAll`. */
export interface LogInvestigationsDeleteAllOptions {
  /** Only the runs of this member (their OIDC subject). */
  ownerId?: string | undefined;
  /** Only the runs created before this instant. */
  before?: Date | undefined;
}

/** The query and header parameters of `listEvents`. */
export interface LogInvestigationsListEventsOptions {
  /**
   * Resume after this event. The `Last-Event-ID` header does the same, and
   * wins when both are sent.
   */
  afterSeq?: number | undefined;
}

/**
 * The log investigations operations, reached through the client's `logInvestigations`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class LogInvestigations {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The caller's own runs, newest first. Someone else's runs are never listed. */
  public list(
    organizationId: string,
    options?: LogInvestigationsListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<LogInvestigationSummary[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/log-investigations"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("subject_kind", options?.subjectKind);
    request.setQueryParam("subject_id", options?.subjectId);
    request.setQueryParam("limit", options?.limit);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          LogInvestigationSummarySerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /**
   * Starts an investigation from selected log lines.
   *
   * The lines and the question are masked before they are stored. The caller
   * needs the same access as the subject's logs view plus the read permission of
   * the resource itself. One run per member and five per organization at a
   * time.
   */
  public create(
    organizationId: string,
    createLogInvestigationRequest: CreateLogInvestigationRequest,
    requestOptions?: RequestOptions
  ): APIPromise<LogInvestigationResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/log-investigations"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(
      CreateLogInvestigationRequestSerializer.serialize(createLogInvestigationRequest)
    );
    return request.send(
      this.requestCtx,
      LogInvestigationResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Deletes members' runs without reading them (organization admins).
   *
   * Optionally only one member's, and only those created before an instant.
   * Audited with the count. Available with the organization rule off.
   */
  public deleteAll(
    organizationId: string,
    options?: LogInvestigationsDeleteAllOptions,
    requestOptions?: RequestOptions
  ): APIPromise<PurgeLogInvestigationsResponse> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/log-investigations"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("owner_id", options?.ownerId);
    request.setQueryParam("before", options?.before);
    return request.send(
      this.requestCtx,
      PurgeLogInvestigationsResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * One of the caller's runs, with every event so far and its result.
   *
   * Someone else's run, or one of another organization, is a 404. Available
   * with the organization rule off.
   */
  public retrieve(
    organizationId: string,
    runId: string,
    requestOptions?: RequestOptions
  ): APIPromise<LogInvestigationResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/log-investigations/{run_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("run_id", runId, "simple", false);
    return request.send(
      this.requestCtx,
      LogInvestigationResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Deletes one of the caller's runs, with its events and history.
   * Available with the organization rule off.
   */
  public delete(
    organizationId: string,
    runId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/log-investigations/{run_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("run_id", runId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /**
   * Hands the request's own token to the run's worker, exactly as a stream
   * connect does. The console pushes it on every token renewal, so a run never
   * waits for a session while the tab is open.
   */
  public credential(
    organizationId: string,
    runId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/log-investigations/{run_id}/credential"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("run_id", runId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /**
   * The events of a run as server-sent events, then live until it ends.
   *
   * Each frame is `id: <seq>`, `event: <kind>`, `data: <json>`; a keep-alive
   * comment every 15 s. Resume with the `Last-Event-ID` header or `?after_seq=`.
   * The stream closes itself after its lifetime with an `event: reconnect`, and
   * at once on a finished run. A stream of the owner's moves the run to this
   * replica and keeps its token fresh.
   */
  public listEvents(
    organizationId: string,
    runId: string,
    options?: LogInvestigationsListEventsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<Stream<LogInvestigationEvent>> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/log-investigations/{run_id}/events"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("run_id", runId, "simple", false);
    request.setQueryParam("after_seq", options?.afterSeq);
    return request.sendJsonStream(
      this.requestCtx,
      LogInvestigationEventSerializer.parse,
      requestOptions
    );
  }

  /** Was the result useful? Available with the rule off. */
  public feedback(
    organizationId: string,
    runId: string,
    logInvestigationFeedbackRequest: LogInvestigationFeedbackRequest,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/log-investigations/{run_id}/feedback"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("run_id", runId, "simple", false);
    request.setBody(
      LogInvestigationFeedbackRequestSerializer.serialize(logInvestigationFeedbackRequest)
    );
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /**
   * Asks a follow-up on a finished run (a fresh budget for the turn, the
   * history kept; at most three), or resumes a paused one with no message.
   */
  public createFollowUp(
    organizationId: string,
    runId: string,
    followUpLogInvestigationRequest: FollowUpLogInvestigationRequest,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/log-investigations/{run_id}/follow-ups"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("run_id", runId, "simple", false);
    request.setBody(
      FollowUpLogInvestigationRequestSerializer.serialize(followUpLogInvestigationRequest)
    );
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** Sends a message to the agent; it reads it at its next step. */
  public steer(
    organizationId: string,
    runId: string,
    steerLogInvestigationRequest: SteerLogInvestigationRequest,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/log-investigations/{run_id}/steer"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("run_id", runId, "simple", false);
    request.setBody(
      SteerLogInvestigationRequestSerializer.serialize(steerLogInvestigationRequest)
    );
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /**
   * Stops a run. The worker sees it within a second, even during a model call;
   * the result stays as far as it got. Available with the rule off.
   */
  public stop(
    organizationId: string,
    runId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/log-investigations/{run_id}/stop"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("run_id", runId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
