// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ApplyState>))]
public readonly partial record struct ApplyState(string Value) : IStringEnum<ApplyState>
{
    /// <summary><c>queued</c></summary>
    public static ApplyState Queued { get; } = new("queued");

    /// <summary><c>applied</c></summary>
    public static ApplyState Applied { get; } = new("applied");

    /// <summary><c>bounced</c></summary>
    public static ApplyState Bounced { get; } = new("bounced");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "queued" or "applied" or "bounced";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>queued</c></summary>
        public const string Queued = "queued";

        /// <summary><c>applied</c></summary>
        public const string Applied = "applied";

        /// <summary><c>bounced</c></summary>
        public const string Bounced = "bounced";
    }

    static ApplyState IStringEnum<ApplyState>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ApplyState(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
