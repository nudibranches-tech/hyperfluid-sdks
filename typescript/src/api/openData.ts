// this file is @generated

import {
  type CreateConnectorIngestRequest,
  CreateConnectorIngestRequestSerializer,
} from "../models/createConnectorIngestRequest.js";
import {
  type ListConnectorsResponse,
  ListConnectorsResponseSerializer,
} from "../models/listConnectorsResponse.js";
import {
  type OpenDataCatalogResponse,
  OpenDataCatalogResponseSerializer,
} from "../models/openDataCatalogResponse.js";
import {
  type PipelineResponseData,
  PipelineResponseDataSerializer,
} from "../models/pipelineResponseData.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The open data operations, reached through the client's `openData`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class OpenData {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * Returns the open data catalog. No auth required — this endpoint only returns
   * static public dataset metadata (names, descriptions, column schemas, public URLs).
   * Same pattern as `handle_get_console_config`.
   */
  public retrieveCatalog(
    requestOptions?: RequestOptions
  ): APIPromise<OpenDataCatalogResponse> {
    const request = new HyperfluidRequest("GET", "/api/v1/open-data/catalog");

    request.setSecurity([]);
    return request.send(
      this.requestCtx,
      OpenDataCatalogResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Returns all registered opendata connectors with their params JSON Schema.
   * No auth required — this is static public metadata.
   */
  public listConnectors(
    requestOptions?: RequestOptions
  ): APIPromise<ListConnectorsResponse> {
    const request = new HyperfluidRequest("GET", "/api/v1/opendata/connectors");

    request.setSecurity([]);
    return request.send(
      this.requestCtx,
      ListConnectorsResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Triggers an opendata connector ingestion by creating a Pipeline CRD.
   * The connector identified by `connector_slug` fetches data and writes a
   * Parquet object to the per-org Ceph RGW bucket resolved from
   * `data_container_id`.  Requires org-editor role on the pipeline's org.
   */
  public createIngestion(
    createConnectorIngestRequest: CreateConnectorIngestRequest,
    requestOptions?: RequestOptions
  ): APIPromise<PipelineResponseData> {
    const request = new HyperfluidRequest("POST", "/api/v1/opendata/ingestions");

    request.setBody(
      CreateConnectorIngestRequestSerializer.serialize(createConnectorIngestRequest)
    );
    return request.send(
      this.requestCtx,
      PipelineResponseDataSerializer.parse,
      requestOptions
    );
  }
}
