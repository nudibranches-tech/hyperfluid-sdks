// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Where a bucket's settings stand on its backend.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ConfigAppliedState>))]
public readonly partial record struct ConfigAppliedState(string Value) : IStringEnum<ConfigAppliedState>
{
    /// <summary><c>applied</c></summary>
    public static ConfigAppliedState Applied { get; } = new("applied");

    /// <summary><c>pending</c></summary>
    public static ConfigAppliedState Pending { get; } = new("pending");

    /// <summary><c>refused</c></summary>
    public static ConfigAppliedState Refused { get; } = new("refused");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "applied" or "pending" or "refused";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>applied</c></summary>
        public const string Applied = "applied";

        /// <summary><c>pending</c></summary>
        public const string Pending = "pending";

        /// <summary><c>refused</c></summary>
        public const string Refused = "refused";
    }

    static ConfigAppliedState IStringEnum<ConfigAppliedState>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ConfigAppliedState(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
