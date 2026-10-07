// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Where a registry comes from. Same two values as the CRD's
/// <c>WorkstationSkillRegistryScope</c>, re-declared here because the CRD type is a
/// <c>schemars</c> type and the API surface is a <c>utoipa</c> one.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<SkillRegistryScopeDto>))]
public readonly partial record struct SkillRegistryScopeDto(string Value) : IStringEnum<SkillRegistryScopeDto>
{
    /// <summary><c>platform</c></summary>
    public static SkillRegistryScopeDto Platform { get; } = new("platform");

    /// <summary><c>harbor</c></summary>
    public static SkillRegistryScopeDto Harbor { get; } = new("harbor");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "platform" or "harbor";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>platform</c></summary>
        public const string Platform = "platform";

        /// <summary><c>harbor</c></summary>
        public const string Harbor = "harbor";
    }

    static SkillRegistryScopeDto IStringEnum<SkillRegistryScopeDto>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator SkillRegistryScopeDto(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
