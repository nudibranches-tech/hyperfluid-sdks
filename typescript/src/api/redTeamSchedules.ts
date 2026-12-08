// this file is @generated

import {
  type CreateRedTeamScheduleRequest,
  CreateRedTeamScheduleRequestSerializer,
} from "../models/createRedTeamScheduleRequest.js";
import {
  type RedTeamScheduleResponse,
  RedTeamScheduleResponseSerializer,
} from "../models/redTeamScheduleResponse.js";
import {
  type UpdateRedTeamScheduleRequest,
  UpdateRedTeamScheduleRequestSerializer,
} from "../models/updateRedTeamScheduleRequest.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The red team schedules operations, reached through the client's `redTeam.schedules`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class RedTeamSchedules {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules`. */
  public list(
    organizationId: string,
    harborId: string,
    requestOptions?: RequestOptions
  ): APIPromise<RedTeamScheduleResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          RedTeamScheduleResponseSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules`. */
  public create(
    organizationId: string,
    harborId: string,
    createRedTeamScheduleRequest: CreateRedTeamScheduleRequest,
    requestOptions?: RequestOptions
  ): APIPromise<RedTeamScheduleResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(
      CreateRedTeamScheduleRequestSerializer.serialize(createRedTeamScheduleRequest)
    );
    return request.send(
      this.requestCtx,
      RedTeamScheduleResponseSerializer.parse,
      requestOptions
    );
  }

  /** `PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules/{schedule_id}`. */
  public update(
    organizationId: string,
    harborId: string,
    scheduleId: string,
    updateRedTeamScheduleRequest: UpdateRedTeamScheduleRequest,
    requestOptions?: RequestOptions
  ): APIPromise<RedTeamScheduleResponse> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules/{schedule_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("schedule_id", scheduleId, "simple", false);
    request.setBody(
      UpdateRedTeamScheduleRequestSerializer.serialize(updateRedTeamScheduleRequest)
    );
    return request.send(
      this.requestCtx,
      RedTeamScheduleResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules/{schedule_id}`. */
  public delete(
    organizationId: string,
    harborId: string,
    scheduleId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules/{schedule_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("schedule_id", scheduleId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
