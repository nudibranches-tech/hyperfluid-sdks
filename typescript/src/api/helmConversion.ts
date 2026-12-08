// this file is @generated

import { HelmConversionRepositories } from "./helmConversionRepositories.js";
import { HelmConversionRuns } from "./helmConversionRuns.js";
import { HelmConversionSettings } from "./helmConversionSettings.js";
import type { HyperfluidRequestContext } from "../request.js";

/**
 * The helm conversion operations, reached through the client's `helmConversion`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class HelmConversion {
  private _repositories?: HelmConversionRepositories;
  private _runs?: HelmConversionRuns;
  private _settings?: HelmConversionSettings;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The repositories operations. */
  public get repositories(): HelmConversionRepositories {
    this._repositories ??= new HelmConversionRepositories(this.requestCtx);
    return this._repositories;
  }

  /** The runs operations. */
  public get runs(): HelmConversionRuns {
    this._runs ??= new HelmConversionRuns(this.requestCtx);
    return this._runs;
  }

  /** The settings operations. */
  public get settings(): HelmConversionSettings {
    this._settings ??= new HelmConversionSettings(this.requestCtx);
    return this._settings;
  }
}
