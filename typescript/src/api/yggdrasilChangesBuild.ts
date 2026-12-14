// this file is @generated

import { type BuildRequest, BuildRequestSerializer } from "../models/buildRequest.js";
import { type BuildStarted, BuildStartedSerializer } from "../models/buildStarted.js";
import { type ProgressEvent, ProgressEventSerializer } from "../models/progressEvent.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";
import type { Stream } from "../streaming.js";

/**
 * The yggdrasil changes build operations, reached through the client's `yggdrasil.changes.build`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class YggdrasilChangesBuild {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * Build: the AI Tasks of the current Plan run in one run of the Builder ("Build it" first makes
   * the Plan of a contained Change); with no AI Task left, the head is built.
   */
  public create(
    organizationId: string,
    harborId: string,
    changeId: string,
    buildRequest: BuildRequest,
    requestOptions?: RequestOptions
  ): APIPromise<BuildStarted> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/build"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("change_id", changeId, "simple", false);
    request.setBody(BuildRequestSerializer.serialize(buildRequest));
    return request.send(this.requestCtx, BuildStartedSerializer.parse, requestOptions);
  }

  /**
   * Start the Builder as `POST .../changes/{change_id}/build` does, step by step: `steps`, a `step`
   * as each begins (the plan when there is none yet, then the Builder), `started`, then `done`, or
   * `failed` with the refusal of the step under way.
   */
  public stream(
    organizationId: string,
    harborId: string,
    changeId: string,
    buildRequest: BuildRequest,
    requestOptions?: RequestOptions
  ): APIPromise<Stream<ProgressEvent>> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/build/stream"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("change_id", changeId, "simple", false);
    request.setBody(BuildRequestSerializer.serialize(buildRequest));
    return request.sendJsonStream(
      this.requestCtx,
      ProgressEventSerializer.parse,
      requestOptions
    );
  }
}
