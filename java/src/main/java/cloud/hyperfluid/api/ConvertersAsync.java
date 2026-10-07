// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.FileImportResult;
import cloud.hyperfluid.models.FilePreview;

import java.util.concurrent.CompletableFuture;

/**
 * The {@code converters} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class ConvertersAsync {
    private final Converters sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public ConvertersAsync(Converters sync) {
        this.sync = sync;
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
     * Preview how a file would import
     *
     * <p>Reads the file without writing anything: its format, its sheets, the header row detected
     * on each, the columns and types a table would get, and the first rows. Send <code>sheet</code>
     * + <code>header_row</code> to see the effect of another header row.
     *
     * @param body the request body
     * @return the response body, once received
     */
    public CompletableFuture<FilePreview> filePreview(final Converters.FilePreviewBody body) {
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
     * @return the response body, once received
     */
    public CompletableFuture<FilePreview> filePreview(
            final Converters.FilePreviewBody body, final RequestOptions requestOptions) {
        return sync.exchangeFilePreview(body, requestOptions).sendAsync();
    }

    /**
     * Import a CSV file or a spreadsheet into an Iceberg table
     *
     * <p>The table is created — with column types inferred from a workbook's cells, or all <code>
     * VARCHAR</code> for a CSV — or appended to if it exists, each column cast to the type the
     * table already has. Either all rows land or none do.
     *
     * @param body the request body
     * @return the response body, once received
     */
    public CompletableFuture<FileImportResult> fileToTable(final Converters.FileToTableBody body) {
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
     * @return the response body, once received
     */
    public CompletableFuture<FileImportResult> fileToTable(
            final Converters.FileToTableBody body, final RequestOptions requestOptions) {
        return sync.exchangeFileToTable(body, requestOptions).sendAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FilePreview>> filePreview(
                final Converters.FilePreviewBody body) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FilePreview>> filePreview(
                final Converters.FilePreviewBody body, final RequestOptions requestOptions) {
            return sync.exchangeFilePreview(body, requestOptions).sendRawAsync();
        }

        /**
         * Import a CSV file or a spreadsheet into an Iceberg table
         *
         * <p>The table is created — with column types inferred from a workbook's cells, or all
         * <code>VARCHAR</code> for a CSV — or appended to if it exists, each column cast to the
         * type the table already has. Either all rows land or none do.
         *
         * @param body the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FileImportResult>> fileToTable(
                final Converters.FileToTableBody body) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FileImportResult>> fileToTable(
                final Converters.FileToTableBody body, final RequestOptions requestOptions) {
            return sync.exchangeFileToTable(body, requestOptions).sendRawAsync();
        }
    }
}
