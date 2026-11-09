// this file is @generated
import { decodeString } from "../decode.js";

export const PipelineType = {
  Markitdown: "Markitdown",
  HephaistosPdfeed: "HephaistosPdfeed",
  Labelizer: "Labelizer",
  FileRouter: "FileRouter",
  Copy: "Copy",
  FileSorter: "FileSorter",
  PageSplitter: "PageSplitter",
  Omnifeed: "Omnifeed",
  ContextEnricher: "ContextEnricher",
  OpenData: "OpenData",
  GDriveConnector: "GDriveConnector",
  InboundEmail: "InboundEmail",
  SharePointConnector: "SharePointConnector",
  DecisionScan: "DecisionScan",
} as const;
export type PipelineType = (typeof PipelineType)[keyof typeof PipelineType];

/** Converts `PipelineType` values from (`parse`) and to (`serialize`) their JSON form. */
export const PipelineTypeSerializer = {
  parse(json: any, path = "$"): PipelineType {
    return decodeString(json, path) as PipelineType;
  },

  serialize(value: PipelineType | (string & {})): any {
    return value;
  },
};
