// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath } from "../decode.js";
import { type FindingFilter, FindingFilterSerializer } from "./findingFilter.js";
import { type NetworkCondition, NetworkConditionSerializer } from "./networkCondition.js";

export interface RuleConditions {
  findings?: FindingFilter | undefined;
  /** At least this many findings must count (default 1). */
  minMatches?: number | undefined;
  network?: NetworkCondition | null | undefined;
}

/** Converts `RuleConditions` values from (`parse`) and to (`serialize`) their JSON form. */
export const RuleConditionsSerializer = {
  parse(json: any, path = "$"): RuleConditions {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["findings", "min_matches", "network"]),
      findings:
        json["findings"] != null
          ? FindingFilterSerializer.parse(json["findings"], decodePath(path, "findings"))
          : undefined,
      minMatches:
        json["min_matches"] != null
          ? decodeInteger(json["min_matches"], path, "min_matches")
          : undefined,
      network:
        json["network"] != null
          ? NetworkConditionSerializer.parse(json["network"], decodePath(path, "network"))
          : json["network"],
    };
  },

  serialize(value: RuleConditions): any {
    return {
      ...extraProperties(value, ["findings", "minMatches", "network"]),
      findings:
        value.findings != null
          ? FindingFilterSerializer.serialize(value.findings)
          : undefined,
      min_matches: value.minMatches,
      network:
        value.network != null
          ? NetworkConditionSerializer.serialize(value.network)
          : value.network,
    };
  },
};
