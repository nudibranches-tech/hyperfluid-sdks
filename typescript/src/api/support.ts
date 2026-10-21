// this file is @generated

import { SupportTickets } from "./supportTickets.js";
import type { HyperfluidRequestContext } from "../request.js";

/** The support operations, reached through the client's `support`. */
export class Support {
  private _tickets?: SupportTickets;
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The tickets operations. */
  public get tickets(): SupportTickets {
    this._tickets ??= new SupportTickets(this.requestCtx);
    return this._tickets;
  }
}
