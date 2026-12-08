// this file is @generated

import {
  type FileImportResult,
  FileImportResultSerializer,
} from "../models/fileImportResult.js";
import { type FilePreview, FilePreviewSerializer } from "../models/filePreview.js";
import type { APIPromise } from "../apiPromise.js";
import {
  HyperfluidRequest,
  type HyperfluidRequestContext,
  type RequestOptions,
} from "../request.js";
import { MultipartBody, type Upload } from "../streaming.js";

/** Multipart form fields. */
export interface ConvertersFilePreviewBody {
  /**
   * The Iceberg data container the file is meant for. Previewing takes
   * the same permission as importing.
   */
  dataContainerId: string;
  /**
   * The file: CSV, or an `.xlsx`, `.xlsm`, `.xlsb`, `.xls` or `.ods`
   * workbook.
   */
  file: Upload;
  /**
   * Workbook only: the 1-based header row of `sheet`. Detected when
   * omitted — and always detected for the other sheets.
   */
  headerRow?: number | null | undefined;
  /** CSV only: the delimiter. Guessed when omitted. */
  separator?: string | null | undefined;
  /**
   * Workbook only: the sheet `header_row` applies to. Defaults to the
   * first worksheet.
   */
  sheet?: string | null | undefined;
}

/** Multipart form fields. */
export interface ConvertersFileToTableBody {
  /** The Iceberg data container (catalog) holding the target schema. */
  dataContainerId: string;
  /**
   * The file: CSV, or an `.xlsx`, `.xlsm`, `.xlsb`, `.xls` or `.ods`
   * workbook. The format is told from the content, not the name.
   */
  file: Upload;
  /**
   * Workbook only: the 1-based row number of the header, as the
   * spreadsheet shows it. Detected when omitted.
   */
  headerRow?: number | null | undefined;
  /** The target schema. */
  schemaName: string;
  /**
   * CSV only: the delimiter (a single character, or `\t`). Guessed from
   * the content when omitted.
   */
  separator?: string | null | undefined;
  /** Workbook only: the sheet to import. Defaults to the first worksheet. */
  sheet?: string | null | undefined;
  /**
   * The target table: created if it does not exist, appended to if it
   * does. Defaults to a name derived from the file name.
   */
  tableName?: string | null | undefined;
}

/**
 * The converters operations, reached through the client's `converters`, or on their own
 * from `createHyperfluidContext(options)`, which bundles no other API.
 */
export class Converters {
  public constructor(private readonly requestCtx: HyperfluidRequestContext) {}

  /**
   * Preview how a file would import
   *
   * Reads the file without writing anything: its format, its sheets, the
   * header row detected on each, the columns and types a table would get,
   * and the first rows. Send `sheet` + `header_row` to see the effect of
   * another header row.
   */
  public filePreview(
    body: ConvertersFilePreviewBody,
    requestOptions?: RequestOptions
  ): APIPromise<FilePreview> {
    const request = new HyperfluidRequest("POST", "/api/v1/converters/file-preview");

    const form = new MultipartBody();
    form.field("data_container_id", body.dataContainerId);
    form.file("file", body.file);
    if (body.headerRow !== undefined && body.headerRow !== null) {
      form.field("header_row", body.headerRow);
    }
    if (body.separator !== undefined && body.separator !== null) {
      form.field("separator", body.separator);
    }
    if (body.sheet !== undefined && body.sheet !== null) {
      form.field("sheet", body.sheet);
    }
    request.setMultipartBody(form);

    return request.send(this.requestCtx, FilePreviewSerializer.parse, requestOptions);
  }

  /**
   * Import a CSV file or a spreadsheet into an Iceberg table
   *
   * The table is created — with column types inferred from a workbook's
   * cells, or all `VARCHAR` for a CSV — or appended to if it exists, each
   * column cast to the type the table already has. Either all rows land or
   * none do.
   */
  public fileToTable(
    body: ConvertersFileToTableBody,
    requestOptions?: RequestOptions
  ): APIPromise<FileImportResult> {
    const request = new HyperfluidRequest("POST", "/api/v1/converters/file-to-table");

    const form = new MultipartBody();
    form.field("data_container_id", body.dataContainerId);
    form.file("file", body.file);
    if (body.headerRow !== undefined && body.headerRow !== null) {
      form.field("header_row", body.headerRow);
    }
    form.field("schema_name", body.schemaName);
    if (body.separator !== undefined && body.separator !== null) {
      form.field("separator", body.separator);
    }
    if (body.sheet !== undefined && body.sheet !== null) {
      form.field("sheet", body.sheet);
    }
    if (body.tableName !== undefined && body.tableName !== null) {
      form.field("table_name", body.tableName);
    }
    request.setMultipartBody(form);

    return request.send(
      this.requestCtx,
      FileImportResultSerializer.parse,
      requestOptions
    );
  }
}
