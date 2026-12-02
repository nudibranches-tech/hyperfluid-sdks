// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Who converts (plan README, V6). <c>claudeCode</c> is the Claude Code CLI behind
/// the key proxy, <c>openCode</c> the opencode runner with an OpenRouter key.
/// <c>local</c> is reserved: the console and the operator both refuse it in v1
/// (<c>engine_not_available</c>).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<HelmConversionEngine>))]
public readonly partial record struct HelmConversionEngine(string Value) : IStringEnum<HelmConversionEngine>
{
    /// <summary><c>claudeCode</c></summary>
    public static HelmConversionEngine ClaudeCode { get; } = new("claudeCode");

    /// <summary><c>openCode</c></summary>
    public static HelmConversionEngine OpenCode { get; } = new("openCode");

    /// <summary><c>local</c></summary>
    public static HelmConversionEngine Local { get; } = new("local");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "claudeCode" or "openCode" or "local";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>claudeCode</c></summary>
        public const string ClaudeCode = "claudeCode";

        /// <summary><c>openCode</c></summary>
        public const string OpenCode = "openCode";

        /// <summary><c>local</c></summary>
        public const string Local = "local";
    }

    static HelmConversionEngine IStringEnum<HelmConversionEngine>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator HelmConversionEngine(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
