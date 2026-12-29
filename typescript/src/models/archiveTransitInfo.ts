// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodePath } from "../decode.js";
import {
  type TransitUnavailableReason,
  TransitUnavailableReasonSerializer,
} from "./transitUnavailableReason.js";
/**
 * Whether transfers of this bucket can use the environment's transit space,
 * and its windows. The transit bucket's name is not a
 * field: it is the platform's to pick.
 */
export interface ArchiveTransitInfo {
  available: boolean;
  /** The source bytes one export may read. */
  maxSourceBytes: number;
  /** The size of one transit upload. */
  maxUploadBytes: number;
  /** How long a completed transit export can be downloaded. */
  retentionHours: number;
  unavailableReason?: (TransitUnavailableReason | (string & {})) | null | undefined;
}

/** Converts `ArchiveTransitInfo` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArchiveTransitInfoSerializer = {
  parse(json: any, path = "$"): ArchiveTransitInfo {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "available",
        "max_source_bytes",
        "max_upload_bytes",
        "retention_hours",
        "unavailable_reason",
      ]),
      available: decodeBoolean(json["available"], path, "available"),
      maxSourceBytes: decodeInteger(json["max_source_bytes"], path, "max_source_bytes"),
      maxUploadBytes: decodeInteger(json["max_upload_bytes"], path, "max_upload_bytes"),
      retentionHours: decodeInteger(json["retention_hours"], path, "retention_hours"),
      unavailableReason:
        json["unavailable_reason"] != null
          ? TransitUnavailableReasonSerializer.parse(
              json["unavailable_reason"],
              decodePath(path, "unavailable_reason")
            )
          : json["unavailable_reason"],
    };
  },

  serialize(value: ArchiveTransitInfo): any {
    return {
      ...extraProperties(value, [
        "available",
        "maxSourceBytes",
        "maxUploadBytes",
        "retentionHours",
        "unavailableReason",
      ]),
      available: value.available,
      max_source_bytes: value.maxSourceBytes,
      max_upload_bytes: value.maxUploadBytes,
      retention_hours: value.retentionHours,
      unavailable_reason:
        value.unavailableReason != null
          ? TransitUnavailableReasonSerializer.serialize(value.unavailableReason)
          : value.unavailableReason,
    };
  },
};
