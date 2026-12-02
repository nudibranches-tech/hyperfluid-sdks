// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface HelmConversionObjectRef {
  kind: string;
  name: string;
}

/** Converts `HelmConversionObjectRef` values from (`parse`) and to (`serialize`) their JSON form. */
export const HelmConversionObjectRefSerializer = {
  parse(json: any, path = "$"): HelmConversionObjectRef {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind", "name"]),
      kind: decodeString(json["kind"], path, "kind"),
      name: decodeString(json["name"], path, "name"),
    };
  },

  serialize(value: HelmConversionObjectRef): any {
    return {
      ...extraProperties(value, ["kind", "name"]),
      kind: value.kind,
      name: value.name,
    };
  },
};
