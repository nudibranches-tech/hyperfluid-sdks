// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The invariants of the Plan: what a machine checks, and nothing else.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<InvariantId>))]
public readonly partial record struct InvariantId(string Value) : IStringEnum<InvariantId>
{
    /// <summary><c>I1</c></summary>
    public static InvariantId I1 { get; } = new("I1");

    /// <summary><c>I2</c></summary>
    public static InvariantId I2 { get; } = new("I2");

    /// <summary><c>I3</c></summary>
    public static InvariantId I3 { get; } = new("I3");

    /// <summary><c>I5</c></summary>
    public static InvariantId I5 { get; } = new("I5");

    /// <summary><c>I6</c></summary>
    public static InvariantId I6 { get; } = new("I6");

    /// <summary><c>I7</c></summary>
    public static InvariantId I7 { get; } = new("I7");

    /// <summary><c>I8</c></summary>
    public static InvariantId I8 { get; } = new("I8");

    /// <summary><c>I9</c></summary>
    public static InvariantId I9 { get; } = new("I9");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "I1" or "I2" or "I3" or "I5" or "I6" or "I7" or "I8" or "I9";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>I1</c></summary>
        public const string I1 = "I1";

        /// <summary><c>I2</c></summary>
        public const string I2 = "I2";

        /// <summary><c>I3</c></summary>
        public const string I3 = "I3";

        /// <summary><c>I5</c></summary>
        public const string I5 = "I5";

        /// <summary><c>I6</c></summary>
        public const string I6 = "I6";

        /// <summary><c>I7</c></summary>
        public const string I7 = "I7";

        /// <summary><c>I8</c></summary>
        public const string I8 = "I8";

        /// <summary><c>I9</c></summary>
        public const string I9 = "I9";
    }

    static InvariantId IStringEnum<InvariantId>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator InvariantId(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
