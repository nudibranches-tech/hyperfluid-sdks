// this file is @generated

import {
  type CreateKafkaHfClientRequest,
  CreateKafkaHfClientRequestSerializer,
} from "../models/createKafkaHfClientRequest.js";
import {
  type KafkaClientConnectionInfo,
  KafkaClientConnectionInfoSerializer,
} from "../models/kafkaClientConnectionInfo.js";
import {
  type KafkaHfClientResponse,
  KafkaHfClientResponseSerializer,
} from "../models/kafkaHfClientResponse.js";
import {
  type KafkaHfClientsPage,
  KafkaHfClientsPageSerializer,
} from "../models/kafkaHfClientsPage.js";
import {
  type UpdateKafkaHfClientRequest,
  UpdateKafkaHfClientRequestSerializer,
} from "../models/updateKafkaHfClientRequest.js";
import { KafkaClientsSecret } from "./kafkaClientsSecret.js";
import type { APIPromise } from "../apiPromise.js";
import { PagePromise } from "../pagination.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `listKafkaServiceClients`. */
export interface KafkaClientsListKafkaServiceClientsOptions {
  /** Zero-based page (default 0). */
  page?: number | undefined;
  /** Page size, 1 to 200 (default 50). */
  limit?: number | undefined;
  /** Case-insensitive match on the client name. */
  search?: string | undefined;
}

/**
 * The kafka clients operations, reached through the client's `kafkaClients`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class KafkaClients {
  private _secret?: KafkaClientsSecret;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The secret operations. */
  public get secret(): KafkaClientsSecret {
    this._secret ??= new KafkaClientsSecret(this.requestCtx);
    return this._secret;
  }

  /** `GET /api/v1/kafka-clients/{client_id}`. */
  public retrieve(
    clientId: string,
    requestOptions?: RequestOptions
  ): APIPromise<KafkaHfClientResponse> {
    const request = new HyperfluidRequest("GET", "/api/v1/kafka-clients/{client_id}");

    request.setStyledPathParam("client_id", clientId, "simple", false);
    return request.send(
      this.requestCtx,
      KafkaHfClientResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/kafka-clients/{client_id}`. */
  public delete(clientId: string, requestOptions?: RequestOptions): APIPromise<void> {
    const request = new HyperfluidRequest("DELETE", "/api/v1/kafka-clients/{client_id}");

    request.setStyledPathParam("client_id", clientId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `PATCH /api/v1/kafka-clients/{client_id}`. */
  public update(
    clientId: string,
    updateKafkaHfClientRequest: UpdateKafkaHfClientRequest,
    requestOptions?: RequestOptions
  ): APIPromise<KafkaHfClientResponse> {
    const request = new HyperfluidRequest("PATCH", "/api/v1/kafka-clients/{client_id}");

    request.setStyledPathParam("client_id", clientId, "simple", false);
    request.setBody(
      UpdateKafkaHfClientRequestSerializer.serialize(updateKafkaHfClientRequest)
    );
    return request.send(
      this.requestCtx,
      KafkaHfClientResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/kafka-clients/{client_id}/connection-info`. */
  public retrieveConnectionInfo(
    clientId: string,
    requestOptions?: RequestOptions
  ): APIPromise<KafkaClientConnectionInfo> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/kafka-clients/{client_id}/connection-info"
    );

    request.setStyledPathParam("client_id", clientId, "simple", false);
    return request.send(
      this.requestCtx,
      KafkaClientConnectionInfoSerializer.parse,
      requestOptions
    );
  }

  /**
   * `GET /api/v1/kafka-services/{kafka_service_id}/clients`.
   *
   * Await it for the first page: the response body, its properties read on the page, with
   * `items`, `hasNextPage()`, `getNextPage()` and `iterPages()`. Or iterate it with `for await`
   * over every item of every page, fetched on demand.
   */
  public listKafkaServiceClients(
    kafkaServiceId: string,
    options?: KafkaClientsListKafkaServiceClientsOptions,
    requestOptions?: RequestOptions
  ): PagePromise<KafkaHfClientsPage, KafkaHfClientResponse> {
    return new PagePromise<KafkaHfClientsPage, KafkaHfClientResponse>(
      {
        style: "page",
        items: (page) => page.data,
        firstPage: 0,
        fetch: (page) =>
          this.#listKafkaServiceClients(
            kafkaServiceId,
            { ...options, page: page },
            requestOptions
          ),
      },
      options?.page
    );
  }

  #listKafkaServiceClients(
    kafkaServiceId: string,
    options?: KafkaClientsListKafkaServiceClientsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<KafkaHfClientsPage> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/kafka-services/{kafka_service_id}/clients"
    );

    request.setStyledPathParam("kafka_service_id", kafkaServiceId, "simple", false);
    request.setQueryParam("page", options?.page);
    request.setQueryParam("limit", options?.limit);
    request.setQueryParam("search", options?.search);
    return request.send(
      this.requestCtx,
      KafkaHfClientsPageSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/kafka-services/{kafka_service_id}/clients`. */
  public createKafkaServiceClient(
    kafkaServiceId: string,
    createKafkaHfClientRequest: CreateKafkaHfClientRequest,
    requestOptions?: RequestOptions
  ): APIPromise<KafkaHfClientResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/kafka-services/{kafka_service_id}/clients"
    );

    request.setStyledPathParam("kafka_service_id", kafkaServiceId, "simple", false);
    request.setBody(
      CreateKafkaHfClientRequestSerializer.serialize(createKafkaHfClientRequest)
    );
    return request.send(
      this.requestCtx,
      KafkaHfClientResponseSerializer.parse,
      requestOptions
    );
  }
}
