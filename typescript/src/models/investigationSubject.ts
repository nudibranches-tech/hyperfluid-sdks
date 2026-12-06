// this file is @generated
import { decodeObject } from "../decode.js";
import {
  type InvestigationSubjectContainerAppVariant,
  InvestigationSubjectContainerAppVariantSerializer,
} from "./investigationSubjectContainerAppVariant.js";
import {
  type InvestigationSubjectManagedPostgresqlVariant,
  InvestigationSubjectManagedPostgresqlVariantSerializer,
} from "./investigationSubjectManagedPostgresqlVariant.js";
import {
  type InvestigationSubjectOrganizationVariant,
  InvestigationSubjectOrganizationVariantSerializer,
} from "./investigationSubjectOrganizationVariant.js";

export interface InvestigationSubjectContainerApp
  extends InvestigationSubjectContainerAppVariant {
  kind: "container_app";
}
export interface InvestigationSubjectManagedPostgresql
  extends InvestigationSubjectManagedPostgresqlVariant {
  kind: "managed_postgresql";
}
export interface InvestigationSubjectOrganization
  extends InvestigationSubjectOrganizationVariant {
  kind: "organization";
}

/** Where the selected lines come from. */
export type InvestigationSubject =
  | InvestigationSubjectContainerApp
  | InvestigationSubjectManagedPostgresql
  | InvestigationSubjectOrganization;

/** Converts `InvestigationSubject` values from (`parse`) and to (`serialize`) their JSON form. */
export const InvestigationSubjectSerializer = {
  parse(json: any, path = "$"): InvestigationSubject {
    decodeObject(json, path);
    switch (json["kind"]) {
      case "container_app":
        return {
          ...InvestigationSubjectContainerAppVariantSerializer.parse(json, path),
          kind: "container_app",
        };
      case "managed_postgresql":
        return {
          ...InvestigationSubjectManagedPostgresqlVariantSerializer.parse(json, path),
          kind: "managed_postgresql",
        };
      case "organization":
        return {
          ...InvestigationSubjectOrganizationVariantSerializer.parse(json, path),
          kind: "organization",
        };
      default:
        // A variant added to the API after this SDK was generated, kept as received.
        return json;
    }
  },

  serialize(value: InvestigationSubject): any {
    switch (value.kind) {
      case "container_app":
        return {
          ...InvestigationSubjectContainerAppVariantSerializer.serialize(value),
          kind: "container_app",
        };
      case "managed_postgresql":
        return {
          ...InvestigationSubjectManagedPostgresqlVariantSerializer.serialize(value),
          kind: "managed_postgresql",
        };
      case "organization":
        return {
          ...InvestigationSubjectOrganizationVariantSerializer.serialize(value),
          kind: "organization",
        };
      default:
        return value;
    }
  },
};
