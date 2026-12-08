// this file is @generated

import { type ChannelBody, ChannelBodySerializer } from "../models/channelBody.js";
import {
  type NotificationChannelDto,
  NotificationChannelDtoSerializer,
} from "../models/notificationChannelDto.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The alerting settings channels operations, reached through the client's `alertingSettings.channels`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class AlertingSettingsChannels {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/alerting/channels`. */
  public list(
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
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          NotificationChannelDtoSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/alerting/channels`. */
  public create(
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
  public update(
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
  public delete(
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
  public test(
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
}
