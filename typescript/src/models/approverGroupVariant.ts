// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** A team of the organization: a member who did not write the version approves. */
export interface ApproverGroupVariant {
  groupId: string;
  type: "group";
}

/** Converts `ApproverGroupVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const ApproverGroupVariantSerializer = {
  parse(json: any, path = "$"): ApproverGroupVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["group_id", "type"]),
      groupId: decodeString(json["group_id"], path, "group_id"),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "group")
          : "group",
    };
  },

  serialize(value: ApproverGroupVariant): any {
    return {
      ...extraProperties(value, ["groupId", "type"]),
      group_id: value.groupId,
      type: value.type ?? "group",
    };
  },
};
