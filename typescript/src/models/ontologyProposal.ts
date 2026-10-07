// this file is @generated
import { extraProperties } from "../json.js";
import { type ProposedLinkType, ProposedLinkTypeSerializer } from "./proposedLinkType.js";
import {
  type ProposedObjectType,
  ProposedObjectTypeSerializer,
} from "./proposedObjectType.js";
/**
 * The full AI-proposed semantic model, returned by `generate` and the
 * request body `apply` persists (after the user has reviewed/edited it).
 */
export interface OntologyProposal {
  linkTypes?: ProposedLinkType[] | undefined;
  /** Copilot commentary (assumptions, caveats), shown to the reviewer. */
  notes?: string | null | undefined;
  objectTypes: ProposedObjectType[];
}

/** Converts `OntologyProposal` values from (`parse`) and to (`serialize`) their JSON form. */
export const OntologyProposalSerializer = {
  parse(json: any): OntologyProposal {
    return {
      ...extraProperties(json, ["link_types", "notes", "object_types"]),
      linkTypes:
        json["link_types"] != null
          ? json["link_types"].map((item: any) => ProposedLinkTypeSerializer.parse(item))
          : undefined,
      notes: json["notes"],
      objectTypes: json["object_types"].map((item: any) =>
        ProposedObjectTypeSerializer.parse(item)
      ),
    };
  },

  serialize(value: OntologyProposal): any {
    return {
      ...extraProperties(value, ["linkTypes", "notes", "objectTypes"]),
      link_types:
        value.linkTypes != null
          ? value.linkTypes.map((item: any) => ProposedLinkTypeSerializer.serialize(item))
          : undefined,
      notes: value.notes,
      object_types: value.objectTypes.map((item: any) =>
        ProposedObjectTypeSerializer.serialize(item)
      ),
    };
  },
};
