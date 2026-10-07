// this file is @generated

import { type AlertEventDto, AlertEventDtoSerializer } from "../models/alertEventDto.js";
import { type ChannelBody, ChannelBodySerializer } from "../models/channelBody.js";
import {
  type NotificationChannelDto,
  NotificationChannelDtoSerializer,
} from "../models/notificationChannelDto.js";
import {
  type SetBindingsBody,
  SetBindingsBodySerializer,
} from "../models/setBindingsBody.js";
import {
  type SetThresholdsBody,
  SetThresholdsBodySerializer,
} from "../models/setThresholdsBody.js";
import {
  type SignalBindingsDto,
  SignalBindingsDtoSerializer,
} from "../models/signalBindingsDto.js";
import {
  type SignalThresholdsDto,
  SignalThresholdsDtoSerializer,
} from "../models/signalThresholdsDto.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `listOrganizationAlertingEvents`. */
export interface AlertingSettingsListOrganizationAlertingEventsOptions {
  limit?: number | undefined;
}

/** The alerting settings operations, reached through the client's `alertingSettings`. */
export class AlertingSettings {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/alerting/bindings`. */
  public listOrganizationAlertingBindings(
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
      (json: any[]) => json.map((item) => SignalBindingsDtoSerializer.parse(item)),
      requestOptions
    );
  }

  /** `PUT /api/v1/organizations/{organization_id}/alerting/bindings/{signal}`. */
  public updateOrganizationAlertingBinding(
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

  /** `GET /api/v1/organizations/{organization_id}/alerting/channels`. */
  public listOrganizationAlertingChannels(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<NotificationChannelDto[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/alerting/channels"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any[]) => json.map((item) => NotificationChannelDtoSerializer.parse(item)),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/alerting/channels`. */
  public createOrganizationAlertingChannel(
    organizationId: string,
    channelBody: ChannelBody,
    requestOptions?: RequestOptions
  ): APIPromise<NotificationChannelDto> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/alerting/channels"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(ChannelBodySerializer.serialize(channelBody));
    return request.send(
      this.requestCtx,
      NotificationChannelDtoSerializer.parse,
      requestOptions
    );
  }

  /** `PUT /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}`. */
  public updateOrganizationAlertingChannel(
    organizationId: string,
    channelId: string,
    channelBody: ChannelBody,
    requestOptions?: RequestOptions
  ): APIPromise<NotificationChannelDto> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/alerting/channels/{channel_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("channel_id", channelId, "simple", false);
    request.setBody(ChannelBodySerializer.serialize(channelBody));
    return request.send(
      this.requestCtx,
      NotificationChannelDtoSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}`. */
  public deleteOrganizationAlertingChannel(
    organizationId: string,
    channelId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/alerting/channels/{channel_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("channel_id", channelId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `POST /api/v1/organizations/{organization_id}/alerting/channels/{channel_id}/test`. */
  public testOrganizationAlertingChannel(
    organizationId: string,
    channelId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/alerting/channels/{channel_id}/test"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("channel_id", channelId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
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
    return request.send(
      this.requestCtx,
      (json: any[]) => json.map((item) => AlertEventDtoSerializer.parse(item)),
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{organization_id}/alerting/thresholds`. */
  public listOrganizationAlertingThresholds(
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
      (json: any[]) => json.map((item) => SignalThresholdsDtoSerializer.parse(item)),
      requestOptions
    );
  }

  /** `PUT /api/v1/organizations/{organization_id}/alerting/thresholds/{signal}`. */
  public updateOrganizationAlertingThreshold(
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
  public deleteOrganizationAlertingThreshold(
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
