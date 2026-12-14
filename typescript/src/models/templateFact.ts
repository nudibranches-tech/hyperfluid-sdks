// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";
/** The template `yggdrasil.yaml` names, and the newer one offered. */
export interface TemplateFact {
  available?: string | null | undefined;
  id: string;
  name: string;
  /** The template signs people in: a state seen as a Role can be rendered. */
  signIn: boolean;
  version: string;
}

/** Converts `TemplateFact` values from (`parse`) and to (`serialize`) their JSON form. */
export const TemplateFactSerializer = {
  parse(json: any, path = "$"): TemplateFact {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["available", "id", "name", "sign_in", "version"]),
      available:
        json["available"] != null
          ? decodeString(json["available"], path, "available")
          : json["available"],
      id: decodeString(json["id"], path, "id"),
      name: decodeString(json["name"], path, "name"),
      signIn: decodeBoolean(json["sign_in"], path, "sign_in"),
      version: decodeString(json["version"], path, "version"),
    };
  },

  serialize(value: TemplateFact): any {
    return {
      ...extraProperties(value, ["available", "id", "name", "signIn", "version"]),
      available: value.available,
      id: value.id,
      name: value.name,
      sign_in: value.signIn,
      version: value.version,
    };
  },
};
