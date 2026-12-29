// this file is @generated

import {
  type CreateKafkaHfReplicationRequest,
  CreateKafkaHfReplicationRequestSerializer,
} from "../models/createKafkaHfReplicationRequest.js";
import {
  type KafkaHfReplicationResponse,
  KafkaHfReplicationResponseSerializer,
} from "../models/kafkaHfReplicationResponse.js";
import {
  type KafkaHfReplicationsPage,
  KafkaHfReplicationsPageSerializer,
} from "../models/kafkaHfReplicationsPage.js";
import {
  type UpdateKafkaHfReplicationRequest,
  UpdateKafkaHfReplicationRequestSerializer,
} from "../models/updateKafkaHfReplicationRequest.js";
import type { APIPromise } from "../apiPromise.js";
import { PagePromise } from "../pagination.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `list`. */
export interface KafkaReplicationListOptions {
  /** Zero-based page (default 0). */
  page?: number | undefined;
  /** Page size, 1 to 200 (default 50). */
  limit?: number | undefined;
  /** Case-insensitive match on the replication name. */
  search?: string | undefined;
}

/**
 * The kafka replication operations, reached through the client's `kafkaReplication`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class KafkaReplication {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/kafka-replications/{replication_id}`. */
  public retrieve(
    replicationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<KafkaHfReplicationResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/kafka-replications/{replication_id}"
    );

    request.setStyledPathParam("replication_id", replicationId, "simple", false);
    return request.send(
      this.requestCtx,
      KafkaHfReplicationResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/kafka-replications/{replication_id}`. */
  public delete(
    replicationId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/kafka-replications/{replication_id}"
    );

    request.setStyledPathParam("replication_id", replicationId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `PATCH /api/v1/kafka-replications/{replication_id}`. */
  public update(
    replicationId: string,
    updateKafkaHfReplicationRequest: UpdateKafkaHfReplicationRequest,
    requestOptions?: RequestOptions
  ): APIPromise<KafkaHfReplicationResponse> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/kafka-replications/{replication_id}"
    );

    request.setStyledPathParam("replication_id", replicationId, "simple", false);
    request.setBody(
      UpdateKafkaHfReplicationRequestSerializer.serialize(updateKafkaHfReplicationRequest)
    );
    return request.send(
      this.requestCtx,
      KafkaHfReplicationResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * `GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-replications`.
   *
   * Await it for the first page: the response body, its properties read on the page, with
   * `items`, `hasNextPage()`, `getNextPage()` and `iterPages()`. Or iterate it with `for await`
   * over every item of every page, fetched on demand.
   */
  public list(
    orgId: string,
    harborId: string,
    options?: KafkaReplicationListOptions,
    requestOptions?: RequestOptions
  ): PagePromise<KafkaHfReplicationsPage, KafkaHfReplicationResponse> {
    return new PagePromise<KafkaHfReplicationsPage, KafkaHfReplicationResponse>(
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
    options?: KafkaReplicationListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<KafkaHfReplicationsPage> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-replications"
    );

    request.setStyledPathParam("org_id", orgId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setQueryParam("page", options?.page);
    request.setQueryParam("limit", options?.limit);
    request.setQueryParam("search", options?.search);
    return request.send(
      this.requestCtx,
      KafkaHfReplicationsPageSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-replications`. */
  public create(
    orgId: string,
    harborId: string,
    createKafkaHfReplicationRequest: CreateKafkaHfReplicationRequest,
    requestOptions?: RequestOptions
  ): APIPromise<KafkaHfReplicationResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-replications"
    );

    request.setStyledPathParam("org_id", orgId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(
      CreateKafkaHfReplicationRequestSerializer.serialize(createKafkaHfReplicationRequest)
    );
    return request.send(
      this.requestCtx,
      KafkaHfReplicationResponseSerializer.parse,
      requestOptions
    );
  }
}
