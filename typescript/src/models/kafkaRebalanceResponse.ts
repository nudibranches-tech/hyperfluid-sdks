// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type KafkaRebalanceProposalResponse,
  KafkaRebalanceProposalResponseSerializer,
} from "./kafkaRebalanceProposalResponse.js";
/** The rebalance of a cluster. */
export interface KafkaRebalanceResponse {
  /** `full`, `add-brokers` or `remove-brokers`; absent until the platform picked the request up. */
  mode?: string | null | undefined;
  proposal?: KafkaRebalanceProposalResponse | null | undefined;
  /**
   * The request in flight; absent once the rebalance ended, or when it was started by a
   * change of the broker count.
   */
  requestId?: string | null | undefined;
  /**
   * `Requested` (the platform has not picked the request up), `PendingProposal`,
   * `ProposalReady` (waits for the approval), `Rebalancing`, `Ready`, `NotReady`, `Stopped`,
   * or absent when the cluster was never rebalanced.
   */
  state: string;
  /** RFC 3339 time of the last state change. */
  updatedAt?: string | null | undefined;
}

/** Converts `KafkaRebalanceResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaRebalanceResponseSerializer = {
  parse(json: any, path = "$"): KafkaRebalanceResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["mode", "proposal", "request_id", "state", "updated_at"]),
      mode:
        json["mode"] != null ? decodeString(json["mode"], path, "mode") : json["mode"],
      proposal:
        json["proposal"] != null
          ? KafkaRebalanceProposalResponseSerializer.parse(
              json["proposal"],
              decodePath(path, "proposal")
            )
          : json["proposal"],
      requestId:
        json["request_id"] != null
          ? decodeString(json["request_id"], path, "request_id")
          : json["request_id"],
      state: decodeString(json["state"], path, "state"),
      updatedAt:
        json["updated_at"] != null
          ? decodeString(json["updated_at"], path, "updated_at")
          : json["updated_at"],
    };
  },

  serialize(value: KafkaRebalanceResponse): any {
    return {
      ...extraProperties(value, ["mode", "proposal", "requestId", "state", "updatedAt"]),
      mode: value.mode,
      proposal:
        value.proposal != null
          ? KafkaRebalanceProposalResponseSerializer.serialize(value.proposal)
          : value.proposal,
      request_id: value.requestId,
      state: value.state,
      updated_at: value.updatedAt,
    };
  },
};
