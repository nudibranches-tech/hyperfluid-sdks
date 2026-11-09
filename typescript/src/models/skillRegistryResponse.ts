// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type SkillRegistryScopeDto,
  SkillRegistryScopeDtoSerializer,
} from "./skillRegistryScopeDto.js";
import { type SkillResponse, SkillResponseSerializer } from "./skillResponse.js";
/** A registry with all of its skills — the editor's payload. */
export interface SkillRegistryResponse {
  /**
   * Console policy: the create wizard pre-checks this registry. Always
   * `false` for a platform registry other than the stock essentials one,
   * which the wizard pre-checks by name.
   */
  autoAttach: boolean;
  createdAt?: Date | null | undefined;
  description?: string | null | undefined;
  displayName?: string | null | undefined;
  /** `null` for a platform registry (no DB row; address it by `name`). */
  id?: string | null | undefined;
  /**
   * Slug. Immutable once created: it is the CR name and the in-pod mount
   * directory, so renaming would move every attached workstation's path.
   */
  name: string;
  /**
   * `true` for platform registries: they are installed by the chart and no
   * console call can change them.
   */
  readOnly: boolean;
  /**
   * Bumped on every mutation; stamped onto the projected CR so the operator
   * can tell a real change from a re-apply.
   */
  revision: number;
  /**
   * `REGISTRY.md` — registry-level instructions merged into the agent's
   * system context.
   */
  rootDoc?: string | null | undefined;
  scope: SkillRegistryScopeDto | (string & {});
  skills: SkillResponse[];
  updatedAt?: Date | null | undefined;
}

/** Converts `SkillRegistryResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const SkillRegistryResponseSerializer = {
  parse(json: any, path = "$"): SkillRegistryResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "auto_attach",
        "created_at",
        "description",
        "display_name",
        "id",
        "name",
        "read_only",
        "revision",
        "root_doc",
        "scope",
        "skills",
        "updated_at",
      ]),
      autoAttach: decodeBoolean(json["auto_attach"], path, "auto_attach"),
      createdAt:
        json["created_at"] != null
          ? decodeDateTime(json["created_at"], path, "created_at")
          : json["created_at"],
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      displayName:
        json["display_name"] != null
          ? decodeString(json["display_name"], path, "display_name")
          : json["display_name"],
      id: json["id"] != null ? decodeString(json["id"], path, "id") : json["id"],
      name: decodeString(json["name"], path, "name"),
      readOnly: decodeBoolean(json["read_only"], path, "read_only"),
      revision: decodeInteger(json["revision"], path, "revision"),
      rootDoc:
        json["root_doc"] != null
          ? decodeString(json["root_doc"], path, "root_doc")
          : json["root_doc"],
      scope: SkillRegistryScopeDtoSerializer.parse(
        json["scope"],
        decodePath(path, "scope")
      ),
      skills: decodeList(
        json["skills"],
        path,
        "skills",
        (item: any, p: string, i: number) =>
          SkillResponseSerializer.parse(item, decodePath(p, i))
      ),
      updatedAt:
        json["updated_at"] != null
          ? decodeDateTime(json["updated_at"], path, "updated_at")
          : json["updated_at"],
    };
  },

  serialize(value: SkillRegistryResponse): any {
    return {
      ...extraProperties(value, [
        "autoAttach",
        "createdAt",
        "description",
        "displayName",
        "id",
        "name",
        "readOnly",
        "revision",
        "rootDoc",
        "scope",
        "skills",
        "updatedAt",
      ]),
      auto_attach: value.autoAttach,
      created_at: value.createdAt,
      description: value.description,
      display_name: value.displayName,
      id: value.id,
      name: value.name,
      read_only: value.readOnly,
      revision: value.revision,
      root_doc: value.rootDoc,
      scope: SkillRegistryScopeDtoSerializer.serialize(value.scope),
      skills: value.skills.map((item: any) => SkillResponseSerializer.serialize(item)),
      updated_at: value.updatedAt,
    };
  },
};
