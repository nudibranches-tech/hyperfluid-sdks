// this file is @generated

import { OrgsDataDocks } from "./orgsDataDocks.js";
import type { HyperfluidRequestContext } from "../request.js";

/** The orgs operations, reached through the client's `orgs`. */
export class Orgs {
  private _dataDocks?: OrgsDataDocks;
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The data docks operations. */
  public get dataDocks(): OrgsDataDocks {
    this._dataDocks ??= new OrgsDataDocks(this.requestCtx);
    return this._dataDocks;
  }
}
