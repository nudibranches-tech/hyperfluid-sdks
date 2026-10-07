// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The kinds of trouble a layout measurement can reveal.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<TableHealthFindingKind>))]
public readonly partial record struct TableHealthFindingKind(string Value) : IStringEnum<TableHealthFindingKind>
{
    /// <summary><c>small_files</c></summary>
    public static TableHealthFindingKind SmallFiles { get; } = new("small_files");

    /// <summary><c>delete_debt</c></summary>
    public static TableHealthFindingKind DeleteDebt { get; } = new("delete_debt");

    /// <summary><c>history_bloat</c></summary>
    public static TableHealthFindingKind HistoryBloat { get; } = new("history_bloat");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "small_files" or "delete_debt" or "history_bloat";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>small_files</c></summary>
        public const string SmallFiles = "small_files";

        /// <summary><c>delete_debt</c></summary>
        public const string DeleteDebt = "delete_debt";

        /// <summary><c>history_bloat</c></summary>
        public const string HistoryBloat = "history_bloat";
    }

    static TableHealthFindingKind IStringEnum<TableHealthFindingKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator TableHealthFindingKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
