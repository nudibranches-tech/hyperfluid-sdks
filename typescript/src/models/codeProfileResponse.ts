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
import { type CodeOwnerDto, CodeOwnerDtoSerializer } from "./codeOwnerDto.js";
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

export interface CodeProfileResponse {
  /** The caller may edit and delete it. Never for a managed profile. */
  canEdit: boolean;
  description?: string | null | undefined;
  displayName: string;
  docker?: boolean | null | undefined;
  egress?: WorkloadEgress | null | undefined;
  idleTimeoutMinutes?: number | null | undefined;
  /**
   * The platform feature that keeps this profile in sync itself. It is
   * listed only on request (`include_managed`), and the update and delete
   * routes refuse it (409 `PROFILE_MANAGED`). Absent on every other profile.
   */
  managedBy?: string | null | undefined;
  name: string;
  openrouterKey?: CodeSecretRefDto | null | undefined;
  owner?: CodeOwnerDto | null | undefined;
  secrets: CodeSecretVariableDto[];
  /**
   * The service account (by name) sessions run as; absent = one per
   * session.
   */
  serviceAccount?: string | null | undefined;
  setupScript?: string | null | undefined;
  sharing: CodeProfileSharingDto | (string & {});
  size?: (CodeSandboxSizeDto | (string & {})) | null | undefined;
  /** The registries the profile's sessions mount. */
  skillRegistries?: SkillRegistryRefDto[] | null | undefined;
  variables: CodeVariableDto[];
}

/** Converts `CodeProfileResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeProfileResponseSerializer = {
  parse(json: any, path = "$"): CodeProfileResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "can_edit",
        "description",
        "display_name",
        "docker",
        "egress",
        "idle_timeout_minutes",
        "managed_by",
        "name",
        "openrouter_key",
        "owner",
        "secrets",
        "service_account",
        "setup_script",
        "sharing",
        "size",
        "skill_registries",
        "variables",
      ]),
      canEdit: decodeBoolean(json["can_edit"], path, "can_edit"),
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
      managedBy:
        json["managed_by"] != null
          ? decodeString(json["managed_by"], path, "managed_by")
          : json["managed_by"],
      name: decodeString(json["name"], path, "name"),
      openrouterKey:
        json["openrouter_key"] != null
          ? CodeSecretRefDtoSerializer.parse(
              json["openrouter_key"],
              decodePath(path, "openrouter_key")
            )
          : json["openrouter_key"],
      owner:
        json["owner"] != null
          ? CodeOwnerDtoSerializer.parse(json["owner"], decodePath(path, "owner"))
          : json["owner"],
      secrets: decodeList(
        json["secrets"],
        path,
        "secrets",
        (item: any, p: string, i: number) =>
          CodeSecretVariableDtoSerializer.parse(item, decodePath(p, i))
      ),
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
      variables: decodeList(
        json["variables"],
        path,
        "variables",
        (item: any, p: string, i: number) =>
          CodeVariableDtoSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: CodeProfileResponse): any {
    return {
      ...extraProperties(value, [
        "canEdit",
        "description",
        "displayName",
        "docker",
        "egress",
        "idleTimeoutMinutes",
        "managedBy",
        "name",
        "openrouterKey",
        "owner",
        "secrets",
        "serviceAccount",
        "setupScript",
        "sharing",
        "size",
        "skillRegistries",
        "variables",
      ]),
      can_edit: value.canEdit,
      description: value.description,
      display_name: value.displayName,
      docker: value.docker,
      egress:
        value.egress != null
          ? WorkloadEgressSerializer.serialize(value.egress)
          : value.egress,
      idle_timeout_minutes: value.idleTimeoutMinutes,
      managed_by: value.managedBy,
      name: value.name,
      openrouter_key:
        value.openrouterKey != null
          ? CodeSecretRefDtoSerializer.serialize(value.openrouterKey)
          : value.openrouterKey,
      owner:
        value.owner != null ? CodeOwnerDtoSerializer.serialize(value.owner) : value.owner,
      secrets: value.secrets.map((item: any) =>
        CodeSecretVariableDtoSerializer.serialize(item)
      ),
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
      variables: value.variables.map((item: any) =>
        CodeVariableDtoSerializer.serialize(item)
      ),
    };
  },
};
