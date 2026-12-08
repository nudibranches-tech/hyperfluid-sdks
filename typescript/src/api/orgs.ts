// this file is @generated

import { OrgsDataDocks } from "./orgsDataDocks.js";
import type { HyperfluidRequestContext } from "../request.js";

/**
 * The orgs operations, reached through the client's `orgs`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class Orgs {
  private _dataDocks?: OrgsDataDocks;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The data docks operations. */
  public get dataDocks(): OrgsDataDocks {
    this._dataDocks ??= new OrgsDataDocks(this.requestCtx);
    return this._dataDocks;
  }
}
