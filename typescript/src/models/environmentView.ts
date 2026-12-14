// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type AccessFacts, AccessFactsSerializer } from "./accessFacts.js";
import { type CheckRun, CheckRunSerializer } from "./checkRun.js";
import { type DecommissionView, DecommissionViewSerializer } from "./decommissionView.js";
import {
  type EnvironmentHarbor,
  EnvironmentHarborSerializer,
} from "./environmentHarbor.js";
import { type EnvironmentKind, EnvironmentKindSerializer } from "./environmentKind.js";
import { type Observation, ObservationSerializer } from "./observation.js";
import { type PinPlan, PinPlanSerializer } from "./pinPlan.js";
import { type PlaceAppView, PlaceAppViewSerializer } from "./placeAppView.js";
import {
  type PlaceResourceView,
  PlaceResourceViewSerializer,
} from "./placeResourceView.js";
import { type ReleaseSummary, ReleaseSummarySerializer } from "./releaseSummary.js";

export interface EnvironmentView {
  access?: AccessFacts | null | undefined;
  /**
   * Every app it runs, one per part; empty before a pin of a multi-part release, where
   * `container_app_id` is its only app.
   */
  apps?: PlaceAppView[] | undefined;
  checks?: CheckRun | null | undefined;
  containerAppId?: string | null | undefined;
  decommission?: DecommissionView | null | undefined;
  /**
   * The Examples of the Spec version the pinned release is made of: a check run reads as "N of
   * M checked" against it. Absent when nothing is pinned.
   */
  examples?: number | null | undefined;
  harbor?: EnvironmentHarbor | null | undefined;
  kind: EnvironmentKind | (string & {});
  observation: Observation;
  pinned?: ReleaseSummary | null | undefined;
  pinnedAt?: Date | null | undefined;
  pinnedBy?: string | null | undefined;
  plan?: PinPlan | null | undefined;
  /** Its infrastructure (Postgres, buckets), from the ledger. */
  resources?: PlaceResourceView[] | undefined;
  /** The release hash the reviewer saw when this release went to Production. */
  reviewedHash?: string | null | undefined;
}

/** Converts `EnvironmentView` values from (`parse`) and to (`serialize`) their JSON form. */
export const EnvironmentViewSerializer = {
  parse(json: any, path = "$"): EnvironmentView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "access",
        "apps",
        "checks",
        "container_app_id",
        "decommission",
        "examples",
        "harbor",
        "kind",
        "observation",
        "pinned",
        "pinned_at",
        "pinned_by",
        "plan",
        "resources",
        "reviewed_hash",
      ]),
      access:
        json["access"] != null
          ? AccessFactsSerializer.parse(json["access"], decodePath(path, "access"))
          : json["access"],
      apps:
        json["apps"] != null
          ? decodeList(json["apps"], path, "apps", (item: any, p: string, i: number) =>
              PlaceAppViewSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      checks:
        json["checks"] != null
          ? CheckRunSerializer.parse(json["checks"], decodePath(path, "checks"))
          : json["checks"],
      containerAppId:
        json["container_app_id"] != null
          ? decodeString(json["container_app_id"], path, "container_app_id")
          : json["container_app_id"],
      decommission:
        json["decommission"] != null
          ? DecommissionViewSerializer.parse(
              json["decommission"],
              decodePath(path, "decommission")
            )
          : json["decommission"],
      examples:
        json["examples"] != null
          ? decodeInteger(json["examples"], path, "examples")
          : json["examples"],
      harbor:
        json["harbor"] != null
          ? EnvironmentHarborSerializer.parse(json["harbor"], decodePath(path, "harbor"))
          : json["harbor"],
      kind: EnvironmentKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      observation: ObservationSerializer.parse(
        json["observation"],
        decodePath(path, "observation")
      ),
      pinned:
        json["pinned"] != null
          ? ReleaseSummarySerializer.parse(json["pinned"], decodePath(path, "pinned"))
          : json["pinned"],
      pinnedAt:
        json["pinned_at"] != null
          ? decodeDateTime(json["pinned_at"], path, "pinned_at")
          : json["pinned_at"],
      pinnedBy:
        json["pinned_by"] != null
          ? decodeString(json["pinned_by"], path, "pinned_by")
          : json["pinned_by"],
      plan:
        json["plan"] != null
          ? PinPlanSerializer.parse(json["plan"], decodePath(path, "plan"))
          : json["plan"],
      resources:
        json["resources"] != null
          ? decodeList(
              json["resources"],
              path,
              "resources",
              (item: any, p: string, i: number) =>
                PlaceResourceViewSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      reviewedHash:
        json["reviewed_hash"] != null
          ? decodeString(json["reviewed_hash"], path, "reviewed_hash")
          : json["reviewed_hash"],
    };
  },

  serialize(value: EnvironmentView): any {
    return {
      ...extraProperties(value, [
        "access",
        "apps",
        "checks",
        "containerAppId",
        "decommission",
        "examples",
        "harbor",
        "kind",
        "observation",
        "pinned",
        "pinnedAt",
        "pinnedBy",
        "plan",
        "resources",
        "reviewedHash",
      ]),
      access:
        value.access != null
          ? AccessFactsSerializer.serialize(value.access)
          : value.access,
      apps:
        value.apps != null
          ? value.apps.map((item: any) => PlaceAppViewSerializer.serialize(item))
          : undefined,
      checks:
        value.checks != null ? CheckRunSerializer.serialize(value.checks) : value.checks,
      container_app_id: value.containerAppId,
      decommission:
        value.decommission != null
          ? DecommissionViewSerializer.serialize(value.decommission)
          : value.decommission,
      examples: value.examples,
      harbor:
        value.harbor != null
          ? EnvironmentHarborSerializer.serialize(value.harbor)
          : value.harbor,
      kind: EnvironmentKindSerializer.serialize(value.kind),
      observation: ObservationSerializer.serialize(value.observation),
      pinned:
        value.pinned != null
          ? ReleaseSummarySerializer.serialize(value.pinned)
          : value.pinned,
      pinned_at: value.pinnedAt,
      pinned_by: value.pinnedBy,
      plan: value.plan != null ? PinPlanSerializer.serialize(value.plan) : value.plan,
      resources:
        value.resources != null
          ? value.resources.map((item: any) =>
              PlaceResourceViewSerializer.serialize(item)
            )
          : undefined,
      reviewed_hash: value.reviewedHash,
    };
  },
};
