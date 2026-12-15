// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// How releases are cut for a product (ADR-0060 D13.5).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ReleaseMode>))]
public readonly partial record struct ReleaseMode(string Value) : IStringEnum<ReleaseMode>
{
    /// <summary><c>continuous</c></summary>
    public static ReleaseMode Continuous { get; } = new("continuous");

    /// <summary><c>train</c></summary>
    public static ReleaseMode Train { get; } = new("train");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "continuous" or "train";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>continuous</c></summary>
        public const string Continuous = "continuous";

        /// <summary><c>train</c></summary>
        public const string Train = "train";
    }

    static ReleaseMode IStringEnum<ReleaseMode>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ReleaseMode(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
