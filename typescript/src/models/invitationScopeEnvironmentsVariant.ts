// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/** 1 to 500 environments of the organization. */
export interface InvitationScopeEnvironmentsVariant {
  harborIds: string[];
  type: "environments";
}

/** Converts `InvitationScopeEnvironmentsVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const InvitationScopeEnvironmentsVariantSerializer = {
  parse(json: any, path = "$"): InvitationScopeEnvironmentsVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["harbor_ids", "type"]),
      harborIds: decodeList(
        json["harbor_ids"],
        path,
        "harbor_ids",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "environments")
          : "environments",
    };
  },

  serialize(value: InvitationScopeEnvironmentsVariant): any {
    return {
      ...extraProperties(value, ["harborIds", "type"]),
      harbor_ids: value.harborIds,
      type: value.type ?? "environments",
    };
  },
};
