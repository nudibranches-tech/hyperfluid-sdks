// this file is @generated
import { extraProperties } from "../json.js";
import { type CrdOwner, CrdOwnerSerializer } from "./crdOwner.js";
import {
  type DeletePreviewDownstream,
  DeletePreviewDownstreamSerializer,
} from "./deletePreviewDownstream.js";
import { type DeleteWarning, DeleteWarningSerializer } from "./deleteWarning.js";

export interface DeletePreviewResponse {
  /**
   * `true` when a matching Hyperfluid CRD was found. If `false`, the
   * delete will go straight to DDL and no cascade concerns apply.
   */
  crdPresent: boolean;
  /**
   * Resources that will also be affected. Empty for table deletes
   * today; populated for schema deletes with child-table count.
   */
  downstream: DeletePreviewDownstream[];
  /**
   * Fully-qualified name of the target (`catalog.schema` or
   * `catalog.schema.table`).
   */
  fqn: string;
  owner?: CrdOwner | null | undefined;
  /**
   * Canonical unqualified name the user types in the confirm box.
   * Emitted by the server (instead of letting the client `split(".")`
   * the `fqn`) so identifiers with embedded dots — Trino allows
   * `"schema.with.dots"` when quoted — don't round-trip to a garbled
   * token the user can't physically type.
   */
  shortName: string;
  /**
   * Pre-rendered, user-facing warnings. The UI can render them
   * directly; severity controls the color.
   */
  warnings: DeleteWarning[];
}

/** Converts `DeletePreviewResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const DeletePreviewResponseSerializer = {
  parse(json: any): DeletePreviewResponse {
    return {
      ...extraProperties(json, [
        "crd_present",
        "downstream",
        "fqn",
        "owner",
        "short_name",
        "warnings",
      ]),
      crdPresent: json["crd_present"],
      downstream: json["downstream"].map((item: any) =>
        DeletePreviewDownstreamSerializer.parse(item)
      ),
      fqn: json["fqn"],
      owner:
        json["owner"] != null ? CrdOwnerSerializer.parse(json["owner"]) : json["owner"],
      shortName: json["short_name"],
      warnings: json["warnings"].map((item: any) => DeleteWarningSerializer.parse(item)),
    };
  },

  serialize(value: DeletePreviewResponse): any {
    return {
      ...extraProperties(value, [
        "crdPresent",
        "downstream",
        "fqn",
        "owner",
        "shortName",
        "warnings",
      ]),
      crd_present: value.crdPresent,
      downstream: value.downstream.map((item: any) =>
        DeletePreviewDownstreamSerializer.serialize(item)
      ),
      fqn: value.fqn,
      owner:
        value.owner != null ? CrdOwnerSerializer.serialize(value.owner) : value.owner,
      short_name: value.shortName,
      warnings: value.warnings.map((item: any) =>
        DeleteWarningSerializer.serialize(item)
      ),
    };
  },
};
