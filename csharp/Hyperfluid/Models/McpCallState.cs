// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<McpCallState>))]
public readonly partial record struct McpCallState(string Value) : IStringEnum<McpCallState>
{
    /// <summary><c>succeeded</c></summary>
    public static McpCallState Succeeded { get; } = new("succeeded");

    /// <summary><c>failed</c></summary>
    public static McpCallState Failed { get; } = new("failed");

    /// <summary><c>refused</c></summary>
    public static McpCallState Refused { get; } = new("refused");

    /// <summary><c>unknown</c></summary>
    public static McpCallState Unknown { get; } = new("unknown");

    /// <summary><c>pending</c></summary>
    public static McpCallState Pending { get; } = new("pending");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "succeeded" or "failed" or "refused" or "unknown" or "pending";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>succeeded</c></summary>
        public const string Succeeded = "succeeded";

        /// <summary><c>failed</c></summary>
        public const string Failed = "failed";

        /// <summary><c>refused</c></summary>
        public const string Refused = "refused";

        /// <summary><c>unknown</c></summary>
        public const string Unknown = "unknown";

        /// <summary><c>pending</c></summary>
        public const string Pending = "pending";
    }

    static McpCallState IStringEnum<McpCallState>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator McpCallState(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
