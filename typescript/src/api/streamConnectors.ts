// this file is @generated

import {
  type CreateStreamConnectorRequest,
  CreateStreamConnectorRequestSerializer,
} from "../models/createStreamConnectorRequest.js";
import {
  type StreamConnectorActionRequest,
  StreamConnectorActionRequestSerializer,
} from "../models/streamConnectorActionRequest.js";
import {
  type StreamConnectorKindResponse,
  StreamConnectorKindResponseSerializer,
} from "../models/streamConnectorKindResponse.js";
import {
  type StreamConnectorResponse,
  StreamConnectorResponseSerializer,
} from "../models/streamConnectorResponse.js";
import {
  type StreamConnectorsPage,
  StreamConnectorsPageSerializer,
} from "../models/streamConnectorsPage.js";
import {
  type UpdateStreamConnectorRequest,
  UpdateStreamConnectorRequestSerializer,
} from "../models/updateStreamConnectorRequest.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import { PagePromise } from "../pagination.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `list`. */
export interface StreamConnectorsListOptions {
  page?: number | undefined;
  limit?: number | undefined;
  /** Only the connectors of this Kafka cluster. */
  kafkaServiceId?: string | undefined;
}

/**
 * The stream connectors operations, reached through the client's `streamConnectors`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class StreamConnectors {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * `GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/stream-connectors`.
   *
   * Await it for the first page: the response body, its properties read on the page, with
   * `items`, `hasNextPage()`, `getNextPage()` and `iterPages()`. Or iterate it with `for await`
   * over every item of every page, fetched on demand.
   */
  public list(
    orgId: string,
    harborId: string,
    options?: StreamConnectorsListOptions,
    requestOptions?: RequestOptions
  ): PagePromise<StreamConnectorsPage, StreamConnectorResponse> {
    return new PagePromise<StreamConnectorsPage, StreamConnectorResponse>(
      {
        style: "page",
        items: (page) => page.data,
        firstPage: 0,
        fetch: (page) =>
          this.#list(orgId, harborId, { ...options, page: page }, requestOptions),
      },
      options?.page
    );
  }

  #list(
    orgId: string,
    harborId: string,
    options?: StreamConnectorsListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<StreamConnectorsPage> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{org_id}/harbors/{harbor_id}/stream-connectors"
    );

    request.setStyledPathParam("org_id", orgId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setQueryParam("page", options?.page);
    request.setQueryParam("limit", options?.limit);
    request.setQueryParam("kafka_service_id", options?.kafkaServiceId);
    return request.send(
      this.requestCtx,
      StreamConnectorsPageSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/stream-connectors`. */
  public create(
    orgId: string,
    harborId: string,
    createStreamConnectorRequest: CreateStreamConnectorRequest,
    requestOptions?: RequestOptions
  ): APIPromise<StreamConnectorResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{org_id}/harbors/{harbor_id}/stream-connectors"
    );

    request.setStyledPathParam("org_id", orgId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(
      CreateStreamConnectorRequestSerializer.serialize(createStreamConnectorRequest)
    );
    return request.send(
      this.requestCtx,
      StreamConnectorResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/organizations/{org_id}/stream-connectors/catalog`. */
  public listCatalog(
    orgId: string,
    requestOptions?: RequestOptions
  ): APIPromise<StreamConnectorKindResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{org_id}/stream-connectors/catalog"
    );

    request.setStyledPathParam("org_id", orgId, "simple", false);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          StreamConnectorKindResponseSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `GET /api/v1/stream-connectors/{connector_id}`. */
  public retrieve(
    connectorId: string,
    requestOptions?: RequestOptions
  ): APIPromise<StreamConnectorResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/stream-connectors/{connector_id}"
    );

    request.setStyledPathParam("connector_id", connectorId, "simple", false);
    return request.send(
      this.requestCtx,
      StreamConnectorResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/stream-connectors/{connector_id}`. */
  public delete(connectorId: string, requestOptions?: RequestOptions): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/stream-connectors/{connector_id}"
    );

    request.setStyledPathParam("connector_id", connectorId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `PATCH /api/v1/stream-connectors/{connector_id}`. */
  public update(
    connectorId: string,
    updateStreamConnectorRequest: UpdateStreamConnectorRequest,
    requestOptions?: RequestOptions
  ): APIPromise<StreamConnectorResponse> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/stream-connectors/{connector_id}"
    );

    request.setStyledPathParam("connector_id", connectorId, "simple", false);
    request.setBody(
      UpdateStreamConnectorRequestSerializer.serialize(updateStreamConnectorRequest)
    );
    return request.send(
      this.requestCtx,
      StreamConnectorResponseSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/stream-connectors/{connector_id}/actions`. */
  public createAction(
    connectorId: string,
    streamConnectorActionRequest: StreamConnectorActionRequest,
    requestOptions?: RequestOptions
  ): APIPromise<StreamConnectorResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/stream-connectors/{connector_id}/actions"
    );

    request.setStyledPathParam("connector_id", connectorId, "simple", false);
    request.setBody(
      StreamConnectorActionRequestSerializer.serialize(streamConnectorActionRequest)
    );
    return request.send(
      this.requestCtx,
      StreamConnectorResponseSerializer.parse,
      requestOptions
    );
  }
}
