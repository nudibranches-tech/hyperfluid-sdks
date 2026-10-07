// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";

export interface RegistryProjectResponse {
  createdAt: Date;
  description?: string | null | undefined;
  id: string;
  name: string;
  registryId: string;
  updatedAt: Date;
}

/** Converts `RegistryProjectResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const RegistryProjectResponseSerializer = {
  parse(json: any): RegistryProjectResponse {
    return {
      ...extraProperties(json, [
        "created_at",
        "description",
        "id",
        "name",
        "registry_id",
        "updated_at",
      ]),
      createdAt: parseDateTime(json["created_at"]),
      description: json["description"],
      id: json["id"],
      name: json["name"],
      registryId: json["registry_id"],
      updatedAt: parseDateTime(json["updated_at"]),
    };
  },

  serialize(value: RegistryProjectResponse): any {
    return {
      ...extraProperties(value, [
        "createdAt",
        "description",
        "id",
        "name",
        "registryId",
        "updatedAt",
      ]),
      created_at: value.createdAt,
      description: value.description,
      id: value.id,
      name: value.name,
      registry_id: value.registryId,
      updated_at: value.updatedAt,
    };
  },
};
