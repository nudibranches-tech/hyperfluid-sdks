// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type EvidenceLink, EvidenceLinkSerializer } from "./evidenceLink.js";

export interface Evidence {
  at?: Date | null | undefined;
  link: EvidenceLink;
  n: number;
  /** At most 200 characters. */
  statement: string;
  step: number;
}

/** Converts `Evidence` values from (`parse`) and to (`serialize`) their JSON form. */
export const EvidenceSerializer = {
  parse(json: any, path = "$"): Evidence {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["at", "link", "n", "statement", "step"]),
      at: json["at"] != null ? decodeDateTime(json["at"], path, "at") : json["at"],
      link: EvidenceLinkSerializer.parse(json["link"], decodePath(path, "link")),
      n: decodeInteger(json["n"], path, "n"),
      statement: decodeString(json["statement"], path, "statement"),
      step: decodeInteger(json["step"], path, "step"),
    };
  },

  serialize(value: Evidence): any {
    return {
      ...extraProperties(value, ["at", "link", "n", "statement", "step"]),
      at: value.at,
      link: EvidenceLinkSerializer.serialize(value.link),
      n: value.n,
      statement: value.statement,
      step: value.step,
    };
  },
};
