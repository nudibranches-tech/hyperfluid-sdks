// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeList, decodeObject, decodeString } from "../decode.js";
/**
 * The rules to change; an absent field is left as it is. Written in dependency order, each
 * change recorded in the organization's audit log.
 */
export interface SetInferenceRulesBody {
  clientTags?: boolean | null | undefined;
  /** Can be turned on only while overflow to the federation is on after the save. */
  overflowExternal?: boolean | null | undefined;
  overflowFederation?: boolean | null | undefined;
  /**
   * The whole list. New names come from the platform vocabulary; the platform's own
   * certifications stay.
   */
  requiredCertifications?: string[] | null | undefined;
}

/** Converts `SetInferenceRulesBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const SetInferenceRulesBodySerializer = {
  parse(json: any, path = "$"): SetInferenceRulesBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "client_tags",
        "overflow_external",
        "overflow_federation",
        "required_certifications",
      ]),
      clientTags:
        json["client_tags"] != null
          ? decodeBoolean(json["client_tags"], path, "client_tags")
          : json["client_tags"],
      overflowExternal:
        json["overflow_external"] != null
          ? decodeBoolean(json["overflow_external"], path, "overflow_external")
          : json["overflow_external"],
      overflowFederation:
        json["overflow_federation"] != null
          ? decodeBoolean(json["overflow_federation"], path, "overflow_federation")
          : json["overflow_federation"],
      requiredCertifications:
        json["required_certifications"] != null
          ? decodeList(
              json["required_certifications"],
              path,
              "required_certifications",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : json["required_certifications"],
    };
  },

  serialize(value: SetInferenceRulesBody): any {
    return {
      ...extraProperties(value, [
        "clientTags",
        "overflowExternal",
        "overflowFederation",
        "requiredCertifications",
      ]),
      client_tags: value.clientTags,
      overflow_external: value.overflowExternal,
      overflow_federation: value.overflowFederation,
      required_certifications: value.requiredCertifications,
    };
  },
};
