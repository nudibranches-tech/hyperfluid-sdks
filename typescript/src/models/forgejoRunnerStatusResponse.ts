// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeList,
  decodeObject,
  decodeString,
} from "../decode.js";
/** Lifecycle status of the Forgejo runner, derived from `ForgejoRunnerStatus`. */
export interface ForgejoRunnerStatusResponse {
  /**
   * Every FQDN the runner's network policy currently allows: registry
   * hosts, extra FQDNs and the resolved allow-lists.
   */
  effectiveEgressFqdns: string[];
  /** CR generation the network policy was last rendered from. */
  egressObservedGeneration?: number | null | undefined;
  /** Human-readable status message (last error or transition reason). */
  message?: string | null | undefined;
  /**
   * Name of the Pod currently managed by the operator.  `null` before the
   * Pod is created or after it is deleted.
   */
  observedPod?: string | null | undefined;
  /**
   * Current lifecycle phase string
   * (`"Pending"`, `"Provisioning"`, `"Registering"`, `"Running"`, `"Failed"`).
   * `null` before the operator acts on the CR.
   */
  phase?: string | null | undefined;
  /** Whether the runner has successfully registered with its Forgejo instance. */
  registered: boolean;
  /**
   * Names from `allowlists` that could not be resolved on the most recent
   * reconcile — a dangling reference (the `EgressAllowlist` was deleted or
   * never existed in this harbor). Non-empty means the runner's egress
   * policy is narrower than `allowlists` implies.
   */
  unresolvedAllowlists: string[];
}

/** Converts `ForgejoRunnerStatusResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ForgejoRunnerStatusResponseSerializer = {
  parse(json: any, path = "$"): ForgejoRunnerStatusResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "effective_egress_fqdns",
        "egress_observed_generation",
        "message",
        "observed_pod",
        "phase",
        "registered",
        "unresolved_allowlists",
      ]),
      effectiveEgressFqdns: decodeList(
        json["effective_egress_fqdns"],
        path,
        "effective_egress_fqdns",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      egressObservedGeneration:
        json["egress_observed_generation"] != null
          ? decodeInteger(
              json["egress_observed_generation"],
              path,
              "egress_observed_generation"
            )
          : json["egress_observed_generation"],
      message:
        json["message"] != null
          ? decodeString(json["message"], path, "message")
          : json["message"],
      observedPod:
        json["observed_pod"] != null
          ? decodeString(json["observed_pod"], path, "observed_pod")
          : json["observed_pod"],
      phase:
        json["phase"] != null
          ? decodeString(json["phase"], path, "phase")
          : json["phase"],
      registered: decodeBoolean(json["registered"], path, "registered"),
      unresolvedAllowlists: decodeList(
        json["unresolved_allowlists"],
        path,
        "unresolved_allowlists",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
    };
  },

  serialize(value: ForgejoRunnerStatusResponse): any {
    return {
      ...extraProperties(value, [
        "effectiveEgressFqdns",
        "egressObservedGeneration",
        "message",
        "observedPod",
        "phase",
        "registered",
        "unresolvedAllowlists",
      ]),
      effective_egress_fqdns: value.effectiveEgressFqdns,
      egress_observed_generation: value.egressObservedGeneration,
      message: value.message,
      observed_pod: value.observedPod,
      phase: value.phase,
      registered: value.registered,
      unresolved_allowlists: value.unresolvedAllowlists,
    };
  },
};
