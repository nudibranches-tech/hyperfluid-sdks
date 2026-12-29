// this file is @generated

import {
  type KafkaTopicSchemasResponse,
  KafkaTopicSchemasResponseSerializer,
} from "../models/kafkaTopicSchemasResponse.js";
import { KafkaSchemasSchemas } from "./kafkaSchemasSchemas.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The kafka schemas operations, reached through the client's `kafkaSchemas`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class KafkaSchemas {
  private _schemas?: KafkaSchemasSchemas;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The schemas operations. */
  public get schemas(): KafkaSchemasSchemas {
    this._schemas ??= new KafkaSchemasSchemas(this.requestCtx);
    return this._schemas;
  }

  /** `GET /api/v1/kafka-services/{kafka_service_id}/live-topics/{topic_name}/schemas`. */
  public listKafkaServiceLiveTopicSchemas(
    kafkaServiceId: string,
    topicName: string,
    requestOptions?: RequestOptions
  ): APIPromise<KafkaTopicSchemasResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/kafka-services/{kafka_service_id}/live-topics/{topic_name}/schemas"
    );

    request.setStyledPathParam("kafka_service_id", kafkaServiceId, "simple", false);
    request.setPathParam("topic_name", topicName);
    return request.send(
      this.requestCtx,
      KafkaTopicSchemasResponseSerializer.parse,
      requestOptions
    );
  }
}
