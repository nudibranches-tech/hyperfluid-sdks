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
  type CodePermissionModeDto,
  CodePermissionModeDtoSerializer,
} from "./codePermissionModeDto.js";
import {
  type CodeRepositoryInput,
  CodeRepositoryInputSerializer,
} from "./codeRepositoryInput.js";
import {
  type CodeVisibilityDto,
  CodeVisibilityDtoSerializer,
} from "./codeVisibilityDto.js";

export interface UpdateCodeSessionRequest {
  /**
   * Repositories to add, validated as on create (10 in all at most, each
   * with a credential serving its host). The sandbox clones them when it
   * next starts, between turns; `repositories[].cloned` reports it.
   */
  addRepositories?: CodeRepositoryInput[] | undefined;
  permissionMode?: CodePermissionModeDto | null | undefined;
  /** `true` puts the sandbox to sleep, `false` wakes it. */
  suspended?: boolean | null | undefined;
  /** A rename: the title opencode generates never replaces it. */
  title?: string | null | undefined;
  visibility?: CodeVisibilityDto | null | undefined;
}

/** Converts `UpdateCodeSessionRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateCodeSessionRequestSerializer = {
  parse(json: any, path = "$"): UpdateCodeSessionRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "add_repositories",
        "permission_mode",
        "suspended",
        "title",
        "visibility",
      ]),
      addRepositories:
        json["add_repositories"] != null
          ? decodeList(
              json["add_repositories"],
              path,
              "add_repositories",
              (item: any, p: string, i: number) =>
                CodeRepositoryInputSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      permissionMode:
        json["permission_mode"] != null
          ? CodePermissionModeDtoSerializer.parse(
              json["permission_mode"],
              decodePath(path, "permission_mode")
            )
          : json["permission_mode"],
      suspended:
        json["suspended"] != null
          ? decodeBoolean(json["suspended"], path, "suspended")
          : json["suspended"],
      title:
        json["title"] != null
          ? decodeString(json["title"], path, "title")
          : json["title"],
      visibility:
        json["visibility"] != null
          ? CodeVisibilityDtoSerializer.parse(
              json["visibility"],
              decodePath(path, "visibility")
            )
          : json["visibility"],
    };
  },

  serialize(value: UpdateCodeSessionRequest): any {
    return {
      ...extraProperties(value, [
        "addRepositories",
        "permissionMode",
        "suspended",
        "title",
        "visibility",
      ]),
      add_repositories:
        value.addRepositories != null
          ? value.addRepositories.map((item: any) =>
              CodeRepositoryInputSerializer.serialize(item)
            )
          : undefined,
      permission_mode:
        value.permissionMode != null
          ? CodePermissionModeDtoSerializer.serialize(value.permissionMode)
          : value.permissionMode,
      suspended: value.suspended,
      title: value.title,
      visibility:
        value.visibility != null
          ? CodeVisibilityDtoSerializer.serialize(value.visibility)
          : value.visibility,
    };
  },
};
