// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Where the caller's temporary password stands.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<TemporaryPasswordState>))]
public readonly partial record struct TemporaryPasswordState(string Value) : IStringEnum<TemporaryPasswordState>
{
    /// <summary><c>none</c></summary>
    public static TemporaryPasswordState None { get; } = new("none");

    /// <summary><c>pending</c></summary>
    public static TemporaryPasswordState Pending { get; } = new("pending");

    /// <summary><c>ready</c></summary>
    public static TemporaryPasswordState Ready { get; } = new("ready");

    /// <summary><c>expired</c></summary>
    public static TemporaryPasswordState Expired { get; } = new("expired");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "none" or "pending" or "ready" or "expired";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>none</c></summary>
        public const string None = "none";

        /// <summary><c>pending</c></summary>
        public const string Pending = "pending";

        /// <summary><c>ready</c></summary>
        public const string Ready = "ready";

        /// <summary><c>expired</c></summary>
        public const string Expired = "expired";
    }

    static TemporaryPasswordState IStringEnum<TemporaryPasswordState>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator TemporaryPasswordState(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
