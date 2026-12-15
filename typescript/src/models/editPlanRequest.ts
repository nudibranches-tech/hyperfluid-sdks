// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type PlanDoc, PlanDocSerializer } from "./planDoc.js";

export interface EditPlanRequest {
  doc: PlanDoc;
  /** The hash of the Plan the caller edited: a Plan that moved since is 409 `plan_stale`. */
  expectedHash: string;
}

/** Converts `EditPlanRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const EditPlanRequestSerializer = {
  parse(json: any, path = "$"): EditPlanRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["doc", "expected_hash"]),
      doc: PlanDocSerializer.parse(json["doc"], decodePath(path, "doc")),
      expectedHash: decodeString(json["expected_hash"], path, "expected_hash"),
    };
  },

  serialize(value: EditPlanRequest): any {
    return {
      ...extraProperties(value, ["doc", "expectedHash"]),
      doc: PlanDocSerializer.serialize(value.doc),
      expected_hash: value.expectedHash,
    };
  },
};
