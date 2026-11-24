// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type LifecycleRuleAudit,
  LifecycleRuleAuditSerializer,
} from "./lifecycleRuleAudit.js";
/** Audit payload of a lifecycle change: the rules before and after. */
export interface BucketLifecycleUpdatedLog {
  /** `user:<user id>` or `sa:<client id>`. */
  actor: string;
  current?: LifecycleRuleAudit[] | undefined;
  /** `console` (REST) or `s3` (delegated). */
  origin: string;
  previous?: LifecycleRuleAudit[] | undefined;
  /** `<environment slug>/<object name>`. */
  resourceId: string;
}

/** Converts `BucketLifecycleUpdatedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const BucketLifecycleUpdatedLogSerializer = {
  parse(json: any, path = "$"): BucketLifecycleUpdatedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["actor", "current", "origin", "previous", "resource_id"]),
      actor: decodeString(json["actor"], path, "actor"),
      current:
        json["current"] != null
          ? decodeList(
              json["current"],
              path,
              "current",
              (item: any, p: string, i: number) =>
                LifecycleRuleAuditSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      origin: decodeString(json["origin"], path, "origin"),
      previous:
        json["previous"] != null
          ? decodeList(
              json["previous"],
              path,
              "previous",
              (item: any, p: string, i: number) =>
                LifecycleRuleAuditSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      resourceId: decodeString(json["resource_id"], path, "resource_id"),
    };
  },

  serialize(value: BucketLifecycleUpdatedLog): any {
    return {
      ...extraProperties(value, ["actor", "current", "origin", "previous", "resourceId"]),
      actor: value.actor,
      current:
        value.current != null
          ? value.current.map((item: any) => LifecycleRuleAuditSerializer.serialize(item))
          : undefined,
      origin: value.origin,
      previous:
        value.previous != null
          ? value.previous.map((item: any) =>
              LifecycleRuleAuditSerializer.serialize(item)
            )
          : undefined,
      resource_id: value.resourceId,
    };
  },
};
