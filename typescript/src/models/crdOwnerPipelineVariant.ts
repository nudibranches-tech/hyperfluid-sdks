// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * Stamped with `source=pipeline`. Deleting is legit (one-shot
 * imports, cleanup after a bad run) but should be explicit —
 * `name` carries whichever pipeline identifier the operator wrote.
 */
export interface CrdOwnerPipelineVariant {
  kind: "pipeline";
  name?: string | null | undefined;
}

/** Converts `CrdOwnerPipelineVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const CrdOwnerPipelineVariantSerializer = {
  parse(json: any, path = "$"): CrdOwnerPipelineVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind", "name"]),
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "pipeline")
          : "pipeline",
      name:
        json["name"] != null ? decodeString(json["name"], path, "name") : json["name"],
    };
  },

  serialize(value: CrdOwnerPipelineVariant): any {
    return {
      ...extraProperties(value, ["kind", "name"]),
      kind: value.kind ?? "pipeline",
      name: value.name,
    };
  },
};
