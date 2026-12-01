// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Where a session's title comes from.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<CodeTitleSourceDto>))]
public readonly partial record struct CodeTitleSourceDto(string Value) : IStringEnum<CodeTitleSourceDto>
{
    /// <summary><c>auto</c></summary>
    public static CodeTitleSourceDto Auto { get; } = new("auto");

    /// <summary><c>agent</c></summary>
    public static CodeTitleSourceDto Agent { get; } = new("agent");

    /// <summary><c>user</c></summary>
    public static CodeTitleSourceDto User { get; } = new("user");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "auto" or "agent" or "user";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>auto</c></summary>
        public const string Auto = "auto";

        /// <summary><c>agent</c></summary>
        public const string Agent = "agent";

        /// <summary><c>user</c></summary>
        public const string User = "user";
    }

    static CodeTitleSourceDto IStringEnum<CodeTitleSourceDto>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator CodeTitleSourceDto(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
