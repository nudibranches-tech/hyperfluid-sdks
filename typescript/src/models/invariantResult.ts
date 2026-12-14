// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import { type InvariantFinding, InvariantFindingSerializer } from "./invariantFinding.js";
import { type InvariantId, InvariantIdSerializer } from "./invariantId.js";
import { type InvariantStatus, InvariantStatusSerializer } from "./invariantStatus.js";
import { type SkipReason, SkipReasonSerializer } from "./skipReason.js";

export interface InvariantResult {
  findings: InvariantFinding[];
  id: InvariantId | (string & {});
  reason?: (SkipReason | (string & {})) | null | undefined;
  status: InvariantStatus | (string & {});
}

/** Converts `InvariantResult` values from (`parse`) and to (`serialize`) their JSON form. */
export const InvariantResultSerializer = {
  parse(json: any, path = "$"): InvariantResult {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["findings", "id", "reason", "status"]),
      findings: decodeList(
        json["findings"],
        path,
        "findings",
        (item: any, p: string, i: number) =>
          InvariantFindingSerializer.parse(item, decodePath(p, i))
      ),
      id: InvariantIdSerializer.parse(json["id"], decodePath(path, "id")),
      reason:
        json["reason"] != null
          ? SkipReasonSerializer.parse(json["reason"], decodePath(path, "reason"))
          : json["reason"],
      status: InvariantStatusSerializer.parse(json["status"], decodePath(path, "status")),
    };
  },

  serialize(value: InvariantResult): any {
    return {
      ...extraProperties(value, ["findings", "id", "reason", "status"]),
      findings: value.findings.map((item: any) =>
        InvariantFindingSerializer.serialize(item)
      ),
      id: InvariantIdSerializer.serialize(value.id),
      reason:
        value.reason != null
          ? SkipReasonSerializer.serialize(value.reason)
          : value.reason,
      status: InvariantStatusSerializer.serialize(value.status),
    };
  },
};
