// this file is @generated

import {
  type CreateKafkaHfTopicRequest,
  CreateKafkaHfTopicRequestSerializer,
} from "../models/createKafkaHfTopicRequest.js";
import {
  type KafkaHfTopicResponse,
  KafkaHfTopicResponseSerializer,
} from "../models/kafkaHfTopicResponse.js";
import {
  type UpdateKafkaHfTopicRequest,
  UpdateKafkaHfTopicRequestSerializer,
} from "../models/updateKafkaHfTopicRequest.js";
import { decodeList, decodePath } from "../decode.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `listKafkaServiceTopics`. */
export interface KafkaTopicsListKafkaServiceTopicsOptions {
  limit?: number | undefined;
  offset?: number | undefined;
}

/**
 * The kafka topics operations, reached through the client's `kafkaTopics`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class KafkaTopics {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** `GET /api/v1/kafka-services/{kafka_service_id}/topics`. */
  public listKafkaServiceTopics(
    kafkaServiceId: string,
    options?: KafkaTopicsListKafkaServiceTopicsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<KafkaHfTopicResponse[]> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/kafka-services/{kafka_service_id}/topics"
    );

    request.setStyledPathParam("kafka_service_id", kafkaServiceId, "simple", false);
    request.setQueryParam("limit", options?.limit);
    request.setQueryParam("offset", options?.offset);
    return request.send(
      this.requestCtx,
      (json: any) =>
        decodeList(json, "$", undefined, (item: any, p: string, i: number) =>
          KafkaHfTopicResponseSerializer.parse(item, decodePath(p, i))
        ),
      requestOptions
    );
  }

  /** `POST /api/v1/kafka-services/{kafka_service_id}/topics`. */
  public createKafkaServiceTopic(
    kafkaServiceId: string,
    createKafkaHfTopicRequest: CreateKafkaHfTopicRequest,
    requestOptions?: RequestOptions
  ): APIPromise<KafkaHfTopicResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/kafka-services/{kafka_service_id}/topics"
    );

    request.setStyledPathParam("kafka_service_id", kafkaServiceId, "simple", false);
    request.setBody(
      CreateKafkaHfTopicRequestSerializer.serialize(createKafkaHfTopicRequest)
    );
    return request.send(
      this.requestCtx,
      KafkaHfTopicResponseSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}`. */
  public retrieveKafkaServiceTopic(
    kafkaServiceId: string,
    topicId: string,
    requestOptions?: RequestOptions
  ): APIPromise<KafkaHfTopicResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}"
    );

    request.setStyledPathParam("kafka_service_id", kafkaServiceId, "simple", false);
    request.setStyledPathParam("topic_id", topicId, "simple", false);
    return request.send(
      this.requestCtx,
      KafkaHfTopicResponseSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}`. */
  public deleteKafkaServiceTopic(
    kafkaServiceId: string,
    topicId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}"
    );

    request.setStyledPathParam("kafka_service_id", kafkaServiceId, "simple", false);
    request.setStyledPathParam("topic_id", topicId, "simple", false);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `PATCH /api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}`. */
  public updateKafkaServiceTopic(
    kafkaServiceId: string,
    topicId: string,
    updateKafkaHfTopicRequest: UpdateKafkaHfTopicRequest,
    requestOptions?: RequestOptions
  ): APIPromise<KafkaHfTopicResponse> {
    const request = new HyperfluidRequest(
      "PATCH",
      "/api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}"
    );

    request.setStyledPathParam("kafka_service_id", kafkaServiceId, "simple", false);
    request.setStyledPathParam("topic_id", topicId, "simple", false);
    request.setBody(
      UpdateKafkaHfTopicRequestSerializer.serialize(updateKafkaHfTopicRequest)
    );
    return request.send(
      this.requestCtx,
      KafkaHfTopicResponseSerializer.parse,
      requestOptions
    );
  }
}
