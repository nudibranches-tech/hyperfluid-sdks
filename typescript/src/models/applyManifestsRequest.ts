// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface ApplyManifestsRequest {
  /** Multi-document YAML, 1 MiB at most. */
  documents: string;
}

/** Converts `ApplyManifestsRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const ApplyManifestsRequestSerializer = {
  parse(json: any, path = "$"): ApplyManifestsRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["documents"]),
      documents: decodeString(json["documents"], path, "documents"),
    };
  },

  serialize(value: ApplyManifestsRequest): any {
    return {
      ...extraProperties(value, ["documents"]),
      documents: value.documents,
    };
  },
};
