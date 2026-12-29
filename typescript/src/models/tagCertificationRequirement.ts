// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/** What the platform tag vocabulary requires for one tag. */
export interface TagCertificationRequirement {
  /** Certifications a site needs to serve a request carrying the tag. */
  certifications: string[];
  tag: string;
}

/** Converts `TagCertificationRequirement` values from (`parse`) and to (`serialize`) their JSON form. */
export const TagCertificationRequirementSerializer = {
  parse(json: any, path = "$"): TagCertificationRequirement {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["certifications", "tag"]),
      certifications: decodeList(
        json["certifications"],
        path,
        "certifications",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      tag: decodeString(json["tag"], path, "tag"),
    };
  },

  serialize(value: TagCertificationRequirement): any {
    return {
      ...extraProperties(value, ["certifications", "tag"]),
      certifications: value.certifications,
      tag: value.tag,
    };
  },
};
