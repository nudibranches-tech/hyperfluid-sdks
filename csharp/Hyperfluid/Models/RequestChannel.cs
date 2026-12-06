// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// How a request reached the API (ADR-0077 cycle 2, B10).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<RequestChannel>))]
public readonly partial record struct RequestChannel(string Value) : IStringEnum<RequestChannel>
{
    /// <summary><c>console</c></summary>
    public static RequestChannel Console { get; } = new("console");

    /// <summary><c>cli</c></summary>
    public static RequestChannel Cli { get; } = new("cli");

    /// <summary><c>link</c></summary>
    public static RequestChannel Link { get; } = new("link");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "console" or "cli" or "link";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>console</c></summary>
        public const string Console = "console";

        /// <summary><c>cli</c></summary>
        public const string Cli = "cli";

        /// <summary><c>link</c></summary>
        public const string Link = "link";
    }

    static RequestChannel IStringEnum<RequestChannel>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator RequestChannel(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
