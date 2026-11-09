// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type CredentialLocation,
  CredentialLocationSerializer,
} from "./credentialLocation.js";
/**
 * A credential the row is *about* but must never carry: where it lives,
 * never what it is (#3691, #4002, #4237).
 *
 * The row's `value` is empty for this kind — there is deliberately nothing
 * to show — and the console renders the sentence for [`CredentialLocation`]
 * from its own locale file. #4002 put those sentences in `value` as
 * backend-authored English, which an i18next console rendered verbatim; a
 * discriminator is what the console can actually translate, and it does not
 * grow a fourth hardcoded sentence the next time a credential takes this
 * path.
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
