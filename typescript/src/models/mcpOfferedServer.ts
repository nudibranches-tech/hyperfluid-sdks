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
  type McpCredentialMode,
  McpCredentialModeSerializer,
} from "./mcpCredentialMode.js";
import {
  type McpEffectiveLimits,
  McpEffectiveLimitsSerializer,
} from "./mcpEffectiveLimits.js";
import { type McpOfferedTool, McpOfferedToolSerializer } from "./mcpOfferedTool.js";
/** A server the platform offers to the organization. */
export interface McpOfferedServer {
  /** Whether the platform can serve it now. */
  available: boolean;
  certifications: McpCertificationView[];
  credentialMode: McpCredentialMode | (string & {});
  description?: string | null | undefined;
  displayName: string;
  /** Name of the catalog entry. */
  entry: string;
  limits: McpEffectiveLimits;
  /** Certifications the organization requires and this server does not have. */
  missingCertifications: string[];
  /**
   * Public address the organization's credential is sent to. `null` for a
   * server run by the platform.
   */
  origin?: string | null | undefined;
  publisher?: string | null | undefined;
  /** Whether the server runs on this platform rather than at a third party. */
  runByPlatform: boolean;
  /** Name of the organization's server for this entry, when it has one. */
  server?: string | null | undefined;
  /** A name no server of the organization ever had. */
  suggestedName: string;
  suspendedByPlatform: boolean;
  /** Send it back with the organization's credential. */
  targetGeneration?: number | null | undefined;
  /** The approved tools. */
  tools: McpOfferedTool[];
}

/** Converts `McpOfferedServer` values from (`parse`) and to (`serialize`) their JSON form. */
export const McpOfferedServerSerializer = {
  parse(json: any, path = "$"): McpOfferedServer {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "available",
        "certifications",
        "credential_mode",
        "description",
        "display_name",
        "entry",
        "limits",
        "missing_certifications",
        "origin",
        "publisher",
        "run_by_platform",
        "server",
        "suggested_name",
        "suspended_by_platform",
        "target_generation",
        "tools",
      ]),
      available: decodeBoolean(json["available"], path, "available"),
      certifications: decodeList(
        json["certifications"],
        path,
        "certifications",
        (item: any, p: string, i: number) =>
          McpCertificationViewSerializer.parse(item, decodePath(p, i))
      ),
      credentialMode: McpCredentialModeSerializer.parse(
        json["credential_mode"],
        decodePath(path, "credential_mode")
      ),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      displayName: decodeString(json["display_name"], path, "display_name"),
      entry: decodeString(json["entry"], path, "entry"),
      limits: McpEffectiveLimitsSerializer.parse(
        json["limits"],
        decodePath(path, "limits")
      ),
      missingCertifications: decodeList(
        json["missing_certifications"],
        path,
        "missing_certifications",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      origin:
        json["origin"] != null
          ? decodeString(json["origin"], path, "origin")
          : json["origin"],
      publisher:
        json["publisher"] != null
          ? decodeString(json["publisher"], path, "publisher")
          : json["publisher"],
      runByPlatform: decodeBoolean(json["run_by_platform"], path, "run_by_platform"),
      server:
        json["server"] != null
          ? decodeString(json["server"], path, "server")
          : json["server"],
      suggestedName: decodeString(json["suggested_name"], path, "suggested_name"),
      suspendedByPlatform: decodeBoolean(
        json["suspended_by_platform"],
        path,
        "suspended_by_platform"
      ),
      targetGeneration:
        json["target_generation"] != null
          ? decodeInteger(json["target_generation"], path, "target_generation")
          : json["target_generation"],
      tools: decodeList(json["tools"], path, "tools", (item: any, p: string, i: number) =>
        McpOfferedToolSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: McpOfferedServer): any {
    return {
      ...extraProperties(value, [
        "available",
        "certifications",
        "credentialMode",
        "description",
        "displayName",
        "entry",
        "limits",
        "missingCertifications",
        "origin",
        "publisher",
        "runByPlatform",
        "server",
        "suggestedName",
        "suspendedByPlatform",
        "targetGeneration",
        "tools",
      ]),
      available: value.available,
      certifications: value.certifications.map((item: any) =>
        McpCertificationViewSerializer.serialize(item)
      ),
      credential_mode: McpCredentialModeSerializer.serialize(value.credentialMode),
      description: value.description,
      display_name: value.displayName,
      entry: value.entry,
      limits: McpEffectiveLimitsSerializer.serialize(value.limits),
      missing_certifications: value.missingCertifications,
      origin: value.origin,
      publisher: value.publisher,
      run_by_platform: value.runByPlatform,
      server: value.server,
      suggested_name: value.suggestedName,
      suspended_by_platform: value.suspendedByPlatform,
      target_generation: value.targetGeneration,
      tools: value.tools.map((item: any) => McpOfferedToolSerializer.serialize(item)),
    };
  },
};
