// this file is @generated

import { type AlertRuleDto, AlertRuleDtoSerializer } from "../models/alertRuleDto.js";
import {
  type AlertRuleTemplatesResponse,
  AlertRuleTemplatesResponseSerializer,
} from "../models/alertRuleTemplatesResponse.js";
import {
  type InstantiateAlertRuleTemplateBody,
  InstantiateAlertRuleTemplateBodySerializer,
} from "../models/instantiateAlertRuleTemplateBody.js";
import type { ResourceKind } from "../models/resourceKind.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `list`. */
export interface AlertRuleTemplatesListOptions {
  /** Only the templates of this resource kind. */
  resourceKind?: ResourceKind | undefined;
}

/**
 * The alert rule templates operations, reached through the client's `alertRuleTemplates`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class AlertRuleTemplates {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/alert-rule-templates`. */
  public list(
    organizationId: string,
    options?: AlertRuleTemplatesListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<AlertRuleTemplatesResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/alert-rule-templates"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("resource_kind", options?.resourceKind);
    return request.send(
      this.requestCtx,
      AlertRuleTemplatesResponseSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/alert-rule-templates/{template_id}/instantiate`. */
  public instantiate(
    organizationId: string,
    templateId: string,
    instantiateAlertRuleTemplateBody: InstantiateAlertRuleTemplateBody,
    requestOptions?: RequestOptions
  ): APIPromise<AlertRuleDto> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/alert-rule-templates/{template_id}/instantiate"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setPathParam("template_id", templateId);
    request.setBody(
      InstantiateAlertRuleTemplateBodySerializer.serialize(
        instantiateAlertRuleTemplateBody
      )
    );
    return request.send(this.requestCtx, AlertRuleDtoSerializer.parse, requestOptions);
  }
}
