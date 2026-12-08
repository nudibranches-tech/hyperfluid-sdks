// this file is @generated

import {
  type SetBindingsBody,
  SetBindingsBodySerializer,
} from "../models/setBindingsBody.js";
import {
  type SignalBindingsDto,
  SignalBindingsDtoSerializer,
} from "../models/signalBindingsDto.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The alerting settings bindings operations, reached through the client's `alertingSettings.bindings`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class AlertingSettingsBindings {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/alerting/bindings`. */
  public list(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<SignalBindingsDto[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/alerting/bindings"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          SignalBindingsDtoSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `PUT /api/v1/organizations/{organization_id}/alerting/bindings/{signal}`. */
  public update(
    organizationId: string,
    signal: string,
    setBindingsBody: SetBindingsBody,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/alerting/bindings/{signal}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setPathParam("signal", signal);
    request.setBody(SetBindingsBodySerializer.serialize(setBindingsBody));
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
