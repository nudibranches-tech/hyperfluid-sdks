// this file is @generated

import {
  type CreateNodeRequest,
  CreateNodeRequestSerializer,
} from "../models/createNodeRequest.js";
import {
  type CreateStreamRequest,
  CreateStreamRequestSerializer,
} from "../models/createStreamRequest.js";
import { type Node, NodeSerializer } from "../models/node.js";
import { type ProgressEvent, ProgressEventSerializer } from "../models/progressEvent.js";
import {
  type UpdateNodeRequest,
  UpdateNodeRequestSerializer,
} from "../models/updateNodeRequest.js";
import { type YggNodeView, YggNodeViewSerializer } from "../models/yggNodeView.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";
import type { Stream } from "../streaming.js";

/**
 * The yggdrasil nodes operations, reached through the client's `yggdrasil.nodes`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class YggdrasilNodes {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * Create a group or a product owned by one of the caller's teams, or by a team created with
   * it (`new_owner_team`, the caller its first member), at the root or in a group that the
   * caller's team owns. A product gets its repository, with
   * the Spec it starts from (empty, the built-in example, or the Assistant's answer
   * to a sentence) as the first commit. A part is declared in the repository and
   * cannot be created here. A product records its template (the one a drafted Spec is put on).
   */
  public create(
    organizationId: string,
    harborId: string,
    createNodeRequest: CreateNodeRequest,
    requestOptions?: RequestOptions
  ): APIPromise<Node> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/nodes"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(CreateNodeRequestSerializer.serialize(createNodeRequest));
    return request.send(this.requestCtx, NodeSerializer.parse, requestOptions);
  }

  /**
   * Create a group or a product as `POST .../nodes` does, step by step: `steps`, then a `step` as
   * each begins (checking, the team, the repository, its starting files, version 1), `created` with
   * the node, and, with `build`, the steps of starting the Builder on version 1 and `started`;
   * `done` at the end, or `failed` with the refusal of the step under way. A product whose Builder
   * could not start is kept: `created` came first, and the build is asked again on its own.
   */
  public stream(
    organizationId: string,
    harborId: string,
    createStreamRequest: CreateStreamRequest,
    requestOptions?: RequestOptions
  ): APIPromise<Stream<ProgressEvent>> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/nodes/stream"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(CreateStreamRequestSerializer.serialize(createStreamRequest));
    return request.sendJsonStream(
      this.requestCtx,
      ProgressEventSerializer.parse,
      requestOptions
    );
  }

  /** A node with its owner, where it sits and what is in it. */
  public retrieve(
    organizationId: string,
    harborId: string,
    nodeId: string,
    requestOptions?: RequestOptions
  ): APIPromise<YggNodeView> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/nodes/{node_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("node_id", nodeId, "simple", false);
    return request.send(this.requestCtx, YggNodeViewSerializer.parse, requestOptions);
  }

  /**
   * Delete a group with nothing in it, or a product with no app and no open Change.
   * A product's repository is archived, never deleted.
   */
  public delete(
    organizationId: string,
    harborId: string,
    nodeId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/nodes/{node_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("node_id", nodeId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /**
   * Rename a node, move it, or change its owner or steward team (the current team
   * must consent and be a member, a holder of `GroupUpdate` repairs a lost one).
   */
  public update(
    organizationId: string,
    harborId: string,
    nodeId: string,
    updateNodeRequest: UpdateNodeRequest,
    requestOptions?: RequestOptions
  ): APIPromise<YggNodeView> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/nodes/{node_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("node_id", nodeId, "simple", false);
    request.setBody(UpdateNodeRequestSerializer.serialize(updateNodeRequest));
    return request.send(this.requestCtx, YggNodeViewSerializer.parse, requestOptions);
  }
}
