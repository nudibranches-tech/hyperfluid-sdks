// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeList, decodeObject, decodeString } from "../decode.js";

export interface AppInstanceResponse {
  components: unknown;
  createdAt: Date;
  description?: string | null | undefined;
  harborId: string;
  id: string;
  name: string;
  organizationId: string;
  parameters: unknown;
  phase: string;
  slug: string;
  tags: string[];
  templateName: string;
  templateVersion: string;
  updatedAt: Date;
}

/** Converts `AppInstanceResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const AppInstanceResponseSerializer = {
  parse(json: any, path = "$"): AppInstanceResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "components",
        "created_at",
        "description",
        "harbor_id",
        "id",
        "name",
        "organization_id",
        "parameters",
        "phase",
        "slug",
        "tags",
        "template_name",
        "template_version",
        "updated_at",
      ]),
      components: json["components"],
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      id: decodeString(json["id"], path, "id"),
      name: decodeString(json["name"], path, "name"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      parameters: json["parameters"],
      phase: decodeString(json["phase"], path, "phase"),
      slug: decodeString(json["slug"], path, "slug"),
      tags: decodeList(json["tags"], path, "tags", (item: any, p: string, i: number) =>
        decodeString(item, p, i)
      ),
      templateName: decodeString(json["template_name"], path, "template_name"),
      templateVersion: decodeString(json["template_version"], path, "template_version"),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
    };
  },

  serialize(value: AppInstanceResponse): any {
    return {
      ...extraProperties(value, [
        "components",
        "createdAt",
        "description",
        "harborId",
        "id",
        "name",
        "organizationId",
        "parameters",
        "phase",
        "slug",
        "tags",
        "templateName",
        "templateVersion",
        "updatedAt",
      ]),
      components: value.components,
      created_at: value.createdAt,
      description: value.description,
      harbor_id: value.harborId,
      id: value.id,
      name: value.name,
      organization_id: value.organizationId,
      parameters: value.parameters,
      phase: value.phase,
      slug: value.slug,
      tags: value.tags,
      template_name: value.templateName,
      template_version: value.templateVersion,
      updated_at: value.updatedAt,
    };
  },
};
