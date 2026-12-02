// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type HelmConversionLedgerEntry,
  HelmConversionLedgerEntrySerializer,
} from "./helmConversionLedgerEntry.js";
import {
  type HelmConversionLedgerSecret,
  HelmConversionLedgerSecretSerializer,
} from "./helmConversionLedgerSecret.js";
import {
  type HelmConversionMaskedValue,
  HelmConversionMaskedValueSerializer,
} from "./helmConversionMaskedValue.js";
/** The accepted ledger. Model-written text: render it as plain text. */
export interface HelmConversionLedgerResponse {
  entries: HelmConversionLedgerEntry[];
  maskedValues: HelmConversionMaskedValue[];
  secrets: HelmConversionLedgerSecret[];
}

/** Converts `HelmConversionLedgerResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const HelmConversionLedgerResponseSerializer = {
  parse(json: any, path = "$"): HelmConversionLedgerResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["entries", "masked_values", "secrets"]),
      entries: decodeList(
        json["entries"],
        path,
        "entries",
        (item: any, p: string, i: number) =>
          HelmConversionLedgerEntrySerializer.parse(item, decodePath(p, i))
      ),
      maskedValues: decodeList(
        json["masked_values"],
        path,
        "masked_values",
        (item: any, p: string, i: number) =>
          HelmConversionMaskedValueSerializer.parse(item, decodePath(p, i))
      ),
      secrets: decodeList(
        json["secrets"],
        path,
        "secrets",
        (item: any, p: string, i: number) =>
          HelmConversionLedgerSecretSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: HelmConversionLedgerResponse): any {
    return {
      ...extraProperties(value, ["entries", "maskedValues", "secrets"]),
      entries: value.entries.map((item: any) =>
        HelmConversionLedgerEntrySerializer.serialize(item)
      ),
      masked_values: value.maskedValues.map((item: any) =>
        HelmConversionMaskedValueSerializer.serialize(item)
      ),
      secrets: value.secrets.map((item: any) =>
        HelmConversionLedgerSecretSerializer.serialize(item)
      ),
    };
  },
};
