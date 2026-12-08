// this file is @generated

import { type AlertRuleBody, AlertRuleBodySerializer } from "../models/alertRuleBody.js";
import { type AlertRuleDto, AlertRuleDtoSerializer } from "../models/alertRuleDto.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The alert rules rules operations, reached through the client's `alertRules.rules`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class AlertRulesRules {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/alerting/rules`. */
  public list(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<AlertRuleDto[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/alerting/rules"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          AlertRuleDtoSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/alerting/rules`. */
  public create(
    organizationId: string,
    alertRuleBody: AlertRuleBody,
    requestOptions?: RequestOptions
  ): APIPromise<AlertRuleDto> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/alerting/rules"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(AlertRuleBodySerializer.serialize(alertRuleBody));
    return request.send(this.requestCtx, AlertRuleDtoSerializer.parse, requestOptions);
  }

  /** `PUT /api/v1/organizations/{organization_id}/alerting/rules/{rule_id}`. */
  public update(
    organizationId: string,
    ruleId: string,
    alertRuleBody: AlertRuleBody,
    requestOptions?: RequestOptions
  ): APIPromise<AlertRuleDto> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/alerting/rules/{rule_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("rule_id", ruleId, "simple", false);
    request.setBody(AlertRuleBodySerializer.serialize(alertRuleBody));
    return request.send(this.requestCtx, AlertRuleDtoSerializer.parse, requestOptions);
  }

  /** `DELETE /api/v1/organizations/{organization_id}/alerting/rules/{rule_id}`. */
  public delete(
    organizationId: string,
    ruleId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/alerting/rules/{rule_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("rule_id", ruleId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
