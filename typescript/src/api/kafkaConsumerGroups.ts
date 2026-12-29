// this file is @generated

import {
  type KafkaConsumerGroupDetail,
  KafkaConsumerGroupDetailSerializer,
} from "../models/kafkaConsumerGroupDetail.js";
import type { KafkaConsumerGroupSummary } from "../models/kafkaConsumerGroupSummary.js";
import {
  type KafkaConsumerGroupsPage,
  KafkaConsumerGroupsPageSerializer,
} from "../models/kafkaConsumerGroupsPage.js";
import {
  type ResetKafkaConsumerGroupOffsetsRequest,
  ResetKafkaConsumerGroupOffsetsRequestSerializer,
} from "../models/resetKafkaConsumerGroupOffsetsRequest.js";
import {
  type ResetKafkaConsumerGroupOffsetsResponse,
  ResetKafkaConsumerGroupOffsetsResponseSerializer,
} from "../models/resetKafkaConsumerGroupOffsetsResponse.js";
import type { APIPromise } from "../apiPromise.js";
import { PagePromise } from "../pagination.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/** The query and header parameters of `listKafkaServiceConsumerGroups`. */
export interface KafkaConsumerGroupsListKafkaServiceConsumerGroupsOptions {
  page?: number | undefined;
  limit?: number | undefined;
  search?: string | undefined;
}

/**
 * The kafka consumer groups operations, reached through the client's `kafkaConsumerGroups`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class KafkaConsumerGroups {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * `GET /api/v1/kafka-services/{kafka_service_id}/consumer-groups`.
   *
   * Await it for the first page: the response body, its properties read on the page, with
   * `items`, `hasNextPage()`, `getNextPage()` and `iterPages()`. Or iterate it with `for await`
   * over every item of every page, fetched on demand.
   */
  public listKafkaServiceConsumerGroups(
    kafkaServiceId: string,
    options?: KafkaConsumerGroupsListKafkaServiceConsumerGroupsOptions,
    requestOptions?: RequestOptions
  ): PagePromise<KafkaConsumerGroupsPage, KafkaConsumerGroupSummary> {
    return new PagePromise<KafkaConsumerGroupsPage, KafkaConsumerGroupSummary>(
      {
        style: "page",
        items: (page) => page.data,
        firstPage: 0,
        fetch: (page) =>
          this.#listKafkaServiceConsumerGroups(
            kafkaServiceId,
            { ...options, page: page },
            requestOptions
          ),
      },
      options?.page
    );
  }

  #listKafkaServiceConsumerGroups(
    kafkaServiceId: string,
    options?: KafkaConsumerGroupsListKafkaServiceConsumerGroupsOptions,
    requestOptions?: RequestOptions
  ): APIPromise<KafkaConsumerGroupsPage> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/kafka-services/{kafka_service_id}/consumer-groups"
    );

    request.setStyledPathParam("kafka_service_id", kafkaServiceId, "simple", false);
    request.setQueryParam("page", options?.page);
    request.setQueryParam("limit", options?.limit);
    request.setQueryParam("search", options?.search);
    return request.send(
      this.requestCtx,
      KafkaConsumerGroupsPageSerializer.parse,
      requestOptions
    );
  }

  /** `GET /api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}`. */
  public retrieveKafkaServiceConsumerGroup(
    kafkaServiceId: string,
    groupId: string,
    requestOptions?: RequestOptions
  ): APIPromise<KafkaConsumerGroupDetail> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}"
    );

    request.setStyledPathParam("kafka_service_id", kafkaServiceId, "simple", false);
    request.setPathParam("group_id", groupId);
    return request.send(
      this.requestCtx,
      KafkaConsumerGroupDetailSerializer.parse,
      requestOptions
    );
  }

  /** `DELETE /api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}`. */
  public deleteKafkaServiceConsumerGroup(
    kafkaServiceId: string,
    groupId: string,
    requestOptions?: RequestOptions
  ): APIPromise<void> {
    const request = new HyperfluidRequest(
      "DELETE",
      "/api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}"
    );

    request.setStyledPathParam("kafka_service_id", kafkaServiceId, "simple", false);
    request.setPathParam("group_id", groupId);
    return request.sendNoResponseBody(this.requestCtx, requestOptions);
  }

  /** `POST /api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}/offsets/reset`. */
  public offsetsResetKafkaServiceConsumerGroup(
    kafkaServiceId: string,
    groupId: string,
    resetKafkaConsumerGroupOffsetsRequest: ResetKafkaConsumerGroupOffsetsRequest,
    requestOptions?: RequestOptions
  ): APIPromise<ResetKafkaConsumerGroupOffsetsResponse> {
    const request = new HyperfluidRequest(
      "POST",
      "/api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}/offsets/reset"
    );

    request.setStyledPathParam("kafka_service_id", kafkaServiceId, "simple", false);
    request.setPathParam("group_id", groupId);
    request.setBody(
      ResetKafkaConsumerGroupOffsetsRequestSerializer.serialize(
        resetKafkaConsumerGroupOffsetsRequest
      )
    );
    return request.send(
      this.requestCtx,
      ResetKafkaConsumerGroupOffsetsResponseSerializer.parse,
      requestOptions
    );
  }
}
