// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeNumber, decodeObject, decodeString } from "../decode.js";

export interface AlertEventDto {
  firedAt: Date;
  id: string;
  lastNotifiedAt?: Date | null | undefined;
  resolvedAt?: Date | null | undefined;
  resourceId: string;
  resourceName: string;
  severity: string;
  signal: string;
  status: string;
  valuePct: number;
}

/** Converts `AlertEventDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const AlertEventDtoSerializer = {
  parse(json: any, path = "$"): AlertEventDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "fired_at",
        "id",
        "last_notified_at",
        "resolved_at",
        "resource_id",
        "resource_name",
        "severity",
        "signal",
        "status",
        "value_pct",
      ]),
      firedAt: decodeDateTime(json["fired_at"], path, "fired_at"),
      id: decodeString(json["id"], path, "id"),
      lastNotifiedAt:
        json["last_notified_at"] != null
          ? decodeDateTime(json["last_notified_at"], path, "last_notified_at")
          : json["last_notified_at"],
      resolvedAt:
        json["resolved_at"] != null
          ? decodeDateTime(json["resolved_at"], path, "resolved_at")
          : json["resolved_at"],
      resourceId: decodeString(json["resource_id"], path, "resource_id"),
      resourceName: decodeString(json["resource_name"], path, "resource_name"),
      severity: decodeString(json["severity"], path, "severity"),
      signal: decodeString(json["signal"], path, "signal"),
      status: decodeString(json["status"], path, "status"),
      valuePct: decodeNumber(json["value_pct"], path, "value_pct"),
    };
  },

  serialize(value: AlertEventDto): any {
    return {
      ...extraProperties(value, [
        "firedAt",
        "id",
        "lastNotifiedAt",
        "resolvedAt",
        "resourceId",
        "resourceName",
        "severity",
        "signal",
        "status",
        "valuePct",
      ]),
      fired_at: value.firedAt,
      id: value.id,
      last_notified_at: value.lastNotifiedAt,
      resolved_at: value.resolvedAt,
      resource_id: value.resourceId,
      resource_name: value.resourceName,
      severity: value.severity,
      signal: value.signal,
      status: value.status,
      value_pct: value.valuePct,
    };
  },
};
