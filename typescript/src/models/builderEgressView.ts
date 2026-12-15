// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type Team, TeamSerializer } from "./team.js";
/** The product-allowed hosts and who may change them. */
export interface BuilderEgressView {
  /**
   * The hosts the product's architect allowed for its Builder sessions, oldest first. The
   * template's own hosts (`egress` in `yggdrasil.yaml`) come on top of them.
   */
  allowed: string[];
  /**
   * After a change: how many Builder profiles of the product took it at once (1, or 0 when the
   * product has none yet: its next run writes it).
   */
  applied?: number | null | undefined;
  decidedBy?: Team | null | undefined;
  /** The caller is in the team that decides: they may allow a host. */
  mayAllow: boolean;
}

/** Converts `BuilderEgressView` values from (`parse`) and to (`serialize`) their JSON form. */
export const BuilderEgressViewSerializer = {
  parse(json: any, path = "$"): BuilderEgressView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["allowed", "applied", "decided_by", "may_allow"]),
      allowed: decodeList(
        json["allowed"],
        path,
        "allowed",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      applied:
        json["applied"] != null
          ? decodeInteger(json["applied"], path, "applied")
          : json["applied"],
      decidedBy:
        json["decided_by"] != null
          ? TeamSerializer.parse(json["decided_by"], decodePath(path, "decided_by"))
          : json["decided_by"],
      mayAllow: decodeBoolean(json["may_allow"], path, "may_allow"),
    };
  },

  serialize(value: BuilderEgressView): any {
    return {
      ...extraProperties(value, ["allowed", "applied", "decidedBy", "mayAllow"]),
      allowed: value.allowed,
      applied: value.applied,
      decided_by:
        value.decidedBy != null
          ? TeamSerializer.serialize(value.decidedBy)
          : value.decidedBy,
      may_allow: value.mayAllow,
    };
  },
};
