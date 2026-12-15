// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type PlaceModelView, PlaceModelViewSerializer } from "./placeModelView.js";
/**
 * An infrastructure resource of a place, from the ledger (a Postgres cluster or user, a bucket,
 * a secret). A Preview lists the secrets of every Preview of the product, which it shares.
 */
export interface PlaceResourceView {
  /** An organization resource the Spec attached (`existing`): Yggdrasil never deletes it. */
  attached?: boolean | undefined;
  /**
   * Since when it outlives its place: a decommissioned Staging or Production keeps it until
   * "Delete data".
   */
  detachedAt?: Date | null | undefined;
  /** The plan key: the resource id, or `<id>/user`. */
  key: string;
  /** `postgres`, `postgres_user`, `bucket`, `secret`, `model_key`. */
  kind: string;
  model?: PlaceModelView | null | undefined;
  /** The platform's name of it (a secret's: `ygg/<product>/<prod|stg|preview>/<resource id>`). */
  name: string;
  platformId?: string | null | undefined;
  /**
   * `provisioning`, `ready`, `failed`, `retained`, `deleting`, or `awaiting_value`: a secret
   * that holds no value yet (the apps that read it wait; set it with `PUT …/secrets/{key}`).
   */
  state: string;
}

/** Converts `PlaceResourceView` values from (`parse`) and to (`serialize`) their JSON form. */
export const PlaceResourceViewSerializer = {
  parse(json: any, path = "$"): PlaceResourceView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "attached",
        "detached_at",
        "key",
        "kind",
        "model",
        "name",
        "platform_id",
        "state",
      ]),
      attached:
        json["attached"] != null
          ? decodeBoolean(json["attached"], path, "attached")
          : undefined,
      detachedAt:
        json["detached_at"] != null
          ? decodeDateTime(json["detached_at"], path, "detached_at")
          : json["detached_at"],
      key: decodeString(json["key"], path, "key"),
      kind: decodeString(json["kind"], path, "kind"),
      model:
        json["model"] != null
          ? PlaceModelViewSerializer.parse(json["model"], decodePath(path, "model"))
          : json["model"],
      name: decodeString(json["name"], path, "name"),
      platformId:
        json["platform_id"] != null
          ? decodeString(json["platform_id"], path, "platform_id")
          : json["platform_id"],
      state: decodeString(json["state"], path, "state"),
    };
  },

  serialize(value: PlaceResourceView): any {
    return {
      ...extraProperties(value, [
        "attached",
        "detachedAt",
        "key",
        "kind",
        "model",
        "name",
        "platformId",
        "state",
      ]),
      attached: value.attached,
      detached_at: value.detachedAt,
      key: value.key,
      kind: value.kind,
      model:
        value.model != null
          ? PlaceModelViewSerializer.serialize(value.model)
          : value.model,
      name: value.name,
      platform_id: value.platformId,
      state: value.state,
    };
  },
};
