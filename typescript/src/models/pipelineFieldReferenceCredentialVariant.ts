// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type CredentialLocation,
  CredentialLocationSerializer,
} from "./credentialLocation.js";
/**
 * A credential the row is *about* but must never carry: where it lives,
 * never what it is.
 */
export interface PipelineFieldReferenceCredentialVariant {
  kind: "credential";
  location: CredentialLocation | (string & {});
}

/** Converts `PipelineFieldReferenceCredentialVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const PipelineFieldReferenceCredentialVariantSerializer = {
  parse(json: any, path = "$"): PipelineFieldReferenceCredentialVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind", "location"]),
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "credential")
          : "credential",
      location: CredentialLocationSerializer.parse(
        json["location"],
        decodePath(path, "location")
      ),
    };
  },

  serialize(value: PipelineFieldReferenceCredentialVariant): any {
    return {
      ...extraProperties(value, ["kind", "location"]),
      kind: value.kind ?? "credential",
      location: CredentialLocationSerializer.serialize(value.location),
    };
  },
};
