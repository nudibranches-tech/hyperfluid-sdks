// this file is @generated

import { type MatrixBotBody, MatrixBotBodySerializer } from "../models/matrixBotBody.js";
import { type MatrixBotDto, MatrixBotDtoSerializer } from "../models/matrixBotDto.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The alerting matrix bots operations, reached through the client's `alertingMatrixBots`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class AlertingMatrixBots {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/organizations/{organization_id}/alerting/matrix-bots`. */
  public listOrganizationAlertingMatrixBots(
    organizationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<MatrixBotDto[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/alerting/matrix-bots"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          MatrixBotDtoSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{organization_id}/alerting/matrix-bots`. */
  public createOrganizationAlertingMatrixBot(
    organizationId: string,
    matrixBotBody: MatrixBotBody,
    requestOptions?: RequestOptions
  ): APIPromise<MatrixBotDto> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/alerting/matrix-bots"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setBody(MatrixBotBodySerializer.serialize(matrixBotBody));
    return request.send(this.requestCtx, MatrixBotDtoSerializer.parse, requestOptions);
  }

  /** `GET /api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}`. */
  public retrieveOrganizationAlertingMatrixBot(
    organizationId: string,
    botId: string,
    requestOptions?: RequestOptions
  ): APIPromise<MatrixBotDto> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("bot_id", botId, "simple", false);
    return request.send(this.requestCtx, MatrixBotDtoSerializer.parse, requestOptions);
  }

  /** `PUT /api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}`. */
  public updateOrganizationAlertingMatrixBot(
    organizationId: string,
    botId: string,
    matrixBotBody: MatrixBotBody,
    requestOptions?: RequestOptions
  ): APIPromise<MatrixBotDto> {
    const request = new HyperfluidRequest(
      "PUT",
      "/api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("bot_id", botId, "simple", false);
    request.setBody(MatrixBotBodySerializer.serialize(matrixBotBody));
    return request.send(this.requestCtx, MatrixBotDtoSerializer.parse, requestOptions);
  }

  /** `DELETE /api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}`. */
  public deleteOrganizationAlertingMatrixBot(
    organizationId: string,
    botId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("bot_id", botId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `POST /api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}/relogin`. */
  public reloginOrganizationAlertingMatrixBot(
    organizationId: string,
    botId: string,
    requestOptions?: RequestOptions
  ): APIPromise<MatrixBotDto> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{organization_id}/alerting/matrix-bots/{bot_id}/relogin"
    );

    request.setStyledPathParam("organization_id", organizationId, "simple", false);
    request.setStyledPathParam("bot_id", botId, "simple", false);
    return request.send(this.requestCtx, MatrixBotDtoSerializer.parse, requestOptions);
  }
}
