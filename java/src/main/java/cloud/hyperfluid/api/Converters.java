// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.FileImportResult;
import cloud.hyperfluid.models.FilePreview;
import cloud.hyperfluid.streaming.Multipart;
import cloud.hyperfluid.streaming.Upload;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * The {@code converters} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Converters {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Converters(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();
    }

    /**
     * The same operations, returning the status and headers along with the body.
     *
     * @return the operations
     */
    public WithRawResponse withRawResponse() {
        return withRawResponse;
    }

    /**
     * Multipart form fields of {@link #filePreview}, immutable: build them with {@link #builder()}.
     */
    public static final class FilePreviewBody {
        private final UUID dataContainerId;
        private final Upload file;
        private final Integer headerRow;
        private final String separator;
        private final String sheet;

        private FilePreviewBody(Builder builder) {
            this.dataContainerId = builder.dataContainerId;
            this.file = builder.file;
            this.headerRow = builder.headerRow;
            this.separator = builder.separator;
            this.sheet = builder.sheet;
        }

        /**
         * A builder of the form.
         *
         * @return a new builder
         */
        public static Builder builder() {
            return new Builder();
        }

        /**
         * The Iceberg data container the file is meant for. Previewing takes the same permission as
         * importing.
         *
         * @return the value
         */
        public UUID dataContainerId() {
            return dataContainerId;
        }

        /**
         * The file: CSV, or an <code>.xlsx</code>, <code>.xlsm</code>, <code>.xlsb</code>, <code>
         * .xls</code> or <code>.ods</code> workbook.
         *
         * @return the value
         */
        public Upload file() {
            return file;
        }

        /**
         * Workbook only: the 1-based header row of <code>sheet</code>. Detected when omitted — and
         * always detected for the other sheets.
         *
         * @return the value, empty when unset
         */
        public Optional<Integer> headerRow() {
            return Optional.ofNullable(headerRow);
        }

        /**
         * CSV only: the delimiter. Guessed when omitted.
         *
         * @return the value, empty when unset
         */
        public Optional<String> separator() {
            return Optional.ofNullable(separator);
        }

        /**
         * Workbook only: the sheet <code>header_row</code> applies to. Defaults to the first
         * worksheet.
         *
         * @return the value, empty when unset
         */
        public Optional<String> sheet() {
            return Optional.ofNullable(sheet);
        }

        /** Builds {@link FilePreviewBody}. */
        public static final class Builder {
            private UUID dataContainerId;
            private Upload file;
            private Integer headerRow;
            private String separator;
            private String sheet;

            private Builder() {}

            /**
             * The Iceberg data container the file is meant for. Previewing takes the same
             * permission as importing.
             *
             * @param dataContainerId the value
             * @return this builder
             */
            public Builder dataContainerId(UUID dataContainerId) {
                this.dataContainerId = dataContainerId;
                return this;
            }

            /**
             * The file: CSV, or an <code>.xlsx</code>, <code>.xlsm</code>, <code>.xlsb</code>,
             * <code>.xls</code> or <code>.ods</code> workbook.
             *
             * @param file the value
             * @return this builder
             */
            public Builder file(Upload file) {
                this.file = file;
                return this;
            }

            /**
             * Workbook only: the 1-based header row of <code>sheet</code>. Detected when omitted —
             * and always detected for the other sheets.
             *
             * @param headerRow the value
             * @return this builder
             */
            public Builder headerRow(Integer headerRow) {
                this.headerRow = headerRow;
                return this;
            }

            /**
             * CSV only: the delimiter. Guessed when omitted.
             *
             * @param separator the value
             * @return this builder
             */
            public Builder separator(String separator) {
                this.separator = separator;
                return this;
            }

            /**
             * Workbook only: the sheet <code>header_row</code> applies to. Defaults to the first
             * worksheet.
             *
             * @param sheet the value
             * @return this builder
             */
            public Builder sheet(String sheet) {
                this.sheet = sheet;
                return this;
            }

            /**
             * The form.
             *
             * @return the immutable form
             * @throws IllegalStateException when a required field is not set
             */
            public FilePreviewBody build() {
                Utils.checkRequired(dataContainerId, "data_container_id");
                Utils.checkRequired(file, "file");
                return new FilePreviewBody(this);
            }
        }
    }

    /**
     * Multipart form fields of {@link #fileToTable}, immutable: build them with {@link #builder()}.
     */
    public static final class FileToTableBody {
        private final UUID dataContainerId;
        private final Upload file;
        private final Integer headerRow;
        private final String schemaName;
        private final String separator;
        private final String sheet;
        private final String tableName;

        private FileToTableBody(Builder builder) {
            this.dataContainerId = builder.dataContainerId;
            this.file = builder.file;
            this.headerRow = builder.headerRow;
            this.schemaName = builder.schemaName;
            this.separator = builder.separator;
            this.sheet = builder.sheet;
            this.tableName = builder.tableName;
        }

        /**
         * A builder of the form.
         *
         * @return a new builder
         */
        public static Builder builder() {
            return new Builder();
        }

        /**
         * The Iceberg data container (catalog) holding the target schema.
         *
         * @return the value
         */
        public UUID dataContainerId() {
            return dataContainerId;
        }

        /**
         * The file: CSV, or an <code>.xlsx</code>, <code>.xlsm</code>, <code>.xlsb</code>, <code>
         * .xls</code> or <code>.ods</code> workbook. The format is told from the content, not the
         * name.
         *
         * @return the value
         */
        public Upload file() {
            return file;
        }

        /**
         * Workbook only: the 1-based row number of the header, as the spreadsheet shows it.
         * Detected when omitted.
         *
         * @return the value, empty when unset
         */
        public Optional<Integer> headerRow() {
            return Optional.ofNullable(headerRow);
        }

        /**
         * The target schema.
         *
         * @return the value
         */
        public String schemaName() {
            return schemaName;
        }

        /**
         * CSV only: the delimiter (a single character, or <code>&#92;t</code>). Guessed from the
         * content when omitted.
         *
         * @return the value, empty when unset
         */
        public Optional<String> separator() {
            return Optional.ofNullable(separator);
        }

        /**
         * Workbook only: the sheet to import. Defaults to the first worksheet.
         *
         * @return the value, empty when unset
         */
        public Optional<String> sheet() {
            return Optional.ofNullable(sheet);
        }

        /**
         * The target table: created if it does not exist, appended to if it does. Defaults to a
         * name derived from the file name.
         *
         * @return the value, empty when unset
         */
        public Optional<String> tableName() {
            return Optional.ofNullable(tableName);
        }

        /** Builds {@link FileToTableBody}. */
        public static final class Builder {
            private UUID dataContainerId;
            private Upload file;
            private Integer headerRow;
            private String schemaName;
            private String separator;
            private String sheet;
            private String tableName;

            private Builder() {}

            /**
             * The Iceberg data container (catalog) holding the target schema.
             *
             * @param dataContainerId the value
             * @return this builder
             */
            public Builder dataContainerId(UUID dataContainerId) {
                this.dataContainerId = dataContainerId;
                return this;
            }

            /**
             * The file: CSV, or an <code>.xlsx</code>, <code>.xlsm</code>, <code>.xlsb</code>,
             * <code>.xls</code> or <code>.ods</code> workbook. The format is told from the content,
             * not the name.
             *
             * @param file the value
             * @return this builder
             */
            public Builder file(Upload file) {
                this.file = file;
                return this;
            }

            /**
             * Workbook only: the 1-based row number of the header, as the spreadsheet shows it.
             * Detected when omitted.
             *
             * @param headerRow the value
             * @return this builder
             */
            public Builder headerRow(Integer headerRow) {
                this.headerRow = headerRow;
                return this;
            }

            /**
             * The target schema.
             *
             * @param schemaName the value
             * @return this builder
             */
            public Builder schemaName(String schemaName) {
                this.schemaName = schemaName;
                return this;
            }

            /**
             * CSV only: the delimiter (a single character, or <code>&#92;t</code>). Guessed from
             * the content when omitted.
             *
             * @param separator the value
             * @return this builder
             */
            public Builder separator(String separator) {
                this.separator = separator;
                return this;
            }

            /**
             * Workbook only: the sheet to import. Defaults to the first worksheet.
             *
             * @param sheet the value
             * @return this builder
             */
            public Builder sheet(String sheet) {
                this.sheet = sheet;
                return this;
            }

            /**
             * The target table: created if it does not exist, appended to if it does. Defaults to a
             * name derived from the file name.
             *
             * @param tableName the value
             * @return this builder
             */
            public Builder tableName(String tableName) {
                this.tableName = tableName;
                return this;
            }

            /**
             * The form.
             *
             * @return the immutable form
             * @throws IllegalStateException when a required field is not set
             */
            public FileToTableBody build() {
                Utils.checkRequired(dataContainerId, "data_container_id");
                Utils.checkRequired(file, "file");
                Utils.checkRequired(schemaName, "schema_name");
                return new FileToTableBody(this);
            }
        }
    }

    /**
     * Preview how a file would import
     *
     * <p>Reads the file without writing anything: its format, its sheets, the header row detected
     * on each, the columns and types a table would get, and the first rows. Send <code>sheet</code>
     * + <code>header_row</code> to see the effect of another header row.
     *
     * @param body the request body
     * @return the response body
     */
    public FilePreview filePreview(final Converters.FilePreviewBody body) {
        return filePreview(body, RequestOptions.none());
    }

    /**
     * Preview how a file would import
     *
     * <p>Reads the file without writing anything: its format, its sheets, the header row detected
     * on each, the columns and types a table would get, and the first rows. Send <code>sheet</code>
     * + <code>header_row</code> to see the effect of another header row.
     *
     * @param body the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public FilePreview filePreview(
            final Converters.FilePreviewBody body, final RequestOptions requestOptions) {
        return exchangeFilePreview(body, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<FilePreview> exchangeFilePreview(
            final Converters.FilePreviewBody body, final RequestOptions requestOptions) {
        Objects.requireNonNull(body, "body");
        HttpUrl url =
                client.newUrlBuilder().addPathSegments("api/v1/converters/file-preview").build();
        return client.call("POST", url)
                .body(
                        new Multipart()
                                .field("data_container_id", body.dataContainerId())
                                .file("file", body.file())
                                .field("header_row", body.headerRow().orElse(null))
                                .field("separator", body.separator().orElse(null))
                                .field("sheet", body.sheet().orElse(null))
                                .build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "413")
                .options(requestOptions)
                .returning(FilePreview.class);
    }

    /**
     * Import a CSV file or a spreadsheet into an Iceberg table
     *
     * <p>The table is created — with column types inferred from a workbook's cells, or all <code>
     * VARCHAR</code> for a CSV — or appended to if it exists, each column cast to the type the
     * table already has. Either all rows land or none do.
     *
     * @param body the request body
     * @return the response body
     */
    public FileImportResult fileToTable(final Converters.FileToTableBody body) {
        return fileToTable(body, RequestOptions.none());
    }

    /**
     * Import a CSV file or a spreadsheet into an Iceberg table
     *
     * <p>The table is created — with column types inferred from a workbook's cells, or all <code>
     * VARCHAR</code> for a CSV — or appended to if it exists, each column cast to the type the
     * table already has. Either all rows land or none do.
     *
     * @param body the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public FileImportResult fileToTable(
            final Converters.FileToTableBody body, final RequestOptions requestOptions) {
        return exchangeFileToTable(body, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<FileImportResult> exchangeFileToTable(
            final Converters.FileToTableBody body, final RequestOptions requestOptions) {
        Objects.requireNonNull(body, "body");
        HttpUrl url =
                client.newUrlBuilder().addPathSegments("api/v1/converters/file-to-table").build();
        return client.call("POST", url)
                .body(
                        new Multipart()
                                .field("data_container_id", body.dataContainerId())
                                .file("file", body.file())
                                .field("header_row", body.headerRow().orElse(null))
                                .field("schema_name", body.schemaName())
                                .field("separator", body.separator().orElse(null))
                                .field("sheet", body.sheet().orElse(null))
                                .field("table_name", body.tableName().orElse(null))
                                .build())
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "413",
                        "503",
                        "504")
                .options(requestOptions)
                .returning(FileImportResult.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Preview how a file would import
         *
         * <p>Reads the file without writing anything: its format, its sheets, the header row
         * detected on each, the columns and types a table would get, and the first rows. Send
         * <code>sheet</code> + <code>header_row</code> to see the effect of another header row.
         *
         * @param body the request body
         * @return the status, headers and body
         */
        public ApiResponse<FilePreview> filePreview(final Converters.FilePreviewBody body) {
            return filePreview(body, RequestOptions.none());
        }

        /**
         * Preview how a file would import
         *
         * <p>Reads the file without writing anything: its format, its sheets, the header row
         * detected on each, the columns and types a table would get, and the first rows. Send
         * <code>sheet</code> + <code>header_row</code> to see the effect of another header row.
         *
         * @param body the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<FilePreview> filePreview(
                final Converters.FilePreviewBody body, final RequestOptions requestOptions) {
            return Converters.this.exchangeFilePreview(body, requestOptions).sendRaw();
        }

        /**
         * Import a CSV file or a spreadsheet into an Iceberg table
         *
         * <p>The table is created — with column types inferred from a workbook's cells, or all
         * <code>VARCHAR</code> for a CSV — or appended to if it exists, each column cast to the
         * type the table already has. Either all rows land or none do.
         *
         * @param body the request body
         * @return the status, headers and body
         */
        public ApiResponse<FileImportResult> fileToTable(final Converters.FileToTableBody body) {
            return fileToTable(body, RequestOptions.none());
        }

        /**
         * Import a CSV file or a spreadsheet into an Iceberg table
         *
         * <p>The table is created — with column types inferred from a workbook's cells, or all
         * <code>VARCHAR</code> for a CSV — or appended to if it exists, each column cast to the
         * type the table already has. Either all rows land or none do.
         *
         * @param body the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<FileImportResult> fileToTable(
                final Converters.FileToTableBody body, final RequestOptions requestOptions) {
            return Converters.this.exchangeFileToTable(body, requestOptions).sendRaw();
        }
    }
}
