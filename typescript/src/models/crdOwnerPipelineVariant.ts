// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): CrdOwnerPipelineVariant {
    return {
      ...extraProperties(json, ["kind", "name"]),
      kind: json["kind"] ?? "pipeline",
      name: json["name"],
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
