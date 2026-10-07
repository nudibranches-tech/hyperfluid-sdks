// this file is @generated
import { extraProperties } from "../json.js";
import {
  type PipelineDetailField,
  PipelineDetailFieldSerializer,
} from "./pipelineDetailField.js";
/**
 * One section of a pipeline's configuration — its connections, or one step.
 *
 * Grouped rather than flat because the flat form had to carry the structure in
 * every label ("Labelize · Api key"), repeating the step name down the panel
 * and leaving the reader to spot where one step ended and the next began.
 */
export interface PipelineDetailGroup {
  /** What the step does, where the spec says so. */
  description?: string | null | undefined;
  fields: PipelineDetailField[];
  /**
   * The executor step type this section describes, e.g.
   * `hyperfluid.builtins.labelize`. Passed through rather than translated:
   * naming and iconography for a step belong to the console, which owns the
   * graph vocabulary the reader has just seen above. Absent for the
   * connections section, and for a step whose spec omits its type.
   */
  stepType?: string | null | undefined;
  /** The step's name, or the heading for the pipeline's connections. */
  title: string;
}

/** Converts `PipelineDetailGroup` values from (`parse`) and to (`serialize`) their JSON form. */
export const PipelineDetailGroupSerializer = {
  parse(json: any): PipelineDetailGroup {
    return {
      ...extraProperties(json, ["description", "fields", "step_type", "title"]),
      description: json["description"],
      fields: json["fields"].map((item: any) =>
        PipelineDetailFieldSerializer.parse(item)
      ),
      stepType: json["step_type"],
      title: json["title"],
    };
  },

  serialize(value: PipelineDetailGroup): any {
    return {
      ...extraProperties(value, ["description", "fields", "stepType", "title"]),
      description: value.description,
      fields: value.fields.map((item: any) =>
        PipelineDetailFieldSerializer.serialize(item)
      ),
      step_type: value.stepType,
      title: value.title,
    };
  },
};
