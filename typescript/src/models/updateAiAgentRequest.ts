// this file is @generated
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
/**
 * Partial update. Only present fields are applied. Empty strings clear
 * `description` / `context` / `inference.model`.
 */
export interface UpdateAiAgentRequest {
  budgets?: AiAgentBudgetsDto | null | undefined;
  context?: string | null | undefined;
  dataSources?: AiAgentDataSourceDto[] | null | undefined;
  description?: string | null | undefined;
  desiredState?: AiAgentDesiredStateDto | null | undefined;
  /** True detaches the current service account. */
  detachServiceAccount?: boolean | null | undefined;
  inference?: AiAgentInferenceDto | null | undefined;
  interfaces?: string[] | null | undefined;
  mail?: AiAgentMailDto | null | undefined;
  /** Replaces this capability's own instructions. An empty string clears them. */
  mission?: string | null | undefined;
  questionSet?: string[] | null | undefined;
  /** Attach this service account. Ignored when `detach_service_account`. */
  serviceAccountId?: string | null | undefined;
  /** Replaces the speciality. An empty string clears it. */
  speciality?: string | null | undefined;
  /** Replaces the owning router. An empty string detaches the subagent. */
  subagentOf?: string | null | undefined;
  systemPrompt?: string | null | undefined;
  /** Replaces the tool list. An empty array restores every tool and command. */
  tools?: string[] | null | undefined;
}

/** Converts `UpdateAiAgentRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateAiAgentRequestSerializer = {
  parse(json: any): UpdateAiAgentRequest {
    return {
      ...extraProperties(json, [
        "budgets",
        "context",
        "data_sources",
        "description",
        "desired_state",
        "detach_service_account",
        "inference",
        "interfaces",
        "mail",
        "mission",
        "question_set",
        "service_account_id",
        "speciality",
        "subagent_of",
        "system_prompt",
        "tools",
      ]),
      budgets:
        json["budgets"] != null
          ? AiAgentBudgetsDtoSerializer.parse(json["budgets"])
          : json["budgets"],
      context: json["context"],
      dataSources:
        json["data_sources"] != null
          ? json["data_sources"].map((item: any) =>
              AiAgentDataSourceDtoSerializer.parse(item)
            )
          : json["data_sources"],
      description: json["description"],
      desiredState:
        json["desired_state"] != null
          ? AiAgentDesiredStateDtoSerializer.parse(json["desired_state"])
          : json["desired_state"],
      detachServiceAccount: json["detach_service_account"],
      inference:
        json["inference"] != null
          ? AiAgentInferenceDtoSerializer.parse(json["inference"])
          : json["inference"],
      interfaces: json["interfaces"],
      mail:
        json["mail"] != null
          ? AiAgentMailDtoSerializer.parse(json["mail"])
          : json["mail"],
      mission: json["mission"],
      questionSet: json["question_set"],
      serviceAccountId: json["service_account_id"],
      speciality: json["speciality"],
      subagentOf: json["subagent_of"],
      systemPrompt: json["system_prompt"],
      tools: json["tools"],
    };
  },

  serialize(value: UpdateAiAgentRequest): any {
    return {
      ...extraProperties(value, [
        "budgets",
        "context",
        "dataSources",
        "description",
        "desiredState",
        "detachServiceAccount",
        "inference",
        "interfaces",
        "mail",
        "mission",
        "questionSet",
        "serviceAccountId",
        "speciality",
        "subagentOf",
        "systemPrompt",
        "tools",
      ]),
      budgets:
        value.budgets != null
          ? AiAgentBudgetsDtoSerializer.serialize(value.budgets)
          : value.budgets,
      context: value.context,
      data_sources:
        value.dataSources != null
          ? value.dataSources.map((item: any) =>
              AiAgentDataSourceDtoSerializer.serialize(item)
            )
          : value.dataSources,
      description: value.description,
      desired_state:
        value.desiredState != null
          ? AiAgentDesiredStateDtoSerializer.serialize(value.desiredState)
          : value.desiredState,
      detach_service_account: value.detachServiceAccount,
      inference:
        value.inference != null
          ? AiAgentInferenceDtoSerializer.serialize(value.inference)
          : value.inference,
      interfaces: value.interfaces,
      mail:
        value.mail != null ? AiAgentMailDtoSerializer.serialize(value.mail) : value.mail,
      mission: value.mission,
      question_set: value.questionSet,
      service_account_id: value.serviceAccountId,
      speciality: value.speciality,
      subagent_of: value.subagentOf,
      system_prompt: value.systemPrompt,
      tools: value.tools,
    };
  },
};
