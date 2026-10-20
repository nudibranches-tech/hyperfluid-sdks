// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type CreateSkillRequest,
  CreateSkillRequestSerializer,
} from "./createSkillRequest.js";
/** Create a harbor registry, optionally with its first skills in the same call. */
export interface CreateSkillRegistryRequest {
  /** Pre-check this registry in the workstation create wizard. */
  autoAttach?: boolean | undefined;
  description?: string | null | undefined;
  displayName?: string | null | undefined;
  /**
   * Slug: `[a-z0-9][a-z0-9-]*`, at most 63 characters, and never containing
   * `--` (that pair separates registry from skill in the in-pod directory
   * name, so it must not appear inside either half).
   */
  name: string;
  /** `REGISTRY.md` content. */
  rootDoc?: string | null | undefined;
  /**
   * Skills created together with the registry. A registry with only a root
   * doc is valid, so this may be empty.
   */
  skills?: CreateSkillRequest[] | undefined;
}

/** Converts `CreateSkillRegistryRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateSkillRegistryRequestSerializer = {
  parse(json: any, path = "$"): CreateSkillRegistryRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "auto_attach",
        "description",
        "display_name",
        "name",
        "root_doc",
        "skills",
      ]),
      autoAttach:
        json["auto_attach"] != null
          ? decodeBoolean(json["auto_attach"], path, "auto_attach")
          : undefined,
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      displayName:
        json["display_name"] != null
          ? decodeString(json["display_name"], path, "display_name")
          : json["display_name"],
      name: decodeString(json["name"], path, "name"),
      rootDoc:
        json["root_doc"] != null
          ? decodeString(json["root_doc"], path, "root_doc")
          : json["root_doc"],
      skills:
        json["skills"] != null
          ? decodeList(
              json["skills"],
              path,
              "skills",
              (item: any, p: string, i: number) =>
                CreateSkillRequestSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
    };
  },

  serialize(value: CreateSkillRegistryRequest): any {
    return {
      ...extraProperties(value, [
        "autoAttach",
        "description",
        "displayName",
        "name",
        "rootDoc",
        "skills",
      ]),
      auto_attach: value.autoAttach,
      description: value.description,
      display_name: value.displayName,
      name: value.name,
      root_doc: value.rootDoc,
      skills:
        value.skills != null
          ? value.skills.map((item: any) => CreateSkillRequestSerializer.serialize(item))
          : undefined,
    };
  },
};
