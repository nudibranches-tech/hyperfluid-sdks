// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// How the pool's <c>CiliumNetworkPolicy</c> treats egress the built-in preset and
/// the allow-list do not cover.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<GithubRunnerEgressModeDto>))]
public readonly partial record struct GithubRunnerEgressModeDto(string Value) : IStringEnum<GithubRunnerEgressModeDto>
{
    /// <summary><c>allowlist</c></summary>
    public static GithubRunnerEgressModeDto Allowlist { get; } = new("allowlist");

    /// <summary><c>unrestricted</c></summary>
    public static GithubRunnerEgressModeDto Unrestricted { get; } = new("unrestricted");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "allowlist" or "unrestricted";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>allowlist</c></summary>
        public const string Allowlist = "allowlist";

        /// <summary><c>unrestricted</c></summary>
        public const string Unrestricted = "unrestricted";
    }

    static GithubRunnerEgressModeDto IStringEnum<GithubRunnerEgressModeDto>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator GithubRunnerEgressModeDto(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
