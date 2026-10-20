// this file is @generated

import { ContainerAppsGitSourceHarborsContainerApps } from "./containerAppsGitSourceHarborsContainerApps.js";
import type { HyperfluidRequestContext } from "../request.js";

/** The container apps git source harbors operations, reached through the client's `containerAppsGitSource.harbors`. */
export class ContainerAppsGitSourceHarbors {
  private _containerApps?: ContainerAppsGitSourceHarborsContainerApps;
  /** @internal */
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The container apps operations. */
  public get containerApps(): ContainerAppsGitSourceHarborsContainerApps {
    this._containerApps ??= new ContainerAppsGitSourceHarborsContainerApps(
      this.requestCtx
    );
    return this._containerApps;
  }
}
