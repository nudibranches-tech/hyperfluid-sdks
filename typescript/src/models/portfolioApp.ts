// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type AppHealth, AppHealthSerializer } from "./appHealth.js";
import { type PinnedRelease, PinnedReleaseSerializer } from "./pinnedRelease.js";
import { type PortfolioWaiting, PortfolioWaitingSerializer } from "./portfolioWaiting.js";
import { type Team, TeamSerializer } from "./team.js";
import { type YggResourceKind, YggResourceKindSerializer } from "./yggResourceKind.js";
/** One app of the catalog. */
export interface PortfolioApp {
  /** Some work is in progress: a draft, a version in review, or an applied one not in use yet. */
  changing: boolean;
  /**
   * The version in use has a part exposed on its public route, so reachable from outside the
   * organization; absent when nothing is in use.
   */
  exposed?: boolean | null | undefined;
  health: AppHealth;
  inUse?: PinnedRelease | null | undefined;
  /** What the AI models of the version in use are for (`chat`, `ocr`...), each once. */
  modelPurposes: string[];
  name: string;
  owner?: Team | null | undefined;
  productId: string;
  slug: string;
  /**
   * Part of the app's state could not be read (its next step, or its version in use): the
   * row shows what was read.
   */
  unread: boolean;
  /** The kinds of resource the version in use has, each once. */
  uses: (YggResourceKind | (string & {}))[];
  waiting?: PortfolioWaiting | null | undefined;
}

/** Converts `PortfolioApp` values from (`parse`) and to (`serialize`) their JSON form. */
export const PortfolioAppSerializer = {
  parse(json: any, path = "$"): PortfolioApp {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "changing",
        "exposed",
        "health",
        "in_use",
        "model_purposes",
        "name",
        "owner",
        "product_id",
        "slug",
        "unread",
        "uses",
        "waiting",
      ]),
      changing: decodeBoolean(json["changing"], path, "changing"),
      exposed:
        json["exposed"] != null
          ? decodeBoolean(json["exposed"], path, "exposed")
          : json["exposed"],
      health: AppHealthSerializer.parse(json["health"], decodePath(path, "health")),
      inUse:
        json["in_use"] != null
          ? PinnedReleaseSerializer.parse(json["in_use"], decodePath(path, "in_use"))
          : json["in_use"],
      modelPurposes: decodeList(
        json["model_purposes"],
        path,
        "model_purposes",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      name: decodeString(json["name"], path, "name"),
      owner:
        json["owner"] != null
          ? TeamSerializer.parse(json["owner"], decodePath(path, "owner"))
          : json["owner"],
      productId: decodeString(json["product_id"], path, "product_id"),
      slug: decodeString(json["slug"], path, "slug"),
      unread: decodeBoolean(json["unread"], path, "unread"),
      uses: decodeList(json["uses"], path, "uses", (item: any, p: string, i: number) =>
        YggResourceKindSerializer.parse(item, decodePath(p, i))
      ),
      waiting:
        json["waiting"] != null
          ? PortfolioWaitingSerializer.parse(json["waiting"], decodePath(path, "waiting"))
          : json["waiting"],
    };
  },

  serialize(value: PortfolioApp): any {
    return {
      ...extraProperties(value, [
        "changing",
        "exposed",
        "health",
        "inUse",
        "modelPurposes",
        "name",
        "owner",
        "productId",
        "slug",
        "unread",
        "uses",
        "waiting",
      ]),
      changing: value.changing,
      exposed: value.exposed,
      health: AppHealthSerializer.serialize(value.health),
      in_use:
        value.inUse != null
          ? PinnedReleaseSerializer.serialize(value.inUse)
          : value.inUse,
      model_purposes: value.modelPurposes,
      name: value.name,
      owner: value.owner != null ? TeamSerializer.serialize(value.owner) : value.owner,
      product_id: value.productId,
      slug: value.slug,
      unread: value.unread,
      uses: value.uses.map((item: any) => YggResourceKindSerializer.serialize(item)),
      waiting:
        value.waiting != null
          ? PortfolioWaitingSerializer.serialize(value.waiting)
          : value.waiting,
    };
  },
};
