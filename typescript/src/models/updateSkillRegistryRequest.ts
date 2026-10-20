// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";
/**
 * Patch a harbor registry. Absent fields are untouched; an empty string clears
 * a nullable one. `name` is absent by design — it is immutable.
 */
export interface UpdateSkillRegistryRequest {
  autoAttach?: boolean | null | undefined;
  /** Empty string clears it. */
  description?: string | null | undefined;
  /** Empty string clears it. */
  displayName?: string | null | undefined;
  /** Empty string clears it. */
  rootDoc?: string | null | undefined;
}

/** Converts `UpdateSkillRegistryRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateSkillRegistryRequestSerializer = {
  parse(json: any, path = "$"): UpdateSkillRegistryRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "auto_attach",
        "description",
        "display_name",
        "root_doc",
      ]),
      autoAttach:
        json["auto_attach"] != null
          ? decodeBoolean(json["auto_attach"], path, "auto_attach")
          : json["auto_attach"],
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      displayName:
        json["display_name"] != null
          ? decodeString(json["display_name"], path, "display_name")
          : json["display_name"],
      rootDoc:
        json["root_doc"] != null
          ? decodeString(json["root_doc"], path, "root_doc")
          : json["root_doc"],
    };
  },

  serialize(value: UpdateSkillRegistryRequest): any {
    return {
      ...extraProperties(value, ["autoAttach", "description", "displayName", "rootDoc"]),
      auto_attach: value.autoAttach,
      description: value.description,
      display_name: value.displayName,
      root_doc: value.rootDoc,
    };
  },
};
