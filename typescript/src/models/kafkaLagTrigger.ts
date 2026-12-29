// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/**
 * Scales the app on the lag of a consumer group of a `KafkaHFService` of the harbor, read as one
 * of its `application` clients.
 */
export interface KafkaLagTrigger {
  /** Lag at which the app wakes from zero replicas. Absent: the autoscaler's default. */
  activationLagThreshold?: number | null | undefined;
  /**
   * Name of the `KafkaHFClient` in the app's namespace. It must belong to
   * `service` and have the `application` role.
   */
  client: string;
  /** Consumer group whose lag is measured. */
  consumerGroup: string;
  /** Messages of lag per replica above which the app scales out. */
  lagThreshold: number;
  /** Name of the `KafkaHFService` in the app's namespace. */
  service: string;
  /** Topic the group consumes. One literal topic name, no pattern. */
  topic: string;
}

/** Converts `KafkaLagTrigger` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaLagTriggerSerializer = {
  parse(json: any, path = "$"): KafkaLagTrigger {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "activationLagThreshold",
        "client",
        "consumerGroup",
        "lagThreshold",
        "service",
        "topic",
      ]),
      activationLagThreshold:
        json["activationLagThreshold"] != null
          ? decodeInteger(json["activationLagThreshold"], path, "activationLagThreshold")
          : json["activationLagThreshold"],
      client: decodeString(json["client"], path, "client"),
      consumerGroup: decodeString(json["consumerGroup"], path, "consumerGroup"),
      lagThreshold: decodeInteger(json["lagThreshold"], path, "lagThreshold"),
      service: decodeString(json["service"], path, "service"),
      topic: decodeString(json["topic"], path, "topic"),
    };
  },

  serialize(value: KafkaLagTrigger): any {
    return {
      ...extraProperties(value, [
        "activationLagThreshold",
        "client",
        "consumerGroup",
        "lagThreshold",
        "service",
        "topic",
      ]),
      activationLagThreshold: value.activationLagThreshold,
      client: value.client,
      consumerGroup: value.consumerGroup,
      lagThreshold: value.lagThreshold,
      service: value.service,
      topic: value.topic,
    };
  },
};
