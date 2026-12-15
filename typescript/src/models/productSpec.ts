// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type Journey, JourneySerializer } from "./journey.js";
import { type SpecRole, SpecRoleSerializer } from "./specRole.js";
import { type Term, TermSerializer } from "./term.js";
/**
 * The human-facing half of a product's Spec that is not a feature's: its Roles, Journeys and
 * Vocabulary, and the languages it speaks.
 */
export interface ProductSpec {
  journeys?: Journey[] | undefined;
  /** The languages the product declares (`languages: [en, fr]` in `project.md`'s front matter). */
  languages?: string[] | undefined;
  roles?: SpecRole[] | undefined;
  terms?: Term[] | undefined;
}

/** Converts `ProductSpec` values from (`parse`) and to (`serialize`) their JSON form. */
export const ProductSpecSerializer = {
  parse(json: any, path = "$"): ProductSpec {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["journeys", "languages", "roles", "terms"]),
      journeys:
        json["journeys"] != null
          ? decodeList(
              json["journeys"],
              path,
              "journeys",
              (item: any, p: string, i: number) =>
                JourneySerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      languages:
        json["languages"] != null
          ? decodeList(
              json["languages"],
              path,
              "languages",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      roles:
        json["roles"] != null
          ? decodeList(json["roles"], path, "roles", (item: any, p: string, i: number) =>
              SpecRoleSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      terms:
        json["terms"] != null
          ? decodeList(json["terms"], path, "terms", (item: any, p: string, i: number) =>
              TermSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
    };
  },

  serialize(value: ProductSpec): any {
    return {
      ...extraProperties(value, ["journeys", "languages", "roles", "terms"]),
      journeys:
        value.journeys != null
          ? value.journeys.map((item: any) => JourneySerializer.serialize(item))
          : undefined,
      languages: value.languages,
      roles:
        value.roles != null
          ? value.roles.map((item: any) => SpecRoleSerializer.serialize(item))
          : undefined,
      terms:
        value.terms != null
          ? value.terms.map((item: any) => TermSerializer.serialize(item))
          : undefined,
    };
  },
};
