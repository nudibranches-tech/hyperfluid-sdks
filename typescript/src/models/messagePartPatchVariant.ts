// this file is @generated
import { extraProperties } from "../json.js";
/** A filesystem patch the agent applied; lists the changed files. */
export interface MessagePartPatchVariant {
  files: string[];
  /** opencode part id (`prt_...`); see `Text::id`. */
  id?: string | null | undefined;
  kind: "patch";
}

/** Converts `MessagePartPatchVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const MessagePartPatchVariantSerializer = {
  parse(json: any): MessagePartPatchVariant {
    return {
      ...extraProperties(json, ["files", "id", "kind"]),
      files: json["files"],
      id: json["id"],
      kind: json["kind"] ?? "patch",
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
