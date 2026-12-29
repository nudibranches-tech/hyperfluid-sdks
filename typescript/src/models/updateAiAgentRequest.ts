// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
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
import { type WorkloadEgress, WorkloadEgressSerializer } from "./workloadEgress.js";
/**
 * Partial update. Only present fields are applied. Empty strings clear
 * `description` / `context` / `inference.model`.
 */
export interface UpdateAiAgentRequest {
  /**
   * Let the chat channels (Matrix, Slack, Discord) drive this agent although its
   * tools include general `hfctl` (or every tool), i.e. the organization's
   * service account. `false` removes the override; a channel that
   * needs it is then refused.
   */
  allowPlatformTools?: boolean | null | undefined;
  budgets?: AiAgentBudgetsDto | null | undefined;
  context?: string | null | undefined;
  dataSources?: AiAgentDataSourceDto[] | null | undefined;
  decisions?: AiAgentDecisionsDto | null | undefined;
  description?: string | null | undefined;
  desiredState?: AiAgentDesiredStateDto | null | undefined;
  /** True detaches the current service account. */
  detachServiceAccount?: boolean | null | undefined;
  egress?: WorkloadEgress | null | undefined;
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
  parse(json: any, path = "$"): UpdateAiAgentRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "allow_platform_tools",
        "budgets",
        "context",
        "data_sources",
        "decisions",
        "description",
        "desired_state",
        "detach_service_account",
        "egress",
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
      allowPlatformTools:
        json["allow_platform_tools"] != null
          ? decodeBoolean(json["allow_platform_tools"], path, "allow_platform_tools")
          : json["allow_platform_tools"],
      budgets:
        json["budgets"] != null
          ? AiAgentBudgetsDtoSerializer.parse(
              json["budgets"],
              decodePath(path, "budgets")
            )
          : json["budgets"],
      context:
        json["context"] != null
          ? decodeString(json["context"], path, "context")
          : json["context"],
      dataSources:
        json["data_sources"] != null
          ? decodeList(
              json["data_sources"],
              path,
              "data_sources",
              (item: any, p: string, i: number) =>
                AiAgentDataSourceDtoSerializer.parse(item, decodePath(p, i))
            )
          : json["data_sources"],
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
      desiredState:
        json["desired_state"] != null
          ? AiAgentDesiredStateDtoSerializer.parse(
              json["desired_state"],
              decodePath(path, "desired_state")
            )
          : json["desired_state"],
      detachServiceAccount:
        json["detach_service_account"] != null
          ? decodeBoolean(json["detach_service_account"], path, "detach_service_account")
          : json["detach_service_account"],
      egress:
        json["egress"] != null
          ? WorkloadEgressSerializer.parse(json["egress"], decodePath(path, "egress"))
          : json["egress"],
      inference:
        json["inference"] != null
          ? AiAgentInferenceDtoSerializer.parse(
              json["inference"],
              decodePath(path, "inference")
            )
          : json["inference"],
      interfaces:
        json["interfaces"] != null
          ? decodeList(
              json["interfaces"],
              path,
              "interfaces",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : json["interfaces"],
      mail:
        json["mail"] != null
          ? AiAgentMailDtoSerializer.parse(json["mail"], decodePath(path, "mail"))
          : json["mail"],
      mission:
        json["mission"] != null
          ? decodeString(json["mission"], path, "mission")
          : json["mission"],
      questionSet:
        json["question_set"] != null
          ? decodeList(
              json["question_set"],
              path,
              "question_set",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : json["question_set"],
      serviceAccountId:
        json["service_account_id"] != null
          ? decodeString(json["service_account_id"], path, "service_account_id")
          : json["service_account_id"],
      speciality:
        json["speciality"] != null
          ? decodeString(json["speciality"], path, "speciality")
          : json["speciality"],
      subagentOf:
        json["subagent_of"] != null
          ? decodeString(json["subagent_of"], path, "subagent_of")
          : json["subagent_of"],
      systemPrompt:
        json["system_prompt"] != null
          ? decodeString(json["system_prompt"], path, "system_prompt")
          : json["system_prompt"],
      tools:
        json["tools"] != null
          ? decodeList(json["tools"], path, "tools", (item: any, p: string, i: number) =>
              decodeString(item, p, i)
            )
          : json["tools"],
    };
  },

  serialize(value: UpdateAiAgentRequest): any {
    return {
      ...extraProperties(value, [
        "allowPlatformTools",
        "budgets",
        "context",
        "dataSources",
        "decisions",
        "description",
        "desiredState",
        "detachServiceAccount",
        "egress",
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
      allow_platform_tools: value.allowPlatformTools,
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
      decisions:
        value.decisions != null
          ? AiAgentDecisionsDtoSerializer.serialize(value.decisions)
          : value.decisions,
      description: value.description,
      desired_state:
        value.desiredState != null
          ? AiAgentDesiredStateDtoSerializer.serialize(value.desiredState)
          : value.desiredState,
      detach_service_account: value.detachServiceAccount,
      egress:
        value.egress != null
          ? WorkloadEgressSerializer.serialize(value.egress)
          : value.egress,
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
