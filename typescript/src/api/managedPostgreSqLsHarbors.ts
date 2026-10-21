// this file is @generated

import { ManagedPostgreSqLsHarborsManagedPostgresqls } from "./managedPostgreSqLsHarborsManagedPostgresqls.js";
import type { HyperfluidRequestContext } from "../request.js";

/** The managed postgre sq ls harbors operations, reached through the client's `managedPostgreSqLs.harbors`. */
export class ManagedPostgreSqLsHarbors {
  private _managedPostgresqls?: ManagedPostgreSqLsHarborsManagedPostgresqls;
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The managed postgresqls operations. */
  public get managedPostgresqls(): ManagedPostgreSqLsHarborsManagedPostgresqls {
    this._managedPostgresqls ??= new ManagedPostgreSqLsHarborsManagedPostgresqls(
      this.requestCtx
    );
    return this._managedPostgresqls;
  }
}
