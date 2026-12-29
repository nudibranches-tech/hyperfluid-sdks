// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The MCP operation.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<McpOperation>))]
public readonly partial record struct McpOperation(string Value) : IStringEnum<McpOperation>
{
    /// <summary><c>mcp.call</c></summary>
    public static McpOperation McpCall { get; } = new("mcp.call");

    /// <summary><c>mcp.list</c></summary>
    public static McpOperation McpList { get; } = new("mcp.list");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "mcp.call" or "mcp.list";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>mcp.call</c></summary>
        public const string McpCall = "mcp.call";

        /// <summary><c>mcp.list</c></summary>
        public const string McpList = "mcp.list";
    }

    static McpOperation IStringEnum<McpOperation>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator McpOperation(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
