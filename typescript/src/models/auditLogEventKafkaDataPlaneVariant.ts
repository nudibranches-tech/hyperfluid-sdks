// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type KafkaDataPlaneAuditLog,
  KafkaDataPlaneAuditLogSerializer,
} from "./kafkaDataPlaneAuditLog.js";
/**
 * A change or a read made through the console's Kafka data plane: records read or
 * produced, an offset reset, a consumer group deleted, a schema registered, a topic
 * adopted. Ids, names and counts only: never a key, a value, a header or a schema text.
 */
export interface AuditLogEventKafkaDataPlaneVariant {
  data: KafkaDataPlaneAuditLog;
  type: "kafka_data_plane";
}

/** Converts `AuditLogEventKafkaDataPlaneVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventKafkaDataPlaneVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventKafkaDataPlaneVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: KafkaDataPlaneAuditLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "kafka_data_plane")
          : "kafka_data_plane",
    };
  },

  serialize(value: AuditLogEventKafkaDataPlaneVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: KafkaDataPlaneAuditLogSerializer.serialize(value.data),
      type: value.type ?? "kafka_data_plane",
    };
  },
};
