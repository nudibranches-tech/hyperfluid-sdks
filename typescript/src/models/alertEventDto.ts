// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";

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
  parse(json: any): AlertEventDto {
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
      firedAt: parseDateTime(json["fired_at"]),
      id: json["id"],
      lastNotifiedAt:
        json["last_notified_at"] != null
          ? parseDateTime(json["last_notified_at"])
          : json["last_notified_at"],
      resolvedAt:
        json["resolved_at"] != null
          ? parseDateTime(json["resolved_at"])
          : json["resolved_at"],
      resourceId: json["resource_id"],
      resourceName: json["resource_name"],
      severity: json["severity"],
      signal: json["signal"],
      status: json["status"],
      valuePct: json["value_pct"],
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
