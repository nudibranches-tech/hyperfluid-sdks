// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import { type DraftCapability, DraftCapabilitySerializer } from "./draftCapability.js";
import { type DraftVersion, DraftVersionSerializer } from "./draftVersion.js";
import { type Journey, JourneySerializer } from "./journey.js";
import { type SpecRole, SpecRoleSerializer } from "./specRole.js";
import { type Term, TermSerializer } from "./term.js";
/**
 * A drafted Spec, by capability: the files a Change writes are per capability, which a flat
 * `Spec` cannot say.
 */
export interface DraftSpec {
  capabilities: DraftCapability[];
  /** The ordered steps a Role takes through Needs and Screens (`project.md`'s Journeys). */
  journeys?: Journey[] | undefined;
  /** Who uses the product (`project.md`'s Roles, ADR-0060 D14). */
  roles?: SpecRole[] | undefined;
  /** The words of the product (`project.md`'s Vocabulary). */
  terms?: Term[] | undefined;
  /**
   * The versions the draft is sliced into ("Choose a first version"): version 1 first. Not
   * written to the repository: a product is created from one version, the others are kept
   * beside it ([`super::versions::NextVersion`]).
   */
  versions?: DraftVersion[] | undefined;
}

/** Converts `DraftSpec` values from (`parse`) and to (`serialize`) their JSON form. */
export const DraftSpecSerializer = {
  parse(json: any, path = "$"): DraftSpec {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "capabilities",
        "journeys",
        "roles",
        "terms",
        "versions",
      ]),
      capabilities: decodeList(
        json["capabilities"],
        path,
        "capabilities",
        (item: any, p: string, i: number) =>
          DraftCapabilitySerializer.parse(item, decodePath(p, i))
      ),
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
      versions:
        json["versions"] != null
          ? decodeList(
              json["versions"],
              path,
              "versions",
              (item: any, p: string, i: number) =>
                DraftVersionSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
    };
  },

  serialize(value: DraftSpec): any {
    return {
      ...extraProperties(value, [
        "capabilities",
        "journeys",
        "roles",
        "terms",
        "versions",
      ]),
      capabilities: value.capabilities.map((item: any) =>
        DraftCapabilitySerializer.serialize(item)
      ),
      journeys:
        value.journeys != null
          ? value.journeys.map((item: any) => JourneySerializer.serialize(item))
          : undefined,
      roles:
        value.roles != null
          ? value.roles.map((item: any) => SpecRoleSerializer.serialize(item))
          : undefined,
      terms:
        value.terms != null
          ? value.terms.map((item: any) => TermSerializer.serialize(item))
          : undefined,
      versions:
        value.versions != null
          ? value.versions.map((item: any) => DraftVersionSerializer.serialize(item))
          : undefined,
    };
  },
};
