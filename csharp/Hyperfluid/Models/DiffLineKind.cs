// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<DiffLineKind>))]
public readonly partial record struct DiffLineKind(string Value) : IStringEnum<DiffLineKind>
{
    /// <summary><c>context</c></summary>
    public static DiffLineKind Context { get; } = new("context");

    /// <summary><c>added</c></summary>
    public static DiffLineKind Added { get; } = new("added");

    /// <summary><c>removed</c></summary>
    public static DiffLineKind Removed { get; } = new("removed");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "context" or "added" or "removed";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>context</c></summary>
        public const string Context = "context";

        /// <summary><c>added</c></summary>
        public const string Added = "added";

        /// <summary><c>removed</c></summary>
        public const string Removed = "removed";
    }

    static DiffLineKind IStringEnum<DiffLineKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator DiffLineKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
