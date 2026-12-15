// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface TemplateVolume {
  /** Where the part sees it, "/data". */
  mount: string;
  name: string;
  /** "1Gi". */
  size: string;
}

/** Converts `TemplateVolume` values from (`parse`) and to (`serialize`) their JSON form. */
export const TemplateVolumeSerializer = {
  parse(json: any, path = "$"): TemplateVolume {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["mount", "name", "size"]),
      mount: decodeString(json["mount"], path, "mount"),
      name: decodeString(json["name"], path, "name"),
      size: decodeString(json["size"], path, "size"),
    };
  },

  serialize(value: TemplateVolume): any {
    return {
      ...extraProperties(value, ["mount", "name", "size"]),
      mount: value.mount,
      name: value.name,
      size: value.size,
    };
  },
};
