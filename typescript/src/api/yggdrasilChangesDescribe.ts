// this file is @generated

import { type DescribeView, DescribeViewSerializer } from "../models/describeView.js";
import {
  type DropDescribeRequest,
  DropDescribeRequestSerializer,
} from "../models/dropDescribeRequest.js";
import {
  type KeepDescribeRequest,
  KeepDescribeRequestSerializer,
} from "../models/keepDescribeRequest.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The yggdrasil changes describe operations, reached through the client's `yggdrasil.changes.describe`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class YggdrasilChangesDescribe {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * The proposals of a describe Change, each with its origin and what became of it, the crawl and
   * the Assistant at work. One database read.
   */
  public retrieve(
    organizationId: string,
    harborId: string,
    changeId: string,
    requestOptions?: RequestOptions
  ): APIPromise<DescribeView> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/describe"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("change_id", changeId, "simple", false);
    return request.send(this.requestCtx, DescribeViewSerializer.parse, requestOptions);
  }

  /** Ask the Assistant again, after it failed or stopped. */
  public assistant(
    organizationId: string,
    harborId: string,
    changeId: string,
    requestOptions?: RequestOptions
  ): APIPromise<DescribeView> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/describe/assistant"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("change_id", changeId, "simple", false);
    return request.send(this.requestCtx, DescribeViewSerializer.parse, requestOptions);
  }

  /** Drop proposals: they stay out of the Spec. */
  public drop(
    organizationId: string,
    harborId: string,
    changeId: string,
    dropDescribeRequest: DropDescribeRequest,
    requestOptions?: RequestOptions
  ): APIPromise<DescribeView> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/describe/drop"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("change_id", changeId, "simple", false);
    request.setBody(DropDescribeRequestSerializer.serialize(dropDescribeRequest));
    return request.send(this.requestCtx, DescribeViewSerializer.parse, requestOptions);
  }

  /**
   * Keep proposals (as proposed, or with the person's words), or every proposal read from files:
   * written to the branch as the caller.
   */
  public keep(
    organizationId: string,
    harborId: string,
    changeId: string,
    keepDescribeRequest: KeepDescribeRequest,
    requestOptions?: RequestOptions
  ): APIPromise<DescribeView> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/describe/keep"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("change_id", changeId, "simple", false);
    request.setBody(KeepDescribeRequestSerializer.serialize(keepDescribeRequest));
    return request.send(this.requestCtx, DescribeViewSerializer.parse, requestOptions);
  }
}
