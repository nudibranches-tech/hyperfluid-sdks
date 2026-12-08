// this file is @generated

import { SupportTickets } from "./supportTickets.js";
import type { HyperfluidRequestContext } from "../request.js";

/**
 * The support operations, reached through the client's `support`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class Support {
  private _tickets?: SupportTickets;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The tickets operations. */
  public get tickets(): SupportTickets {
    this._tickets ??= new SupportTickets(this.requestCtx);
    return this._tickets;
  }
}
