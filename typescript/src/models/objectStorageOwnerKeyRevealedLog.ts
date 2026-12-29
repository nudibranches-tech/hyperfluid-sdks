// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * Audit payload for the reveal of an object-storage owner key through the console. The actor is
 * the enclosing request's `oauth_id`.
 */
export interface ObjectStorageOwnerKeyRevealedLog {
  /**
   * The environment the key belongs to. Absent when the key does not say: the reveal is still
   * recorded.
   */
  harborId?: string | null | undefined;
  /** Secret-Manager id of the revealed entry. */
  secretId: string;
}

/** Converts `ObjectStorageOwnerKeyRevealedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const ObjectStorageOwnerKeyRevealedLogSerializer = {
  parse(json: any, path = "$"): ObjectStorageOwnerKeyRevealedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["harbor_id", "secret_id"]),
      harborId:
        json["harbor_id"] != null
          ? decodeString(json["harbor_id"], path, "harbor_id")
          : json["harbor_id"],
      secretId: decodeString(json["secret_id"], path, "secret_id"),
    };
  },

  serialize(value: ObjectStorageOwnerKeyRevealedLog): any {
    return {
      ...extraProperties(value, ["harborId", "secretId"]),
      harbor_id: value.harborId,
      secret_id: value.secretId,
    };
  },
};
