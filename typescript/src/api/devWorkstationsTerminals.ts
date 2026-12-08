// this file is @generated

import {
  type RenameTerminalRequest,
  RenameTerminalRequestSerializer,
} from "../models/renameTerminalRequest.js";
import { decodeList, decodeString } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The dev workstations terminals operations, reached through the client's `devWorkstations.terminals`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class DevWorkstationsTerminals {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/dev/workstations/{id}/terminals`. */
  public list(id: string, requestOptions?: RequestOptions): APIPromise<string[]> {
    const request = new HyperfluidRequest("GET", "/api/dev/workstations/{id}/terminals");

    request.setStyledPathParam("id", id, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          decodeString(item, p, i)
        ),
      requestOptions
    );
  }

  /** `DELETE /api/dev/workstations/{id}/terminals/{name}`. */
  public delete(
    id: string,
    name: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/dev/workstations/{id}/terminals/{name}"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setPathParam("name", name);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `PATCH /api/dev/workstations/{id}/terminals/{name}`. */
  public update(
    id: string,
    name: string,
    renameTerminalRequest: RenameTerminalRequest,
    requestOptions?: RequestOptions
  ): APIPromise<string[]> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/dev/workstations/{id}/terminals/{name}"
    );

    request.setStyledPathParam("id", id, "simple", false);
    request.setPathParam("name", name);
    request.setBody(RenameTerminalRequestSerializer.serialize(renameTerminalRequest));
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          decodeString(item, p, i)
        ),
      requestOptions
    );
  }
}
