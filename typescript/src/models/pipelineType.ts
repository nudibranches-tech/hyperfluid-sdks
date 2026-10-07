// this file is @generated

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
} as const;
export type PipelineType =
  | (typeof PipelineType)[keyof typeof PipelineType]
  | (string & {});

/** Converts `PipelineType` values from (`parse`) and to (`serialize`) their JSON form. */
export const PipelineTypeSerializer = {
  parse(json: any): PipelineType {
    return json;
  },

  serialize(value: PipelineType): any {
    return value;
  },
};
