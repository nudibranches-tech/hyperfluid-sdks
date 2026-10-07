// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// A named rung's identity in the catalog.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<RunnerFlavorName>))]
public readonly partial record struct RunnerFlavorName(string Value) : IStringEnum<RunnerFlavorName>
{
    /// <summary><c>s</c></summary>
    public static RunnerFlavorName S { get; } = new("s");

    /// <summary><c>m</c></summary>
    public static RunnerFlavorName M { get; } = new("m");

    /// <summary><c>l</c></summary>
    public static RunnerFlavorName L { get; } = new("l");

    /// <summary><c>xl</c></summary>
    public static RunnerFlavorName Xl { get; } = new("xl");

    /// <summary><c>c2</c></summary>
    public static RunnerFlavorName C2 { get; } = new("c2");

    /// <summary><c>c3</c></summary>
    public static RunnerFlavorName C3 { get; } = new("c3");

    /// <summary><c>c4</c></summary>
    public static RunnerFlavorName C4 { get; } = new("c4");

    /// <summary><c>c8</c></summary>
    public static RunnerFlavorName C8 { get; } = new("c8");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "s" or "m" or "l" or "xl" or "c2" or "c3" or "c4" or "c8";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>s</c></summary>
        public const string S = "s";

        /// <summary><c>m</c></summary>
        public const string M = "m";

        /// <summary><c>l</c></summary>
        public const string L = "l";

        /// <summary><c>xl</c></summary>
        public const string Xl = "xl";

        /// <summary><c>c2</c></summary>
        public const string C2 = "c2";

        /// <summary><c>c3</c></summary>
        public const string C3 = "c3";

        /// <summary><c>c4</c></summary>
        public const string C4 = "c4";

        /// <summary><c>c8</c></summary>
        public const string C8 = "c8";
    }

    static RunnerFlavorName IStringEnum<RunnerFlavorName>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator RunnerFlavorName(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
