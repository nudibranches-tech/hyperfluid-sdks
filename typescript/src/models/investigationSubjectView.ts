// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface InvestigationSubjectView {
  /**
   * The environment slug the resource lives in; absent for an organization
   * subject.
   */
  harborSlug?: string | null | undefined;
  id: string;
  kind: string;
  name: string;
}

/** Converts `InvestigationSubjectView` values from (`parse`) and to (`serialize`) their JSON form. */
export const InvestigationSubjectViewSerializer = {
  parse(json: any, path = "$"): InvestigationSubjectView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["harbor_slug", "id", "kind", "name"]),
      harborSlug:
        json["harbor_slug"] != null
          ? decodeString(json["harbor_slug"], path, "harbor_slug")
          : json["harbor_slug"],
      id: decodeString(json["id"], path, "id"),
      kind: decodeString(json["kind"], path, "kind"),
      name: decodeString(json["name"], path, "name"),
    };
  },

  serialize(value: InvestigationSubjectView): any {
    return {
      ...extraProperties(value, ["harborSlug", "id", "kind", "name"]),
      harbor_slug: value.harborSlug,
      id: value.id,
      kind: value.kind,
      name: value.name,
    };
  },
};
