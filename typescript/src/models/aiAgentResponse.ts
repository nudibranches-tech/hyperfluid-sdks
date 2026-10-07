// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
import {
  type AiAgentBudgetsDto,
  AiAgentBudgetsDtoSerializer,
} from "./aiAgentBudgetsDto.js";
import {
  type AiAgentDataSourceDto,
  AiAgentDataSourceDtoSerializer,
} from "./aiAgentDataSourceDto.js";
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
  budgets: AiAgentBudgetsDto;
  context?: string | null | undefined;
  createdAt: Date;
  dataSources: AiAgentDataSourceDto[];
  description?: string | null | undefined;
  desiredState: AiAgentDesiredStateDto;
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
  parse(json: any): AiAgentResponse {
    return {
      ...extraProperties(json, [
        "budgets",
        "context",
        "created_at",
        "data_sources",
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
      budgets: AiAgentBudgetsDtoSerializer.parse(json["budgets"]),
      context: json["context"],
      createdAt: parseDateTime(json["created_at"]),
      dataSources: json["data_sources"].map((item: any) =>
        AiAgentDataSourceDtoSerializer.parse(item)
      ),
      description: json["description"],
      desiredState: AiAgentDesiredStateDtoSerializer.parse(json["desired_state"]),
      harborId: json["harbor_id"],
      id: json["id"],
      inference: AiAgentInferenceDtoSerializer.parse(json["inference"]),
      interfaces: json["interfaces"],
      mail:
        json["mail"] != null
          ? AiAgentMailDtoSerializer.parse(json["mail"])
          : json["mail"],
      mission: json["mission"],
      name: json["name"],
      organizationId: json["organization_id"],
      ownerUserId: json["owner_user_id"],
      questionSet: json["question_set"],
      serviceAccountId: json["service_account_id"],
      slug: json["slug"],
      speciality: json["speciality"],
      status: AiAgentStatusResponseSerializer.parse(json["status"]),
      subagentOf: json["subagent_of"],
      systemPrompt: json["system_prompt"],
      tools: json["tools"],
      updatedAt: parseDateTime(json["updated_at"]),
    };
  },

  serialize(value: AiAgentResponse): any {
    return {
      ...extraProperties(value, [
        "budgets",
        "context",
        "createdAt",
        "dataSources",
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
      budgets: AiAgentBudgetsDtoSerializer.serialize(value.budgets),
      context: value.context,
      created_at: value.createdAt,
      data_sources: value.dataSources.map((item: any) =>
        AiAgentDataSourceDtoSerializer.serialize(item)
      ),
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
