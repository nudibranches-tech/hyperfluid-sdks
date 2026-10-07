// this file is @generated
import { extraProperties } from "../json.js";

export interface CreateHfBucketRequest {
  name: string;
  /**
   * Storage zone the bucket lands in; omit for the primary. A non-default
   * value must be a zone the org has enabled.
   */
  zoneId?: string | null | undefined;
}

/** Converts `CreateHfBucketRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateHfBucketRequestSerializer = {
  parse(json: any): CreateHfBucketRequest {
    return {
      ...extraProperties(json, ["name", "zone_id"]),
      name: json["name"],
      zoneId: json["zone_id"],
    };
  },

  serialize(value: CreateHfBucketRequest): any {
    return {
      ...extraProperties(value, ["name", "zoneId"]),
      name: value.name,
      zone_id: value.zoneId,
    };
  },
};
