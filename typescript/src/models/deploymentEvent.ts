// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import { type DataNote, DataNoteSerializer } from "./dataNote.js";
import { type PinLedgerRow, PinLedgerRowSerializer } from "./pinLedgerRow.js";
/** One move of the deployment history: a pin of the ledger, with what it did to the data. */
export interface DeploymentEvent {
  /**
   * What moving from the release the environment ran to this one did to the data (from the Spec
   * of each); empty on a first pin; absent when a Spec could not be read.
   */
  data?: DataNote[] | null | undefined;
  pin: PinLedgerRow;
}

/** Converts `DeploymentEvent` values from (`parse`) and to (`serialize`) their JSON form. */
export const DeploymentEventSerializer = {
  parse(json: any, path = "$"): DeploymentEvent {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "pin"]),
      data:
        json["data"] != null
          ? decodeList(json["data"], path, "data", (item: any, p: string, i: number) =>
              DataNoteSerializer.parse(item, decodePath(p, i))
            )
          : json["data"],
      pin: PinLedgerRowSerializer.parse(json["pin"], decodePath(path, "pin")),
    };
  },

  serialize(value: DeploymentEvent): any {
    return {
      ...extraProperties(value, ["data", "pin"]),
      data:
        value.data != null
          ? value.data.map((item: any) => DataNoteSerializer.serialize(item))
          : value.data,
      pin: PinLedgerRowSerializer.serialize(value.pin),
    };
  },
};
