// this file is @generated

import {
  type DataContainerOverview,
  DataContainerOverviewSerializer,
} from "../models/dataContainerOverview.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `listDataDockDataContainers`. */
export interface CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersListDataDockDataContainersOptions {
  /** Filter by exact data container name (names are unique within a data dock). */
  name?: string | undefined;
}

/**
 * The crate hf console inbound http handlers data docks data containers handlers operations, reached through the client's `crateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/data-docks/{data_dock_id}/data-containers`. */
  public listDataDockDataContainers(
    dataDockId: string,
    options?: CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersListDataDockDataContainersOptions,
    requestOptions?: RequestOptions
  ): APIPromise<DataContainerOverview[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/data-docks/{data_dock_id}/data-containers"
    );

    request.setStyledPathParam("data_dock_id", dataDockId, "simple", false);
    request.setQueryParam("name", options?.name);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          DataContainerOverviewSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }
}
