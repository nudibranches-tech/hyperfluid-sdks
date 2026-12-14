// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";

export interface UpdateProductRequest {
  clearSteward?: boolean | undefined;
  name?: string | null | undefined;
  ownerGroupId?: string | null | undefined;
  /** Production's harbor, under the same rule. */
  productionHarborId?: string | null | undefined;
  /**
   * Preview's harbor: only the catalog's own, the one every environment is in. Any other is
   * refused with 409 `harbor_not_in_catalog` (ADR-0060 D12).
   */
  stagingHarborId?: string | null | undefined;
  stewardGroupId?: string | null | undefined;
}

/** Converts `UpdateProductRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateProductRequestSerializer = {
  parse(json: any, path = "$"): UpdateProductRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "clear_steward",
        "name",
        "owner_group_id",
        "production_harbor_id",
        "staging_harbor_id",
        "steward_group_id",
      ]),
      clearSteward:
        json["clear_steward"] != null
          ? decodeBoolean(json["clear_steward"], path, "clear_steward")
          : undefined,
      name:
        json["name"] != null ? decodeString(json["name"], path, "name") : json["name"],
      ownerGroupId:
        json["owner_group_id"] != null
          ? decodeString(json["owner_group_id"], path, "owner_group_id")
          : json["owner_group_id"],
      productionHarborId:
        json["production_harbor_id"] != null
          ? decodeString(json["production_harbor_id"], path, "production_harbor_id")
          : json["production_harbor_id"],
      stagingHarborId:
        json["staging_harbor_id"] != null
          ? decodeString(json["staging_harbor_id"], path, "staging_harbor_id")
          : json["staging_harbor_id"],
      stewardGroupId:
        json["steward_group_id"] != null
          ? decodeString(json["steward_group_id"], path, "steward_group_id")
          : json["steward_group_id"],
    };
  },

  serialize(value: UpdateProductRequest): any {
    return {
      ...extraProperties(value, [
        "clearSteward",
        "name",
        "ownerGroupId",
        "productionHarborId",
        "stagingHarborId",
        "stewardGroupId",
      ]),
      clear_steward: value.clearSteward,
      name: value.name,
      owner_group_id: value.ownerGroupId,
      production_harbor_id: value.productionHarborId,
      staging_harbor_id: value.stagingHarborId,
      steward_group_id: value.stewardGroupId,
    };
  },
};
