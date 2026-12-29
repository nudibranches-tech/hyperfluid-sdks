// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type CodeProfileSharingDto,
  CodeProfileSharingDtoSerializer,
} from "./codeProfileSharingDto.js";
import {
  type CodeSandboxSizeDto,
  CodeSandboxSizeDtoSerializer,
} from "./codeSandboxSizeDto.js";
import { type CodeSecretRefDto, CodeSecretRefDtoSerializer } from "./codeSecretRefDto.js";
import {
  type CodeSecretVariableDto,
  CodeSecretVariableDtoSerializer,
} from "./codeSecretVariableDto.js";
import { type CodeVariableDto, CodeVariableDtoSerializer } from "./codeVariableDto.js";
import {
  type SkillRegistryRefDto,
  SkillRegistryRefDtoSerializer,
} from "./skillRegistryRefDto.js";
import { type WorkloadEgress, WorkloadEgressSerializer } from "./workloadEgress.js";

export interface UpsertCodeProfileRequest {
  description?: string | null | undefined;
  displayName: string;
  docker?: boolean | null | undefined;
  egress?: WorkloadEgress | null | undefined;
  idleTimeoutMinutes?: number | null | undefined;
  /**
   * DNS label (`[a-z0-9-]`, at most 63). Required on create, ignored on
   * update.
   */
  name?: string | null | undefined;
  openrouterKey?: CodeSecretRefDto | null | undefined;
  secrets?: CodeSecretVariableDto[] | undefined;
  serviceAccount?: string | null | undefined;
  setupScript?: string | null | undefined;
  sharing: CodeProfileSharingDto;
  size?: CodeSandboxSizeDto | null | undefined;
  /**
   * Absent = the platform essentials and the environment's auto-attached
   * registries, written out explicitly on the profile.
   */
  skillRegistries?: SkillRegistryRefDto[] | null | undefined;
  variables?: CodeVariableDto[] | undefined;
}

/** Converts `UpsertCodeProfileRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpsertCodeProfileRequestSerializer = {
  parse(json: any, path = "$"): UpsertCodeProfileRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "description",
        "display_name",
        "docker",
        "egress",
        "idle_timeout_minutes",
        "name",
        "openrouter_key",
        "secrets",
        "service_account",
        "setup_script",
        "sharing",
        "size",
        "skill_registries",
        "variables",
      ]),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      displayName: decodeString(json["display_name"], path, "display_name"),
      docker:
        json["docker"] != null
          ? decodeBoolean(json["docker"], path, "docker")
          : json["docker"],
      egress:
        json["egress"] != null
          ? WorkloadEgressSerializer.parse(json["egress"], decodePath(path, "egress"))
          : json["egress"],
      idleTimeoutMinutes:
        json["idle_timeout_minutes"] != null
          ? decodeInteger(json["idle_timeout_minutes"], path, "idle_timeout_minutes")
          : json["idle_timeout_minutes"],
      name:
        json["name"] != null ? decodeString(json["name"], path, "name") : json["name"],
      openrouterKey:
        json["openrouter_key"] != null
          ? CodeSecretRefDtoSerializer.parse(
              json["openrouter_key"],
              decodePath(path, "openrouter_key")
            )
          : json["openrouter_key"],
      secrets:
        json["secrets"] != null
          ? decodeList(
              json["secrets"],
              path,
              "secrets",
              (item: any, p: string, i: number) =>
                CodeSecretVariableDtoSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      serviceAccount:
        json["service_account"] != null
          ? decodeString(json["service_account"], path, "service_account")
          : json["service_account"],
      setupScript:
        json["setup_script"] != null
          ? decodeString(json["setup_script"], path, "setup_script")
          : json["setup_script"],
      sharing: CodeProfileSharingDtoSerializer.parse(
        json["sharing"],
        decodePath(path, "sharing")
      ),
      size:
        json["size"] != null
          ? CodeSandboxSizeDtoSerializer.parse(json["size"], decodePath(path, "size"))
          : json["size"],
      skillRegistries:
        json["skill_registries"] != null
          ? decodeList(
              json["skill_registries"],
              path,
              "skill_registries",
              (item: any, p: string, i: number) =>
                SkillRegistryRefDtoSerializer.parse(item, decodePath(p, i))
            )
          : json["skill_registries"],
      variables:
        json["variables"] != null
          ? decodeList(
              json["variables"],
              path,
              "variables",
              (item: any, p: string, i: number) =>
                CodeVariableDtoSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
    };
  },

  serialize(value: UpsertCodeProfileRequest): any {
    return {
      ...extraProperties(value, [
        "description",
        "displayName",
        "docker",
        "egress",
        "idleTimeoutMinutes",
        "name",
        "openrouterKey",
        "secrets",
        "serviceAccount",
        "setupScript",
        "sharing",
        "size",
        "skillRegistries",
        "variables",
      ]),
      description: value.description,
      display_name: value.displayName,
      docker: value.docker,
      egress:
        value.egress != null
          ? WorkloadEgressSerializer.serialize(value.egress)
          : value.egress,
      idle_timeout_minutes: value.idleTimeoutMinutes,
      name: value.name,
      openrouter_key:
        value.openrouterKey != null
          ? CodeSecretRefDtoSerializer.serialize(value.openrouterKey)
          : value.openrouterKey,
      secrets:
        value.secrets != null
          ? value.secrets.map((item: any) =>
              CodeSecretVariableDtoSerializer.serialize(item)
            )
          : undefined,
      service_account: value.serviceAccount,
      setup_script: value.setupScript,
      sharing: CodeProfileSharingDtoSerializer.serialize(value.sharing),
      size:
        value.size != null
          ? CodeSandboxSizeDtoSerializer.serialize(value.size)
          : value.size,
      skill_registries:
        value.skillRegistries != null
          ? value.skillRegistries.map((item: any) =>
              SkillRegistryRefDtoSerializer.serialize(item)
            )
          : value.skillRegistries,
      variables:
        value.variables != null
          ? value.variables.map((item: any) => CodeVariableDtoSerializer.serialize(item))
          : undefined,
    };
  },
};
