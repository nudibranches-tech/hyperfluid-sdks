// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What the agent does without asking the owner.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<CodePermissionModeDto>))]
public readonly partial record struct CodePermissionModeDto(string Value) : IStringEnum<CodePermissionModeDto>
{
    /// <summary><c>auto</c></summary>
    public static CodePermissionModeDto Auto { get; } = new("auto");

    /// <summary><c>ask</c></summary>
    public static CodePermissionModeDto Ask { get; } = new("ask");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "auto" or "ask";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>auto</c></summary>
        public const string Auto = "auto";

        /// <summary><c>ask</c></summary>
        public const string Ask = "ask";
    }

    static CodePermissionModeDto IStringEnum<CodePermissionModeDto>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator CodePermissionModeDto(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
