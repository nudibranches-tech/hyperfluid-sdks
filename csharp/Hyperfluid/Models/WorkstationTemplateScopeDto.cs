// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Visibility scope of a workstation template.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<WorkstationTemplateScopeDto>))]
public readonly partial record struct WorkstationTemplateScopeDto(string Value)
    : IStringEnum<WorkstationTemplateScopeDto>
{
    /// <summary><c>platform</c></summary>
    public static WorkstationTemplateScopeDto Platform { get; } = new("platform");

    /// <summary><c>org</c></summary>
    public static WorkstationTemplateScopeDto Org { get; } = new("org");

    /// <summary><c>user</c></summary>
    public static WorkstationTemplateScopeDto User { get; } = new("user");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "platform" or "org" or "user";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>platform</c></summary>
        public const string Platform = "platform";

        /// <summary><c>org</c></summary>
        public const string Org = "org";

        /// <summary><c>user</c></summary>
        public const string User = "user";
    }

    static WorkstationTemplateScopeDto IStringEnum<WorkstationTemplateScopeDto>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator WorkstationTemplateScopeDto(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
