// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodeString } from "../decode.js";
/**
 * Audit payload for `manifests/apply`: where, how many documents ended
 * each way. The documents themselves are never recorded.
 */
export interface ManifestsAppliedLog {
  created: number;
  /** True when nothing was created, whatever the documents were. */
  dryRun: boolean;
  exists: number;
  harborId: string;
  harborSlug: string;
  refused: number;
  wouldCreate: number;
}

/** Converts `ManifestsAppliedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const ManifestsAppliedLogSerializer = {
  parse(json: any, path = "$"): ManifestsAppliedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "created",
        "dry_run",
        "exists",
        "harbor_id",
        "harbor_slug",
        "refused",
        "would_create",
      ]),
      created: decodeInteger(json["created"], path, "created"),
      dryRun: decodeBoolean(json["dry_run"], path, "dry_run"),
      exists: decodeInteger(json["exists"], path, "exists"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      harborSlug: decodeString(json["harbor_slug"], path, "harbor_slug"),
      refused: decodeInteger(json["refused"], path, "refused"),
      wouldCreate: decodeInteger(json["would_create"], path, "would_create"),
    };
  },

  serialize(value: ManifestsAppliedLog): any {
    return {
      ...extraProperties(value, [
        "created",
        "dryRun",
        "exists",
        "harborId",
        "harborSlug",
        "refused",
        "wouldCreate",
      ]),
      created: value.created,
      dry_run: value.dryRun,
      exists: value.exists,
      harbor_id: value.harborId,
      harbor_slug: value.harborSlug,
      refused: value.refused,
      would_create: value.wouldCreate,
    };
  },
};
