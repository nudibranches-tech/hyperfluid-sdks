// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// How a screen-state at one width moved.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<DiffStatus>))]
public readonly partial record struct DiffStatus(string Value) : IStringEnum<DiffStatus>
{
    /// <summary><c>changed</c></summary>
    public static DiffStatus Changed { get; } = new("changed");

    /// <summary><c>added</c></summary>
    public static DiffStatus Added { get; } = new("added");

    /// <summary><c>removed</c></summary>
    public static DiffStatus Removed { get; } = new("removed");

    /// <summary><c>unchanged</c></summary>
    public static DiffStatus Unchanged { get; } = new("unchanged");

    /// <summary><c>not_compared</c></summary>
    public static DiffStatus NotCompared { get; } = new("not_compared");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "changed" or "added" or "removed" or "unchanged" or "not_compared";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>changed</c></summary>
        public const string Changed = "changed";

        /// <summary><c>added</c></summary>
        public const string Added = "added";

        /// <summary><c>removed</c></summary>
        public const string Removed = "removed";

        /// <summary><c>unchanged</c></summary>
        public const string Unchanged = "unchanged";

        /// <summary><c>not_compared</c></summary>
        public const string NotCompared = "not_compared";
    }

    static DiffStatus IStringEnum<DiffStatus>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator DiffStatus(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
