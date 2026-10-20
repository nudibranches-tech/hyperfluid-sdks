// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/**
 * Projection of a Hyperfluid CRD's `.status` subresource, suitable for
 * surfacing in list endpoints so the UI can render a live status badge
 * without having to call kube-apiserver itself.
 *
 * - For `TrinoSchema`: `phase` + `message` are populated; drift fields
 *   stay empty.
 * - For `TrinoTable`: all four fields are meaningful — `missing_columns`
 *   and `extra_columns` come from the reconciler's drift detection.
 */
export interface CrdStatusSnapshot {
  /**
   * Columns present in Trino but not declared in the CRD spec. The
   * reconciler never drops these automatically. Empty for schemas.
   */
  extraColumns?: string[] | undefined;
  message?: string | null | undefined;
  /**
   * Columns declared in the CRD spec but absent from the actual Trino
   * table (subject to opt-in migration). Empty for schemas.
   */
  missingColumns?: string[] | undefined;
  /**
   * `Pending` / `Ready` / `Drifted` / `Failed` / `Terminating`.
   * Stringly-typed because `TrinoSchema` and `TrinoTable` don't share
   * the same phase enum (Drifted is Table-only).
   */
  phase: string;
}

/** Converts `CrdStatusSnapshot` values from (`parse`) and to (`serialize`) their JSON form. */
export const CrdStatusSnapshotSerializer = {
  parse(json: any, path = "$"): CrdStatusSnapshot {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["extraColumns", "message", "missingColumns", "phase"]),
      extraColumns:
        json["extraColumns"] != null
          ? decodeList(
              json["extraColumns"],
              path,
              "extraColumns",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      message:
        json["message"] != null
          ? decodeString(json["message"], path, "message")
          : json["message"],
      missingColumns:
        json["missingColumns"] != null
          ? decodeList(
              json["missingColumns"],
              path,
              "missingColumns",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      phase: decodeString(json["phase"], path, "phase"),
    };
  },

  serialize(value: CrdStatusSnapshot): any {
    return {
      ...extraProperties(value, ["extraColumns", "message", "missingColumns", "phase"]),
      extraColumns: value.extraColumns,
      message: value.message,
      missingColumns: value.missingColumns,
      phase: value.phase,
    };
  },
};
