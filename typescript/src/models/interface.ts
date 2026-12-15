// this file is @generated
import { extraProperties } from "../json.js";
import { decodeMap, decodeObject, decodePath, decodeString } from "../decode.js";
import { type Visibility, VisibilitySerializer } from "./visibility.js";
/** One versioned API a part provides: `<name>/v<major>`, described by its whole OpenAPI document. */
export interface Interface {
  document: { [key: string]: unknown };
  key: string;
  /** `info.version` of the document, as written. */
  version: string;
  visibility: Visibility | (string & {});
}

/** Converts `Interface` values from (`parse`) and to (`serialize`) their JSON form. */
export const InterfaceSerializer = {
  parse(json: any, path = "$"): Interface {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["document", "key", "version", "visibility"]),
      document: decodeMap(json["document"], path, "document", (entry: any) => entry),
      key: decodeString(json["key"], path, "key"),
      version: decodeString(json["version"], path, "version"),
      visibility: VisibilitySerializer.parse(
        json["visibility"],
        decodePath(path, "visibility")
      ),
    };
  },

  serialize(value: Interface): any {
    return {
      ...extraProperties(value, ["document", "key", "version", "visibility"]),
      document: value.document,
      key: value.key,
      version: value.version,
      visibility: VisibilitySerializer.serialize(value.visibility),
    };
  },
};
