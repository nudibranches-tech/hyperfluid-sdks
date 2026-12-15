// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath } from "../decode.js";
import { type StorageCheckKind, StorageCheckKindSerializer } from "./storageCheckKind.js";
/**
 * Whether a part of the organization's storage works. Carries no reason or
 * message: those name internals (secrets, identities) the tenant must not see.
 */
export interface StorageCheck {
  check: StorageCheckKind | (string & {});
  ok: boolean;
}

/** Converts `StorageCheck` values from (`parse`) and to (`serialize`) their JSON form. */
export const StorageCheckSerializer = {
  parse(json: any, path = "$"): StorageCheck {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["check", "ok"]),
      check: StorageCheckKindSerializer.parse(json["check"], decodePath(path, "check")),
      ok: decodeBoolean(json["ok"], path, "ok"),
    };
  },

  serialize(value: StorageCheck): any {
    return {
      ...extraProperties(value, ["check", "ok"]),
      check: StorageCheckKindSerializer.serialize(value.check),
      ok: value.ok,
    };
  },
};
