// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type AiAgentBudgetsDto,
  AiAgentBudgetsDtoSerializer,
} from "./aiAgentBudgetsDto.js";
import {
  type AiAgentDataSourceDto,
  AiAgentDataSourceDtoSerializer,
} from "./aiAgentDataSourceDto.js";
import {
  type AiAgentDecisionsDto,
  AiAgentDecisionsDtoSerializer,
} from "./aiAgentDecisionsDto.js";
import {
  type AiAgentDesiredStateDto,
  AiAgentDesiredStateDtoSerializer,
} from "./aiAgentDesiredStateDto.js";
import {
  type AiAgentInferenceDto,
  AiAgentInferenceDtoSerializer,
} from "./aiAgentInferenceDto.js";
import { type AiAgentMailDto, AiAgentMailDtoSerializer } from "./aiAgentMailDto.js";
import {
  type AiAgentStatusResponse,
  AiAgentStatusResponseSerializer,
} from "./aiAgentStatusResponse.js";

export interface AiAgentResponse {
  /** The chat channels may drive general `hfctl` (ADR-0058 §3). */
  allowPlatformTools?: boolean | undefined;
  budgets: AiAgentBudgetsDto;
  context?: string | null | undefined;
  createdAt: Date;
  dataSources: AiAgentDataSourceDto[];
  decisions?: AiAgentDecisionsDto | null | undefined;
  description?: string | null | undefined;
  desiredState: AiAgentDesiredStateDto | (string & {});
  harborId: string;
  id: string;
  inference: AiAgentInferenceDto;
  interfaces: string[];
  mail?: AiAgentMailDto | null | undefined;
  mission?: string | null | undefined;
  name: string;
  organizationId: string;
  ownerUserId: string;
  questionSet: string[];
  serviceAccountId?: string | null | undefined;
  /**
   * This agent's URL-safe identifier: its display name, slugified.
   *
   * Exposed because `subagent_of` is resolved against this value, so a caller
   * attaching a capability to this agent needs the identifier the platform will look
   * for. The alternative — re-implementing `slugify` in the caller — puts that rule in
   * two languages, and a disagreement between them leaves a capability waiting forever
   * for a parent that does not exist.
   *
   * Named `slug` rather than after the object it happens to name: an external API
   * should not teach a caller the platform's internals, and the value is a slug
   * whatever stores it (review on #3485).
   */
  slug: string;
  speciality?: string | null | undefined;
  status: AiAgentStatusResponse;
  subagentOf?: string | null | undefined;
  systemPrompt: string;
  tools: string[];
  updatedAt: Date;
}

/** Converts `AiAgentResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiAgentResponseSerializer = {
  parse(json: any, path = "$"): AiAgentResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "allow_platform_tools",
        "budgets",
        "context",
        "created_at",
        "data_sources",
        "decisions",
        "description",
        "desired_state",
        "harbor_id",
        "id",
        "inference",
        "interfaces",
        "mail",
        "mission",
        "name",
        "organization_id",
        "owner_user_id",
        "question_set",
        "service_account_id",
        "slug",
        "speciality",
        "status",
        "subagent_of",
        "system_prompt",
        "tools",
        "updated_at",
      ]),
      allowPlatformTools:
        json["allow_platform_tools"] != null
          ? decodeBoolean(json["allow_platform_tools"], path, "allow_platform_tools")
          : undefined,
      budgets: AiAgentBudgetsDtoSerializer.parse(
        json["budgets"],
        decodePath(path, "budgets")
      ),
      context:
        json["context"] != null
          ? decodeString(json["context"], path, "context")
          : json["context"],
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      dataSources: decodeList(
        json["data_sources"],
        path,
        "data_sources",
        (item: any, p: string, i: number) =>
          AiAgentDataSourceDtoSerializer.parse(item, decodePath(p, i))
      ),
      decisions:
        json["decisions"] != null
          ? AiAgentDecisionsDtoSerializer.parse(
              json["decisions"],
              decodePath(path, "decisions")
            )
          : json["decisions"],
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      desiredState: AiAgentDesiredStateDtoSerializer.parse(
        json["desired_state"],
        decodePath(path, "desired_state")
      ),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      id: decodeString(json["id"], path, "id"),
      inference: AiAgentInferenceDtoSerializer.parse(
        json["inference"],
        decodePath(path, "inference")
      ),
      interfaces: decodeList(
        json["interfaces"],
        path,
        "interfaces",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      mail:
        json["mail"] != null
          ? AiAgentMailDtoSerializer.parse(json["mail"], decodePath(path, "mail"))
          : json["mail"],
      mission:
        json["mission"] != null
          ? decodeString(json["mission"], path, "mission")
          : json["mission"],
      name: decodeString(json["name"], path, "name"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      ownerUserId: decodeString(json["owner_user_id"], path, "owner_user_id"),
      questionSet: decodeList(
        json["question_set"],
        path,
        "question_set",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      serviceAccountId:
        json["service_account_id"] != null
          ? decodeString(json["service_account_id"], path, "service_account_id")
          : json["service_account_id"],
      slug: decodeString(json["slug"], path, "slug"),
      speciality:
        json["speciality"] != null
          ? decodeString(json["speciality"], path, "speciality")
          : json["speciality"],
      status: AiAgentStatusResponseSerializer.parse(
        json["status"],
        decodePath(path, "status")
      ),
      subagentOf:
        json["subagent_of"] != null
          ? decodeString(json["subagent_of"], path, "subagent_of")
          : json["subagent_of"],
      systemPrompt: decodeString(json["system_prompt"], path, "system_prompt"),
      tools: decodeList(json["tools"], path, "tools", (item: any, p: string, i: number) =>
        decodeString(item, p, i)
      ),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
    };
  },

  serialize(value: AiAgentResponse): any {
    return {
      ...extraProperties(value, [
        "allowPlatformTools",
        "budgets",
        "context",
        "createdAt",
        "dataSources",
        "decisions",
        "description",
        "desiredState",
        "harborId",
        "id",
        "inference",
        "interfaces",
        "mail",
        "mission",
        "name",
        "organizationId",
        "ownerUserId",
        "questionSet",
        "serviceAccountId",
        "slug",
        "speciality",
        "status",
        "subagentOf",
        "systemPrompt",
        "tools",
        "updatedAt",
      ]),
      allow_platform_tools: value.allowPlatformTools,
      budgets: AiAgentBudgetsDtoSerializer.serialize(value.budgets),
      context: value.context,
      created_at: value.createdAt,
      data_sources: value.dataSources.map((item: any) =>
        AiAgentDataSourceDtoSerializer.serialize(item)
      ),
      decisions:
        value.decisions != null
          ? AiAgentDecisionsDtoSerializer.serialize(value.decisions)
          : value.decisions,
      description: value.description,
      desired_state: AiAgentDesiredStateDtoSerializer.serialize(value.desiredState),
      harbor_id: value.harborId,
      id: value.id,
      inference: AiAgentInferenceDtoSerializer.serialize(value.inference),
      interfaces: value.interfaces,
      mail:
        value.mail != null ? AiAgentMailDtoSerializer.serialize(value.mail) : value.mail,
      mission: value.mission,
      name: value.name,
      organization_id: value.organizationId,
      owner_user_id: value.ownerUserId,
      question_set: value.questionSet,
      service_account_id: value.serviceAccountId,
      slug: value.slug,
      speciality: value.speciality,
      status: AiAgentStatusResponseSerializer.serialize(value.status),
      subagent_of: value.subagentOf,
      system_prompt: value.systemPrompt,
      tools: value.tools,
      updated_at: value.updatedAt,
    };
  },
};
