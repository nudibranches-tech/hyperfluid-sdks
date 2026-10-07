// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";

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
  parse(json: any): AppInstanceResponse {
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
      createdAt: parseDateTime(json["created_at"]),
      description: json["description"],
      harborId: json["harbor_id"],
      id: json["id"],
      name: json["name"],
      organizationId: json["organization_id"],
      parameters: json["parameters"],
      phase: json["phase"],
      slug: json["slug"],
      tags: json["tags"],
      templateName: json["template_name"],
      templateVersion: json["template_version"],
      updatedAt: parseDateTime(json["updated_at"]),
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
