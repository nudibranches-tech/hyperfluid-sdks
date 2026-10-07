// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What the requester intends to use the trial for.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<IntendedUse>))]
public readonly partial record struct IntendedUse(string Value) : IStringEnum<IntendedUse>
{
    /// <summary><c>production</c></summary>
    public static IntendedUse Production { get; } = new("production");

    /// <summary><c>evaluation</c></summary>
    public static IntendedUse Evaluation { get; } = new("evaluation");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "production" or "evaluation";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>production</c></summary>
        public const string Production = "production";

        /// <summary><c>evaluation</c></summary>
        public const string Evaluation = "evaluation";
    }

    static IntendedUse IStringEnum<IntendedUse>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator IntendedUse(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
