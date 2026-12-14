// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type EnvironmentKind, EnvironmentKindSerializer } from "./environmentKind.js";
import { type PinAction, PinActionSerializer } from "./pinAction.js";
/**
 * One row of the pin ledger (append-only): which release an environment took, from which, who
 * put it there and when. A release that was in Production and is not now is Replaced.
 */
export interface PinLedgerRow {
  action: PinAction | (string & {});
  at: Date;
  /** Absent on a row recovered from history that did not name the person. */
  by?: string | null | undefined;
  environment: EnvironmentKind | (string & {});
  fromNumber?: number | null | undefined;
  /** The release the environment ran before; absent on its first pin. */
  fromReleaseId?: string | null | undefined;
  id: string;
  reason?: string | null | undefined;
  releaseId: string;
  releaseNumber?: number | null | undefined;
}

/** Converts `PinLedgerRow` values from (`parse`) and to (`serialize`) their JSON form. */
export const PinLedgerRowSerializer = {
  parse(json: any, path = "$"): PinLedgerRow {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "action",
        "at",
        "by",
        "environment",
        "from_number",
        "from_release_id",
        "id",
        "reason",
        "release_id",
        "release_number",
      ]),
      action: PinActionSerializer.parse(json["action"], decodePath(path, "action")),
      at: decodeDateTime(json["at"], path, "at"),
      by: json["by"] != null ? decodeString(json["by"], path, "by") : json["by"],
      environment: EnvironmentKindSerializer.parse(
        json["environment"],
        decodePath(path, "environment")
      ),
      fromNumber:
        json["from_number"] != null
          ? decodeInteger(json["from_number"], path, "from_number")
          : json["from_number"],
      fromReleaseId:
        json["from_release_id"] != null
          ? decodeString(json["from_release_id"], path, "from_release_id")
          : json["from_release_id"],
      id: decodeString(json["id"], path, "id"),
      reason:
        json["reason"] != null
          ? decodeString(json["reason"], path, "reason")
          : json["reason"],
      releaseId: decodeString(json["release_id"], path, "release_id"),
      releaseNumber:
        json["release_number"] != null
          ? decodeInteger(json["release_number"], path, "release_number")
          : json["release_number"],
    };
  },

  serialize(value: PinLedgerRow): any {
    return {
      ...extraProperties(value, [
        "action",
        "at",
        "by",
        "environment",
        "fromNumber",
        "fromReleaseId",
        "id",
        "reason",
        "releaseId",
        "releaseNumber",
      ]),
      action: PinActionSerializer.serialize(value.action),
      at: value.at,
      by: value.by,
      environment: EnvironmentKindSerializer.serialize(value.environment),
      from_number: value.fromNumber,
      from_release_id: value.fromReleaseId,
      id: value.id,
      reason: value.reason,
      release_id: value.releaseId,
      release_number: value.releaseNumber,
    };
  },
};
