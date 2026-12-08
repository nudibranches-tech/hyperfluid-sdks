// this file is @generated

import { CodeProfiles } from "./codeProfiles.js";
import { CodeSessions } from "./codeSessions.js";
import type { HyperfluidRequestContext } from "../request.js";

/**
 * The code operations, reached through the client's `code`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class Code {
  private _profiles?: CodeProfiles;
  private _sessions?: CodeSessions;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The profiles operations. */
  public get profiles(): CodeProfiles {
    this._profiles ??= new CodeProfiles(this.requestCtx);
    return this._profiles;
  }

  /** The sessions operations. */
  public get sessions(): CodeSessions {
    this._sessions ??= new CodeSessions(this.requestCtx);
    return this._sessions;
  }
}
