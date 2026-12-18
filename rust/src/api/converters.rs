// this file is @generated
#![allow(clippy::doc_markdown, clippy::default_trait_access)]

#[allow(unused_imports, clippy::wildcard_imports)]
use crate::{error::Result, models::*, Configuration};

/// Multipart form fields of [`Converters::file_preview`]. File readers are
/// streamed and are not retried.
#[derive(Debug)]
pub struct ConvertersFilePreviewBody {
    /// The Iceberg data container the file is meant for. Previewing takes
    /// the same permission as importing.
    pub data_container_id: uuid::Uuid,
    /// The file: CSV, or an `.xlsx`, `.xlsm`, `.xlsb`, `.xls` or `.ods`
    /// workbook.
    pub file: crate::api::Upload,
    /// Workbook only: the 1-based header row of `sheet`. Detected when
    /// omitted — and always detected for the other sheets.
    pub header_row: Option<i32>,
    /// CSV only: the delimiter. Guessed when omitted.
    pub separator: Option<String>,
    /// Workbook only: the sheet `header_row` applies to. Defaults to the
    /// first worksheet.
    pub sheet: Option<String>,
}

/// Multipart form fields of [`Converters::file_to_table`]. File readers are
/// streamed and are not retried.
#[derive(Debug)]
pub struct ConvertersFileToTableBody {
    /// The Iceberg data container (catalog) holding the target schema.
    pub data_container_id: uuid::Uuid,
    /// The file: CSV, or an `.xlsx`, `.xlsm`, `.xlsb`, `.xls` or `.ods`
    /// workbook. The format is told from the content, not the name.
    pub file: crate::api::Upload,
    /// Workbook only: the 1-based row number of the header, as the
    /// spreadsheet shows it. Detected when omitted.
    pub header_row: Option<i32>,
    /// The target schema.
    pub schema_name: String,
    /// CSV only: the delimiter (a single character, or `\t`). Guessed from
    /// the content when omitted.
    pub separator: Option<String>,
    /// Workbook only: the sheet to import. Defaults to the first worksheet.
    pub sheet: Option<String>,
    /// The target table: created if it does not exist, appended to if it
    /// does. Defaults to a name derived from the file name.
    pub table_name: Option<String>,
}

/// The converters API, from the client's
/// [`converters`](crate::api::Hyperfluid::converters).
#[derive(Clone)]
pub struct Converters {
    cfg: std::sync::Arc<Configuration>,
    options: crate::api::RequestOptions,
}

impl std::fmt::Debug for Converters {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("Converters")
            .field("options", &self.options)
            .finish_non_exhaustive()
    }
}

impl Converters {
    pub(super) fn new(cfg: std::sync::Arc<Configuration>) -> Self {
        Self {
            cfg,
            options: crate::api::RequestOptions::default(),
        }
    }

    /// Applies `options` (headers, timeout, retries, idempotency key) to the calls made
    /// through the returned value.
    #[must_use]
    pub fn with_options(mut self, options: crate::api::RequestOptions) -> Self {
        self.options = options;
        self
    }

    /// Preview how a file would import
    ///
    /// Reads the file without writing anything: its format, its sheets, the
    /// header row detected on each, the columns and types a table would get,
    /// and the first rows. Send `sheet` + `header_row` to see the effect of
    /// another header row.
    ///
    /// `POST /api/v1/converters/file-preview`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 413).
    pub fn file_preview(
        &self,
        body: ConvertersFilePreviewBody,
    ) -> crate::api::Call<crate::models::FilePreview> {
        let make_form = |body: ConvertersFilePreviewBody| -> Result<crate::api::upload::Multipart> {
            let mut form = crate::api::upload::Multipart::new();
            form = form.field("data_container_id", body.data_container_id)?;
            form = form.file("file", body.file)?;
            if let Some(value) = body.header_row {
                form = form.field("header_row", value)?;
            }
            if let Some(value) = body.separator {
                form = form.field("separator", value)?;
            }
            if let Some(value) = body.sheet {
                form = form.field("sheet", value)?;
            }
            Ok(form)
        };
        let form = make_form(body).map(Some);

        crate::request::Request::new(http::Method::POST, "/api/v1/converters/file-preview")
            .with_multipart_body(form)
            .with_options(&self.options)
            .json(&self.cfg)
    }

    /// Import a CSV file or a spreadsheet into an Iceberg table
    ///
    /// The table is created — with column types inferred from a workbook's
    /// cells, or all `VARCHAR` for a CSV — or appended to if it exists, each
    /// column cast to the type the table already has. Either all rows land or
    /// none do.
    ///
    /// `POST /api/v1/converters/file-to-table`.
    ///
    /// # Errors
    ///
    /// An API error's body is [`ApiErrorBody`](crate::models::ApiErrorBody) (400, 403, 404, 409, 413, 503, 504).
    pub fn file_to_table(
        &self,
        body: ConvertersFileToTableBody,
    ) -> crate::api::Call<crate::models::FileImportResult> {
        let make_form = |body: ConvertersFileToTableBody| -> Result<crate::api::upload::Multipart> {
            let mut form = crate::api::upload::Multipart::new();
            form = form.field("data_container_id", body.data_container_id)?;
            form = form.file("file", body.file)?;
            if let Some(value) = body.header_row {
                form = form.field("header_row", value)?;
            }
            form = form.field("schema_name", body.schema_name)?;
            if let Some(value) = body.separator {
                form = form.field("separator", value)?;
            }
            if let Some(value) = body.sheet {
                form = form.field("sheet", value)?;
            }
            if let Some(value) = body.table_name {
                form = form.field("table_name", value)?;
            }
            Ok(form)
        };
        let form = make_form(body).map(Some);

        crate::request::Request::new(http::Method::POST, "/api/v1/converters/file-to-table")
            .with_multipart_body(form)
            .with_options(&self.options)
            .json(&self.cfg)
    }
}
