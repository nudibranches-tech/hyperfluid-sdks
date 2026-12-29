// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";
/** What the proposal of a rebalance would move. */
export interface KafkaRebalanceProposalResponse {
  dataToMoveMb: number;
  leaderMovements: number;
  replicaMovements: number;
}

/** Converts `KafkaRebalanceProposalResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaRebalanceProposalResponseSerializer = {
  parse(json: any, path = "$"): KafkaRebalanceProposalResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "data_to_move_mb",
        "leader_movements",
        "replica_movements",
      ]),
      dataToMoveMb: decodeInteger(json["data_to_move_mb"], path, "data_to_move_mb"),
      leaderMovements: decodeInteger(json["leader_movements"], path, "leader_movements"),
      replicaMovements: decodeInteger(
        json["replica_movements"],
        path,
        "replica_movements"
      ),
    };
  },

  serialize(value: KafkaRebalanceProposalResponse): any {
    return {
      ...extraProperties(value, ["dataToMoveMb", "leaderMovements", "replicaMovements"]),
      data_to_move_mb: value.dataToMoveMb,
      leader_movements: value.leaderMovements,
      replica_movements: value.replicaMovements,
    };
  },
};
