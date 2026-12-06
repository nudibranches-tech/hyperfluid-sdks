// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodePath } from "../decode.js";
import { type PersonName, PersonNameSerializer } from "./personName.js";
/** Who already holds what is asked on the scope. */
export interface HoldersSummary {
  /** Members holding it only through a grant of their own. */
  direct: number;
  /** Their names, only for a viewer who holds `grant:read` on the scope. */
  names?: PersonName[] | null | undefined;
  /** Members holding it only through a group. */
  viaGroup: number;
  /**
   * Members holding it through a role binding (an organization-wide role
   * included), each counted once.
   */
  viaRole: number;
}

/** Converts `HoldersSummary` values from (`parse`) and to (`serialize`) their JSON form. */
export const HoldersSummarySerializer = {
  parse(json: any, path = "$"): HoldersSummary {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["direct", "names", "via_group", "via_role"]),
      direct: decodeInteger(json["direct"], path, "direct"),
      names:
        json["names"] != null
          ? decodeList(json["names"], path, "names", (item: any, p: string, i: number) =>
              PersonNameSerializer.parse(item, decodePath(p, i))
            )
          : json["names"],
      viaGroup: decodeInteger(json["via_group"], path, "via_group"),
      viaRole: decodeInteger(json["via_role"], path, "via_role"),
    };
  },

  serialize(value: HoldersSummary): any {
    return {
      ...extraProperties(value, ["direct", "names", "viaGroup", "viaRole"]),
      direct: value.direct,
      names:
        value.names != null
          ? value.names.map((item: any) => PersonNameSerializer.serialize(item))
          : value.names,
      via_group: value.viaGroup,
      via_role: value.viaRole,
    };
  },
};
