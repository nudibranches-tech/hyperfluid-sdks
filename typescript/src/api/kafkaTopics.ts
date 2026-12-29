// this file is @generated

import {
  type KafkaBrokerOverview,
  KafkaBrokerOverviewSerializer,
} from "../models/kafkaBrokerOverview.js";
import { KafkaTopicsLiveTopics } from "./kafkaTopicsLiveTopics.js";
import { KafkaTopicsTopics } from "./kafkaTopicsTopics.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";

/**
 * The kafka topics operations, reached through the client's `kafkaTopics`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class KafkaTopics {
  private _liveTopics?: KafkaTopicsLiveTopics;
  private _topics?: KafkaTopicsTopics;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The live topics operations. */
  public get liveTopics(): KafkaTopicsLiveTopics {
    this._liveTopics ??= new KafkaTopicsLiveTopics(this.requestCtx);
    return this._liveTopics;
  }

  /** The topics operations. */
  public get topics(): KafkaTopicsTopics {
    this._topics ??= new KafkaTopicsTopics(this.requestCtx);
    return this._topics;
  }

  /**
   * The cluster as the broker reports it. A broker that is stopped or sleeping answers 200 with
   * `reachability` set and the console's own counts.
   */
  public retrieveKafkaServiceBroker(
    kafkaServiceId: string,
    requestOptions?: RequestOptions
  ): APIPromise<KafkaBrokerOverview> {
    const request = new HyperfluidRequest(
      "GET",
      "/api/v1/kafka-services/{kafka_service_id}/broker"
    );

    request.setStyledPathParam("kafka_service_id", kafkaServiceId, "simple", false);
    return request.send(
      this.requestCtx,
      KafkaBrokerOverviewSerializer.parse,
      requestOptions
    );
  }
}
