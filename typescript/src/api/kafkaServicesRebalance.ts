// this file is @generated

import {
  type ApproveKafkaRebalanceRequest,
  ApproveKafkaRebalanceRequestSerializer,
} from "../models/approveKafkaRebalanceRequest.js";
import {
  type KafkaRebalanceResponse,
  KafkaRebalanceResponseSerializer,
} from "../models/kafkaRebalanceResponse.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The kafka services rebalance operations, reached through the client's `kafkaServices.rebalance`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class KafkaServicesRebalance {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/kafka-services/{kafka_service_id}/rebalance`. */
  public retrieve(
    kafkaServiceId: string,
    requestOptions?: RequestOptions
  ): APIPromise<KafkaRebalanceResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/kafka-services/{kafka_service_id}/rebalance"
    );

    request.setStyledPathParam("kafka_service_id", kafkaServiceId, "simple", false);
    return request.send(
      this.requestCtx,
      KafkaRebalanceResponseSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/kafka-services/{kafka_service_id}/rebalance`. */
  public create(
    kafkaServiceId: string,
    requestOptions?: RequestOptions
  ): APIPromise<KafkaRebalanceResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/kafka-services/{kafka_service_id}/rebalance"
    );

    request.setStyledPathParam("kafka_service_id", kafkaServiceId, "simple", false);
    return request.send(
      this.requestCtx,
      KafkaRebalanceResponseSerializer.parse,
      requestOptions
    );
  }

  /** `POST /api/v1/kafka-services/{kafka_service_id}/rebalance/approve`. */
  public approve(
    kafkaServiceId: string,
    approveKafkaRebalanceRequest: ApproveKafkaRebalanceRequest,
    requestOptions?: RequestOptions
  ): APIPromise<KafkaRebalanceResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/kafka-services/{kafka_service_id}/rebalance/approve"
    );

    request.setStyledPathParam("kafka_service_id", kafkaServiceId, "simple", false);
    request.setBody(
      ApproveKafkaRebalanceRequestSerializer.serialize(approveKafkaRebalanceRequest)
    );
    return request.send(
      this.requestCtx,
      KafkaRebalanceResponseSerializer.parse,
      requestOptions
    );
  }
}
