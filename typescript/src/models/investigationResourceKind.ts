// this file is @generated
import { decodeString } from "../decode.js";
/** The kind of resource an investigation's evidence or fix points at. */
export const InvestigationResourceKind = {
  ContainerApp: "container_app",
  ManagedPostgresql: "managed_postgresql",
} as const;
export type InvestigationResourceKind =
  (typeof InvestigationResourceKind)[keyof typeof InvestigationResourceKind];

/** Converts `InvestigationResourceKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const InvestigationResourceKindSerializer = {
  parse(json: any, path = "$"): InvestigationResourceKind {
    return decodeString(json, path) as InvestigationResourceKind;
  },

  serialize(value: InvestigationResourceKind | (string & {})): any {
    return value;
  },
};
