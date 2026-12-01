// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Where a session without a console id stands.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<CodeUnregisteredState>))]
public readonly partial record struct CodeUnregisteredState(string Value) : IStringEnum<CodeUnregisteredState>
{
    /// <summary><c>pending</c></summary>
    public static CodeUnregisteredState Pending { get; } = new("pending");

    /// <summary><c>blocked</c></summary>
    public static CodeUnregisteredState Blocked { get; } = new("blocked");

    /// <summary><c>refused</c></summary>
    public static CodeUnregisteredState Refused { get; } = new("refused");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "pending" or "blocked" or "refused";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>pending</c></summary>
        public const string Pending = "pending";

        /// <summary><c>blocked</c></summary>
        public const string Blocked = "blocked";

        /// <summary><c>refused</c></summary>
        public const string Refused = "refused";
    }

    static CodeUnregisteredState IStringEnum<CodeUnregisteredState>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator CodeUnregisteredState(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
