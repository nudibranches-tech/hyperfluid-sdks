// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface EgressManagerDto {
  displayName: string;
  /** `user` | `group` | `service_account`. */
  kind: string;
}

/** Converts `EgressManagerDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const EgressManagerDtoSerializer = {
  parse(json: any, path = "$"): EgressManagerDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["display_name", "kind"]),
      displayName: decodeString(json["display_name"], path, "display_name"),
      kind: decodeString(json["kind"], path, "kind"),
    };
  },

  serialize(value: EgressManagerDto): any {
    return {
      ...extraProperties(value, ["displayName", "kind"]),
      display_name: value.displayName,
      kind: value.kind,
    };
  },
};
