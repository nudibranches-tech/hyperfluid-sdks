// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeMap, decodeObject, decodeString } from "../decode.js";

export interface UpdateKafkaHfTopicRequest {
  /** Whole-map replace when present (not a deep merge). */
  config?: { [key: string]: string } | null | undefined;
  partitions?: number | null | undefined;
  /**
   * Distinguish "field absent" (`None` = keep current value) from "field
   * set to JSON `null`" (`Some(None)` = clear the override, reverting to
   * inheriting the service's replication factor) — mirrors
   * `UpdateKafkaHFServiceRequest`'s `cpu_request`/etc double-Option.
   */
  replicas?: number | null | undefined;
}

/** Converts `UpdateKafkaHfTopicRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateKafkaHfTopicRequestSerializer = {
  parse(json: any, path = "$"): UpdateKafkaHfTopicRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["config", "partitions", "replicas"]),
      config:
        json["config"] != null
          ? decodeMap(
              json["config"],
              path,
              "config",
              (entry: any, p: string, key: string) => decodeString(entry, p, key)
            )
          : json["config"],
      partitions:
        json["partitions"] != null
          ? decodeInteger(json["partitions"], path, "partitions")
          : json["partitions"],
      replicas:
        json["replicas"] != null
          ? decodeInteger(json["replicas"], path, "replicas")
          : json["replicas"],
    };
  },

  serialize(value: UpdateKafkaHfTopicRequest): any {
    return {
      ...extraProperties(value, ["config", "partitions", "replicas"]),
      config: value.config,
      partitions: value.partitions,
      replicas: value.replicas,
    };
  },
};
