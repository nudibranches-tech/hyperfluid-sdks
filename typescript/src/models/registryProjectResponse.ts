// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodeString } from "../decode.js";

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
  parse(json: any, path = "$"): RegistryProjectResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "created_at",
        "description",
        "id",
        "name",
        "registry_id",
        "updated_at",
      ]),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      id: decodeString(json["id"], path, "id"),
      name: decodeString(json["name"], path, "name"),
      registryId: decodeString(json["registry_id"], path, "registry_id"),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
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
