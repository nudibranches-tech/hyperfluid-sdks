// this file is @generated

import {
  type HelmConversionRunFileResponse,
  HelmConversionRunFileResponseSerializer,
} from "../models/helmConversionRunFileResponse.js";
import {
  type HelmConversionRunResponse,
  HelmConversionRunResponseSerializer,
} from "../models/helmConversionRunResponse.js";
import {
  type StartHelmConversionRunRequest,
  StartHelmConversionRunRequestSerializer,
} from "../models/startHelmConversionRunRequest.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";
import type { BinaryResponse } from "../streaming.js";

/** The query and header parameters of `list`. */
export interface HelmConversionRunsListOptions {
  /** At most this many runs, newest first (default 50, at most 200). */
  limit?: number | undefined;
}

/**
 * The helm conversion runs operations, reached through the client's `helmConversion.runs`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class HelmConversionRuns {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/runs`. */
  public list(
    organizationId: string,
    harborId: string,
    options?: HelmConversionRunsListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<HelmConversionRunResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/runs"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setQueryParam("limit", options?.limit);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          HelmConversionRunResponseSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/runs`. */
  public create(
    organizationId: string,
    harborId: string,
    startHelmConversionRunRequest: StartHelmConversionRunRequest,
    requestOptions?: RequestOptions
  ): APIPromise<HelmConversionRunResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/runs"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(
      StartHelmConversionRunRequestSerializer.serialize(startHelmConversionRunRequest)
    );
    return request.send(
      this.requestCtx,
      HelmConversionRunResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/runs/{run_id}`. */
  public retrieve(
    organizationId: string,
    harborId: string,
    runId: string,
    requestOptions?: RequestOptions
  ): APIPromise<HelmConversionRunResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/runs/{run_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("run_id", runId, "simple", false);
    return request.send(
      this.requestCtx,
      HelmConversionRunResponseSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/runs/{run_id}/cancel`. */
  public cancel(
    organizationId: string,
    harborId: string,
    runId: string,
    requestOptions?: RequestOptions
  ): APIPromise<HelmConversionRunResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/runs/{run_id}/cancel"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("run_id", runId, "simple", false);
    return request.send(
      this.requestCtx,
      HelmConversionRunResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/runs/{run_id}/download`. */
  public download(
    organizationId: string,
    harborId: string,
    runId: string,
    requestOptions?: RequestOptions
  ): APIPromise<BinaryResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/runs/{run_id}/download"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("run_id", runId, "simple", false);
    return request.sendBinary(this.requestCtx, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/runs/{run_id}/files`. */
  public listFiles(
    organizationId: string,
    harborId: string,
    runId: string,
    requestOptions?: RequestOptions
  ): APIPromise<HelmConversionRunFileResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/runs/{run_id}/files"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("run_id", runId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          HelmConversionRunFileResponseSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }
}
