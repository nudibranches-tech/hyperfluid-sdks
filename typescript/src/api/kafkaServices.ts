// this file is @generated

import {
  type CreateKafkaHfServiceRequest,
  CreateKafkaHfServiceRequestSerializer,
} from "../models/createKafkaHfServiceRequest.js";
import {
  type KafkaClusterCaResponse,
  KafkaClusterCaResponseSerializer,
} from "../models/kafkaClusterCaResponse.js";
import {
  type KafkaHfServiceResponse,
  KafkaHfServiceResponseSerializer,
} from "../models/kafkaHfServiceResponse.js";
import {
  type KafkaHfServicesPage,
  KafkaHfServicesPageSerializer,
} from "../models/kafkaHfServicesPage.js";
import { type KafkaMetadata, KafkaMetadataSerializer } from "../models/kafkaMetadata.js";
import {
  type KafkaNodePoolMigrationResponse,
  KafkaNodePoolMigrationResponseSerializer,
} from "../models/kafkaNodePoolMigrationResponse.js";
import {
  type UpdateKafkaHfServiceRequest,
  UpdateKafkaHfServiceRequestSerializer,
} from "../models/updateKafkaHfServiceRequest.js";
import { KafkaServicesRebalance } from "./kafkaServicesRebalance.js";
import type { APIPromise } from "../apiPromise.js";
import { PagePromise } from "../pagination.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `list`. */
export interface KafkaServicesListOptions {
  /** Zero-based page (default 0). */
  page?: number | undefined;
  /** Page size, clamped to 1..=200 (default 50). */
  limit?: number | undefined;
  /** Case-insensitive part of the name. */
  search?: string | undefined;
}

/**
 * The kafka services operations, reached through the client's `kafkaServices`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class KafkaServices {
  private _rebalance?: KafkaServicesRebalance;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The rebalance operations. */
  public get rebalance(): KafkaServicesRebalance {
    this._rebalance ??= new KafkaServicesRebalance(this.requestCtx);
    return this._rebalance;
  }

  /** `GET /api/v1/kafka-services/{kafka_service_id}`. */
  public retrieve(
    kafkaServiceId: string,
    requestOptions?: RequestOptions
  ): APIPromise<KafkaHfServiceResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/kafka-services/{kafka_service_id}"
    );

    request.setStyledPathParam("kafka_service_id", kafkaServiceId, "simple", false);
    return request.send(
      this.requestCtx,
      KafkaHfServiceResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/kafka-services/{kafka_service_id}`. */
  public deleteKafkaHfService(
    kafkaServiceId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/kafka-services/{kafka_service_id}"
    );

    request.setStyledPathParam("kafka_service_id", kafkaServiceId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `PATCH /api/v1/kafka-services/{kafka_service_id}`. */
  public update(
    kafkaServiceId: string,
    updateKafkaHfServiceRequest: UpdateKafkaHfServiceRequest,
    requestOptions?: RequestOptions
  ): APIPromise<KafkaHfServiceResponse> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/kafka-services/{kafka_service_id}"
    );

    request.setStyledPathParam("kafka_service_id", kafkaServiceId, "simple", false);
    request.setBody(
      UpdateKafkaHfServiceRequestSerializer.serialize(updateKafkaHfServiceRequest)
    );
    return request.send(
      this.requestCtx,
      KafkaHfServiceResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/kafka-services/{kafka_service_id}/cluster-ca`. */
  public retrieveClusterCa(
    kafkaServiceId: string,
    requestOptions?: RequestOptions
  ): APIPromise<KafkaClusterCaResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/kafka-services/{kafka_service_id}/cluster-ca"
    );

    request.setStyledPathParam("kafka_service_id", kafkaServiceId, "simple", false);
    return request.send(
      this.requestCtx,
      KafkaClusterCaResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * The cluster's metadata as the console stored it. Superseded by the live broker routes
   * (`GET .../broker`, `.../topics`, `.../consumer-groups`): the console no longer calls it.
   *
   * @deprecated
   */
  public retrieveMetadata(
    kafkaServiceId: string,
    requestOptions?: RequestOptions
  ): APIPromise<KafkaMetadata> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/kafka-services/{kafka_service_id}/metadata"
    );

    request.setStyledPathParam("kafka_service_id", kafkaServiceId, "simple", false);
    return request.send(this.requestCtx, KafkaMetadataSerializer.parse, requestOptions);
  }

  /** `POST /api/v1/kafka-services/{kafka_service_id}/node-pool-migration`. */
  public nodePoolMigration(
    kafkaServiceId: string,
    requestOptions?: RequestOptions
  ): APIPromise<KafkaNodePoolMigrationResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/kafka-services/{kafka_service_id}/node-pool-migration"
    );

    request.setStyledPathParam("kafka_service_id", kafkaServiceId, "simple", false);
    return request.send(
      this.requestCtx,
      KafkaNodePoolMigrationResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * `GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services`.
   *
   * Await it for the first page: the response body, its properties read on the page, with
   * `items`, `hasNextPage()`, `getNextPage()` and `iterPages()`. Or iterate it with `for await`
   * over every item of every page, fetched on demand.
   */
  public list(
    orgId: string,
    harborId: string,
    options?: KafkaServicesListOptions,
    requestOptions?: RequestOptions
  ): PagePromise<KafkaHfServicesPage, KafkaHfServiceResponse> {
    return new PagePromise<KafkaHfServicesPage, KafkaHfServiceResponse>(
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
    options?: KafkaServicesListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<KafkaHfServicesPage> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services"
    );

    request.setStyledPathParam("org_id", orgId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setQueryParam("page", options?.page);
    request.setQueryParam("limit", options?.limit);
    request.setQueryParam("search", options?.search);
    return request.send(
      this.requestCtx,
      KafkaHfServicesPageSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services`. */
  public create(
    orgId: string,
    harborId: string,
    createKafkaHfServiceRequest: CreateKafkaHfServiceRequest,
    requestOptions?: RequestOptions
  ): APIPromise<KafkaHfServiceResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services"
    );

    request.setStyledPathParam("org_id", orgId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setBody(
      CreateKafkaHfServiceRequestSerializer.serialize(createKafkaHfServiceRequest)
    );
    return request.send(
      this.requestCtx,
      KafkaHfServiceResponseSerializer.parse,
      requestOptions
    );
  }

  /**
   * Deprecated: superseded by the id-scoped canonical
   * `DELETE /api/v1/kafka-services/{kafka_service_id}` above. Kept as a
   * harbor-scoped alias only because hfctl/terraform may still be pinned to
   * this path — do not remove without a deprecation window.
   *
   * Deprecated: use `DELETE /api/v1/kafka-services/{kafka_service_id}` instead. Kept for existing hfctl/terraform callers pinned to the harbor-scoped path.
   */
  public deleteKafkaHfServiceByHarbor(
    orgId: string,
    harborId: string,
    kafkaServiceId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services/{kafka_service_id}"
    );

    request.setStyledPathParam("org_id", orgId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setStyledPathParam("kafka_service_id", kafkaServiceId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }
}
