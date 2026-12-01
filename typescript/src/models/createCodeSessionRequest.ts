// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type CodeHandoffInput, CodeHandoffInputSerializer } from "./codeHandoffInput.js";
import {
  type CodePermissionModeDto,
  CodePermissionModeDtoSerializer,
} from "./codePermissionModeDto.js";
import {
  type CodeRepositoryInput,
  CodeRepositoryInputSerializer,
} from "./codeRepositoryInput.js";
import {
  type CodeVisibilityDto,
  CodeVisibilityDtoSerializer,
} from "./codeVisibilityDto.js";
import {
  type MessageAttachment,
  MessageAttachmentSerializer,
} from "./messageAttachment.js";

export interface CreateCodeSessionRequest {
  /** opencode agent (`build`, `plan`…). */
  agent?: string | null | undefined;
  attachments?: MessageAttachment[] | undefined;
  /** One of the model's `efforts`. */
  effort?: string | null | undefined;
  handoff?: CodeHandoffInput | null | undefined;
  /** `<provider>/<model>` from the models list. */
  model?: string | null | undefined;
  permissionMode?: CodePermissionModeDto | null | undefined;
  /** Sandbox profile name; absent = the built-in Default. */
  profile?: string | null | undefined;
  /**
   * The first prompt; it also names the session and its working branch.
   * Empty with `handoff`, which brings its own.
   */
  prompt?: string | undefined;
  /**
   * At most 10, on any hosts; empty = a scratch sandbox with an empty
   * workspace. The first is the primary one.
   */
  repositories?: CodeRepositoryInput[] | undefined;
  visibility?: CodeVisibilityDto | null | undefined;
}

/** Converts `CreateCodeSessionRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateCodeSessionRequestSerializer = {
  parse(json: any, path = "$"): CreateCodeSessionRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "agent",
        "attachments",
        "effort",
        "handoff",
        "model",
        "permission_mode",
        "profile",
        "prompt",
        "repositories",
        "visibility",
      ]),
      agent:
        json["agent"] != null
          ? decodeString(json["agent"], path, "agent")
          : json["agent"],
      attachments:
        json["attachments"] != null
          ? decodeList(
              json["attachments"],
              path,
              "attachments",
              (item: any, p: string, i: number) =>
                MessageAttachmentSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      effort:
        json["effort"] != null
          ? decodeString(json["effort"], path, "effort")
          : json["effort"],
      handoff:
        json["handoff"] != null
          ? CodeHandoffInputSerializer.parse(json["handoff"], decodePath(path, "handoff"))
          : json["handoff"],
      model:
        json["model"] != null
          ? decodeString(json["model"], path, "model")
          : json["model"],
      permissionMode:
        json["permission_mode"] != null
          ? CodePermissionModeDtoSerializer.parse(
              json["permission_mode"],
              decodePath(path, "permission_mode")
            )
          : json["permission_mode"],
      profile:
        json["profile"] != null
          ? decodeString(json["profile"], path, "profile")
          : json["profile"],
      prompt:
        json["prompt"] != null ? decodeString(json["prompt"], path, "prompt") : undefined,
      repositories:
        json["repositories"] != null
          ? decodeList(
              json["repositories"],
              path,
              "repositories",
              (item: any, p: string, i: number) =>
                CodeRepositoryInputSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      visibility:
        json["visibility"] != null
          ? CodeVisibilityDtoSerializer.parse(
              json["visibility"],
              decodePath(path, "visibility")
            )
          : json["visibility"],
    };
  },

  serialize(value: CreateCodeSessionRequest): any {
    return {
      ...extraProperties(value, [
        "agent",
        "attachments",
        "effort",
        "handoff",
        "model",
        "permissionMode",
        "profile",
        "prompt",
        "repositories",
        "visibility",
      ]),
      agent: value.agent,
      attachments:
        value.attachments != null
          ? value.attachments.map((item: any) =>
              MessageAttachmentSerializer.serialize(item)
            )
          : undefined,
      effort: value.effort,
      handoff:
        value.handoff != null
          ? CodeHandoffInputSerializer.serialize(value.handoff)
          : value.handoff,
      model: value.model,
      permission_mode:
        value.permissionMode != null
          ? CodePermissionModeDtoSerializer.serialize(value.permissionMode)
          : value.permissionMode,
      profile: value.profile,
      prompt: value.prompt,
      repositories:
        value.repositories != null
          ? value.repositories.map((item: any) =>
              CodeRepositoryInputSerializer.serialize(item)
            )
          : undefined,
      visibility:
        value.visibility != null
          ? CodeVisibilityDtoSerializer.serialize(value.visibility)
          : value.visibility,
    };
  },
};
