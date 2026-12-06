// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type ModelServiceClass,
  ModelServiceClassSerializer,
} from "./modelServiceClass.js";
import { type OffPeakState, OffPeakStateSerializer } from "./offPeakState.js";
import { type ScopeBudget, ScopeBudgetSerializer } from "./scopeBudget.js";
/** `GET .../sapience/budgets`. */
export interface BudgetsOverview {
  /** The class the organization gets on a model whose policy does not list it. */
  defaultClass: string;
  /** Month budgets are enforced (D7). Month limits are listed either way. */
  enforceMonthly: boolean;
  models: ModelServiceClass[];
  /** First instant of the next calendar month. */
  monthEnd: Date;
  /** First instant of the current calendar month. */
  monthStart: Date;
  offPeak: OffPeakState;
  /** The organization may use off-peak-only keys and earn the discount. */
  offpeakEligible: boolean;
  scopes: ScopeBudget[];
  /** First instant of the next slot. */
  slotEnd: Date;
  /** First instant of the current 2h slot. */
  slotStart: Date;
  /** IANA name of the platform time zone the slots and the month follow. */
  timeZone: string;
}

/** Converts `BudgetsOverview` values from (`parse`) and to (`serialize`) their JSON form. */
export const BudgetsOverviewSerializer = {
  parse(json: any, path = "$"): BudgetsOverview {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "default_class",
        "enforce_monthly",
        "models",
        "month_end",
        "month_start",
        "off_peak",
        "offpeak_eligible",
        "scopes",
        "slot_end",
        "slot_start",
        "time_zone",
      ]),
      defaultClass: decodeString(json["default_class"], path, "default_class"),
      enforceMonthly: decodeBoolean(json["enforce_monthly"], path, "enforce_monthly"),
      models: decodeList(
        json["models"],
        path,
        "models",
        (item: any, p: string, i: number) =>
          ModelServiceClassSerializer.parse(item, decodePath(p, i))
      ),
      monthEnd: decodeDateTime(json["month_end"], path, "month_end"),
      monthStart: decodeDateTime(json["month_start"], path, "month_start"),
      offPeak: OffPeakStateSerializer.parse(
        json["off_peak"],
        decodePath(path, "off_peak")
      ),
      offpeakEligible: decodeBoolean(json["offpeak_eligible"], path, "offpeak_eligible"),
      scopes: decodeList(
        json["scopes"],
        path,
        "scopes",
        (item: any, p: string, i: number) =>
          ScopeBudgetSerializer.parse(item, decodePath(p, i))
      ),
      slotEnd: decodeDateTime(json["slot_end"], path, "slot_end"),
      slotStart: decodeDateTime(json["slot_start"], path, "slot_start"),
      timeZone: decodeString(json["time_zone"], path, "time_zone"),
    };
  },

  serialize(value: BudgetsOverview): any {
    return {
      ...extraProperties(value, [
        "defaultClass",
        "enforceMonthly",
        "models",
        "monthEnd",
        "monthStart",
        "offPeak",
        "offpeakEligible",
        "scopes",
        "slotEnd",
        "slotStart",
        "timeZone",
      ]),
      default_class: value.defaultClass,
      enforce_monthly: value.enforceMonthly,
      models: value.models.map((item: any) =>
        ModelServiceClassSerializer.serialize(item)
      ),
      month_end: value.monthEnd,
      month_start: value.monthStart,
      off_peak: OffPeakStateSerializer.serialize(value.offPeak),
      offpeak_eligible: value.offpeakEligible,
      scopes: value.scopes.map((item: any) => ScopeBudgetSerializer.serialize(item)),
      slot_end: value.slotEnd,
      slot_start: value.slotStart,
      time_zone: value.timeZone,
    };
  },
};
