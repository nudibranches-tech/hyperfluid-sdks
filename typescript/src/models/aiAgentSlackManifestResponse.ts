// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/** What a Slack workspace needs to host this agent's app. */
export interface AiAgentSlackManifestResponse {
  /** The scope of the app-level token to create by hand (a manifest cannot). */
  appTokenScope: string;
  /**
   * The app manifest, YAML, named after the agent: paste it in "Create New App →
   * From a manifest".
   */
  manifest: string;
  /** What the workspace admin should know before installing it. */
  notes: string[];
}

/** Converts `AiAgentSlackManifestResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiAgentSlackManifestResponseSerializer = {
  parse(json: any, path = "$"): AiAgentSlackManifestResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["app_token_scope", "manifest", "notes"]),
      appTokenScope: decodeString(json["app_token_scope"], path, "app_token_scope"),
      manifest: decodeString(json["manifest"], path, "manifest"),
      notes: decodeList(json["notes"], path, "notes", (item: any, p: string, i: number) =>
        decodeString(item, p, i)
      ),
    };
  },

  serialize(value: AiAgentSlackManifestResponse): any {
    return {
      ...extraProperties(value, ["appTokenScope", "manifest", "notes"]),
      app_token_scope: value.appTokenScope,
      manifest: value.manifest,
      notes: value.notes,
    };
  },
};
