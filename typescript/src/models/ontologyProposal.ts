// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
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
  parse(json: any, path = "$"): OntologyProposal {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["link_types", "notes", "object_types"]),
      linkTypes:
        json["link_types"] != null
          ? decodeList(
              json["link_types"],
              path,
              "link_types",
              (item: any, p: string, i: number) =>
                ProposedLinkTypeSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      notes:
        json["notes"] != null
          ? decodeString(json["notes"], path, "notes")
          : json["notes"],
      objectTypes: decodeList(
        json["object_types"],
        path,
        "object_types",
        (item: any, p: string, i: number) =>
          ProposedObjectTypeSerializer.parse(item, decodePath(p, i))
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
