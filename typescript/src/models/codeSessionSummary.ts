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
import { type CodeOwnerDto, CodeOwnerDtoSerializer } from "./codeOwnerDto.js";
import {
  type CodePermissionModeDto,
  CodePermissionModeDtoSerializer,
} from "./codePermissionModeDto.js";
import {
  type CodeRepositoryDto,
  CodeRepositoryDtoSerializer,
} from "./codeRepositoryDto.js";
import {
  type CodeSessionAccessDto,
  CodeSessionAccessDtoSerializer,
} from "./codeSessionAccessDto.js";
import {
  type CodeSessionActivityDto,
  CodeSessionActivityDtoSerializer,
} from "./codeSessionActivityDto.js";
import {
  type CodeSessionEnvironmentDto,
  CodeSessionEnvironmentDtoSerializer,
} from "./codeSessionEnvironmentDto.js";
import {
  type CodeSessionPhaseDto,
  CodeSessionPhaseDtoSerializer,
} from "./codeSessionPhaseDto.js";
import {
  type CodeSessionPurposeDto,
  CodeSessionPurposeDtoSerializer,
} from "./codeSessionPurposeDto.js";
import {
  type CodeTitleSourceDto,
  CodeTitleSourceDtoSerializer,
} from "./codeTitleSourceDto.js";
import {
  type CodeUnregisteredDto,
  CodeUnregisteredDtoSerializer,
} from "./codeUnregisteredDto.js";
import {
  type CodeVisibilityDto,
  CodeVisibilityDtoSerializer,
} from "./codeVisibilityDto.js";
/** One row of the sessions rail. */
export interface CodeSessionSummary {
  access: CodeSessionAccessDto;
  activity?: (CodeSessionActivityDto | (string & {})) | null | undefined;
  createdAt: Date;
  environment?: CodeSessionEnvironmentDto | null | undefined;
  /**
   * When the organization's retention rule deletes the session if nothing
   * happens in it; absent when sessions are kept.
   */
  expiresAt?: Date | null | undefined;
  /** The id of the session this one forks, while it is registered. */
  forkedFrom?: string | null | undefined;
  /**
   * The console id. For an `unregistered` session, the CR's uid: no
   * per-session route takes it.
   */
  id: string;
  /** The caller owns the session. */
  isOwner: boolean;
  /** Last prompt, answer or resume; the creation time before any. */
  lastActivityAt: Date;
  /** The CR name (`cs-…`). */
  name: string;
  owner: CodeOwnerDto;
  permissionMode: CodePermissionModeDto | (string & {});
  phase: CodeSessionPhaseDto | (string & {});
  /** Sandbox profile name; absent = the built-in Default. */
  profile?: string | null | undefined;
  purpose: CodeSessionPurposeDto | (string & {});
  /**
   * In the order of the spec; the first is the primary one. Empty = a
   * scratch sandbox.
   */
  repositories: CodeRepositoryDto[];
  /** The session was put to sleep (an idle sleep is `phase` only). */
  suspended: boolean;
  /**
   * Why it sleeps: `user`, `running_limit` (the owner started or woke
   * another one past their running-session cap), `owner_removed`, or
   * `idle` (its idle timer, `suspended` false).
   */
  suspendedReason?: string | null | undefined;
  /** The title, or the first line of the first prompt. */
  title: string;
  titleSource: CodeTitleSourceDto | (string & {});
  unregistered?: CodeUnregisteredDto | null | undefined;
  visibility: CodeVisibilityDto | (string & {});
}

/** Converts `CodeSessionSummary` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeSessionSummarySerializer = {
  parse(json: any, path = "$"): CodeSessionSummary {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "access",
        "activity",
        "created_at",
        "environment",
        "expires_at",
        "forked_from",
        "id",
        "is_owner",
        "last_activity_at",
        "name",
        "owner",
        "permission_mode",
        "phase",
        "profile",
        "purpose",
        "repositories",
        "suspended",
        "suspended_reason",
        "title",
        "title_source",
        "unregistered",
        "visibility",
      ]),
      access: CodeSessionAccessDtoSerializer.parse(
        json["access"],
        decodePath(path, "access")
      ),
      activity:
        json["activity"] != null
          ? CodeSessionActivityDtoSerializer.parse(
              json["activity"],
              decodePath(path, "activity")
            )
          : json["activity"],
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      environment:
        json["environment"] != null
          ? CodeSessionEnvironmentDtoSerializer.parse(
              json["environment"],
              decodePath(path, "environment")
            )
          : json["environment"],
      expiresAt:
        json["expires_at"] != null
          ? decodeDateTime(json["expires_at"], path, "expires_at")
          : json["expires_at"],
      forkedFrom:
        json["forked_from"] != null
          ? decodeString(json["forked_from"], path, "forked_from")
          : json["forked_from"],
      id: decodeString(json["id"], path, "id"),
      isOwner: decodeBoolean(json["is_owner"], path, "is_owner"),
      lastActivityAt: decodeDateTime(json["last_activity_at"], path, "last_activity_at"),
      name: decodeString(json["name"], path, "name"),
      owner: CodeOwnerDtoSerializer.parse(json["owner"], decodePath(path, "owner")),
      permissionMode: CodePermissionModeDtoSerializer.parse(
        json["permission_mode"],
        decodePath(path, "permission_mode")
      ),
      phase: CodeSessionPhaseDtoSerializer.parse(
        json["phase"],
        decodePath(path, "phase")
      ),
      profile:
        json["profile"] != null
          ? decodeString(json["profile"], path, "profile")
          : json["profile"],
      purpose: CodeSessionPurposeDtoSerializer.parse(
        json["purpose"],
        decodePath(path, "purpose")
      ),
      repositories: decodeList(
        json["repositories"],
        path,
        "repositories",
        (item: any, p: string, i: number) =>
          CodeRepositoryDtoSerializer.parse(item, decodePath(p, i))
      ),
      suspended: decodeBoolean(json["suspended"], path, "suspended"),
      suspendedReason:
        json["suspended_reason"] != null
          ? decodeString(json["suspended_reason"], path, "suspended_reason")
          : json["suspended_reason"],
      title: decodeString(json["title"], path, "title"),
      titleSource: CodeTitleSourceDtoSerializer.parse(
        json["title_source"],
        decodePath(path, "title_source")
      ),
      unregistered:
        json["unregistered"] != null
          ? CodeUnregisteredDtoSerializer.parse(
              json["unregistered"],
              decodePath(path, "unregistered")
            )
          : json["unregistered"],
      visibility: CodeVisibilityDtoSerializer.parse(
        json["visibility"],
        decodePath(path, "visibility")
      ),
    };
  },

  serialize(value: CodeSessionSummary): any {
    return {
      ...extraProperties(value, [
        "access",
        "activity",
        "createdAt",
        "environment",
        "expiresAt",
        "forkedFrom",
        "id",
        "isOwner",
        "lastActivityAt",
        "name",
        "owner",
        "permissionMode",
        "phase",
        "profile",
        "purpose",
        "repositories",
        "suspended",
        "suspendedReason",
        "title",
        "titleSource",
        "unregistered",
        "visibility",
      ]),
      access: CodeSessionAccessDtoSerializer.serialize(value.access),
      activity:
        value.activity != null
          ? CodeSessionActivityDtoSerializer.serialize(value.activity)
          : value.activity,
      created_at: value.createdAt,
      environment:
        value.environment != null
          ? CodeSessionEnvironmentDtoSerializer.serialize(value.environment)
          : value.environment,
      expires_at: value.expiresAt,
      forked_from: value.forkedFrom,
      id: value.id,
      is_owner: value.isOwner,
      last_activity_at: value.lastActivityAt,
      name: value.name,
      owner: CodeOwnerDtoSerializer.serialize(value.owner),
      permission_mode: CodePermissionModeDtoSerializer.serialize(value.permissionMode),
      phase: CodeSessionPhaseDtoSerializer.serialize(value.phase),
      profile: value.profile,
      purpose: CodeSessionPurposeDtoSerializer.serialize(value.purpose),
      repositories: value.repositories.map((item: any) =>
        CodeRepositoryDtoSerializer.serialize(item)
      ),
      suspended: value.suspended,
      suspended_reason: value.suspendedReason,
      title: value.title,
      title_source: CodeTitleSourceDtoSerializer.serialize(value.titleSource),
      unregistered:
        value.unregistered != null
          ? CodeUnregisteredDtoSerializer.serialize(value.unregistered)
          : value.unregistered,
      visibility: CodeVisibilityDtoSerializer.serialize(value.visibility),
    };
  },
};
