// this file is @generated

import {
  type CreateKafkaHfServiceRequest,
  CreateKafkaHfServiceRequestSerializer,
} from "../models/createKafkaHfServiceRequest.js";
import {
  type KafkaHfServiceResponse,
  KafkaHfServiceResponseSerializer,
} from "../models/kafkaHfServiceResponse.js";
import { type KafkaMetadata, KafkaMetadataSerializer } from "../models/kafkaMetadata.js";
import {
  type UpdateKafkaHfServiceRequest,
  UpdateKafkaHfServiceRequestSerializer,
} from "../models/updateKafkaHfServiceRequest.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";
import type { BinaryResponse } from "../streaming.js";

/** The query and header parameters of `list`. */
export interface KafkaServicesListOptions {
  /** Maximum results (default 100). */
  limit?: number | undefined;
  /** Pagination offset (default 0). */
  offset?: number | undefined;
}

/**
 * The kafka services operations, reached through the client's `kafkaServices`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class KafkaServices {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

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

  /** `GET /api/v1/kafka-services/{kafka_service_id}/last-bundle`. */
  public retrieveLastBundle(
    kafkaServiceId: string,
    requestOptions?: RequestOptions
  ): APIPromise<BinaryResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/kafka-services/{kafka_service_id}/last-bundle"
    );

    request.setStyledPathParam("kafka_service_id", kafkaServiceId, "simple", false);
    return request.sendBinary(this.requestCtx, requestOptions);
  }

  /** `GET /api/v1/kafka-services/{kafka_service_id}/metadata`. */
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

  /** `GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services`. */
  public list(
    orgId: string,
    harborId: string,
    options?: KafkaServicesListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<KafkaHfServiceResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services"
    );

    request.setStyledPathParam("org_id", orgId, "simple", false);
    request.setStyledPathParam("harbor_id", harborId, "simple", false);
    request.setQueryParam("limit", options?.limit);
    request.setQueryParam("offset", options?.offset);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          KafkaHfServiceResponseSerializer.parse(item, decodePath(p, i))
        ),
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
