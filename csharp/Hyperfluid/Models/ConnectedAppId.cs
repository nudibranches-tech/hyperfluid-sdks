// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// An app users sign in to from their own tools, named by its client id.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ConnectedAppId>))]
public readonly partial record struct ConnectedAppId(string Value) : IStringEnum<ConnectedAppId>
{
    /// <summary><c>hfctl</c></summary>
    public static ConnectedAppId Hfctl { get; } = new("hfctl");

    /// <summary><c>hf-mcp</c></summary>
    public static ConnectedAppId HfMcp { get; } = new("hf-mcp");

    /// <summary><c>hf-mcp-hosted</c></summary>
    public static ConnectedAppId HfMcpHosted { get; } = new("hf-mcp-hosted");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "hfctl" or "hf-mcp" or "hf-mcp-hosted";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>hfctl</c></summary>
        public const string Hfctl = "hfctl";

        /// <summary><c>hf-mcp</c></summary>
        public const string HfMcp = "hf-mcp";

        /// <summary><c>hf-mcp-hosted</c></summary>
        public const string HfMcpHosted = "hf-mcp-hosted";
    }

    static ConnectedAppId IStringEnum<ConnectedAppId>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ConnectedAppId(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
