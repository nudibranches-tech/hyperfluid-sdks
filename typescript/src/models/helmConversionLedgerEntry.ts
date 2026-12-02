// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type HelmConversionObjectRef,
  HelmConversionObjectRefSerializer,
} from "./helmConversionObjectRef.js";

export interface HelmConversionLedgerEntry {
  note: string;
  /** `converted`, `approximated` or `not_converted`. */
  outcome: string;
  sourceKind: string;
  sourceName: string;
  targets: HelmConversionObjectRef[];
  template: string;
}

/** Converts `HelmConversionLedgerEntry` values from (`parse`) and to (`serialize`) their JSON form. */
export const HelmConversionLedgerEntrySerializer = {
  parse(json: any, path = "$"): HelmConversionLedgerEntry {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "note",
        "outcome",
        "source_kind",
        "source_name",
        "targets",
        "template",
      ]),
      note: decodeString(json["note"], path, "note"),
      outcome: decodeString(json["outcome"], path, "outcome"),
      sourceKind: decodeString(json["source_kind"], path, "source_kind"),
      sourceName: decodeString(json["source_name"], path, "source_name"),
      targets: decodeList(
        json["targets"],
        path,
        "targets",
        (item: any, p: string, i: number) =>
          HelmConversionObjectRefSerializer.parse(item, decodePath(p, i))
      ),
      template: decodeString(json["template"], path, "template"),
    };
  },

  serialize(value: HelmConversionLedgerEntry): any {
    return {
      ...extraProperties(value, [
        "note",
        "outcome",
        "sourceKind",
        "sourceName",
        "targets",
        "template",
      ]),
      note: value.note,
      outcome: value.outcome,
      source_kind: value.sourceKind,
      source_name: value.sourceName,
      targets: value.targets.map((item: any) =>
        HelmConversionObjectRefSerializer.serialize(item)
      ),
      template: value.template,
    };
  },
};
