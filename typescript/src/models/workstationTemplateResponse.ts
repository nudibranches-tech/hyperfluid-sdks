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
/** A workstation template as returned by the API. */
export interface WorkstationTemplateResponse {
  /** Base image the workstation pod will run on. */
  baseImage: string;
  description?: string | null | undefined;
  displayName: string;
  icon?: string | null | undefined;
  /** Language facet badge. */
  language?: string | null | undefined;
  /** Kubernetes CRD name — the stable identifier for subsequent API calls. */
  name: string;
  organizationId?: string | null | undefined;
  ownerUserId?: string | null | undefined;
  scope: WorkstationTemplateScopeDto;
  /**
   * The resolved setup script that the operator runs at provisioning.
   * `null` when neither tooling nor an explicit script is declared.
   */
  setupScript?: string | null | undefined;
  /** Declared tooling list. */
  tooling: WorkstationToolDto[];
  /** Semver string. */
  version: string;
}

/** Converts `WorkstationTemplateResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const WorkstationTemplateResponseSerializer = {
  parse(json: any): WorkstationTemplateResponse {
    return {
      ...extraProperties(json, [
        "baseImage",
        "description",
        "displayName",
        "icon",
        "language",
        "name",
        "organizationId",
        "ownerUserId",
        "scope",
        "setupScript",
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
      ownerUserId: json["ownerUserId"],
      scope: WorkstationTemplateScopeDtoSerializer.parse(json["scope"]),
      setupScript: json["setupScript"],
      tooling: json["tooling"].map((item: any) =>
        WorkstationToolDtoSerializer.parse(item)
      ),
      version: json["version"],
    };
  },

  serialize(value: WorkstationTemplateResponse): any {
    return {
      ...extraProperties(value, [
        "baseImage",
        "description",
        "displayName",
        "icon",
        "language",
        "name",
        "organizationId",
        "ownerUserId",
        "scope",
        "setupScript",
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
      ownerUserId: value.ownerUserId,
      scope: WorkstationTemplateScopeDtoSerializer.serialize(value.scope),
      setupScript: value.setupScript,
      tooling: value.tooling.map((item: any) =>
        WorkstationToolDtoSerializer.serialize(item)
      ),
      version: value.version,
    };
  },
};
