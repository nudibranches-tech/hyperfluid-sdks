// this file is @generated

import { ManagedPostgreSqLsHarbors } from "./managedPostgreSqLsHarbors.js";
import { ManagedPostgreSqLsManagedPostgresqls } from "./managedPostgreSqLsManagedPostgresqls.js";
import type { HyperfluidRequestContext } from "../request.js";

/** The managed postgre sq ls operations, reached through the client's `managedPostgreSqLs`. */
export class ManagedPostgreSqLs {
  private _harbors?: ManagedPostgreSqLsHarbors;
  private _managedPostgresqls?: ManagedPostgreSqLsManagedPostgresqls;
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The harbors operations. */
  public get harbors(): ManagedPostgreSqLsHarbors {
    this._harbors ??= new ManagedPostgreSqLsHarbors(this.requestCtx);
    return this._harbors;
  }

  /** The managed postgresqls operations. */
  public get managedPostgresqls(): ManagedPostgreSqLsManagedPostgresqls {
    this._managedPostgresqls ??= new ManagedPostgreSqLsManagedPostgresqls(
      this.requestCtx
    );
    return this._managedPostgresqls;
  }
}
