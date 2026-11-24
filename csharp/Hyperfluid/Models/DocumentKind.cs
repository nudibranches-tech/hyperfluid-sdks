// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// <c>red_team_run_documents.kind</c>.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<DocumentKind>))]
public readonly partial record struct DocumentKind(string Value) : IStringEnum<DocumentKind>
{
    /// <summary><c>report</c></summary>
    public static DocumentKind Report { get; } = new("report");

    /// <summary><c>findings_detail</c></summary>
    public static DocumentKind FindingsDetail { get; } = new("findings_detail");

    /// <summary><c>needs_validation</c></summary>
    public static DocumentKind NeedsValidation { get; } = new("needs_validation");

    /// <summary><c>architecture</c></summary>
    public static DocumentKind Architecture { get; } = new("architecture");

    /// <summary><c>findings_raw</c></summary>
    public static DocumentKind FindingsRaw { get; } = new("findings_raw");

    /// <summary><c>coverage_ledger_raw</c></summary>
    public static DocumentKind CoverageLedgerRaw { get; } = new("coverage_ledger_raw");

    /// <summary><c>run_metadata_raw</c></summary>
    public static DocumentKind RunMetadataRaw { get; } = new("run_metadata_raw");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "report"
                or "findings_detail"
                or "needs_validation"
                or "architecture"
                or "findings_raw"
                or "coverage_ledger_raw"
                or "run_metadata_raw";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>report</c></summary>
        public const string Report = "report";

        /// <summary><c>findings_detail</c></summary>
        public const string FindingsDetail = "findings_detail";

        /// <summary><c>needs_validation</c></summary>
        public const string NeedsValidation = "needs_validation";

        /// <summary><c>architecture</c></summary>
        public const string Architecture = "architecture";

        /// <summary><c>findings_raw</c></summary>
        public const string FindingsRaw = "findings_raw";

        /// <summary><c>coverage_ledger_raw</c></summary>
        public const string CoverageLedgerRaw = "coverage_ledger_raw";

        /// <summary><c>run_metadata_raw</c></summary>
        public const string RunMetadataRaw = "run_metadata_raw";
    }

    static DocumentKind IStringEnum<DocumentKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator DocumentKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
