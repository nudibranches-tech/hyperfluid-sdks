// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** The app's owner team, the version's writers excluded. */
export interface ApproverAppOwnerVariant {
  type: "app_owner";
}

/** Converts `ApproverAppOwnerVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const ApproverAppOwnerVariantSerializer = {
  parse(json: any, path = "$"): ApproverAppOwnerVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["type"]),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "app_owner")
          : "app_owner",
    };
  },

  serialize(value: ApproverAppOwnerVariant): any {
    return {
      ...extraProperties(value, ["type"]),
      type: value.type ?? "app_owner",
    };
  },
};
