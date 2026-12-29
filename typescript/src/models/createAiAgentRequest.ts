// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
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

export interface CreateAiAgentRequest {
  budgets?: AiAgentBudgetsDto | null | undefined;
  /** Extra context appended to the system prompt. */
  context?: string | null | undefined;
  /** Data docks the agent may read. */
  dataSources?: AiAgentDataSourceDto[] | undefined;
  decisions?: AiAgentDecisionsDto | null | undefined;
  description?: string | null | undefined;
  desiredState?: AiAgentDesiredStateDto | null | undefined;
  egress?: WorkloadEgress | null | undefined;
  /** Harbor (environment) the agent belongs to. Must be in the path org. */
  harborId: string;
  inference: AiAgentInferenceDto;
  /** Interfaces the agent is reachable from. Defaults to ["web"]. */
  interfaces?: string[] | null | undefined;
  mail?: AiAgentMailDto | null | undefined;
  /**
   * The user's own instructions for a CAPABILITY, layered on top of the catalogue
   * preamble in `system_prompt` — which, for a capability, is the console's rather
   * than the user's. Kept separate so the runtime composes the two in a fixed order
   * and user text cannot contradict the tool subset the capability was given.
   */
  mission?: string | null | undefined;
  /** Agent name, unique within the organization. */
  name?: string | null | undefined;
  /** Intent-extraction question set. */
  questionSet?: string[] | undefined;
  /**
   * Hyperfluid Service-Account entity id the agent authenticates as. Must
   * be viewer-scoped. Optional at creation.
   */
  serviceAccountId?: string | null | undefined;
  /**
   * What this agent is for, and what a routing agent matches a question
   * against: `routing`, `platform-ops`, `data-sql`, `documents`, or a value of
   * your own. Omit for an unspecialized agent.
   */
  speciality?: string | null | undefined;
  /**
   * The routing agent this one answers for, by its slug. Omit for a standalone
   * agent. A subagent must declare a speciality and cannot have a mailbox.
   */
  subagentOf?: string | null | undefined;
  /** System prompt injected at the start of every agent run. */
  systemPrompt?: string | null | undefined;
  /**
   * Tools the agent may use: `ask_sender`, `hfctl` (all commands) or
   * `hfctl:<command>`. An empty array means every tool and command.
   */
  tools?: string[] | null | undefined;
}

/** Converts `CreateAiAgentRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateAiAgentRequestSerializer = {
  parse(json: any, path = "$"): CreateAiAgentRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "budgets",
        "context",
        "data_sources",
        "decisions",
        "description",
        "desired_state",
        "egress",
        "harbor_id",
        "inference",
        "interfaces",
        "mail",
        "mission",
        "name",
        "question_set",
        "service_account_id",
        "speciality",
        "subagent_of",
        "system_prompt",
        "tools",
      ]),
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
          : undefined,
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
      egress:
        json["egress"] != null
          ? WorkloadEgressSerializer.parse(json["egress"], decodePath(path, "egress"))
          : json["egress"],
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      inference: AiAgentInferenceDtoSerializer.parse(
        json["inference"],
        decodePath(path, "inference")
      ),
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
      name:
        json["name"] != null ? decodeString(json["name"], path, "name") : json["name"],
      questionSet:
        json["question_set"] != null
          ? decodeList(
              json["question_set"],
              path,
              "question_set",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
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

  serialize(value: CreateAiAgentRequest): any {
    return {
      ...extraProperties(value, [
        "budgets",
        "context",
        "dataSources",
        "decisions",
        "description",
        "desiredState",
        "egress",
        "harborId",
        "inference",
        "interfaces",
        "mail",
        "mission",
        "name",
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
          : undefined,
      decisions:
        value.decisions != null
          ? AiAgentDecisionsDtoSerializer.serialize(value.decisions)
          : value.decisions,
      description: value.description,
      desired_state:
        value.desiredState != null
          ? AiAgentDesiredStateDtoSerializer.serialize(value.desiredState)
          : value.desiredState,
      egress:
        value.egress != null
          ? WorkloadEgressSerializer.serialize(value.egress)
          : value.egress,
      harbor_id: value.harborId,
      inference: AiAgentInferenceDtoSerializer.serialize(value.inference),
      interfaces: value.interfaces,
      mail:
        value.mail != null ? AiAgentMailDtoSerializer.serialize(value.mail) : value.mail,
      mission: value.mission,
      name: value.name,
      question_set: value.questionSet,
      service_account_id: value.serviceAccountId,
      speciality: value.speciality,
      subagent_of: value.subagentOf,
      system_prompt: value.systemPrompt,
      tools: value.tools,
    };
  },
};
