// this file is @generated

import {
  type CreateDataDockCatalogRequest,
  CreateDataDockCatalogRequestSerializer,
} from "../models/createDataDockCatalogRequest.js";
import {
  type CreateDataDockCatalogResponse,
  CreateDataDockCatalogResponseSerializer,
} from "../models/createDataDockCatalogResponse.js";
import {
  type DataDockCatalogInfo,
  DataDockCatalogInfoSerializer,
} from "../models/dataDockCatalogInfo.js";
import {
  type PatchDataDockCatalogRequest,
  PatchDataDockCatalogRequestSerializer,
} from "../models/patchDataDockCatalogRequest.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The super catalog handlers operations, reached through the client's `superCatalogHandlers`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class SuperCatalogHandlers {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/data-docks/{data_dock_id}/catalogs`. */
  public listDataDockCatalogs(
    dataDockId: string,
    requestOptions?: RequestOptions
  ): APIPromise<DataDockCatalogInfo[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/data-docks/{data_dock_id}/catalogs"
    );

    request.setStyledPathParam("data_dock_id", dataDockId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          DataDockCatalogInfoSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/data-docks/{data_dock_id}/catalogs`. */
  public createDataDockCatalog(
    dataDockId: string,
    createDataDockCatalogRequest: CreateDataDockCatalogRequest,
    requestOptions?: RequestOptions
  ): APIPromise<CreateDataDockCatalogResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/data-docks/{data_dock_id}/catalogs"
    );

    request.setStyledPathParam("data_dock_id", dataDockId, "simple", false);
    request.setBody(
      CreateDataDockCatalogRequestSerializer.serialize(createDataDockCatalogRequest)
    );
    return request.send(
      this.requestCtx,
      CreateDataDockCatalogResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}`. */
  public deleteDataDockCatalog(
    dataDockId: string,
    catalogName: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}"
    );

    request.setStyledPathParam("data_dock_id", dataDockId, "simple", false);
    request.setPathParam("catalog_name", catalogName);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `PATCH /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}`. */
  public updateDataDockCatalog(
    dataDockId: string,
    catalogName: string,
    patchDataDockCatalogRequest: PatchDataDockCatalogRequest,
    requestOptions?: RequestOptions
  ): APIPromise<DataDockCatalogInfo> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}"
    );

    request.setStyledPathParam("data_dock_id", dataDockId, "simple", false);
    request.setPathParam("catalog_name", catalogName);
    request.setBody(
      PatchDataDockCatalogRequestSerializer.serialize(patchDataDockCatalogRequest)
    );
    return request.send(
      this.requestCtx,
      DataDockCatalogInfoSerializer.parse,
      requestOptions
    );
  }
}
