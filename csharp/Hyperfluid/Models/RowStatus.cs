// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<RowStatus>))]
public readonly partial record struct RowStatus(string Value) : IStringEnum<RowStatus>
{
    /// <summary><c>proposed</c></summary>
    public static RowStatus Proposed { get; } = new("proposed");

    /// <summary><c>kept</c></summary>
    public static RowStatus Kept { get; } = new("kept");

    /// <summary><c>dropped</c></summary>
    public static RowStatus Dropped { get; } = new("dropped");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "proposed" or "kept" or "dropped";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>proposed</c></summary>
        public const string Proposed = "proposed";

        /// <summary><c>kept</c></summary>
        public const string Kept = "kept";

        /// <summary><c>dropped</c></summary>
        public const string Dropped = "dropped";
    }

    static RowStatus IStringEnum<RowStatus>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator RowStatus(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
