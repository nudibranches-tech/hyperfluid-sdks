// this file is @generated

import { type BuildDetail, BuildDetailSerializer } from "../models/buildDetail.js";
import { type BuildLogView, BuildLogViewSerializer } from "../models/buildLogView.js";
import {
  type CaptureSummary,
  CaptureSummarySerializer,
} from "../models/captureSummary.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";
import type { BinaryResponse } from "../streaming.js";

/** The query and header parameters of `retrieveLog`. */
export interface YggdrasilBuildsRetrieveLogOptions {
  /** The first line (from 1); 1 by default. */
  from?: number | undefined;
  /** The last line; 999 lines after `from` by default, never more than 4999 after it. */
  to?: number | undefined;
}

/** The query and header parameters of `retrieveRender`. */
export interface YggdrasilBuildsRetrieveRenderOptions {
  /**
   * The render's DOM hash: a new capture of the same Build is a new URL, so each is cached for
   * good. Not read.
   */
  v?: string | undefined;
}

/**
 * The yggdrasil builds operations, reached through the client's `yggdrasil.builds`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class YggdrasilBuilds {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * A Build: its status, images and tests, each test bound to the Spec items its name proves (read
   * through the Spec at the built commit), those items' text, and the size of its kept log.
   */
  public retrieve(
    organizationId: string,
    harborId: string,
    buildId: string,
    requestOptions?: RequestOptions
  ): APIPromise<BuildDetail> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/builds/{build_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("build_id", buildId, "simple", false);
    return request.send(this.requestCtx, BuildDetailSerializer.parse, requestOptions);
  }

  /** "Capture again": renders the image a Build built, building nothing. */
  public capture(
    organizationId: string,
    harborId: string,
    buildId: string,
    requestOptions?: RequestOptions
  ): APIPromise<CaptureSummary> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/builds/{build_id}/capture"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("build_id", buildId, "simple", false);
    return request.send(this.requestCtx, CaptureSummarySerializer.parse, requestOptions);
  }

  /**
   * Lines of a Build's log as the console keeps it (the image job's output, then the tests'), so
   * the log reads in the console.
   */
  public retrieveLog(
    organizationId: string,
    harborId: string,
    buildId: string,
    options?: YggdrasilBuildsRetrieveLogOptions,
    requestOptions?: RequestOptions
  ): APIPromise<BuildLogView> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/builds/{build_id}/log"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("build_id", buildId, "simple", false);
    request.setQueryParam("from", options?.from);
    request.setQueryParam("to", options?.to);
    return request.send(this.requestCtx, BuildLogViewSerializer.parse, requestOptions);
  }

  /**
   * One render of a Build, streamed from the harbor's object storage: the PNG, or its DOM as text.
   * A render is never generated on read, and a Build's renders never change, so the answer is
   * cached for good (the Design tab adds `?v=<dom hash>`).
   */
  public retrieveRender(
    organizationId: string,
    harborId: string,
    buildId: string,
    screen: string,
    state: string,
    file: string,
    options?: YggdrasilBuildsRetrieveRenderOptions,
    requestOptions?: RequestOptions
  ): APIPromise<BinaryResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/builds/{build_id}/renders/{screen}/{state}/{file}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("build_id", buildId, "simple", false);
    request.setPathParam("screen", screen);
    request.setPathParam("state", state);
    request.setPathParam("file", file);
    request.setQueryParam("v", options?.v);
    return request.sendBinary(this.requestCtx, requestOptions);
  }
}
