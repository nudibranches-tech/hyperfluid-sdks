// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";

export interface CreateMedallionSchemaRequest {
  cdcEnabled?: boolean | null | undefined;
  description?: string | null | undefined;
  name: string;
  tier?: string | null | undefined;
}

/** Converts `CreateMedallionSchemaRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateMedallionSchemaRequestSerializer = {
  parse(json: any, path = "$"): CreateMedallionSchemaRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["cdc_enabled", "description", "name", "tier"]),
      cdcEnabled:
        json["cdc_enabled"] != null
          ? decodeBoolean(json["cdc_enabled"], path, "cdc_enabled")
          : json["cdc_enabled"],
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      name: decodeString(json["name"], path, "name"),
      tier:
        json["tier"] != null ? decodeString(json["tier"], path, "tier") : json["tier"],
    };
  },

  serialize(value: CreateMedallionSchemaRequest): any {
    return {
      ...extraProperties(value, ["cdcEnabled", "description", "name", "tier"]),
      cdc_enabled: value.cdcEnabled,
      description: value.description,
      name: value.name,
      tier: value.tier,
    };
  },
};
