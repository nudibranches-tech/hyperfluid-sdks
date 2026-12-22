// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type LlmAsyncRetentionSource,
  LlmAsyncRetentionSourceSerializer,
} from "./llmAsyncRetentionSource.js";
/**
 * The retention of deferred content for one organization: what applies, where it comes from,
 * and the bounds a new value must stay within.
 */
export interface LlmAsyncRetentionView {
  /** Whether the plane runs on this platform: off, the rule cannot be set. */
  available: boolean;
  /**
   * What applies without the organization's value: the platform default, else the built-in
   * value.
   */
  defaultHours: number;
  /**
   * Hours the content of a batch or an async request is kept after it ends, for jobs that end
   * from now on.
   */
  hours: number;
  maxHours: number;
  minHours: number;
  /** The organization's own value, when it set one. */
  organizationHours?: number | null | undefined;
  source: LlmAsyncRetentionSource | (string & {});
  /** When the organization's value was last set. */
  updatedAt?: Date | null | undefined;
  /** Who set the organization's value (an email, or a service account's client id). */
  updatedBy?: string | null | undefined;
}

/** Converts `LlmAsyncRetentionView` values from (`parse`) and to (`serialize`) their JSON form. */
export const LlmAsyncRetentionViewSerializer = {
  parse(json: any, path = "$"): LlmAsyncRetentionView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "available",
        "default_hours",
        "hours",
        "max_hours",
        "min_hours",
        "organization_hours",
        "source",
        "updated_at",
        "updated_by",
      ]),
      available: decodeBoolean(json["available"], path, "available"),
      defaultHours: decodeInteger(json["default_hours"], path, "default_hours"),
      hours: decodeInteger(json["hours"], path, "hours"),
      maxHours: decodeInteger(json["max_hours"], path, "max_hours"),
      minHours: decodeInteger(json["min_hours"], path, "min_hours"),
      organizationHours:
        json["organization_hours"] != null
          ? decodeInteger(json["organization_hours"], path, "organization_hours")
          : json["organization_hours"],
      source: LlmAsyncRetentionSourceSerializer.parse(
        json["source"],
        decodePath(path, "source")
      ),
      updatedAt:
        json["updated_at"] != null
          ? decodeDateTime(json["updated_at"], path, "updated_at")
          : json["updated_at"],
      updatedBy:
        json["updated_by"] != null
          ? decodeString(json["updated_by"], path, "updated_by")
          : json["updated_by"],
    };
  },

  serialize(value: LlmAsyncRetentionView): any {
    return {
      ...extraProperties(value, [
        "available",
        "defaultHours",
        "hours",
        "maxHours",
        "minHours",
        "organizationHours",
        "source",
        "updatedAt",
        "updatedBy",
      ]),
      available: value.available,
      default_hours: value.defaultHours,
      hours: value.hours,
      max_hours: value.maxHours,
      min_hours: value.minHours,
      organization_hours: value.organizationHours,
      source: LlmAsyncRetentionSourceSerializer.serialize(value.source),
      updated_at: value.updatedAt,
      updated_by: value.updatedBy,
    };
  },
};
