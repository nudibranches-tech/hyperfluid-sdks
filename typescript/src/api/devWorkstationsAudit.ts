// this file is @generated

import {
  type DevWorkstationAuditStatus,
  DevWorkstationAuditStatusSerializer,
} from "../models/devWorkstationAuditStatus.js";
import {
  type DevWorkstationTranscriptEntry,
  DevWorkstationTranscriptEntrySerializer,
} from "../models/devWorkstationTranscriptEntry.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `listDevWorkstationAuditTranscript`. */
export interface DevWorkstationsAuditListDevWorkstationAuditTranscriptOptions {
  /** Restrict to one actor. The common review is "what did this person do". */
  actor?: string | undefined;
  startDate?: Date | undefined;
  endDate?: Date | undefined;
  page?: number | undefined;
  limit?: number | undefined;
}

/**
 * The dev workstations audit operations, reached through the client's `devWorkstationsAudit`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class DevWorkstationsAudit {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/dev/workstations/{id}/audit`. */
  public retrieveDevWorkstationAudit(
    id: string,
    requestOptions?: RequestOptions
  ): APIPromise<DevWorkstationAuditStatus> {
    const request = new HyperfluidRequest("GET", "/api/dev/workstations/{id}/audit");

    request.setStyledPathParam("id", id, "simple", false);
    return request.send(
      this.requestCtx,
      DevWorkstationAuditStatusSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/dev/workstations/{id}/audit/transcript`. */
  public listDevWorkstationAuditTranscript(
    id: string,
    options?: DevWorkstationsAuditListDevWorkstationAuditTranscriptOptions,
    requestOptions?: RequestOptions
  ): APIPromise<DevWorkstationTranscriptEntry[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/dev/workstations/{id}/audit/transcript"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setQueryParam("actor", options?.actor);
    request.setQueryParam("start_date", options?.startDate);
    request.setQueryParam("end_date", options?.endDate);
    request.setQueryParam("page", options?.page);
    request.setQueryParam("limit", options?.limit);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          DevWorkstationTranscriptEntrySerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }
}
