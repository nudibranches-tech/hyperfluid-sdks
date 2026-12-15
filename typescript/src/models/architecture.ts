// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodePath } from "../decode.js";
import { type ArchDeployment, ArchDeploymentSerializer } from "./archDeployment.js";
import {
  type ArchitectureFacts,
  ArchitectureFactsSerializer,
} from "./architectureFacts.js";
import { type ChangeRef, ChangeRefSerializer } from "./changeRef.js";
import { type InvariantResult, InvariantResultSerializer } from "./invariantResult.js";
/** What `GET …/products/{id}/architecture` answers. */
export interface Architecture {
  before?: ArchitectureFacts | null | undefined;
  change?: ChangeRef | null | undefined;
  deployments: ArchDeployment[];
  facts: ArchitectureFacts;
  /** The Guardrails of the Plan of the Change that made this version, or of the Change asked. */
  guardrails: InvariantResult[];
  guardrailsFrom?: ChangeRef | null | undefined;
  /** The Spec version read; absent for a Change. */
  version?: number | null | undefined;
}

/** Converts `Architecture` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArchitectureSerializer = {
  parse(json: any, path = "$"): Architecture {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "before",
        "change",
        "deployments",
        "facts",
        "guardrails",
        "guardrails_from",
        "version",
      ]),
      before:
        json["before"] != null
          ? ArchitectureFactsSerializer.parse(json["before"], decodePath(path, "before"))
          : json["before"],
      change:
        json["change"] != null
          ? ChangeRefSerializer.parse(json["change"], decodePath(path, "change"))
          : json["change"],
      deployments: decodeList(
        json["deployments"],
        path,
        "deployments",
        (item: any, p: string, i: number) =>
          ArchDeploymentSerializer.parse(item, decodePath(p, i))
      ),
      facts: ArchitectureFactsSerializer.parse(json["facts"], decodePath(path, "facts")),
      guardrails: decodeList(
        json["guardrails"],
        path,
        "guardrails",
        (item: any, p: string, i: number) =>
          InvariantResultSerializer.parse(item, decodePath(p, i))
      ),
      guardrailsFrom:
        json["guardrails_from"] != null
          ? ChangeRefSerializer.parse(
              json["guardrails_from"],
              decodePath(path, "guardrails_from")
            )
          : json["guardrails_from"],
      version:
        json["version"] != null
          ? decodeInteger(json["version"], path, "version")
          : json["version"],
    };
  },

  serialize(value: Architecture): any {
    return {
      ...extraProperties(value, [
        "before",
        "change",
        "deployments",
        "facts",
        "guardrails",
        "guardrailsFrom",
        "version",
      ]),
      before:
        value.before != null
          ? ArchitectureFactsSerializer.serialize(value.before)
          : value.before,
      change:
        value.change != null ? ChangeRefSerializer.serialize(value.change) : value.change,
      deployments: value.deployments.map((item: any) =>
        ArchDeploymentSerializer.serialize(item)
      ),
      facts: ArchitectureFactsSerializer.serialize(value.facts),
      guardrails: value.guardrails.map((item: any) =>
        InvariantResultSerializer.serialize(item)
      ),
      guardrails_from:
        value.guardrailsFrom != null
          ? ChangeRefSerializer.serialize(value.guardrailsFrom)
          : value.guardrailsFrom,
      version: value.version,
    };
  },
};
