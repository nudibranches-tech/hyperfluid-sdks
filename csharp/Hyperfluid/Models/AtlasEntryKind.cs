// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<AtlasEntryKind>))]
public readonly partial record struct AtlasEntryKind(string Value) : IStringEnum<AtlasEntryKind>
{
    /// <summary><c>bookmark</c></summary>
    public static AtlasEntryKind Bookmark { get; } = new("bookmark");

    /// <summary><c>note</c></summary>
    public static AtlasEntryKind Note { get; } = new("note");

    /// <summary><c>progress</c></summary>
    public static AtlasEntryKind Progress { get; } = new("progress");

    /// <summary><c>collection</c></summary>
    public static AtlasEntryKind Collection { get; } = new("collection");

    /// <summary><c>procedure</c></summary>
    public static AtlasEntryKind Procedure { get; } = new("procedure");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "bookmark" or "note" or "progress" or "collection" or "procedure";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>bookmark</c></summary>
        public const string Bookmark = "bookmark";

        /// <summary><c>note</c></summary>
        public const string Note = "note";

        /// <summary><c>progress</c></summary>
        public const string Progress = "progress";

        /// <summary><c>collection</c></summary>
        public const string Collection = "collection";

        /// <summary><c>procedure</c></summary>
        public const string Procedure = "procedure";
    }

    static AtlasEntryKind IStringEnum<AtlasEntryKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator AtlasEntryKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
