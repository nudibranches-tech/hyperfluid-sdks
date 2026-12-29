// this file is @generated

import { KafkaSchemasSchemasSubjects } from "./kafkaSchemasSchemasSubjects.js";
import type { HyperfluidRequestContext } from "../request.js";

/**
 * The kafka schemas schemas operations, reached through the client's `kafkaSchemas.schemas`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class KafkaSchemasSchemas {
  private _subjects?: KafkaSchemasSchemasSubjects;
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /** The subjects operations. */
  public get subjects(): KafkaSchemasSchemasSubjects {
    this._subjects ??= new KafkaSchemasSchemasSubjects(this.requestCtx);
    return this._subjects;
  }
}
