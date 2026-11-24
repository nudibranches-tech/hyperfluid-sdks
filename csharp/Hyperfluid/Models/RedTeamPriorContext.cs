// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<RedTeamPriorContext>))]
public readonly partial record struct RedTeamPriorContext(string Value) : IStringEnum<RedTeamPriorContext>
{
    /// <summary><c>none</c></summary>
    public static RedTeamPriorContext None { get; } = new("none");

    /// <summary><c>partial</c></summary>
    public static RedTeamPriorContext Partial { get; } = new("partial");

    /// <summary><c>full</c></summary>
    public static RedTeamPriorContext Full { get; } = new("full");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "none" or "partial" or "full";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>none</c></summary>
        public const string None = "none";

        /// <summary><c>partial</c></summary>
        public const string Partial = "partial";

        /// <summary><c>full</c></summary>
        public const string Full = "full";
    }

    static RedTeamPriorContext IStringEnum<RedTeamPriorContext>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator RedTeamPriorContext(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
