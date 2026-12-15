// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeList, decodeObject, decodePath } from "../decode.js";
import { type Change, ChangeSerializer } from "./change.js";
import { type ChangeSummary, ChangeSummarySerializer } from "./changeSummary.js";
import { type Coverage, CoverageSerializer } from "./coverage.js";
import { type Node, NodeSerializer } from "./node.js";
import { type ReleaseSummary, ReleaseSummarySerializer } from "./releaseSummary.js";
import { type Team, TeamSerializer } from "./team.js";

export interface ProductView {
  /** The live Changes (drafts and in review), then the last 20 merged. */
  changes: Change[];
  coverage: Coverage;
  myDraft?: ChangeSummary | null | undefined;
  /** The owner group is gone: approve, merge, release and pin refuse. */
  needsOwner: boolean;
  /** A steward was required and its group is gone. */
  needsSteward: boolean;
  owner?: Team | null | undefined;
  parts: Node[];
  /** The ancestors, the root first. */
  path: Node[];
  product: Node;
  releaseInProgress?: ReleaseSummary | null | undefined;
  /** The last 20 releases. */
  releases: ReleaseSummary[];
  steward?: Team | null | undefined;
}

/** Converts `ProductView` values from (`parse`) and to (`serialize`) their JSON form. */
export const ProductViewSerializer = {
  parse(json: any, path = "$"): ProductView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "changes",
        "coverage",
        "my_draft",
        "needs_owner",
        "needs_steward",
        "owner",
        "parts",
        "path",
        "product",
        "release_in_progress",
        "releases",
        "steward",
      ]),
      changes: decodeList(
        json["changes"],
        path,
        "changes",
        (item: any, p: string, i: number) =>
          ChangeSerializer.parse(item, decodePath(p, i))
      ),
      coverage: CoverageSerializer.parse(json["coverage"], decodePath(path, "coverage")),
      myDraft:
        json["my_draft"] != null
          ? ChangeSummarySerializer.parse(json["my_draft"], decodePath(path, "my_draft"))
          : json["my_draft"],
      needsOwner: decodeBoolean(json["needs_owner"], path, "needs_owner"),
      needsSteward: decodeBoolean(json["needs_steward"], path, "needs_steward"),
      owner:
        json["owner"] != null
          ? TeamSerializer.parse(json["owner"], decodePath(path, "owner"))
          : json["owner"],
      parts: decodeList(json["parts"], path, "parts", (item: any, p: string, i: number) =>
        NodeSerializer.parse(item, decodePath(p, i))
      ),
      path: decodeList(json["path"], path, "path", (item: any, p: string, i: number) =>
        NodeSerializer.parse(item, decodePath(p, i))
      ),
      product: NodeSerializer.parse(json["product"], decodePath(path, "product")),
      releaseInProgress:
        json["release_in_progress"] != null
          ? ReleaseSummarySerializer.parse(
              json["release_in_progress"],
              decodePath(path, "release_in_progress")
            )
          : json["release_in_progress"],
      releases: decodeList(
        json["releases"],
        path,
        "releases",
        (item: any, p: string, i: number) =>
          ReleaseSummarySerializer.parse(item, decodePath(p, i))
      ),
      steward:
        json["steward"] != null
          ? TeamSerializer.parse(json["steward"], decodePath(path, "steward"))
          : json["steward"],
    };
  },

  serialize(value: ProductView): any {
    return {
      ...extraProperties(value, [
        "changes",
        "coverage",
        "myDraft",
        "needsOwner",
        "needsSteward",
        "owner",
        "parts",
        "path",
        "product",
        "releaseInProgress",
        "releases",
        "steward",
      ]),
      changes: value.changes.map((item: any) => ChangeSerializer.serialize(item)),
      coverage: CoverageSerializer.serialize(value.coverage),
      my_draft:
        value.myDraft != null
          ? ChangeSummarySerializer.serialize(value.myDraft)
          : value.myDraft,
      needs_owner: value.needsOwner,
      needs_steward: value.needsSteward,
      owner: value.owner != null ? TeamSerializer.serialize(value.owner) : value.owner,
      parts: value.parts.map((item: any) => NodeSerializer.serialize(item)),
      path: value.path.map((item: any) => NodeSerializer.serialize(item)),
      product: NodeSerializer.serialize(value.product),
      release_in_progress:
        value.releaseInProgress != null
          ? ReleaseSummarySerializer.serialize(value.releaseInProgress)
          : value.releaseInProgress,
      releases: value.releases.map((item: any) =>
        ReleaseSummarySerializer.serialize(item)
      ),
      steward:
        value.steward != null ? TeamSerializer.serialize(value.steward) : value.steward,
    };
  },
};
