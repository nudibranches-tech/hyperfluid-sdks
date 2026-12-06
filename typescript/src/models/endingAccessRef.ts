// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodeString } from "../decode.js";
/** An access that ends soon, by a request of the caller. */
export interface EndingAccessRef {
  endsAt: Date;
  /**
   * What the console labels the row with: the permission key, or
   * `role:<role id>` for a role.
   */
  labelKey: string;
  /** The request that wrote the access. */
  requestId: string;
  /** The scope the access is limited to; `*` for the whole organization. */
  scopePath: string;
}

/** Converts `EndingAccessRef` values from (`parse`) and to (`serialize`) their JSON form. */
export const EndingAccessRefSerializer = {
  parse(json: any, path = "$"): EndingAccessRef {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["ends_at", "label_key", "request_id", "scope_path"]),
      endsAt: decodeDateTime(json["ends_at"], path, "ends_at"),
      labelKey: decodeString(json["label_key"], path, "label_key"),
      requestId: decodeString(json["request_id"], path, "request_id"),
      scopePath: decodeString(json["scope_path"], path, "scope_path"),
    };
  },

  serialize(value: EndingAccessRef): any {
    return {
      ...extraProperties(value, ["endsAt", "labelKey", "requestId", "scopePath"]),
      ends_at: value.endsAt,
      label_key: value.labelKey,
      request_id: value.requestId,
      scope_path: value.scopePath,
    };
  },
};
