// this file is @generated

import {
  type AppTemplateResponse,
  AppTemplateResponseSerializer,
} from "../models/appTemplateResponse.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The app templates operations, reached through the client's `appTemplates`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class AppTemplates {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/app-templates`. */
  public list(requestOptions?: RequestOptions): APIPromise<AppTemplateResponse[]> {
    const request = new HyperfluidRequest("GET", "/api/v1/app-templates");

    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          AppTemplateResponseSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `GET /api/v1/app-templates/{name}/{version}`. */
  public retrieve(
    name: string,
    version: string,
    requestOptions?: RequestOptions
  ): APIPromise<AppTemplateResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/app-templates/{name}/{version}"
    );

    request.setPathParam("name", name);
    request.setPathParam("version", version);
    return request.send(
      this.requestCtx,
      AppTemplateResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/app-templates/{name}/{version}/crd`. */
  public retrieveCrd(
    name: string,
    version: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/app-templates/{name}/{version}/crd"
    );

    request.setPathParam("name", name);
    request.setPathParam("version", version);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
