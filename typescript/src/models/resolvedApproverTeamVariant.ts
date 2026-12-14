// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/** Any member of the team but the version's writers (`excluded`). */
export interface ResolvedApproverTeamVariant {
  excluded: string[];
  groupId: string;
  type: "team";
}

/** Converts `ResolvedApproverTeamVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const ResolvedApproverTeamVariantSerializer = {
  parse(json: any, path = "$"): ResolvedApproverTeamVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["excluded", "group_id", "type"]),
      excluded: decodeList(
        json["excluded"],
        path,
        "excluded",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      groupId: decodeString(json["group_id"], path, "group_id"),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "team")
          : "team",
    };
  },

  serialize(value: ResolvedApproverTeamVariant): any {
    return {
      ...extraProperties(value, ["excluded", "groupId", "type"]),
      excluded: value.excluded,
      group_id: value.groupId,
      type: value.type ?? "team",
    };
  },
};
