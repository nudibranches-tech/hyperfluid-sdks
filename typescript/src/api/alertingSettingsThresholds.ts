// this file is @generated

import {
  type SetThresholdsBody,
  SetThresholdsBodySerializer,
} from "../models/setThresholdsBody.js";
import {
  type SignalThresholdsDto,
  SignalThresholdsDtoSerializer,
} from "../models/signalThresholdsDto.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The alerting settings thresholds operations, reached through the client's `alertingSettings.thresholds`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class AlertingSettingsThresholds {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/alerting/thresholds`. */
  public list(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<SignalThresholdsDto[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/alerting/thresholds"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          SignalThresholdsDtoSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `PUT /api/v1/organizations/{organization_id}/alerting/thresholds/{signal}`. */
  public update(
    organizationId: string,
    signal: string,
    setThresholdsBody: SetThresholdsBody,
    requestOptions?: RequestOptions
  ): APIPromise<SignalThresholdsDto> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/alerting/thresholds/{signal}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setPathParam("signal", signal);
    request.setBody(SetThresholdsBodySerializer.serialize(setThresholdsBody));
    return request.send(
      this.requestCtx,
      SignalThresholdsDtoSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/alerting/thresholds/{signal}`. */
  public delete(
    organizationId: string,
    signal: string,
    requestOptions?: RequestOptions
  ): APIPromise<SignalThresholdsDto> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/alerting/thresholds/{signal}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setPathParam("signal", signal);
    return request.send(
      this.requestCtx,
      SignalThresholdsDtoSerializer.parse,
      requestOptions
    );
  }
}
