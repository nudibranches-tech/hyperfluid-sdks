// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
import { type AiModel, AiModelSerializer } from "./aiModel.js";
import { type Preset, PresetSerializer } from "./preset.js";
import { type RunLimits, RunLimitsSerializer } from "./runLimits.js";
/**
 * The preset of a catalog, its AI model, its run limits, whether its Builder splits work across
 * parallel agents, and the forge organization that holds its
 * repositories.
 * The catalog's harbor is the one whose forge and registry it uses (ADR-0060 D12): it is the
 * route's, never a setting.
 */
export interface CatalogSettings {
  /** The organization on the forge that holds its repositories. */
  forgeOrg?: string | null | undefined;
  model?: AiModel | null | undefined;
  /**
   * Whether the Builder may split its work across parallel worker sub-agents. Absent until the
   * catalog sets it, which is off: a model served one request at a time only queues them. Stored
   * as NULL when unset and resolved ([`CatalogSettings::parallel_workers`]) when a run starts.
   */
  parallelWorkers?: boolean | null | undefined;
  preset: Preset;
  runLimits?: RunLimits | null | undefined;
}

/** Converts `CatalogSettings` values from (`parse`) and to (`serialize`) their JSON form. */
export const CatalogSettingsSerializer = {
  parse(json: any, path = "$"): CatalogSettings {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "forge_org",
        "model",
        "parallel_workers",
        "preset",
        "run_limits",
      ]),
      forgeOrg:
        json["forge_org"] != null
          ? decodeString(json["forge_org"], path, "forge_org")
          : json["forge_org"],
      model:
        json["model"] != null
          ? AiModelSerializer.parse(json["model"], decodePath(path, "model"))
          : json["model"],
      parallelWorkers:
        json["parallel_workers"] != null
          ? decodeBoolean(json["parallel_workers"], path, "parallel_workers")
          : json["parallel_workers"],
      preset: PresetSerializer.parse(json["preset"], decodePath(path, "preset")),
      runLimits:
        json["run_limits"] != null
          ? RunLimitsSerializer.parse(json["run_limits"], decodePath(path, "run_limits"))
          : json["run_limits"],
    };
  },

  serialize(value: CatalogSettings): any {
    return {
      ...extraProperties(value, [
        "forgeOrg",
        "model",
        "parallelWorkers",
        "preset",
        "runLimits",
      ]),
      forge_org: value.forgeOrg,
      model: value.model != null ? AiModelSerializer.serialize(value.model) : value.model,
      parallel_workers: value.parallelWorkers,
      preset: PresetSerializer.serialize(value.preset),
      run_limits:
        value.runLimits != null
          ? RunLimitsSerializer.serialize(value.runLimits)
          : value.runLimits,
    };
  },
};
