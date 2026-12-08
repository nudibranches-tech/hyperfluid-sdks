// this file is @generated

import {
  type WorkloadDetail,
  WorkloadDetailSerializer,
} from "../models/workloadDetail.js";
import { type WorkloadKind, WorkloadKindSerializer } from "../models/workloadKind.js";
import { type WorkloadRow, WorkloadRowSerializer } from "../models/workloadRow.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The workload security workloads operations, reached through the client's `workloadSecurity.workloads`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class WorkloadSecurityWorkloads {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/workloads`. */
  public list(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<WorkloadRow[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/workloads"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          WorkloadRowSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/workloads/{namespace}/{kind}/{name}`. */
  public retrieve(
    organizationId: string,
    harborId: string,
    namespace: string,
    kind: WorkloadKind,
    name: string,
    requestOptions?: RequestOptions
  ): APIPromise<WorkloadDetail> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/workloads/{namespace}/{kind}/{name}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setPathParam("namespace", namespace);
    request.setStyledPathParam(
      "kind",
      WorkloadKindSerializer.serialize(kind),
      "simple",
      false
    );
    request.setPathParam("name", name);
    return request.send(this.requestCtx, WorkloadDetailSerializer.parse, requestOptions);
  }
}
