// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type OntologyProposal, OntologyProposalSerializer } from "./ontologyProposal.js";
/**
 * Body for `POST /ontology/apply` — the reviewed proposal plus the
 * grounding (data dock/catalog/schema) every object type it creates is
 * stamped with.
 */
export interface ApplyOntologyProposalRequest {
  catalog: string;
  dataDockId: string;
  proposal: OntologyProposal;
  schema: string;
}

/** Converts `ApplyOntologyProposalRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const ApplyOntologyProposalRequestSerializer = {
  parse(json: any, path = "$"): ApplyOntologyProposalRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["catalog", "data_dock_id", "proposal", "schema"]),
      catalog: decodeString(json["catalog"], path, "catalog"),
      dataDockId: decodeString(json["data_dock_id"], path, "data_dock_id"),
      proposal: OntologyProposalSerializer.parse(
        json["proposal"],
        decodePath(path, "proposal")
      ),
      schema: decodeString(json["schema"], path, "schema"),
    };
  },

  serialize(value: ApplyOntologyProposalRequest): any {
    return {
      ...extraProperties(value, ["catalog", "dataDockId", "proposal", "schema"]),
      catalog: value.catalog,
      data_dock_id: value.dataDockId,
      proposal: OntologyProposalSerializer.serialize(value.proposal),
      schema: value.schema,
    };
  },
};
