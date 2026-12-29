// this file is @generated

import { type AlertEventDto, AlertEventDtoSerializer } from "../models/alertEventDto.js";
import { decodeList, decodePath } from "../decode.js";
import { AlertingSettingsBindings } from "./alertingSettingsBindings.js";
import { AlertingSettingsChannels } from "./alertingSettingsChannels.js";
import { AlertingSettingsThresholds } from "./alertingSettingsThresholds.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `listOrganizationAlertingEvents`. */
export interface AlertingSettingsListOrganizationAlertingEventsOptions {
  /** Page size, 50 by default and at most 500. */
  limit?: number | undefined;
  /**
   * Id of the last event of the previous page: returns the events older
   * than it. Omit for the newest ones.
   */
  before?: string | undefined;
}

/**
 * The alerting settings operations, reached through the client's `alertingSettings`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class AlertingSettings {
  private _bindings?: AlertingSettingsBindings;
  private _channels?: AlertingSettingsChannels;
  private _thresholds?: AlertingSettingsThresholds;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The bindings operations. */
  public get bindings(): AlertingSettingsBindings {
    this._bindings ??= new AlertingSettingsBindings(this.requestCtx);
    return this._bindings;
  }

  /** The channels operations. */
  public get channels(): AlertingSettingsChannels {
    this._channels ??= new AlertingSettingsChannels(this.requestCtx);
    return this._channels;
  }

  /** The thresholds operations. */
  public get thresholds(): AlertingSettingsThresholds {
    this._thresholds ??= new AlertingSettingsThresholds(this.requestCtx);
    return this._thresholds;
  }

  /** `GET /api/v1/organizations/{organization_id}/alerting/events`. */
  public listOrganizationAlertingEvents(
    organizationId: string,
    options?: AlertingSettingsListOrganizationAlertingEventsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<AlertEventDto[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/alerting/events"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setQueryParam("limit", options?.limit);
    request.setQueryParam("before", options?.before);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          AlertEventDtoSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }
}
