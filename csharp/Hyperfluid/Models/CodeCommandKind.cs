// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<CodeCommandKind>))]
public readonly partial record struct CodeCommandKind(string Value) : IStringEnum<CodeCommandKind>
{
    /// <summary><c>command</c></summary>
    public static CodeCommandKind Command { get; } = new("command");

    /// <summary><c>skill</c></summary>
    public static CodeCommandKind Skill { get; } = new("skill");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "command" or "skill";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>command</c></summary>
        public const string Command = "command";

        /// <summary><c>skill</c></summary>
        public const string Skill = "skill";
    }

    static CodeCommandKind IStringEnum<CodeCommandKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator CodeCommandKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
