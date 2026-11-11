// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type ExtensionRequestItem,
  ExtensionRequestItemSerializer,
} from "./extensionRequestItem.js";

export interface SetManagedPostgresqlExtensionsRequestBody {
  /**
   * The complete declared list. An installed extension left out of it stays
   * installed and is reported `unmanaged`; dropping is `ensure: absent`.
   */
  extensions: ExtensionRequestItem[];
}

/** Converts `SetManagedPostgresqlExtensionsRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const SetManagedPostgresqlExtensionsRequestBodySerializer = {
  parse(json: any, path = "$"): SetManagedPostgresqlExtensionsRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["extensions"]),
      extensions: decodeList(
        json["extensions"],
        path,
        "extensions",
        (item: any, p: string, i: number) =>
          ExtensionRequestItemSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: SetManagedPostgresqlExtensionsRequestBody): any {
    return {
      ...extraProperties(value, ["extensions"]),
      extensions: value.extensions.map((item: any) =>
        ExtensionRequestItemSerializer.serialize(item)
      ),
    };
  },
};
