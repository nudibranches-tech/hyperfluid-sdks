// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Which credential a call uses.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<McpCredentialMode>))]
public readonly partial record struct McpCredentialMode(string Value) : IStringEnum<McpCredentialMode>
{
    /// <summary><c>none</c></summary>
    public static McpCredentialMode None { get; } = new("none");

    /// <summary><c>organization</c></summary>
    public static McpCredentialMode Organization { get; } = new("organization");

    /// <summary><c>platform</c></summary>
    public static McpCredentialMode Platform { get; } = new("platform");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "none" or "organization" or "platform";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>none</c></summary>
        public const string None = "none";

        /// <summary><c>organization</c></summary>
        public const string Organization = "organization";

        /// <summary><c>platform</c></summary>
        public const string Platform = "platform";
    }

    static McpCredentialMode IStringEnum<McpCredentialMode>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator McpCredentialMode(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
