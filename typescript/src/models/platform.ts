// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * An OS/architecture pair. Shared with the registry read views
 * ([`TagResponse`](crate::hf_console::inbound::http::handlers::registry_views::TagResponse)`::platforms`)
 * — a single `Platform` DTO rather than a second one per consumer.
 */
export interface Platform {
  arch: string;
  os: string;
}

/** Converts `Platform` values from (`parse`) and to (`serialize`) their JSON form. */
export const PlatformSerializer = {
  parse(json: any, path = "$"): Platform {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["arch", "os"]),
      arch: decodeString(json["arch"], path, "arch"),
      os: decodeString(json["os"], path, "os"),
    };
  },

  serialize(value: Platform): any {
    return {
      ...extraProperties(value, ["arch", "os"]),
      arch: value.arch,
      os: value.os,
    };
  },
};
