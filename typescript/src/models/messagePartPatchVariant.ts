// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/** A filesystem patch the agent applied; lists the changed files. */
export interface MessagePartPatchVariant {
  files: string[];
  /** opencode part id (`prt_...`); see `Text::id`. */
  id?: string | null | undefined;
  kind: "patch";
}

/** Converts `MessagePartPatchVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const MessagePartPatchVariantSerializer = {
  parse(json: any, path = "$"): MessagePartPatchVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["files", "id", "kind"]),
      files: decodeList(json["files"], path, "files", (item: any, p: string, i: number) =>
        decodeString(item, p, i)
      ),
      id: json["id"] != null ? decodeString(json["id"], path, "id") : json["id"],
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "patch")
          : "patch",
    };
  },

  serialize(value: MessagePartPatchVariant): any {
    return {
      ...extraProperties(value, ["files", "id", "kind"]),
      files: value.files,
      id: value.id,
      kind: value.kind ?? "patch",
    };
  },
};
