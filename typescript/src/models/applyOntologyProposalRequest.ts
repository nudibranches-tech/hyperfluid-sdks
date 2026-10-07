// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): ApplyOntologyProposalRequest {
    return {
      ...extraProperties(json, ["catalog", "data_dock_id", "proposal", "schema"]),
      catalog: json["catalog"],
      dataDockId: json["data_dock_id"],
      proposal: OntologyProposalSerializer.parse(json["proposal"]),
      schema: json["schema"],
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
