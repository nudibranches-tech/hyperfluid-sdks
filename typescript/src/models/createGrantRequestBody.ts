// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type Effect, EffectSerializer } from "./effect.js";

export interface CreateGrantRequestBody {
  effect?: Effect | undefined;
  permissionId: string;
  /**
   * Optional exact-resource anchor: the immutable DB id of the one resource
   * this grant targets. Set it (with `scope_path` = that resource's exact path,
   * no wildcard) for a grant managed from the resource itself — it then
   * survives a slug rename and is cascade-removed when the resource is deleted.
   * Omit for a path/pattern grant.
   */
  resourceUuid?: string | null | undefined;
  /**
   * Optional scope: a path in the org resource tree (exact, an ancestor
   * folder, or a `*`-suffixed wildcard), interpreted within the permission's
   * own resource family. Omit (or empty) for an org-wide grant. The resource
   * *type* is derived from `permission_id` — never sent — so a grant's type
   * can't drift from the permission it gates.
   */
  scopePath?: string | null | undefined;
}

/** Converts `CreateGrantRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateGrantRequestBodySerializer = {
  parse(json: any, path = "$"): CreateGrantRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "effect",
        "permission_id",
        "resource_uuid",
        "scope_path",
      ]),
      effect:
        json["effect"] != null
          ? EffectSerializer.parse(json["effect"], decodePath(path, "effect"))
          : undefined,
      permissionId: decodeString(json["permission_id"], path, "permission_id"),
      resourceUuid:
        json["resource_uuid"] != null
          ? decodeString(json["resource_uuid"], path, "resource_uuid")
          : json["resource_uuid"],
      scopePath:
        json["scope_path"] != null
          ? decodeString(json["scope_path"], path, "scope_path")
          : json["scope_path"],
    };
  },

  serialize(value: CreateGrantRequestBody): any {
    return {
      ...extraProperties(value, ["effect", "permissionId", "resourceUuid", "scopePath"]),
      effect: value.effect != null ? EffectSerializer.serialize(value.effect) : undefined,
      permission_id: value.permissionId,
      resource_uuid: value.resourceUuid,
      scope_path: value.scopePath,
    };
  },
};
