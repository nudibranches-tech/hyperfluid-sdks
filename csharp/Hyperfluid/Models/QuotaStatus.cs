// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<QuotaStatus>))]
public readonly partial record struct QuotaStatus(string Value) : IStringEnum<QuotaStatus>
{
    /// <summary><c>ok</c></summary>
    public static QuotaStatus Ok { get; } = new("ok");

    /// <summary><c>warning</c></summary>
    public static QuotaStatus Warning { get; } = new("warning");

    /// <summary><c>exceeded</c></summary>
    public static QuotaStatus Exceeded { get; } = new("exceeded");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "ok" or "warning" or "exceeded";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>ok</c></summary>
        public const string Ok = "ok";

        /// <summary><c>warning</c></summary>
        public const string Warning = "warning";

        /// <summary><c>exceeded</c></summary>
        public const string Exceeded = "exceeded";
    }

    static QuotaStatus IStringEnum<QuotaStatus>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator QuotaStatus(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
