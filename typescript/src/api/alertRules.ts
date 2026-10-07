// this file is @generated

import { type AlertRuleBody, AlertRuleBodySerializer } from "../models/alertRuleBody.js";
import { type AlertRuleDto, AlertRuleDtoSerializer } from "../models/alertRuleDto.js";
import {
  type AlertablePanelDto,
  AlertablePanelDtoSerializer,
} from "../models/alertablePanelDto.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The alert rules operations, reached through the client's `alertRules`. */
export class AlertRules {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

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
      (json: any[]) => json.map((item) => AlertablePanelDtoSerializer.parse(item)),
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/alerting/rules`. */
  public listOrganizationAlertingRules(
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
      (json: any[]) => json.map((item) => AlertRuleDtoSerializer.parse(item)),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/alerting/rules`. */
  public createOrganizationAlertingRule(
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
  public updateOrganizationAlertingRule(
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
  public deleteOrganizationAlertingRule(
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
