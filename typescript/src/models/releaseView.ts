// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeList,
  decodeMap,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type CarriedChange, CarriedChangeSerializer } from "./carriedChange.js";
import { type CheckPlan, CheckPlanSerializer } from "./checkPlan.js";
import { type CommitRange, CommitRangeSerializer } from "./commitRange.js";
import { type GeneratedFile, GeneratedFileSerializer } from "./generatedFile.js";
import { type PinLedgerRow, PinLedgerRowSerializer } from "./pinLedgerRow.js";
import { type ReleaseNotes, ReleaseNotesSerializer } from "./releaseNotes.js";
import { type ReleaseSummary, ReleaseSummarySerializer } from "./releaseSummary.js";
import { type Runtime, RuntimeSerializer } from "./runtime.js";
import { type SignOffView, SignOffViewSerializer } from "./signOffView.js";
import { type YggNextAction, YggNextActionSerializer } from "./yggNextAction.js";

export interface ReleaseView {
  buildId?: string | null | undefined;
  changes: CarriedChange[];
  /**
   * The check the release carries for each of `examples`: written from the Example at release
   * time, or why it could not be.
   */
  checkPlans: CheckPlan[];
  checks: GeneratedFile[];
  /** The person who made the release, and everyone who wrote a Change it carries. */
  contributors: string[];
  digests: { [key: string]: string };
  error?: string | null | undefined;
  /**
   * The Examples of the Spec version the release is made of, by id: what its checks and its
   * sign-off answer for.
   */
  examples: string[];
  /** The hash of the Production infrastructure plan. */
  infraHash?: string | null | undefined;
  next: YggNextAction;
  notes?: ReleaseNotes | null | undefined;
  /** Every pin that put the release on an environment or took it off one, the oldest first. */
  pins: PinLedgerRow[];
  release: ReleaseSummary;
  runtime?: Runtime | null | undefined;
  /** One runtime per part. */
  runtimes?: { [key: string]: Runtime } | undefined;
  signOff?: SignOffView | null | undefined;
  /**
   * Stretches of `main` no Change carried: listed at the Production pin, refused under
   * Organisation (`unreviewed_commits`), recorded under Solo.
   */
  unreviewedCommits: CommitRange[];
}

/** Converts `ReleaseView` values from (`parse`) and to (`serialize`) their JSON form. */
export const ReleaseViewSerializer = {
  parse(json: any, path = "$"): ReleaseView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "build_id",
        "changes",
        "check_plans",
        "checks",
        "contributors",
        "digests",
        "error",
        "examples",
        "infra_hash",
        "next",
        "notes",
        "pins",
        "release",
        "runtime",
        "runtimes",
        "sign_off",
        "unreviewed_commits",
      ]),
      buildId:
        json["build_id"] != null
          ? decodeString(json["build_id"], path, "build_id")
          : json["build_id"],
      changes: decodeList(
        json["changes"],
        path,
        "changes",
        (item: any, p: string, i: number) =>
          CarriedChangeSerializer.parse(item, decodePath(p, i))
      ),
      checkPlans: decodeList(
        json["check_plans"],
        path,
        "check_plans",
        (item: any, p: string, i: number) =>
          CheckPlanSerializer.parse(item, decodePath(p, i))
      ),
      checks: decodeList(
        json["checks"],
        path,
        "checks",
        (item: any, p: string, i: number) =>
          GeneratedFileSerializer.parse(item, decodePath(p, i))
      ),
      contributors: decodeList(
        json["contributors"],
        path,
        "contributors",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      digests: decodeMap(
        json["digests"],
        path,
        "digests",
        (entry: any, p: string, key: string) => decodeString(entry, p, key)
      ),
      error:
        json["error"] != null
          ? decodeString(json["error"], path, "error")
          : json["error"],
      examples: decodeList(
        json["examples"],
        path,
        "examples",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      infraHash:
        json["infra_hash"] != null
          ? decodeString(json["infra_hash"], path, "infra_hash")
          : json["infra_hash"],
      next: YggNextActionSerializer.parse(json["next"], decodePath(path, "next")),
      notes:
        json["notes"] != null
          ? ReleaseNotesSerializer.parse(json["notes"], decodePath(path, "notes"))
          : json["notes"],
      pins: decodeList(json["pins"], path, "pins", (item: any, p: string, i: number) =>
        PinLedgerRowSerializer.parse(item, decodePath(p, i))
      ),
      release: ReleaseSummarySerializer.parse(
        json["release"],
        decodePath(path, "release")
      ),
      runtime:
        json["runtime"] != null
          ? RuntimeSerializer.parse(json["runtime"], decodePath(path, "runtime"))
          : json["runtime"],
      runtimes:
        json["runtimes"] != null
          ? decodeMap(
              json["runtimes"],
              path,
              "runtimes",
              (entry: any, p: string, key: string) =>
                RuntimeSerializer.parse(entry, decodePath(p, key))
            )
          : undefined,
      signOff:
        json["sign_off"] != null
          ? SignOffViewSerializer.parse(json["sign_off"], decodePath(path, "sign_off"))
          : json["sign_off"],
      unreviewedCommits: decodeList(
        json["unreviewed_commits"],
        path,
        "unreviewed_commits",
        (item: any, p: string, i: number) =>
          CommitRangeSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: ReleaseView): any {
    return {
      ...extraProperties(value, [
        "buildId",
        "changes",
        "checkPlans",
        "checks",
        "contributors",
        "digests",
        "error",
        "examples",
        "infraHash",
        "next",
        "notes",
        "pins",
        "release",
        "runtime",
        "runtimes",
        "signOff",
        "unreviewedCommits",
      ]),
      build_id: value.buildId,
      changes: value.changes.map((item: any) => CarriedChangeSerializer.serialize(item)),
      check_plans: value.checkPlans.map((item: any) =>
        CheckPlanSerializer.serialize(item)
      ),
      checks: value.checks.map((item: any) => GeneratedFileSerializer.serialize(item)),
      contributors: value.contributors,
      digests: value.digests,
      error: value.error,
      examples: value.examples,
      infra_hash: value.infraHash,
      next: YggNextActionSerializer.serialize(value.next),
      notes:
        value.notes != null ? ReleaseNotesSerializer.serialize(value.notes) : value.notes,
      pins: value.pins.map((item: any) => PinLedgerRowSerializer.serialize(item)),
      release: ReleaseSummarySerializer.serialize(value.release),
      runtime:
        value.runtime != null
          ? RuntimeSerializer.serialize(value.runtime)
          : value.runtime,
      runtimes:
        value.runtimes != null
          ? Object.fromEntries(
              Object.entries(value.runtimes).map(([key, entry]) => [
                key,
                RuntimeSerializer.serialize(entry),
              ])
            )
          : undefined,
      sign_off:
        value.signOff != null
          ? SignOffViewSerializer.serialize(value.signOff)
          : value.signOff,
      unreviewed_commits: value.unreviewedCommits.map((item: any) =>
        CommitRangeSerializer.serialize(item)
      ),
    };
  },
};
