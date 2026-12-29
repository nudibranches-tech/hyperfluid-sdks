// this file is @generated

import {
  type KafkaHfTopicResponse,
  KafkaHfTopicResponseSerializer,
} from "../models/kafkaHfTopicResponse.js";
import type { KafkaLiveTopic } from "../models/kafkaLiveTopic.js";
import {
  type KafkaLiveTopicsPage,
  KafkaLiveTopicsPageSerializer,
} from "../models/kafkaLiveTopicsPage.js";
import {
  type KafkaTopicConfigsResponse,
  KafkaTopicConfigsResponseSerializer,
} from "../models/kafkaTopicConfigsResponse.js";
import type { APIPromise } from "../apiPromise.js";
import { PagePromise } from "../pagination.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `list`. */
export interface KafkaTopicsLiveTopicsListOptions {
  page?: number | undefined;
  limit?: number | undefined;
  search?: string | undefined;
  /** Lists the platform's reserved topics too (always `internal: true`). */
  includeInternal?: boolean | undefined;
}

/**
 * The kafka topics live topics operations, reached through the client's `kafkaTopics.liveTopics`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class KafkaTopicsLiveTopics {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * The topics on the broker merged with the console's records, with their drift. Reserved
   * topics are listed only with `include_internal`. A broker that is stopped or sleeping gives
   * the console's rows only, `drift: unknown`.
   *
   * Await it for the first page: the response body, its properties read on the page, with
   * `items`, `hasNextPage()`, `getNextPage()` and `iterPages()`. Or iterate it with `for await`
   * over every item of every page, fetched on demand.
   */
  public list(
    kafkaServiceId: string,
    options?: KafkaTopicsLiveTopicsListOptions,
    requestOptions?: RequestOptions
  ): PagePromise<KafkaLiveTopicsPage, KafkaLiveTopic> {
    return new PagePromise<KafkaLiveTopicsPage, KafkaLiveTopic>(
      {
        style: "page",
        items: (page) => page.data,
        firstPage: 0,
        fetch: (page) =>
          this.#list(kafkaServiceId, { ...options, page: page }, requestOptions),
      },
      options?.page
    );
  }

  #list(
    kafkaServiceId: string,
    options?: KafkaTopicsLiveTopicsListOptions,
    requestOptions?: RequestOptions
  ): APIPromise<KafkaLiveTopicsPage> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/kafka-services/{kafka_service_id}/live-topics"
    );

    request.setStyledPathParam("kafka_service_id", kafkaServiceId, "simple", false);
    request.setQueryParam("page", options?.page);
    request.setQueryParam("limit", options?.limit);
    request.setQueryParam("search", options?.search);
    request.setQueryParam("include_internal", options?.includeInternal);
    return request.send(
      this.requestCtx,
      KafkaLiveTopicsPageSerializer.parse,
      requestOptions
    );
  }

  /**
   * Puts an unmanaged topic of the broker under management, with the partitions, replication
   * factor and dynamic configs it has now. The topic is never reverted and never deleted with
   * its record (`deletionPolicy: unmanage`).
   */
  public adopt(
    kafkaServiceId: string,
    topicName: string,
    requestOptions?: RequestOptions
  ): APIPromise<KafkaHfTopicResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/kafka-services/{kafka_service_id}/live-topics/{topic_name}/adopt"
    );

    request.setStyledPathParam("kafka_service_id", kafkaServiceId, "simple", false);
    request.setPathParam("topic_name", topicName);
    return request.send(
      this.requestCtx,
      KafkaHfTopicResponseSerializer.parse,
      requestOptions
    );
  }

  /** Every config of a live topic, defaults included. Sensitive values are never returned. */
  public listConfigs(
    kafkaServiceId: string,
    topicName: string,
    requestOptions?: RequestOptions
  ): APIPromise<KafkaTopicConfigsResponse> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/kafka-services/{kafka_service_id}/live-topics/{topic_name}/configs"
    );

    request.setStyledPathParam("kafka_service_id", kafkaServiceId, "simple", false);
    request.setPathParam("topic_name", topicName);
    return request.send(
      this.requestCtx,
      KafkaTopicConfigsResponseSerializer.parse,
      requestOptions
    );
  }
}
