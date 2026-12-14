// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodePath } from "../decode.js";
import { type ModelCheckStatus, ModelCheckStatusSerializer } from "./modelCheckStatus.js";
/** A check of a model and when it was made. */
export interface ModelCheck {
  checkedAt: Date;
  status: ModelCheckStatus | (string & {});
}

/** Converts `ModelCheck` values from (`parse`) and to (`serialize`) their JSON form. */
export const ModelCheckSerializer = {
  parse(json: any, path = "$"): ModelCheck {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["checked_at", "status"]),
      checkedAt: decodeDateTime(json["checked_at"], path, "checked_at"),
      status: ModelCheckStatusSerializer.parse(
        json["status"],
        decodePath(path, "status")
      ),
    };
  },

  serialize(value: ModelCheck): any {
    return {
      ...extraProperties(value, ["checkedAt", "status"]),
      checked_at: value.checkedAt,
      status: ModelCheckStatusSerializer.serialize(value.status),
    };
  },
};
