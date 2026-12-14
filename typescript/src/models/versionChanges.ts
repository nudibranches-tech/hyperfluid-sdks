// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type Coverage, CoverageSerializer } from "./coverage.js";
import { type ItemCounts, ItemCountsSerializer } from "./itemCounts.js";
import { type ResourceChange, ResourceChangeSerializer } from "./resourceChange.js";
import { type ScreenChange, ScreenChangeSerializer } from "./screenChange.js";
/**
 * What a version changes since the version in use, as an approver reads it. A `*_before` field is
 * absent on a first version (nothing in use) and present otherwise, equal or not.
 */
export interface VersionChanges {
  checks: Coverage;
  /** The parts exposed on their public route, so reachable from outside the organization. */
  exposed: string[];
  exposedBefore?: string[] | null | undefined;
  /** The release Production runs; absent for a first version. */
  inUseReleaseId?: string | null | undefined;
  items: ItemCounts;
  /** The monthly ceiling of the app's model keys in Production, in credits. */
  monthlyCredits: number;
  monthlyCreditsBefore?: number | null | undefined;
  /** The resources added, removed, or whose model changed. */
  resources: ResourceChange[];
  screens: ScreenChange[];
}

/** Converts `VersionChanges` values from (`parse`) and to (`serialize`) their JSON form. */
export const VersionChangesSerializer = {
  parse(json: any, path = "$"): VersionChanges {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "checks",
        "exposed",
        "exposed_before",
        "in_use_release_id",
        "items",
        "monthly_credits",
        "monthly_credits_before",
        "resources",
        "screens",
      ]),
      checks: CoverageSerializer.parse(json["checks"], decodePath(path, "checks")),
      exposed: decodeList(
        json["exposed"],
        path,
        "exposed",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      exposedBefore:
        json["exposed_before"] != null
          ? decodeList(
              json["exposed_before"],
              path,
              "exposed_before",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : json["exposed_before"],
      inUseReleaseId:
        json["in_use_release_id"] != null
          ? decodeString(json["in_use_release_id"], path, "in_use_release_id")
          : json["in_use_release_id"],
      items: ItemCountsSerializer.parse(json["items"], decodePath(path, "items")),
      monthlyCredits: decodeInteger(json["monthly_credits"], path, "monthly_credits"),
      monthlyCreditsBefore:
        json["monthly_credits_before"] != null
          ? decodeInteger(json["monthly_credits_before"], path, "monthly_credits_before")
          : json["monthly_credits_before"],
      resources: decodeList(
        json["resources"],
        path,
        "resources",
        (item: any, p: string, i: number) =>
          ResourceChangeSerializer.parse(item, decodePath(p, i))
      ),
      screens: decodeList(
        json["screens"],
        path,
        "screens",
        (item: any, p: string, i: number) =>
          ScreenChangeSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: VersionChanges): any {
    return {
      ...extraProperties(value, [
        "checks",
        "exposed",
        "exposedBefore",
        "inUseReleaseId",
        "items",
        "monthlyCredits",
        "monthlyCreditsBefore",
        "resources",
        "screens",
      ]),
      checks: CoverageSerializer.serialize(value.checks),
      exposed: value.exposed,
      exposed_before: value.exposedBefore,
      in_use_release_id: value.inUseReleaseId,
      items: ItemCountsSerializer.serialize(value.items),
      monthly_credits: value.monthlyCredits,
      monthly_credits_before: value.monthlyCreditsBefore,
      resources: value.resources.map((item: any) =>
        ResourceChangeSerializer.serialize(item)
      ),
      screens: value.screens.map((item: any) => ScreenChangeSerializer.serialize(item)),
    };
  },
};
