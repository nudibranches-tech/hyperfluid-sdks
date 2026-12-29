// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type McpCertificationState,
  McpCertificationStateSerializer,
} from "./mcpCertificationState.js";

export interface McpCertificationView {
  /** Shown to the platform only. */
  evidenceRef?: string | null | undefined;
  name: string;
  state: McpCertificationState | (string & {});
  validUntil: string;
}

/** Converts `McpCertificationView` values from (`parse`) and to (`serialize`) their JSON form. */
export const McpCertificationViewSerializer = {
  parse(json: any, path = "$"): McpCertificationView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["evidence_ref", "name", "state", "valid_until"]),
      evidenceRef:
        json["evidence_ref"] != null
          ? decodeString(json["evidence_ref"], path, "evidence_ref")
          : json["evidence_ref"],
      name: decodeString(json["name"], path, "name"),
      state: McpCertificationStateSerializer.parse(
        json["state"],
        decodePath(path, "state")
      ),
      validUntil: decodeString(json["valid_until"], path, "valid_until"),
    };
  },

  serialize(value: McpCertificationView): any {
    return {
      ...extraProperties(value, ["evidenceRef", "name", "state", "validUntil"]),
      evidence_ref: value.evidenceRef,
      name: value.name,
      state: McpCertificationStateSerializer.serialize(value.state),
      valid_until: value.validUntil,
    };
  },
};
