// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type KafkaGrantDto, KafkaGrantDtoSerializer } from "./kafkaGrantDto.js";
import { type KafkaHfPhase, KafkaHfPhaseSerializer } from "./kafkaHfPhase.js";

export interface KafkaHfAccessResponse {
  /** Absent for a system access. */
  clientId?: string | null | undefined;
  createdAt: Date;
  fullAccess: boolean;
  grants: KafkaGrantDto[];
  id: string;
  kafkaServiceId: string;
  /**
   * `stream_connector` or `kafka_replication` for an access the platform manages (a user
   * can neither edit nor delete it).
   */
  managedBy?: string | null | undefined;
  message?: string | null | undefined;
  name: string;
  phase: KafkaHfPhase | (string & {});
  updatedAt: Date;
}

/** Converts `KafkaHfAccessResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaHfAccessResponseSerializer = {
  parse(json: any, path = "$"): KafkaHfAccessResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "client_id",
        "created_at",
        "full_access",
        "grants",
        "id",
        "kafka_service_id",
        "managed_by",
        "message",
        "name",
        "phase",
        "updated_at",
      ]),
      clientId:
        json["client_id"] != null
          ? decodeString(json["client_id"], path, "client_id")
          : json["client_id"],
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      fullAccess: decodeBoolean(json["full_access"], path, "full_access"),
      grants: decodeList(
        json["grants"],
        path,
        "grants",
        (item: any, p: string, i: number) =>
          KafkaGrantDtoSerializer.parse(item, decodePath(p, i))
      ),
      id: decodeString(json["id"], path, "id"),
      kafkaServiceId: decodeString(json["kafka_service_id"], path, "kafka_service_id"),
      managedBy:
        json["managed_by"] != null
          ? decodeString(json["managed_by"], path, "managed_by")
          : json["managed_by"],
      message:
        json["message"] != null
          ? decodeString(json["message"], path, "message")
          : json["message"],
      name: decodeString(json["name"], path, "name"),
      phase: KafkaHfPhaseSerializer.parse(json["phase"], decodePath(path, "phase")),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
    };
  },

  serialize(value: KafkaHfAccessResponse): any {
    return {
      ...extraProperties(value, [
        "clientId",
        "createdAt",
        "fullAccess",
        "grants",
        "id",
        "kafkaServiceId",
        "managedBy",
        "message",
        "name",
        "phase",
        "updatedAt",
      ]),
      client_id: value.clientId,
      created_at: value.createdAt,
      full_access: value.fullAccess,
      grants: value.grants.map((item: any) => KafkaGrantDtoSerializer.serialize(item)),
      id: value.id,
      kafka_service_id: value.kafkaServiceId,
      managed_by: value.managedBy,
      message: value.message,
      name: value.name,
      phase: KafkaHfPhaseSerializer.serialize(value.phase),
      updated_at: value.updatedAt,
    };
  },
};
