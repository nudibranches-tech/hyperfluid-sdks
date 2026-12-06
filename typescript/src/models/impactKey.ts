// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type RiskTag, RiskTagSerializer } from "./riskTag.js";
/** One permission the request would confer. */
export interface ImpactKey {
  /**
   * What the permission lets its holder do; empty for a key the catalog of
   * this release does not know.
   */
  description: string;
  /** The requester already holds the key on the scope for as long as asked. */
  heldByTarget: boolean;
  key: string;
  /**
   * The key mints a credential that keeps working after the access that
   * created it ends (so an approver must hold it permanently).
   */
  outlivesAccess: boolean;
  /**
   * Why the key is risky. No tag on a key the release does not know reads as
   * "unknown impact" and counts as sensitive.
   */
  riskTags: (RiskTag | (string & {}))[];
}

/** Converts `ImpactKey` values from (`parse`) and to (`serialize`) their JSON form. */
export const ImpactKeySerializer = {
  parse(json: any, path = "$"): ImpactKey {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "description",
        "held_by_target",
        "key",
        "outlives_access",
        "risk_tags",
      ]),
      description: decodeString(json["description"], path, "description"),
      heldByTarget: decodeBoolean(json["held_by_target"], path, "held_by_target"),
      key: decodeString(json["key"], path, "key"),
      outlivesAccess: decodeBoolean(json["outlives_access"], path, "outlives_access"),
      riskTags: decodeList(
        json["risk_tags"],
        path,
        "risk_tags",
        (item: any, p: string, i: number) =>
          RiskTagSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: ImpactKey): any {
    return {
      ...extraProperties(value, [
        "description",
        "heldByTarget",
        "key",
        "outlivesAccess",
        "riskTags",
      ]),
      description: value.description,
      held_by_target: value.heldByTarget,
      key: value.key,
      outlives_access: value.outlivesAccess,
      risk_tags: value.riskTags.map((item: any) => RiskTagSerializer.serialize(item)),
    };
  },
};
