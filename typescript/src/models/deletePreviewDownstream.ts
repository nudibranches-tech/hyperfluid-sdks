// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * A downstream resource that will be affected by the delete.
 * Currently scoped to child tables for a schema preview; the shape is
 * generic so we can add pipelines / queries later without breaking the
 * contract.
 */
export interface DeletePreviewDownstream {
  /**
   * Optional hint surfaced next to the name (e.g. owner of the child
   * table, next run time for a pipeline).
   */
  detail?: string | null | undefined;
  /** `trino_table` / `pipeline` — a short tag the UI switches on. */
  kind: string;
  name: string;
}

/** Converts `DeletePreviewDownstream` values from (`parse`) and to (`serialize`) their JSON form. */
export const DeletePreviewDownstreamSerializer = {
  parse(json: any, path = "$"): DeletePreviewDownstream {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["detail", "kind", "name"]),
      detail:
        json["detail"] != null
          ? decodeString(json["detail"], path, "detail")
          : json["detail"],
      kind: decodeString(json["kind"], path, "kind"),
      name: decodeString(json["name"], path, "name"),
    };
  },

  serialize(value: DeletePreviewDownstream): any {
    return {
      ...extraProperties(value, ["detail", "kind", "name"]),
      detail: value.detail,
      kind: value.kind,
      name: value.name,
    };
  },
};
