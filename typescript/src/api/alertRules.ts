// this file is @generated

import {
  type AlertablePanelDto,
  AlertablePanelDtoSerializer,
} from "../models/alertablePanelDto.js";
import { decodeList, decodePath } from "../decode.js";
import { AlertRulesRules } from "./alertRulesRules.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The alert rules operations, reached through the client's `alertRules`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class AlertRules {
  private _rules?: AlertRulesRules;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The rules operations. */
  public get rules(): AlertRulesRules {
    this._rules ??= new AlertRulesRules(this.requestCtx);
    return this._rules;
  }

  /** `GET /api/v1/organizations/{organization_id}/alerting/alertable-panels`. */
  public listOrganizationAlertingAlertablePanels(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<AlertablePanelDto[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/alerting/alertable-panels"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          AlertablePanelDtoSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }
}
