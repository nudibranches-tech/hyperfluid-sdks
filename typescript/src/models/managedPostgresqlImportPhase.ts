// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Lifecycle phase of an import. `Downloading` / `Restoring` are read off the
 * Job pod's init (`fetch`) vs main (`restore`) container state.
 */
export const ManagedPostgresqlImportPhase = {
  Pending: "Pending",
  Downloading: "Downloading",
  Restoring: "Restoring",
  Completed: "Completed",
  Failed: "Failed",
  Deleting: "Deleting",
} as const;
export type ManagedPostgresqlImportPhase =
  (typeof ManagedPostgresqlImportPhase)[keyof typeof ManagedPostgresqlImportPhase];

/** Converts `ManagedPostgresqlImportPhase` values from (`parse`) and to (`serialize`) their JSON form. */
export const ManagedPostgresqlImportPhaseSerializer = {
  parse(json: any, path = "$"): ManagedPostgresqlImportPhase {
    return decodeString(json, path) as ManagedPostgresqlImportPhase;
  },

  serialize(value: ManagedPostgresqlImportPhase | (string & {})): any {
    return value;
  },
};
