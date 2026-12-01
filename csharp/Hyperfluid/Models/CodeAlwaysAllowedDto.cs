// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What the sandbox reaches whatever its profile says.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<CodeAlwaysAllowedDto>))]
public readonly partial record struct CodeAlwaysAllowedDto(string Value) : IStringEnum<CodeAlwaysAllowedDto>
{
    /// <summary><c>ai_gateway</c></summary>
    public static CodeAlwaysAllowedDto AiGateway { get; } = new("ai_gateway");

    /// <summary><c>platform_api</c></summary>
    public static CodeAlwaysAllowedDto PlatformApi { get; } = new("platform_api");

    /// <summary><c>git_host</c></summary>
    public static CodeAlwaysAllowedDto GitHost { get; } = new("git_host");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "ai_gateway" or "platform_api" or "git_host";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>ai_gateway</c></summary>
        public const string AiGateway = "ai_gateway";

        /// <summary><c>platform_api</c></summary>
        public const string PlatformApi = "platform_api";

        /// <summary><c>git_host</c></summary>
        public const string GitHost = "git_host";
    }

    static CodeAlwaysAllowedDto IStringEnum<CodeAlwaysAllowedDto>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator CodeAlwaysAllowedDto(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
