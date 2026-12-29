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
  type McpCertificationView,
  McpCertificationViewSerializer,
} from "./mcpCertificationView.js";
import {
  type McpEffectiveLimits,
  McpEffectiveLimitsSerializer,
} from "./mcpEffectiveLimits.js";
import { type McpLimits, McpLimitsSerializer } from "./mcpLimits.js";
import {
  type McpServerCredentialView,
  McpServerCredentialViewSerializer,
} from "./mcpServerCredentialView.js";
import { type McpServerSummary, McpServerSummarySerializer } from "./mcpServerSummary.js";
import { type McpServerTool, McpServerToolSerializer } from "./mcpServerTool.js";

export interface McpServerDetail {
  allApprovedTools: boolean;
  certifications: McpCertificationView[];
  /** Address for an agent, `null` when the installation publishes no gateway. */
  connectionUrl?: string | null | undefined;
  credential: McpServerCredentialView;
  effectiveLimits: McpEffectiveLimits;
  /** Send it back with an update. */
  generation: number;
  limits?: McpLimits | null | undefined;
  platformLimits: McpEffectiveLimits;
  summary: McpServerSummary;
  /** Send it back with a credential. */
  targetGeneration?: number | null | undefined;
  /** Every approved tool, and the enabled ones that are not any more. */
  tools: McpServerTool[];
  writeToolsAllowed: boolean;
}

/** Converts `McpServerDetail` values from (`parse`) and to (`serialize`) their JSON form. */
export const McpServerDetailSerializer = {
  parse(json: any, path = "$"): McpServerDetail {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "all_approved_tools",
        "certifications",
        "connection_url",
        "credential",
        "effective_limits",
        "generation",
        "limits",
        "platform_limits",
        "summary",
        "target_generation",
        "tools",
        "write_tools_allowed",
      ]),
      allApprovedTools: decodeBoolean(
        json["all_approved_tools"],
        path,
        "all_approved_tools"
      ),
      certifications: decodeList(
        json["certifications"],
        path,
        "certifications",
        (item: any, p: string, i: number) =>
          McpCertificationViewSerializer.parse(item, decodePath(p, i))
      ),
      connectionUrl:
        json["connection_url"] != null
          ? decodeString(json["connection_url"], path, "connection_url")
          : json["connection_url"],
      credential: McpServerCredentialViewSerializer.parse(
        json["credential"],
        decodePath(path, "credential")
      ),
      effectiveLimits: McpEffectiveLimitsSerializer.parse(
        json["effective_limits"],
        decodePath(path, "effective_limits")
      ),
      generation: decodeInteger(json["generation"], path, "generation"),
      limits:
        json["limits"] != null
          ? McpLimitsSerializer.parse(json["limits"], decodePath(path, "limits"))
          : json["limits"],
      platformLimits: McpEffectiveLimitsSerializer.parse(
        json["platform_limits"],
        decodePath(path, "platform_limits")
      ),
      summary: McpServerSummarySerializer.parse(
        json["summary"],
        decodePath(path, "summary")
      ),
      targetGeneration:
        json["target_generation"] != null
          ? decodeInteger(json["target_generation"], path, "target_generation")
          : json["target_generation"],
      tools: decodeList(json["tools"], path, "tools", (item: any, p: string, i: number) =>
        McpServerToolSerializer.parse(item, decodePath(p, i))
      ),
      writeToolsAllowed: decodeBoolean(
        json["write_tools_allowed"],
        path,
        "write_tools_allowed"
      ),
    };
  },

  serialize(value: McpServerDetail): any {
    return {
      ...extraProperties(value, [
        "allApprovedTools",
        "certifications",
        "connectionUrl",
        "credential",
        "effectiveLimits",
        "generation",
        "limits",
        "platformLimits",
        "summary",
        "targetGeneration",
        "tools",
        "writeToolsAllowed",
      ]),
      all_approved_tools: value.allApprovedTools,
      certifications: value.certifications.map((item: any) =>
        McpCertificationViewSerializer.serialize(item)
      ),
      connection_url: value.connectionUrl,
      credential: McpServerCredentialViewSerializer.serialize(value.credential),
      effective_limits: McpEffectiveLimitsSerializer.serialize(value.effectiveLimits),
      generation: value.generation,
      limits:
        value.limits != null ? McpLimitsSerializer.serialize(value.limits) : value.limits,
      platform_limits: McpEffectiveLimitsSerializer.serialize(value.platformLimits),
      summary: McpServerSummarySerializer.serialize(value.summary),
      target_generation: value.targetGeneration,
      tools: value.tools.map((item: any) => McpServerToolSerializer.serialize(item)),
      write_tools_allowed: value.writeToolsAllowed,
    };
  },
};
