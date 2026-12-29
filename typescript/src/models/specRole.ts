// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/** A kind of person who uses the product (`u<n>`, shown U-n), and what they come to do. */
export interface SpecRole {
  /** One to five short phrases. */
  comesTo?: string[] | undefined;
  /**
   * `desktop`, `tablet`, `phone`. When none is written, the Screen has desktop and tablet; that
   * default is never written into the file.
   */
  devices?: string[] | undefined;
  /** The directory group its people are in: informative until the template has sign-in. */
  group?: string | null | undefined;
  id: string;
  name: string;
}

/** Converts `SpecRole` values from (`parse`) and to (`serialize`) their JSON form. */
export const SpecRoleSerializer = {
  parse(json: any, path = "$"): SpecRole {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["comes_to", "devices", "group", "id", "name"]),
      comesTo:
        json["comes_to"] != null
          ? decodeList(
              json["comes_to"],
              path,
              "comes_to",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      devices:
        json["devices"] != null
          ? decodeList(
              json["devices"],
              path,
              "devices",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      group:
        json["group"] != null
          ? decodeString(json["group"], path, "group")
          : json["group"],
      id: decodeString(json["id"], path, "id"),
      name: decodeString(json["name"], path, "name"),
    };
  },

  serialize(value: SpecRole): any {
    return {
      ...extraProperties(value, ["comesTo", "devices", "group", "id", "name"]),
      comes_to: value.comesTo,
      devices: value.devices,
      group: value.group,
      id: value.id,
      name: value.name,
    };
  },
};
