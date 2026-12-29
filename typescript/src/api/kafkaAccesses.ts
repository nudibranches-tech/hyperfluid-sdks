// this file is @generated

import {
  type CreateKafkaHfAccessRequest,
  CreateKafkaHfAccessRequestSerializer,
} from "../models/createKafkaHfAccessRequest.js";
import {
  type KafkaHfAccessResponse,
  KafkaHfAccessResponseSerializer,
} from "../models/kafkaHfAccessResponse.js";
import {
  type KafkaHfAccessesPage,
  KafkaHfAccessesPageSerializer,
} from "../models/kafkaHfAccessesPage.js";
import {
  type UpdateKafkaHfAccessRequest,
  UpdateKafkaHfAccessRequestSerializer,
} from "../models/updateKafkaHfAccessRequest.js";
import type { APIPromise } from "../apiPromise.js";
import { PagePromise } from "../pagination.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `listKafkaServiceAccesses`. */
export interface KafkaAccessesListKafkaServiceAccessesOptions {
  /** Zero-based page (default 0). */
  page?: number | undefined;
  /** Page size, 1 to 200 (default 50). */
  limit?: number | undefined;
  /** Case-insensitive match on the access name. */
  search?: string | undefined;
  /** Only the accesses of this client. */
  clientId?: string | undefined;
}

/**
 * The kafka accesses operations, reached through the client's `kafkaAccesses`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class KafkaAccesses {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/kafka-accesses/{access_id}`. */
  public retrieve(
    accessId: string,
    requestOptions?: RequestOptions
  ): APIPromise<KafkaHfAccessResponse> {
    const request = new HyperfluidRequest("GET", "/api/v1/kafka-accesses/{access_id}");

    request.setStyledPathParam("access_id", accessId, "simple", false);
    return request.send(
      this.requestCtx,
      KafkaHfAccessResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/kafka-accesses/{access_id}`. */
  public delete(accessId: string, requestOptions?: RequestOptions): APIPromise<void> {
    const request = new HyperfluidRequest("DELETE", "/api/v1/kafka-accesses/{access_id}");

    request.setStyledPathParam("access_id", accessId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `PATCH /api/v1/kafka-accesses/{access_id}`. */
  public update(
    accessId: string,
    updateKafkaHfAccessRequest: UpdateKafkaHfAccessRequest,
    requestOptions?: RequestOptions
  ): APIPromise<KafkaHfAccessResponse> {
    const request = new HyperfluidRequest("PATCH", "/api/v1/kafka-accesses/{access_id}");

    request.setStyledPathParam("access_id", accessId, "simple", false);
    request.setBody(
      UpdateKafkaHfAccessRequestSerializer.serialize(updateKafkaHfAccessRequest)
    );
    return request.send(
      this.requestCtx,
      KafkaHfAccessResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * `GET /api/v1/kafka-services/{kafka_service_id}/accesses`.
   *
   * Await it for the first page: the response body, its properties read on the page, with
   * `items`, `hasNextPage()`, `getNextPage()` and `iterPages()`. Or iterate it with `for await`
   * over every item of every page, fetched on demand.
   */
  public listKafkaServiceAccesses(
    kafkaServiceId: string,
    options?: KafkaAccessesListKafkaServiceAccessesOptions,
    requestOptions?: RequestOptions
  ): PagePromise<KafkaHfAccessesPage, KafkaHfAccessResponse> {
    return new PagePromise<KafkaHfAccessesPage, KafkaHfAccessResponse>(
      {
        style: "page",
        items: (page) => page.data,
        firstPage: 0,
        fetch: (page) =>
          this.#listKafkaServiceAccesses(
            kafkaServiceId,
            { ...options, page: page },
            requestOptions
          ),
      },
      options?.page
    );
  }

  #listKafkaServiceAccesses(
    kafkaServiceId: string,
    options?: KafkaAccessesListKafkaServiceAccessesOptions,
    requestOptions?: RequestOptions
  ): APIPromise<KafkaHfAccessesPage> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/kafka-services/{kafka_service_id}/accesses"
    );

    request.setStyledPathParam("kafka_service_id", kafkaServiceId, "simple", false);
    request.setQueryParam("page", options?.page);
    request.setQueryParam("limit", options?.limit);
    request.setQueryParam("search", options?.search);
    request.setQueryParam("client_id", options?.clientId);
    return request.send(
      this.requestCtx,
      KafkaHfAccessesPageSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/kafka-services/{kafka_service_id}/accesses`. */
  public createKafkaServiceAccess(
    kafkaServiceId: string,
    createKafkaHfAccessRequest: CreateKafkaHfAccessRequest,
    requestOptions?: RequestOptions
  ): APIPromise<KafkaHfAccessResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/kafka-services/{kafka_service_id}/accesses"
    );

    request.setStyledPathParam("kafka_service_id", kafkaServiceId, "simple", false);
    request.setBody(
      CreateKafkaHfAccessRequestSerializer.serialize(createKafkaHfAccessRequest)
    );
    return request.send(
      this.requestCtx,
      KafkaHfAccessResponseSerializer.parse,
      requestOptions
    );
  }
}
