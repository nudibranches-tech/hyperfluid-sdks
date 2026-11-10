// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeList,
  decodeNumber,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type RiskClass, RiskClassSerializer } from "./riskClass.js";
import { type Severity, SeveritySerializer } from "./severity.js";

export interface MatchedFinding {
  classes: (RiskClass | (string & {}))[];
  cvss?: number | null | undefined;
  id: string;
  severity: Severity | (string & {});
}

/** Converts `MatchedFinding` values from (`parse`) and to (`serialize`) their JSON form. */
export const MatchedFindingSerializer = {
  parse(json: any, path = "$"): MatchedFinding {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["classes", "cvss", "id", "severity"]),
      classes: decodeList(
        json["classes"],
        path,
        "classes",
        (item: any, p: string, i: number) =>
          RiskClassSerializer.parse(item, decodePath(p, i))
      ),
      cvss:
        json["cvss"] != null ? decodeNumber(json["cvss"], path, "cvss") : json["cvss"],
      id: decodeString(json["id"], path, "id"),
      severity: SeveritySerializer.parse(json["severity"], decodePath(path, "severity")),
    };
  },

  serialize(value: MatchedFinding): any {
    return {
      ...extraProperties(value, ["classes", "cvss", "id", "severity"]),
      classes: value.classes.map((item: any) => RiskClassSerializer.serialize(item)),
      cvss: value.cvss,
      id: value.id,
      severity: SeveritySerializer.serialize(value.severity),
    };
  },
};
