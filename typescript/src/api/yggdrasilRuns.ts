// this file is @generated

import { type RetryRequest, RetryRequestSerializer } from "../models/retryRequest.js";
import {
  type RunTimelineView,
  RunTimelineViewSerializer,
} from "../models/runTimelineView.js";
import {
  type RunTranscriptView,
  RunTranscriptViewSerializer,
} from "../models/runTranscriptView.js";
import { type RunView, RunViewSerializer } from "../models/runView.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The yggdrasil runs operations, reached through the client's `yggdrasil.runs`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class YggdrasilRuns {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * Try again, with a note if need be: the note becomes a review note of a Plan revision and the
   * last paragraph of the prompt.
   */
  public retry(
    organizationId: string,
    harborId: string,
    runId: string,
    retryRequest: RetryRequest,
    requestOptions?: RequestOptions
  ): APIPromise<RunView> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/runs/{run_id}/retry"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("run_id", runId, "simple", false);
    request.setBody(RetryRequestSerializer.serialize(retryRequest));
    return request.send(this.requestCtx, RunViewSerializer.parse, requestOptions);
  }

  /** Stop a run: the agent's turn is aborted and its Tasks go back to do. */
  public stop(
    organizationId: string,
    harborId: string,
    runId: string,
    requestOptions?: RequestOptions
  ): APIPromise<RunView> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/runs/{run_id}/stop"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("run_id", runId, "simple", false);
    return request.send(this.requestCtx, RunViewSerializer.parse, requestOptions);
  }

  /**
   * Where the time and the tokens of a run went: each change of its status or stage with its time,
   * the Build of the commit it pushed and the moment its Preview was up, and the usage split into
   * fresh input, prompt cache read, prompt cache write and output, with the cost. The steps of the
   * Builder, with their duration, are the parts of the run's transcript.
   */
  public retrieveTimeline(
    organizationId: string,
    harborId: string,
    runId: string,
    requestOptions?: RequestOptions
  ): APIPromise<RunTimelineView> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/runs/{run_id}/timeline"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("run_id", runId, "simple", false);
    return request.send(this.requestCtx, RunTimelineViewSerializer.parse, requestOptions);
  }

  /**
   * What the Builder did in a run, as kept (UX revision 9.9 F3): its messages, the commands it ran
   * with their output, the files it edited with their diff. Kept every 10 seconds while the run works and
   * at its end, so it reads after the workstation is gone. Empty, with no `kept_at`, while nothing
   * was kept. Answers with an `ETag`; a matching `If-None-Match` gets a 304.
   */
  public retrieveTranscript(
    organizationId: string,
    harborId: string,
    runId: string,
    requestOptions?: RequestOptions
  ): APIPromise<RunTranscriptView> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/runs/{run_id}/transcript"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("run_id", runId, "simple", false);
    return request.send(
      this.requestCtx,
      RunTranscriptViewSerializer.parse,
      requestOptions
    );
  }
}
