// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodePath, decodeString } from "../decode.js";
import { type CutOwner, CutOwnerSerializer } from "./cutOwner.js";
import { type DeclaredBy, DeclaredBySerializer } from "./declaredBy.js";
/**
 * A cut declaration (#5723): the object the cut was written to, who owns the
 * cut, and why. The cut is what the operator reconciles into a closed path.
 */
export interface EdgeCut {
  cutAt: Date;
  /**
   * Who cut it, for a cut the organization owns. A platform cut does not
   * name the administrator to the organization.
   */
  cutBy?: string | null | undefined;
  declaration: DeclaredBy;
  owner: CutOwner | (string & {});
  reason: string;
}

/** Converts `EdgeCut` values from (`parse`) and to (`serialize`) their JSON form. */
export const EdgeCutSerializer = {
  parse(json: any, path = "$"): EdgeCut {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["cut_at", "cut_by", "declaration", "owner", "reason"]),
      cutAt: decodeDateTime(json["cut_at"], path, "cut_at"),
      cutBy:
        json["cut_by"] != null
          ? decodeString(json["cut_by"], path, "cut_by")
          : json["cut_by"],
      declaration: DeclaredBySerializer.parse(
        json["declaration"],
        decodePath(path, "declaration")
      ),
      owner: CutOwnerSerializer.parse(json["owner"], decodePath(path, "owner")),
      reason: decodeString(json["reason"], path, "reason"),
    };
  },

  serialize(value: EdgeCut): any {
    return {
      ...extraProperties(value, ["cutAt", "cutBy", "declaration", "owner", "reason"]),
      cut_at: value.cutAt,
      cut_by: value.cutBy,
      declaration: DeclaredBySerializer.serialize(value.declaration),
      owner: CutOwnerSerializer.serialize(value.owner),
      reason: value.reason,
    };
  },
};
