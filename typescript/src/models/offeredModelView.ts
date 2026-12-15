// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeList, decodeObject, decodeString } from "../decode.js";
/** A model the organization's AI gateway offers this product. */
export interface OfferedModelView {
  id: string;
  platformHosted: boolean;
  /** `chat`, `embeddings`, `ocr`, `vision`. */
  purposes: string[];
}

/** Converts `OfferedModelView` values from (`parse`) and to (`serialize`) their JSON form. */
export const OfferedModelViewSerializer = {
  parse(json: any, path = "$"): OfferedModelView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["id", "platform_hosted", "purposes"]),
      id: decodeString(json["id"], path, "id"),
      platformHosted: decodeBoolean(json["platform_hosted"], path, "platform_hosted"),
      purposes: decodeList(
        json["purposes"],
        path,
        "purposes",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
    };
  },

  serialize(value: OfferedModelView): any {
    return {
      ...extraProperties(value, ["id", "platformHosted", "purposes"]),
      id: value.id,
      platform_hosted: value.platformHosted,
      purposes: value.purposes,
    };
  },
};
