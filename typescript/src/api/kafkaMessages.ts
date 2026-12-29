// this file is @generated

import type { KafkaDecodeMode } from "../models/kafkaDecodeMode.js";
import type { KafkaMessage } from "../models/kafkaMessage.js";
import {
  type KafkaMessagesPage,
  KafkaMessagesPageSerializer,
} from "../models/kafkaMessagesPage.js";
import type { KafkaReadFrom } from "../models/kafkaReadFrom.js";
import {
  type ProduceKafkaMessageRequest,
  ProduceKafkaMessageRequestSerializer,
} from "../models/produceKafkaMessageRequest.js";
import {
  type ProduceKafkaMessageResponse,
  ProduceKafkaMessageResponseSerializer,
} from "../models/produceKafkaMessageResponse.js";
import type { APIPromise } from "../apiPromise.js";
import { PagePromise } from "../pagination.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `listKafkaServiceLiveTopicMessages`. */
export interface KafkaMessagesListKafkaServiceLiveTopicMessagesOptions {
  /** One partition; absent reads every partition. */
  partition?: number | undefined;
  from: KafkaReadFrom;
  /** With `from=offset`. */
  offset?: number | undefined;
  /** With `from=timestamp`, in milliseconds since the Unix epoch. */
  timestampMs?: number | undefined;
  /** Most messages returned: 50 by default, at most 500. */
  limit?: number | undefined;
  /** Most bytes returned: 1 MiB by default, at most 4 MiB. */
  maxBytes?: number | undefined;
  /** Defaults to `auto`. */
  decode?: KafkaDecodeMode | undefined;
}

/**
 * The kafka messages operations, reached through the client's `kafkaMessages`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class KafkaMessages {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * Reads records of a topic without joining a consumer group and without committing.
   *
   * Await it for the first page: the response body, its properties read on the page, with
   * `items`, `hasNextPage()`, `getNextPage()` and `iterPages()`. Or iterate it with `for await`
   * over every item of every page, fetched on demand.
   */
  public listKafkaServiceLiveTopicMessages(
    kafkaServiceId: string,
    topicName: string,
    options: KafkaMessagesListKafkaServiceLiveTopicMessagesOptions,
    requestOptions?: RequestOptions
  ): PagePromise<KafkaMessagesPage, KafkaMessage> {
    return new PagePromise<KafkaMessagesPage, KafkaMessage>(
      {
        style: "offset",
        items: (page) => page.messages,
        fetch: (offset) =>
          this.#listKafkaServiceLiveTopicMessages(
            kafkaServiceId,
            topicName,
            { ...options, offset: offset },
            requestOptions
          ),
      },
      options?.offset
    );
  }

  #listKafkaServiceLiveTopicMessages(
    kafkaServiceId: string,
    topicName: string,
    options: KafkaMessagesListKafkaServiceLiveTopicMessagesOptions,
    requestOptions?: RequestOptions
  ): APIPromise<KafkaMessagesPage> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/kafka-services/{kafka_service_id}/live-topics/{topic_name}/messages"
    );

    request.setStyledPathParam("kafka_service_id", kafkaServiceId, "simple", false);
    request.setPathParam("topic_name", topicName);
    request.setQueryParam("partition", options?.partition);
    request.setQueryParam("from", options.from);
    request.setQueryParam("offset", options?.offset);
    request.setQueryParam("timestamp_ms", options?.timestampMs);
    request.setQueryParam("limit", options?.limit);
    request.setQueryParam("max_bytes", options?.maxBytes);
    request.setQueryParam("decode", options?.decode);
    return request.send(
      this.requestCtx,
      KafkaMessagesPageSerializer.parse,
      requestOptions
    );
  }

  /** Produces one test record to a topic. */
  public createKafkaServiceLiveTopicMessage(
    kafkaServiceId: string,
    topicName: string,
    produceKafkaMessageRequest: ProduceKafkaMessageRequest,
    requestOptions?: RequestOptions
  ): APIPromise<ProduceKafkaMessageResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/kafka-services/{kafka_service_id}/live-topics/{topic_name}/messages"
    );

    request.setStyledPathParam("kafka_service_id", kafkaServiceId, "simple", false);
    request.setPathParam("topic_name", topicName);
    request.setBody(
      ProduceKafkaMessageRequestSerializer.serialize(produceKafkaMessageRequest)
    );
    return request.send(
      this.requestCtx,
      ProduceKafkaMessageResponseSerializer.parse,
      requestOptions
    );
  }
}
