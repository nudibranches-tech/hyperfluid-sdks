// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type NextflowScmPlatform,
  NextflowScmPlatformSerializer,
} from "./nextflowScmPlatform.js";
/** Private Git provider the head pulls pipelines from (ADR-0050 §7). */
export interface NextflowScmRequest {
  platform: NextflowScmPlatform;
  /**
   * Base URL of a self-hosted server. `None` means the platform's public
   * service.
   */
  server?: string | null | undefined;
  /** Name of a plaintext secret-manager entry holding the access token. */
  tokenSecret: string;
  user?: string | null | undefined;
}

/** Converts `NextflowScmRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const NextflowScmRequestSerializer = {
  parse(json: any, path = "$"): NextflowScmRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["platform", "server", "token_secret", "user"]),
      platform: NextflowScmPlatformSerializer.parse(
        json["platform"],
        decodePath(path, "platform")
      ),
      server:
        json["server"] != null
          ? decodeString(json["server"], path, "server")
          : json["server"],
      tokenSecret: decodeString(json["token_secret"], path, "token_secret"),
      user:
        json["user"] != null ? decodeString(json["user"], path, "user") : json["user"],
    };
  },

  serialize(value: NextflowScmRequest): any {
    return {
      ...extraProperties(value, ["platform", "server", "tokenSecret", "user"]),
      platform: NextflowScmPlatformSerializer.serialize(value.platform),
      server: value.server,
      token_secret: value.tokenSecret,
      user: value.user,
    };
  },
};
