// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type Coverage, CoverageSerializer } from "./coverage.js";
import { type PinnedRelease, PinnedReleaseSerializer } from "./pinnedRelease.js";
import { type Team, TeamSerializer } from "./team.js";

export interface ProductSummary {
  coverage: Coverage;
  id: string;
  name: string;
  needsOwner: boolean;
  /**
   * The Changes still in progress: drafts, Changes in review, and applied Changes whose code
   * Production does not run yet.
   */
  openWork: number;
  owner?: Team | null | undefined;
  /** The group the product sits in; absent at the root. */
  parentId?: string | null | undefined;
  production?: PinnedRelease | null | undefined;
  productionRelease?: number | null | undefined;
  slug: string;
  staging?: PinnedRelease | null | undefined;
  stagingRelease?: number | null | undefined;
}

/** Converts `ProductSummary` values from (`parse`) and to (`serialize`) their JSON form. */
export const ProductSummarySerializer = {
  parse(json: any, path = "$"): ProductSummary {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "coverage",
        "id",
        "name",
        "needs_owner",
        "open_work",
        "owner",
        "parent_id",
        "production",
        "production_release",
        "slug",
        "staging",
        "staging_release",
      ]),
      coverage: CoverageSerializer.parse(json["coverage"], decodePath(path, "coverage")),
      id: decodeString(json["id"], path, "id"),
      name: decodeString(json["name"], path, "name"),
      needsOwner: decodeBoolean(json["needs_owner"], path, "needs_owner"),
      openWork: decodeInteger(json["open_work"], path, "open_work"),
      owner:
        json["owner"] != null
          ? TeamSerializer.parse(json["owner"], decodePath(path, "owner"))
          : json["owner"],
      parentId:
        json["parent_id"] != null
          ? decodeString(json["parent_id"], path, "parent_id")
          : json["parent_id"],
      production:
        json["production"] != null
          ? PinnedReleaseSerializer.parse(
              json["production"],
              decodePath(path, "production")
            )
          : json["production"],
      productionRelease:
        json["production_release"] != null
          ? decodeInteger(json["production_release"], path, "production_release")
          : json["production_release"],
      slug: decodeString(json["slug"], path, "slug"),
      staging:
        json["staging"] != null
          ? PinnedReleaseSerializer.parse(json["staging"], decodePath(path, "staging"))
          : json["staging"],
      stagingRelease:
        json["staging_release"] != null
          ? decodeInteger(json["staging_release"], path, "staging_release")
          : json["staging_release"],
    };
  },

  serialize(value: ProductSummary): any {
    return {
      ...extraProperties(value, [
        "coverage",
        "id",
        "name",
        "needsOwner",
        "openWork",
        "owner",
        "parentId",
        "production",
        "productionRelease",
        "slug",
        "staging",
        "stagingRelease",
      ]),
      coverage: CoverageSerializer.serialize(value.coverage),
      id: value.id,
      name: value.name,
      needs_owner: value.needsOwner,
      open_work: value.openWork,
      owner: value.owner != null ? TeamSerializer.serialize(value.owner) : value.owner,
      parent_id: value.parentId,
      production:
        value.production != null
          ? PinnedReleaseSerializer.serialize(value.production)
          : value.production,
      production_release: value.productionRelease,
      slug: value.slug,
      staging:
        value.staging != null
          ? PinnedReleaseSerializer.serialize(value.staging)
          : value.staging,
      staging_release: value.stagingRelease,
    };
  },
};
