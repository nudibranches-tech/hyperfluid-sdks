// this file is @generated

import { ManagedPostgreSqLsHarborsManagedPostgresqls } from "./managedPostgreSqLsHarborsManagedPostgresqls.js";
import type { HyperfluidRequestContext } from "../request.js";

/**
 * The managed postgre sq ls harbors operations, reached through the client's `managedPostgreSqLs.harbors`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class ManagedPostgreSqLsHarbors {
  private _managedPostgresqls?: ManagedPostgreSqLsHarborsManagedPostgresqls;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The managed postgresqls operations. */
  public get managedPostgresqls(): ManagedPostgreSqLsHarborsManagedPostgresqls {
    this._managedPostgresqls ??= new ManagedPostgreSqLsHarborsManagedPostgresqls(
      this.requestCtx
    );
    return this._managedPostgresqls;
  }
}
