// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** A capability: the folder of `specs/` that holds a product's, or a part's, functional and technical files. */
export interface CapabilityView {
  name: string;
  /** The part its files describe; absent for the product itself. */
  part?: string | null | undefined;
  specPath?: string | null | undefined;
  technicalPath?: string | null | undefined;
  /** The feature's title, from its document (`# <title>`); absent when the document has none. */
  title?: string | null | undefined;
}

/** Converts `CapabilityView` values from (`parse`) and to (`serialize`) their JSON form. */
export const CapabilityViewSerializer = {
  parse(json: any, path = "$"): CapabilityView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["name", "part", "spec_path", "technical_path", "title"]),
      name: decodeString(json["name"], path, "name"),
      part:
        json["part"] != null ? decodeString(json["part"], path, "part") : json["part"],
      specPath:
        json["spec_path"] != null
          ? decodeString(json["spec_path"], path, "spec_path")
          : json["spec_path"],
      technicalPath:
        json["technical_path"] != null
          ? decodeString(json["technical_path"], path, "technical_path")
          : json["technical_path"],
      title:
        json["title"] != null
          ? decodeString(json["title"], path, "title")
          : json["title"],
    };
  },

  serialize(value: CapabilityView): any {
    return {
      ...extraProperties(value, ["name", "part", "specPath", "technicalPath", "title"]),
      name: value.name,
      part: value.part,
      spec_path: value.specPath,
      technical_path: value.technicalPath,
      title: value.title,
    };
  },
};
