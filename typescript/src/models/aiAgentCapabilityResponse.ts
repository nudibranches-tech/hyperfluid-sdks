// this file is @generated
import { extraProperties } from "../json.js";
/** One capability, as a client lists it. */
export interface AiAgentCapabilityResponse {
  /**
   * The word a user and the CLI use for it (`documents`, `platform-ops`), and the
   * value to send as `speciality` when creating it. Named for what a user is
   * choosing rather than for the CR field it lands in.
   */
  capability: string;
  /**
   * Whether a client should offer it pre-selected: an agent with no capability
   * registers no dispatch tool and can answer nothing at all.
   */
  defaultEnabled: boolean;
  /**
   * One line for a client with no copy of its own. English: a client that
   * translates its own copy (the console) uses that instead.
   */
  description: string;
  /**
   * What the capability is called, and what a correspondent sees when it answers
   * their mail (#3479). Not translated, on purpose — a name that changed with the
   * locale of whoever created the agent would make that attribution unstable.
   */
  name: string;
  /**
   * Whether this capability answers from a data source, so a client knows to ask
   * for one. A `documents` capability created without a dock says "I could not
   * find anything", which is indistinguishable from an empty corpus.
   */
  needsDataSource: boolean;
  /**
   * The instructions this capability runs with, before the user's own mission is
   * layered on top. Read-only, and returned for transparency rather than for a
   * client to echo: `create` composes it, and a caller that sends its own is
   * taken at its word — which is how the two would drift apart.
   */
  preamble: string;
  /**
   * The commands and tools this capability is given. Informational — `create`
   * fills it in — but worth showing: it is the difference between what two
   * capabilities can actually do.
   */
  tools: string[];
}

/** Converts `AiAgentCapabilityResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiAgentCapabilityResponseSerializer = {
  parse(json: any): AiAgentCapabilityResponse {
    return {
      ...extraProperties(json, [
        "capability",
        "default_enabled",
        "description",
        "name",
        "needs_data_source",
        "preamble",
        "tools",
      ]),
      capability: json["capability"],
      defaultEnabled: json["default_enabled"],
      description: json["description"],
      name: json["name"],
      needsDataSource: json["needs_data_source"],
      preamble: json["preamble"],
      tools: json["tools"],
    };
  },

  serialize(value: AiAgentCapabilityResponse): any {
    return {
      ...extraProperties(value, [
        "capability",
        "defaultEnabled",
        "description",
        "name",
        "needsDataSource",
        "preamble",
        "tools",
      ]),
      capability: value.capability,
      default_enabled: value.defaultEnabled,
      description: value.description,
      name: value.name,
      needs_data_source: value.needsDataSource,
      preamble: value.preamble,
      tools: value.tools,
    };
  },
};
