// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Who may use an Interface (ADR-0060 D5, invariant I2).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<Visibility>))]
public readonly partial record struct Visibility(string Value) : IStringEnum<Visibility>
{
    /// <summary><c>product</c></summary>
    public static Visibility Product { get; } = new("product");

    /// <summary><c>group</c></summary>
    public static Visibility Group { get; } = new("group");

    /// <summary><c>org</c></summary>
    public static Visibility Org { get; } = new("org");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "product" or "group" or "org";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>product</c></summary>
        public const string Product = "product";

        /// <summary><c>group</c></summary>
        public const string Group = "group";

        /// <summary><c>org</c></summary>
        public const string Org = "org";
    }

    static Visibility IStringEnum<Visibility>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator Visibility(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
