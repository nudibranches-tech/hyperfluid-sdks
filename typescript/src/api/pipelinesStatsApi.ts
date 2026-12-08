// this file is @generated

import { type PipelineStats, PipelineStatsSerializer } from "../models/pipelineStats.js";
import {
  type PipelinesStats,
  PipelinesStatsSerializer,
} from "../models/pipelinesStats.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `getPipelinesStats`. */
export interface PipelinesStatsApiGetPipelinesStatsOptions {
  /**
   * Restrict the counts and `recent` rows to one harbor of this organization
   * (exact match). Absent covers the whole org. Authorized as the list route
   * is: against this harbor when given, against the whole organization when
   * not.
   */
  harborId?: string | undefined;
}

/**
 * The pipelines stats operations, reached through the client's `pipelines.stats`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class PipelinesStatsApi {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/pipelines/stats`. */
  public getPipelinesStats(
    organizationId: string,
    options?: PipelinesStatsApiGetPipelinesStatsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<PipelinesStats> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/pipelines/stats"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("harbor_id", options?.harborId);
    return request.send(this.requestCtx, PipelinesStatsSerializer.parse, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/stats`. */
  public getPipelineStats(
    organizationId: string,
    pipelineId: string,
    requestOptions?: RequestOptions
  ): APIPromise<PipelineStats> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/stats"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("pipeline_id", pipelineId, "simple", false);
    return request.send(this.requestCtx, PipelineStatsSerializer.parse, requestOptions);
  }
}
