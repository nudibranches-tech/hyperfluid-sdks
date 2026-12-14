// this file is @generated
import { extraProperties } from "../json.js";
import { decodeMap, decodeObject, decodeString } from "../decode.js";
/**
 * Audit payload for one step of Yggdrasil's process. `action` is a stable machine key
 * (`approved`, `approval_dismissed`, `apply_queued`, `applied`, `apply_bounced`, `release_cut`,
 * `signed_off`, `pinned`, `returned`, `run_started`, `shipped`); `actor_kind` is `human`, `ai` or
 * `system`; `on_behalf_of` names the person a job or the AI acted for. `details` carries the
 * step's own facts as strings (a layer, a hash, a release number, an environment, "no second
 * person" under Solo), never a credential or file content.
 */
export interface YggdrasilProcessLog {
  action: string;
  actorId?: string | null | undefined;
  actorKind: string;
  changeId?: string | null | undefined;
  details: { [key: string]: unknown };
  harborId: string;
  onBehalfOf?: string | null | undefined;
  productId: string;
  releaseId?: string | null | undefined;
}

/** Converts `YggdrasilProcessLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const YggdrasilProcessLogSerializer = {
  parse(json: any, path = "$"): YggdrasilProcessLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "action",
        "actor_id",
        "actor_kind",
        "change_id",
        "details",
        "harbor_id",
        "on_behalf_of",
        "product_id",
        "release_id",
      ]),
      action: decodeString(json["action"], path, "action"),
      actorId:
        json["actor_id"] != null
          ? decodeString(json["actor_id"], path, "actor_id")
          : json["actor_id"],
      actorKind: decodeString(json["actor_kind"], path, "actor_kind"),
      changeId:
        json["change_id"] != null
          ? decodeString(json["change_id"], path, "change_id")
          : json["change_id"],
      details: decodeMap(json["details"], path, "details", (entry: any) => entry),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      onBehalfOf:
        json["on_behalf_of"] != null
          ? decodeString(json["on_behalf_of"], path, "on_behalf_of")
          : json["on_behalf_of"],
      productId: decodeString(json["product_id"], path, "product_id"),
      releaseId:
        json["release_id"] != null
          ? decodeString(json["release_id"], path, "release_id")
          : json["release_id"],
    };
  },

  serialize(value: YggdrasilProcessLog): any {
    return {
      ...extraProperties(value, [
        "action",
        "actorId",
        "actorKind",
        "changeId",
        "details",
        "harborId",
        "onBehalfOf",
        "productId",
        "releaseId",
      ]),
      action: value.action,
      actor_id: value.actorId,
      actor_kind: value.actorKind,
      change_id: value.changeId,
      details: value.details,
      harbor_id: value.harborId,
      on_behalf_of: value.onBehalfOf,
      product_id: value.productId,
      release_id: value.releaseId,
    };
  },
};
