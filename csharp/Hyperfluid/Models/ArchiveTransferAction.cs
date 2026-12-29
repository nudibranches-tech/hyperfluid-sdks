// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What happened to an archive transfer.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ArchiveTransferAction>))]
public readonly partial record struct ArchiveTransferAction(string Value) : IStringEnum<ArchiveTransferAction>
{
    /// <summary><c>export_requested</c></summary>
    public static ArchiveTransferAction ExportRequested { get; } = new("export_requested");

    /// <summary><c>import_requested</c></summary>
    public static ArchiveTransferAction ImportRequested { get; } = new("import_requested");

    /// <summary><c>downloaded</c></summary>
    public static ArchiveTransferAction Downloaded { get; } = new("downloaded");

    /// <summary><c>expired</c></summary>
    public static ArchiveTransferAction Expired { get; } = new("expired");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "export_requested" or "import_requested" or "downloaded" or "expired";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>export_requested</c></summary>
        public const string ExportRequested = "export_requested";

        /// <summary><c>import_requested</c></summary>
        public const string ImportRequested = "import_requested";

        /// <summary><c>downloaded</c></summary>
        public const string Downloaded = "downloaded";

        /// <summary><c>expired</c></summary>
        public const string Expired = "expired";
    }

    static ArchiveTransferAction IStringEnum<ArchiveTransferAction>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ArchiveTransferAction(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
