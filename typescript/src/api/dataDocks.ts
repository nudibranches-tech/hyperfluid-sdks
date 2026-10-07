// this file is @generated

import {
  type CreateDataDockRequestBody,
  CreateDataDockRequestBodySerializer,
} from "../models/createDataDockRequestBody.js";
import {
  type DataDockExternalResponseData,
  DataDockExternalResponseDataSerializer,
} from "../models/dataDockExternalResponseData.js";
import { type TrinoMetadata, TrinoMetadataSerializer } from "../models/trinoMetadata.js";
import {
  type UpdateDataDockRequest,
  UpdateDataDockRequestSerializer,
} from "../models/updateDataDockRequest.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The data docks operations, reached through the client's `dataDocks`. */
export class DataDocks {
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `POST /api/v1/data-docks/crd`. */
  public createCrd(
    createDataDockRequestBody: CreateDataDockRequestBody,
    requestOptions?: RequestOptions
  ): APIPromise<DataDockExternalResponseData> {
    const request = new HyperfluidRequest("POST", "/api/v1/data-docks/crd");

    request.setBody(
      CreateDataDockRequestBodySerializer.serialize(createDataDockRequestBody)
    );
    return request.send(
      this.requestCtx,
      DataDockExternalResponseDataSerializer.parse,
      requestOptions
    );
  }

  /** `PATCH /api/v1/data-docks/{data_dock_id}`. */
  public update(
    dataDockId: string,
    updateDataDockRequest: UpdateDataDockRequest,
    requestOptions?: RequestOptions
  ): APIPromise<DataDockExternalResponseData> {
    const request = new HyperfluidRequest("PATCH", "/api/v1/data-docks/{data_dock_id}");

    request.setStyledPathParam("data_dock_id", dataDockId, "simple", false);
    request.setBody(UpdateDataDockRequestSerializer.serialize(updateDataDockRequest));
    return request.send(
      this.requestCtx,
      DataDockExternalResponseDataSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/data-docks/{data_dock_id}/catalog`. */
  public retrieveCatalog(
    dataDockId: string,
    requestOptions?: RequestOptions
  ): APIPromise<TrinoMetadata> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/data-docks/{data_dock_id}/catalog"
    );

    request.setStyledPathParam("data_dock_id", dataDockId, "simple", false);
    return request.send(this.requestCtx, TrinoMetadataSerializer.parse, requestOptions);
  }

  /** `POST /api/v1/data-docks/{data_dock_id}/catalog/refresh`. */
  public refreshCatalog(
    dataDockId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/data-docks/{data_dock_id}/catalog/refresh"
    );

    request.setStyledPathParam("data_dock_id", dataDockId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `DELETE /api/v1/data-docks/{data_dock_id}/crd`. */
  public deleteCrd(
    dataDockId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/data-docks/{data_dock_id}/crd"
    );

    request.setStyledPathParam("data_dock_id", dataDockId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `POST /api/v1/data-docks/{data_dock_id}/sleep`. */
  public sleep(dataDockId: string, requestOptions?: RequestOptions): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/data-docks/{data_dock_id}/sleep"
    );

    request.setStyledPathParam("data_dock_id", dataDockId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `POST /api/v1/data-docks/{data_dock_id}/wake-up`. */
  public wakeUp(dataDockId: string, requestOptions?: RequestOptions): APIPromise<void> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/data-docks/{data_dock_id}/wake-up"
    );

    request.setStyledPathParam("data_dock_id", dataDockId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
