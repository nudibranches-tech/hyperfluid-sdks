// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * Audit payload for a console-mediated reveal of a Ceph RGW tenant-owner
 * key. The actor is the enclosing request's `oauth_id`: the caller for an
 * externally-authenticated read, or a fixed system actor for the internal
 * router (see `handlers::secrets::read_secret_value`'s `SYSTEM_REVEAL_ACTOR`).
 *
 * Never carries the secret's value, key id or any other secret material —
 * only what identifies which entry was revealed and, when resolvable, which
 * harbor it belongs to.
 */
export interface ObjectStorageOwnerKeyRevealedLog {
  /**
   * Parsed from the secret's `harbor-id=<uuid>` tag
   * (`harbor_binding_reconciler.rs`'s `owner_secret_id_tag`). `None` when
   * the tag is absent or unparsable — the reveal is still recorded, just
   * without a harbor attribution, rather than silently skipped.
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
