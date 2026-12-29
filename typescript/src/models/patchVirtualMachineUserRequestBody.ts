// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/** PATCH body of a guest user: its console metadata only. */
export interface PatchVirtualMachineUserRequestBody {
  /**
   * Replacement tag list, under the platform tag rule. A tag already stored
   * on the user is accepted as it is. Absent leaves the tags unchanged; an
   * empty array clears them.
   */
  tags?: string[] | null | undefined;
}

/** Converts `PatchVirtualMachineUserRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const PatchVirtualMachineUserRequestBodySerializer = {
  parse(json: any, path = "$"): PatchVirtualMachineUserRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["tags"]),
      tags:
        json["tags"] != null
          ? decodeList(json["tags"], path, "tags", (item: any, p: string, i: number) =>
              decodeString(item, p, i)
            )
          : json["tags"],
    };
  },

  serialize(value: PatchVirtualMachineUserRequestBody): any {
    return {
      ...extraProperties(value, ["tags"]),
      tags: value.tags,
    };
  },
};
