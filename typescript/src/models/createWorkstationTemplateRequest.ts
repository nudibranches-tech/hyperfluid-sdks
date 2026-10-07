// this file is @generated
import { extraProperties } from "../json.js";
import {
  type WorkstationTemplateScopeDto,
  WorkstationTemplateScopeDtoSerializer,
} from "./workstationTemplateScopeDto.js";
import {
  type WorkstationToolDto,
  WorkstationToolDtoSerializer,
} from "./workstationToolDto.js";
/** Request body for creating a workstation template. */
export interface CreateWorkstationTemplateRequest {
  /**
   * Fully-qualified base image reference. Must be on the vetted-base
   * allow-list (`DEV_WORKSTATION_VETTED_BASE_IMAGES` env, plus the platform
   * default the Helm chart derives from `global.registry`).
   */
  baseImage: string;
  description?: string | null | undefined;
  /** Human-facing catalog name. */
  displayName: string;
  /** URL of the icon shown on the catalog card. */
  icon?: string | null | undefined;
  /** Facet badge for catalog filtering (e.g. `"python"`, `"rust"`). */
  language?: string | null | undefined;
  /**
   * Desired CRD name (ASCII, slugified by the server). When absent, the
   * server generates a name from `displayName`.
   */
  name?: string | null | undefined;
  /**
   * Organization the template is created in. Required for `org` and `user`
   * scopes.
   */
  organizationId: string;
  scope: WorkstationTemplateScopeDto;
  /**
   * Raw, idempotent bash setup script. When non-empty, takes precedence over
   * the `tooling`-generated script.
   */
  script?: string | null | undefined;
  /**
   * High-level tool declarations. Resolved into a setup script by the server
   * when `script` is absent or empty.
   */
  tooling?: WorkstationToolDto[] | undefined;
  /** Semver string (e.g. `"1.0.0"`). */
  version: string;
}

/** Converts `CreateWorkstationTemplateRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateWorkstationTemplateRequestSerializer = {
  parse(json: any): CreateWorkstationTemplateRequest {
    return {
      ...extraProperties(json, [
        "baseImage",
        "description",
        "displayName",
        "icon",
        "language",
        "name",
        "organizationId",
        "scope",
        "script",
        "tooling",
        "version",
      ]),
      baseImage: json["baseImage"],
      description: json["description"],
      displayName: json["displayName"],
      icon: json["icon"],
      language: json["language"],
      name: json["name"],
      organizationId: json["organizationId"],
      scope: WorkstationTemplateScopeDtoSerializer.parse(json["scope"]),
      script: json["script"],
      tooling:
        json["tooling"] != null
          ? json["tooling"].map((item: any) => WorkstationToolDtoSerializer.parse(item))
          : undefined,
      version: json["version"],
    };
  },

  serialize(value: CreateWorkstationTemplateRequest): any {
    return {
      ...extraProperties(value, [
        "baseImage",
        "description",
        "displayName",
        "icon",
        "language",
        "name",
        "organizationId",
        "scope",
        "script",
        "tooling",
        "version",
      ]),
      baseImage: value.baseImage,
      description: value.description,
      displayName: value.displayName,
      icon: value.icon,
      language: value.language,
      name: value.name,
      organizationId: value.organizationId,
      scope: WorkstationTemplateScopeDtoSerializer.serialize(value.scope),
      script: value.script,
      tooling:
        value.tooling != null
          ? value.tooling.map((item: any) => WorkstationToolDtoSerializer.serialize(item))
          : undefined,
      version: value.version,
    };
  },
};
