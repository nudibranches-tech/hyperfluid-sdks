// this file is @generated
import { extraProperties } from "../json.js";

export interface CreateMedallionSchemaRequest {
  cdcEnabled?: boolean | null | undefined;
  description?: string | null | undefined;
  name: string;
  tier?: string | null | undefined;
}

/** Converts `CreateMedallionSchemaRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateMedallionSchemaRequestSerializer = {
  parse(json: any): CreateMedallionSchemaRequest {
    return {
      ...extraProperties(json, ["cdc_enabled", "description", "name", "tier"]),
      cdcEnabled: json["cdc_enabled"],
      description: json["description"],
      name: json["name"],
      tier: json["tier"],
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
